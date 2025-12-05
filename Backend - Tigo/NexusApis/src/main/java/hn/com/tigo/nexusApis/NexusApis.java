
package hn.com.tigo.nexusApis;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoResultMsg;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterArray;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterType;

import hn.com.tigo.josm.adapter.requesttype.v1.TaskRequestType;
import hn.com.tigo.josm.adapter.requesttype.v1.TaskResponseType;
import hn.com.tigo.josm.orchestrator.adapter.cbs2.task.AdapterException_Exception;
import hn.com.tigo.nexusApis.dto.CustomerInfoModel;
import hn.com.tigo.nexusApis.dto.GeneralResponse;
import hn.com.tigo.nexusApis.utils.NexusConstantListener;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.net.MalformedURLException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import javax.swing.text.Document;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.UriInfo;
import javax.ws.rs.Produces;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.core.CacheControl;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.TransformerFactoryConfigurationError;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.json.JSONObject;
import org.json.XML;
import org.xml.sax.SAXException;
    
/**
 * REST Web Service
 *
 * @author YuliBustillo
 */
@Path("nexus")
public class NexusApis {

    @Context
    private UriInfo context;
    
    private final DocumentBuilderFactory factory;
    
    private final Transformer transformer;

    /**
     * Creates a new instance of GenericResource
     * @throws TransformerFactoryConfigurationError 
     * @throws TransformerConfigurationException 
     */
    public NexusApis() throws TransformerConfigurationException, TransformerFactoryConfigurationError {
    	
    	  factory = DocumentBuilderFactory.newInstance();
    	  transformer = TransformerFactory.newInstance().newTransformer();
    }

    /**
     * Retrieves representation of an instance of com.tigo.prueba01.GenericResource
     * @return an instance of java.lang.String
     */
    
    @GET
    @Path("/queryCustomerInfo/{primaryIdentity}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getService(@PathParam("primaryIdentity") String primaryIdentity){
        CBSQueryCustomerInfoServiceProvider service;
        GeneralResponse generalResponse = new GeneralResponse();
        try {
            service = new CBSQueryCustomerInfoServiceProvider(NexusConstantListener.URL_SERVICE_CBSQUERY_CUSTOMER_INFO);
            ParameterType parametro = new ParameterType();
            ParameterArray parameterArray = new ParameterArray();
            ArrayList<ParameterType> listParametro = new ArrayList<ParameterType>();
            parametro.setName(NexusConstantListener.NAME_KEY_REQUEST);
            parametro.setValue(NexusConstantListener.REQUEST_SERVICE_CBSQUERY_CUSTOMER_INFO.replace("primaryIdentity_replace", primaryIdentity));
            listParametro.add(0, parametro);
            parameterArray.setParameter(listParametro);
            TaskRequestType taskRequestType = new TaskRequestType();
            taskRequestType.setParameters(parameterArray);
            TaskResponseType response = service.excuteTask(taskRequestType);
            String jsonService = response.getParameters().getParameter().get(0).getValue();
            if(response.getResponseCode()==0){
                final JSONObject jsonResponse = getJsonResponse(jsonService);
                final JSONObject qcimsg = jsonResponse.getJSONObject("QueryCustomerInfoResultMsg");
		        final JSONObject resultHeader = qcimsg.getJSONObject("QueryCustomerInfoResult");
                
                generalResponse.setCode(NexusConstantListener.CODE_EXITO);
                generalResponse.setDescription(NexusConstantListener.MESSAGE_SUCESS);
                //generalResponse.setCustomerInfo(model);
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }else{
                generalResponse.setCode(NexusConstantListener.CODE_ERROR);
                generalResponse.setDescription("Error en servicio");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
            }
        
        } catch (MalformedURLException | AdapterException_Exception e) {
            generalResponse.setCode(NexusConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        }catch (IOException ex) {
            generalResponse.setCode(NexusConstantListener.CODE_ERROR);
            generalResponse.setDescription(ex.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } catch (Exception e) {
        	generalResponse.setCode(NexusConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
		}
    }
    
    public JSONObject getJsonResponse(final String response) throws Exception {
        JSONObject xmlJSONObj = null;
        try (final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(
                response.getBytes(StandardCharsets.UTF_8))) {
            final DocumentBuilder builder = factory.newDocumentBuilder();
            final org.w3c.dom.Document document = builder.parse(byteArrayInputStream);
            xmlJSONObj = XML.toJSONObject(toString(document), true);
        } catch (IOException | ParserConfigurationException | SAXException e) {
            throw new Exception("Error al convertir el archivo" + e);
        }
        return xmlJSONObj;
    }
    
    private String toString(final org.w3c.dom.Document document) throws TransformerException, IOException {
        String output = null;
        final StringWriter writer = new StringWriter();
        transformer.transform(new DOMSource(document), new StreamResult(writer));
        transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
        transformer.setOutputProperty(OutputKeys.METHOD, "xml");
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        output = writer.getBuffer().toString();
        writer.close();
        return output;
    }
}

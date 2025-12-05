/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.josm.josmapi;

import hn.com.josm.dto.GatewayLogDTO;
import hn.com.josm.dto.GeneralResponse;
import hn.com.josm.dto.requestBpmn;
import hn.com.josm.dto.requestJosmModel;
import hn.com.josm.manager.JosmManager;
import hn.com.josm.utils.JosmConstantListener;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.ws.rs.core.UriInfo;
import javax.ws.rs.Produces;
import javax.ws.rs.Path;
import javax.ws.rs.core.CacheControl;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.POST;

/**
 * @author KFortin
 */
@Path("josm")
public class JosmResource {

    @Context
    private UriInfo context;

    //private static final Logger LOGGER = LoggerFactory.getLogger(JosmResource.class);

    /**
     * Creates a new instance of NotifyEventResource
     */
    public JosmResource() {

    }

    @POST
    @Path("/GetGatewayLog/")
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    public Response getJson(final requestJosmModel request){
        JosmManager manager=null;
        List<GatewayLogDTO> responseGatewayLog = new ArrayList<>();
        List<GatewayLogDTO> responseGatewayLog2 = new ArrayList<>();
        final GeneralResponse generalResponse = new GeneralResponse();
        try{
                if ( request.getSubsId() % 2 == 0 ){
                    // JOSM_LOG
                    ServiceSessionEJBLocal<JosmManager> serviceSession = ServiceSessionEJB.getInstance();
                    manager = (JosmManager) serviceSession.getSessionDataSource(JosmManager.class, "JOSM_LOG_DS");
                }else{
                    // JOSM_LOG_2
                    ServiceSessionEJBLocal<JosmManager> serviceSession = ServiceSessionEJB.getInstance();
                    manager = (JosmManager) serviceSession.getSessionDataSource(JosmManager.class, "JOSM_LOG_2_DS");
                }    
                responseGatewayLog=manager.getGatewayLog(request);

                if(responseGatewayLog.isEmpty()){
                    generalResponse.setCode(JosmConstantListener.CODE_NO_DATA);
                    generalResponse.setDescription(JosmConstantListener.MESSAGE_NO_DATA);
                }else{
                    if( "1".equalsIgnoreCase( String.valueOf(request.getTypeBusqueda())) ){
                        responseGatewayLog2=manager.adicionalInfo(request);
                    }else if( "2".equalsIgnoreCase( String.valueOf(request.getTypeBusqueda())) ){
                        responseGatewayLog2=manager.adicionalInfo2(request);
                    }else if( "3".equalsIgnoreCase( String.valueOf(request.getTypeBusqueda())) ){
                        responseGatewayLog2=manager.adicionalInfo3(request);
                    }else{
                        generalResponse.setCode(JosmConstantListener.CODE_NO_DATA);
                        generalResponse.setDescription(JosmConstantListener.MESSAGE_ERROR_TYPE);
                        return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
                    }   
                    List<GatewayLogDTO> newLog=new ArrayList<>();
                    for (GatewayLogDTO gatewayLogDTO : responseGatewayLog2) {
                        for (GatewayLogDTO gatewayLogDTO2 : responseGatewayLog) {
                            if(gatewayLogDTO.getTransactionId().equalsIgnoreCase(gatewayLogDTO2.getTransactionId())){
                                gatewayLogDTO2.setAdditionalInfo(gatewayLogDTO.getAdditionalInfo());
                                newLog.add(gatewayLogDTO2);
                            }
                        }

                    }

                    generalResponse.setCode(JosmConstantListener.CODE_EXITO);
                    generalResponse.setDescription(JosmConstantListener.MESSAGE_SUCESS);
                    generalResponse.setResponseGatewayLog(newLog);
                }

                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(JosmConstantListener.CODE_NO_DATA);
            generalResponse.setDescription(e.getMessage());
            //LOGGER.error(JosmConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    //LOGGER.error(JosmConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }
    
    @POST
    @Path("/updateBpmn/")
    @Produces(javax.ws.rs.core.MediaType.APPLICATION_JSON)
    public Response updateBpmn(final requestBpmn request) throws SQLException{
        JosmManager manager=null;
        final GeneralResponse generalResponse = new GeneralResponse();
        try{
            int intValue = 0;
            int response = 0;
            try {
                intValue = Integer.parseInt( (request.getName().replace(".bpmn", "")).replace(".txt", "") );
            } catch (NumberFormatException e) {
                generalResponse.setCode(JosmConstantListener.ERROR_CODE);
                generalResponse.setDescription("¡Error en parametro! BPM_VERSION_ID "+(request.getName().replace(".bpmn", "")).replace(".txt", ""));
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            }
            if(request.getTipo().equalsIgnoreCase("QA1") || request.getTipo().equalsIgnoreCase("QA2") || request.getTipo().equalsIgnoreCase("DEV")){
                ServiceSessionEJBLocal<JosmManager> serviceSession = ServiceSessionEJB.getInstance();
                if(request.getTipo().equalsIgnoreCase("QA1")){
                    manager = (JosmManager) serviceSession.getSessionDataSource(JosmManager.class, "Josm");
                    response=manager.updateBpmnQa1(intValue,request.getTxt());
                }else if(request.getTipo().equalsIgnoreCase("QA2")){
                    manager = (JosmManager) serviceSession.getSessionDataSource(JosmManager.class, "JOSMQA2");
                    response=manager.updateBpmnQa2(intValue,request.getTxt());
                }else if(request.getTipo().equalsIgnoreCase("DEV")){
                    manager = (JosmManager) serviceSession.getSessionDataSource(JosmManager.class, "JOSM_DEV");
                    response=manager.updateBpmnDev(intValue,request.getTxt());
                }
                
                if(response!=0){
                    generalResponse.setCode(JosmConstantListener.CODE_EXITO);
                    generalResponse.setDescription(JosmConstantListener.MESSAGE_SUCESS);
                }else{
                    generalResponse.setCode(JosmConstantListener.CODE_NO_DATA);
                    generalResponse.setDescription("¡No existe Bpmn con el id ingresado!");
                }
                
            }else{
                generalResponse.setCode(JosmConstantListener.ERROR_CODE);
                generalResponse.setDescription("¡Error, parametro tipo invalido!");
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(JosmConstantListener.CODE_NO_DATA);
            generalResponse.setDescription(e.getMessage());
            //LOGGER.error(JosmConstantListener.MESSAGE_ERROR_DB);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        } finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    //LOGGER.error(JosmConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }
}

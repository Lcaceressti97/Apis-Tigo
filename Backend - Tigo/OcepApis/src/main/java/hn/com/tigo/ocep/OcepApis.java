package hn.com.tigo.ocep;

import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.ocep.OcepManager.OcepManager;
import hn.com.tigo.ocep.dto.GeneralResponse;
import hn.com.tigo.ocep.dto.LogProcessEventDTO;
import hn.com.tigo.ocep.utils.OcepConstantListener;
import java.util.List;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.CacheControl;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Path("ocep")
public class OcepApis {
    @Context
    private UriInfo context;

    private static final Logger LOGGER = LoggerFactory.getLogger(OcepApis.class);
    
    @GET
    @Path("/getIdTransaction/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.TEXT_PLAIN)
    public Response getNoteBase64(@PathParam("id") String idT) {
        OcepManager manager = null;
        final GeneralResponse generalResponse = new GeneralResponse();
        try {
            ServiceSessionEJBLocal<OcepManager> serviceSession = ServiceSessionEJB.getInstance();
            manager = (OcepManager) serviceSession.getSessionDataSource(OcepManager.class, "OCEP");
            List<LogProcessEventDTO> dto =manager.selectLogProcessEvent(idT);
            if(!dto.isEmpty()){
                generalResponse.setCode(OcepConstantListener.CODE_EXITO);
                generalResponse.setDescription(OcepConstantListener.MESSAGE_SUCESS);
                generalResponse.setLogProcessModel(dto.get(0));
            }else{
                generalResponse.setCode(OcepConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(OcepConstantListener.MESSAGE_NO_DATA);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (PersistenceException e) {
            generalResponse.setCode(OcepConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        }finally {
            if (manager != null) {
                try {
                    manager.close();
                } catch (PersistenceException e) {
                    LOGGER.error(OcepConstantListener.MESSAGE_CLOSE_DB);
                }
            }
        }
    }
}

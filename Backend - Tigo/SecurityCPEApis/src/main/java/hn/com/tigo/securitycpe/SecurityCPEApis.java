package hn.com.tigo.securitycpe;

import com.google.gson.Gson;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.security.manager.SecurityManagerCpe;
import hn.com.tigo.security.util.EncryptDecrypt;
import hn.com.tigo.security.util.MiSingletonLocal;
import hn.com.tigo.security.util.SecurityCpeConstantListener;
import hn.com.tigo.security.util.SecurityManagerCass;
import hn.com.tigo.securitycpe.dto.GeneralResponse;
import hn.com.tigo.securitycpe.dto.RequestEncriptDecriptModel;
import hn.com.tigo.securitycpe.dto.SecurityAdaptersDTO;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import javax.ejb.EJB;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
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

/**
 * REST Web Service
 *
 * @author Kerim Fortin
 */
@Path("securitycpe")
public class SecurityCPEApis {

    @Context
    private UriInfo context;
    Gson g = new Gson();
    private static final Logger LOGGER = LoggerFactory.getLogger(SecurityCPEApis.class);
    private final EncryptDecrypt encryptDecrypt;
    private Date fecha;
    
    @EJB
    MiSingletonLocal misingleton;
    /**
     * Creates a new instance of GenericResource
     */
    public SecurityCPEApis() {
         encryptDecrypt = new EncryptDecrypt();
    }

    /**
     * Retrieves representation of an instance of
     * hn.com.tigo.debtcollection.DebtCollectionApis
     *
     * @param subscriber
     * @return an instance of java.lang.String
     * @throws hn.com.tigo.josm.persistence.exception.PersistenceException
     */
    
    @POST
    @Path("/encryptCpe/")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
        public Response encryptCpe(final RequestEncriptDecriptModel request){
        //public Response encryptCpe(@PathParam("adapter") String adapter,@PathParam("texto") String texto,@PathParam("token") String token) throws PersistenceException, Exception {
        //String secretKey = "tigo"; // llave para encriptar datos
        long dif=misingleton.validarToken(request.getToken());
        final GeneralResponse generalResponse = new GeneralResponse();
        if(dif==0 || dif>16){
           generalResponse.setCode(SecurityCpeConstantListener.CODE_NO_DATA);
           generalResponse.setDescription(SecurityCpeConstantListener.INVALID_TOKEN);
           return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        }else{
            SecurityManagerCpe manager = null;
            try {
                ServiceSessionEJBLocal<SecurityManagerCpe> serviceSession = ServiceSessionEJB.getInstance();
                manager = (SecurityManagerCpe) serviceSession.getSessionDataSource(SecurityManagerCpe.class, "securitycpe");
                String secretKey = "";
                String stringEncrypt = "";
                
                List<SecurityAdaptersDTO> response = null;
                
                
                //response = manager.getKeyDecrypt(adapter);
                SecurityAdaptersDTO dto = manager.getKeyDecrypt(request.getAdapter());
                if (dto == null) {
                    generalResponse.setCode(SecurityCpeConstantListener.CODE_NO_DATA);
                    generalResponse.setDescription(SecurityCpeConstantListener.ADAPTER_NOT_AVAILABLE);
                    generalResponse.setResponse(dto);
                } else {
                    generalResponse.setCode(SecurityCpeConstantListener.CODE_EXITO);
                    generalResponse.setDescription(SecurityCpeConstantListener.MESSAGE_SUCESS);
                    secretKey=dto.getKey();
                    stringEncrypt=encryptDecrypt.getEncrypt(secretKey,request.getText());
                    generalResponse.setTxtEncrypt(stringEncrypt);
                }
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            } catch (PersistenceException e) {
                generalResponse.setCode(SecurityCpeConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                LOGGER.error(SecurityCpeConstantListener.MESSAGE_ERROR_DB);
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
            } catch (Exception ex) {
                LOGGER.error(ex.getMessage());
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
                //java.util.logging.Logger.getLogger(SecurityCPEApis.class.getName()).log(Level.SEVERE, null, ex);
            } finally {
                if (manager != null) {
                    try {
                        manager.close();
                    } catch (PersistenceException e) {
                        LOGGER.error(SecurityCpeConstantListener.MESSAGE_CLOSE_DB);
                    }
                }
            }
        }
    }
    
    @POST
    @Path("/decryptCpe/")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response decryptCpe(final RequestEncriptDecriptModel request){
         //String secretKey = "tigo"; // llave para encriptar datos
        long dif=misingleton.validarToken(request.getToken());
        final GeneralResponse generalResponse = new GeneralResponse();
        if(dif==0 || dif>16){
           generalResponse.setCode(SecurityCpeConstantListener.CODE_NO_DATA);
           generalResponse.setDescription(SecurityCpeConstantListener.INVALID_TOKEN);
           return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        }else{
            SecurityManagerCpe manager = null;
            try {
                String secretKey = "";
                String stringDecrypt = "";
                List<SecurityAdaptersDTO> response = null;
                ServiceSessionEJBLocal<SecurityManagerCpe> serviceSession = ServiceSessionEJB.getInstance();
                manager = (SecurityManagerCpe) serviceSession.getSessionDataSource(SecurityManagerCpe.class, "securitycpe");
                //response = manager.getKeyDecrypt(adapter);
                SecurityAdaptersDTO dto = manager.getKeyDecrypt(request.getAdapter());
                if (dto == null) {
                    generalResponse.setCode(SecurityCpeConstantListener.CODE_NO_DATA);
                    generalResponse.setDescription(SecurityCpeConstantListener.ADAPTER_NOT_AVAILABLE);
                    generalResponse.setResponse(dto);
                } else {
                    generalResponse.setCode(SecurityCpeConstantListener.CODE_EXITO);
                    generalResponse.setDescription(SecurityCpeConstantListener.MESSAGE_SUCESS);
                    secretKey=dto.getKey();
                    stringDecrypt=encryptDecrypt.getDecrypt(secretKey,request.getText());
                    generalResponse.setTxtDecrypt(stringDecrypt);
                }
                return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
            } catch (PersistenceException e) {
                generalResponse.setCode(SecurityCpeConstantListener.CODE_ERROR);
                generalResponse.setDescription(e.getMessage());
                LOGGER.error(SecurityCpeConstantListener.MESSAGE_ERROR_DB);
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
            }catch (Exception ex) {
                LOGGER.error(ex.getMessage());
                return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
                //java.util.logging.Logger.getLogger(SecurityCPEApis.class.getName()).log(Level.SEVERE, null, ex);
            } finally {
                if (manager != null) {
                    try {
                        manager.close();
                    } catch (PersistenceException e) {
                        LOGGER.error(SecurityCpeConstantListener.MESSAGE_CLOSE_DB);
                    }
                }
            }
        }
    }
    
  
    @GET
    @Path("/getToken/{user}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getToken(@PathParam("user") String user){
        final GeneralResponse generalResponse = new GeneralResponse();
        try {
            // SI EL USUARIO AUN TIENE UN TOKEN GENERADO ENVIARLO Y SUMARLE 15 MINUTOS
            boolean existe = misingleton.buscarUser(user);
            String token = UUID.randomUUID().toString();
            Date created = new Date();
            if(existe){
               // YA EXISTE USUARIO QUE SOLICITO ESTE TOKEN, ACTUALIZAR EL TOKEN Y LA FECHA
               misingleton.updateToken(token, user,created);
            }else{ 
                // USUARIO NUEVO, REGISTRAR EN ARREGLO CON USUARIOS Y TOKENS.
                misingleton.ingresarToken(token, user,created);
            }
            LOGGER.info("Usuario:"+user+", Token generado: : "+token+", fecha: "+created);
            // LIMPIAR LOS TOKENS QUE YA ESTEN PASADOS DE TIEMPO(15 minutos)
            misingleton.limpiarTokens();
            generalResponse.setCode(SecurityCpeConstantListener.CODE_EXITO);
            generalResponse.setDescription(SecurityCpeConstantListener.MESSAGE_SUCESS);
            generalResponse.setToken(token);
        } catch (Exception e) {
            generalResponse.setCode(SecurityCpeConstantListener.CODE_NO_DATA);
            generalResponse.setDescription(e.getMessage());
        }
        return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
    }
    
    @GET
    @Path("/verUserTokens/{pass}")
    @Produces(MediaType.APPLICATION_JSON)
    public String verUserTokens(@PathParam("pass") String pass){
        if("pOLGjkMLnu4=".equals(pass)){
            return "{\"mensaje\":\"success\",\"Usuarios\":"+misingleton.verUserTokens()+"}";
        }else{
            return "{\"mensaje\":\"Error\"}";
        }
        
    }
    
    @GET
    @Path("/validarToken/{token}")
    @Produces(MediaType.TEXT_PLAIN)
    public String validarToken(@PathParam("token") String token){
        long dif=misingleton.validarToken(token);
        if(dif==0){
            return "token invalido";
        }else{
            if(dif>16){
               return "token invalido <Minutos: "+dif+">"; 
            }else{
               return "token valido <Minutos: "+dif+">";
            }
            
        }
    }
    
    @POST
    @Path("/decryptCpeCass/")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.TEXT_PLAIN)
    public Response decryptCpeCass(final RequestEncriptDecriptModel request){
        String password=SecurityManagerCass.decrypt(request.getText().getBytes());
        return Response.ok(password).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
    }
}   

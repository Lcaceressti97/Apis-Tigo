
package hn.com.tigo.tool.annotations.module;

import hn.com.tigo.tool.annotations.tool.ParseUtil;
import hn.com.tigo.tool.annotations.constants.Constants;     
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import javax.annotation.Priority;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.container.ResourceInfo;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.container.ContainerResponseContext;
import javax.ws.rs.container.ContainerResponseFilter;
import javax.ws.rs.core.Context;
import org.apache.http.HttpHeaders;
import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.tool.annotations.api.Log;
import hn.com.tigo.tool.annotations.constants.LogEntity;
import hn.com.tigo.tool.annotations.tool.SecurityUtil;
import hn.com.tigo.tool.annotations.tool.SingletonInvoice;
import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


/**
 *
 * @author David Arnulfo Mejía Morales
 */
@Priority(value = 3)
public class ContainerFilter implements ContainerRequestFilter, ContainerResponseFilter {

    private static final Logger LOGGER = LoggerFactory.getLogger(ContainerFilter.class);
    
    private static final String TEMPLATE = "{\n"
            + "  \"headers\": \"%s\",\n"
            + "  \"entity\": %s\n"
            + "}";

    @Context
    private HttpServletRequest servletRequest;
    
    SingletonInvoice sLInvoice;
    
    @Context
    ResourceInfo resourceInfo;
    
    public ContainerFilter(){
        sLInvoice =  new SingletonInvoice();
    }
    
    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException {

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String date = now.format(formatter);

        try {
            StringBuilder requestHeaders = new StringBuilder();
            requestHeaders.append(requestContext.getHeaders());
            String request = String.format(TEMPLATE, requestHeaders, getEntityBody(requestContext));
            requestContext.setProperty(Constants.X_TIME_START, date);
            requestContext.setProperty(Constants.X_PAYLOAD_REQUEST, request);

        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    @Override
    public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext) throws IOException {
        LogManager manager = null;
        LogEntity logEntity = new LogEntity();
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String endDate = now.format(formatter);
        
        
        Method resourceMethod = resourceInfo.getResourceMethod();
        Log dataSource = resourceMethod.getAnnotation(Log.class);
        String ds  = dataSource.value();

        Log apiMethod = resourceMethod.getAnnotation(Log.class);
        String am  = apiMethod.valueMethod();
        
        Log project = resourceMethod.getAnnotation(Log.class);
        String pr  = apiMethod.project();
        
        try {
            Object startDate_o = requestContext.getProperty(Constants.X_TIME_START);
            Object payload = requestContext.getProperty(Constants.X_PAYLOAD_REQUEST);
            
            if("1".equals(sLInvoice.getParams().get("INSERT_LOG_ANNOTATION"))){
                ServiceSessionEJBLocal<LogManager> serviceSession = ServiceSessionEJB.getInstance();
                manager = (LogManager) serviceSession.getSessionDataSource(LogManager.class, ds);

                // VALIDAR SI SE PUEDE ESCRIBIR EN EL LOG PARA ESTE METHODO
                ConfigLogAnnotationDTO dtoStatus = manager.getStatusMethod(pr, am);
                if(dtoStatus!=null){
                    if("1".equals(dtoStatus.getStatus())){
                        if (startDate_o != null) {
                            String startDate = (String) startDate_o;
                            String request = payload != null ? (String) payload : null;
                            StringBuilder resposeHeaders = new StringBuilder();
                            resposeHeaders.append(responseContext.getHeaders());
                            String userName = requestContext.getSecurityContext() == null || requestContext.getSecurityContext().getUserPrincipal() == null ? "unknown": requestContext.getSecurityContext().getUserPrincipal().getName();
                            String clientIp = SecurityUtil.getClientIp(servletRequest);
                            String userAgent = requestContext.getHeaderString(HttpHeaders.USER_AGENT);
                            String uri = requestContext.getUriInfo().getRequestUri().toString();
                            String res = String.format(TEMPLATE, resposeHeaders.toString(), ParseUtil.toJson(responseContext.getEntity()));
                            String method = requestContext.getMethod();
                            LOGGER.info("Se obtienen valores del request hacia la entidad");
                            logEntity.setDataSource(ds);
                            logEntity.setStartDate(startDate);
                            logEntity.setEndDate(endDate);              
                            logEntity.setRequest(request);
                            logEntity.setResponse(res);
                            logEntity.setMethod(method);
                            logEntity.setApiMethod(am);
                            logEntity.setUri(uri);
                            logEntity.setHttpResponseCode(String.valueOf(responseContext.getStatus()));
                            LOGGER.info("Se obtienen valores del request hacia la entidad");
                            manager.insertLog(logEntity);
                        }
                    }
                }                
            }
        } catch (Exception ex) {
            LOGGER.error(ex.getLocalizedMessage(), ex);
        }
    }

    private String getEntityBody(ContainerRequestContext requestContext) throws IOException {
        String json = IOUtils.toString(requestContext.getEntityStream(), StandardCharsets.UTF_8);
        InputStream in = IOUtils.toInputStream(json, StandardCharsets.UTF_8);
        requestContext.setEntityStream(in);
        return json;
    }

}

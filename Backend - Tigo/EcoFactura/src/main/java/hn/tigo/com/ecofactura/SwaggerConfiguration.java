
package hn.tigo.com.ecofactura;

import io.swagger.jaxrs.config.BeanConfig;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;

public class SwaggerConfiguration extends HttpServlet {
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        BeanConfig beanConfig = new BeanConfig();
        beanConfig.setTitle("Ecofactura Apis");
        beanConfig.setVersion("1.0.3");
        beanConfig.setDescription("Ecofactura Api platform");
        beanConfig.setSchemes(new String[]{"http"});
        beanConfig.setHost("192.168.159.46:7004");
        beanConfig.setBasePath("/EcoFactura");
        beanConfig.setResourcePackage("hn.tigo.com.ecofactura");
        beanConfig.setScan(true);
    }
}

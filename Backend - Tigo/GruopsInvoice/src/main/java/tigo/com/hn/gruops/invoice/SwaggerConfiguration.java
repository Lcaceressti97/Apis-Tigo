package tigo.com.hn.gruops.invoice;

/**
 * this class is used for define swagger configuration
 * Class SwaggerConfiguration.
 * 
 * @author HIGHTECH
 */

import io.swagger.jaxrs.config.BeanConfig;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;

public class SwaggerConfiguration extends HttpServlet {
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        BeanConfig beanConfig = new BeanConfig();
        beanConfig.setTitle("Groups Invoice");
        beanConfig.setVersion("1.0.9");
        beanConfig.setDescription("Groups Invoice platform");
        beanConfig.setSchemes(new String[]{"http"});
        beanConfig.setHost("192.168.159.46:7004");
        beanConfig.setBasePath("/GroupsInvoice");
        beanConfig.setResourcePackage("tigo.com.hn.gruops.invoice");
        beanConfig.setScan(true);
    }
}

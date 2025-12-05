package hn.com.tigo.notes;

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
        beanConfig.setTitle("Notes Api");
        beanConfig.setVersion("1.1.4");
        beanConfig.setDescription("Notes Api platform");
        beanConfig.setSchemes(new String[]{"http"});
        beanConfig.setHost("192.168.159.46:7004");
        beanConfig.setBasePath("/NotesApi");
        beanConfig.setResourcePackage("hn.com.tigo.notes");
        beanConfig.setScan(true);
    }
}

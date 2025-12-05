package hn.com.tigo.invoice;

/**
 * this class is used for define swagger configuration
 * Class SwaggerConfiguration.
 * 
 * @author HTC
 */

import io.swagger.jaxrs.config.BeanConfig;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;

public class SwaggerConfiguration extends HttpServlet {
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        BeanConfig beanConfig = new BeanConfig();
        beanConfig.setTitle("Invoice Exonerados Apis");
        beanConfig.setVersion("1.1.0");
        beanConfig.setDescription("Invoice Exonerados Apis platform");
        beanConfig.setSchemes(new String[]{"http"});
        beanConfig.setHost("192.168.159.46:7004");
        beanConfig.setBasePath("/InvoiceExoneradosApis");
        beanConfig.setResourcePackage("hn.com.tigo.invoice");
        beanConfig.setScan(true);
    }
}

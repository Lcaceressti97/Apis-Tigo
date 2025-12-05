package hn.com.tigo.invoice;

import io.swagger.jaxrs.config.BeanConfig;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;

public class SwaggerConfiguration extends HttpServlet {
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        BeanConfig beanConfig = new BeanConfig();
        beanConfig.setTitle("Hot Bill Apis");
        beanConfig.setVersion("1.1.3");
        beanConfig.setDescription("Hot Bill Apis platform");
        beanConfig.setSchemes(new String[]{"http"});
        beanConfig.setHost("192.168.159.46:7004");
        beanConfig.setBasePath("/HotBillApis");
        beanConfig.setResourcePackage("hn.com.tigo.invoice");
        beanConfig.setScan(true);
    }
}

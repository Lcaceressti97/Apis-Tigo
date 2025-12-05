package hn.com.tigo.acuses;

import io.swagger.jaxrs.config.BeanConfig;
import java.net.InetAddress;
import java.net.UnknownHostException;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;

public class SwaggerConfiguration extends HttpServlet {
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        
        String url="192.168.159.46:7004";
        try {
            InetAddress ip = InetAddress.getLocalHost();
            String hostname = ip.getHostName();
            System.out.println("Your current IP address : " + ip);
            System.out.println("Your current Hostname : " + hostname);
            //url="";
        } catch (UnknownHostException e) {
            url="192.168.159.46:7004";
        }
        
        
        BeanConfig beanConfig = new BeanConfig();
        beanConfig.setTitle("Acuses Apis");
        beanConfig.setVersion("1.0.3");
        beanConfig.setDescription("Acuses Api platform");
        beanConfig.setSchemes(new String[]{"http"});
        beanConfig.setHost(url);
        beanConfig.setBasePath("/AcusesApis");
        beanConfig.setResourcePackage("hn.com.tigo.acuses");
        beanConfig.setScan(true);
    }
}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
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
        beanConfig.setTitle("Invoice Resume Apis");
        beanConfig.setVersion("1.0.3");
        beanConfig.setDescription("Invoice Resume Apis platform");
        beanConfig.setSchemes(new String[]{"http"});
        beanConfig.setHost("192.168.159.46:7004");
        beanConfig.setBasePath("/InvoiceResumeApis");
        beanConfig.setResourcePackage("hn.com.tigo.invoice");
        beanConfig.setScan(true);
    }
}

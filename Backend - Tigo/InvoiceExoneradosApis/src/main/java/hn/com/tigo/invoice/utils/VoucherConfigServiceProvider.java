
package hn.com.tigo.invoice.utils;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;
import javax.xml.ws.BindingProvider;
import request.service.config.voucher.rfac.tigo.com.hn.GetCaisFindByCriteria;
import request.service.config.voucher.rfac.tigo.com.hn.GetCaisFindByCriteriaResponse;
import request.service.config.voucher.rfac.tigo.com.hn.VoucherConfig;
import request.service.config.voucher.rfac.tigo.com.hn.VoucherConfigException_Exception;
import request.service.config.voucher.rfac.tigo.com.hn.VoucherConfigService;

public class VoucherConfigServiceProvider {
   private String endPoint;
  
  private final URL url;
  
  VoucherConfigService webService = null;
  
  VoucherConfig webServicePort = null;
  
  public VoucherConfigServiceProvider(String endPoint) throws MalformedURLException {
    this.endPoint = endPoint;
    this.url = new URL(endPoint + "?wsdl");
    this.webService = new VoucherConfigService(this.url);
    this.webServicePort = this.webService.getVoucherConfigPort();
    Map<String, Object> ctx = ((BindingProvider)this.webServicePort).getRequestContext();
    ctx.put("javax.xml.ws.service.endpoint.address", endPoint);
  }
  
  public GetCaisFindByCriteriaResponse execute(GetCaisFindByCriteria request) throws VoucherConfigException_Exception {
    return this.webServicePort.getCaisFindByCriteria(request);
  }
  
  public URL getUrl() {
    return this.url;
  }
  
  public String getEndPoint() {
    return this.endPoint;
  }
  
  public void setEndPoint(String endPoint) {
    this.endPoint = endPoint;
  } 
}

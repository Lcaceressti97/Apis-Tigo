package com.tigo.josm.gateway.services.order.simpleorderrequest.v1;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;

@XmlRegistry
public class ObjectFactory {
  private static final QName _TransferProductResponse_QNAME = new QName("http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", "transferProductResponse");
  
  private static final QName _SellProduct_QNAME = new QName("http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", "sellProduct");
  
  private static final QName _LoanProduct_QNAME = new QName("http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", "loanProduct");
  
  private static final QName _PurchaseProduct_QNAME = new QName("http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", "purchaseProduct");
  
  private static final QName _SellProductResponse_QNAME = new QName("http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", "sellProductResponse");
  
  private static final QName _TransferProduct_QNAME = new QName("http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", "transferProduct");
  
  private static final QName _DeactivateProductResponse_QNAME = new QName("http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", "deactivateProductResponse");
  
  private static final QName _LoanProductResponse_QNAME = new QName("http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", "loanProductResponse");
  
  private static final QName _PurchaseProductResponse_QNAME = new QName("http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", "purchaseProductResponse");
  
  private static final QName _ActivateProductResponse_QNAME = new QName("http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", "activateProductResponse");
  
  private static final QName _DeactivateProduct_QNAME = new QName("http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", "deactivateProduct");
  
  private static final QName _ActivateProduct_QNAME = new QName("http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", "activateProduct");
  
  public DeactivateProductResponse createDeactivateProductResponse() {
    return new DeactivateProductResponse();
  }
  
  public TransferProduct createTransferProduct() {
    return new TransferProduct();
  }
  
  public ActivateProduct createActivateProduct() {
    return new ActivateProduct();
  }
  
  public DeactivateProduct createDeactivateProduct() {
    return new DeactivateProduct();
  }
  
  public ActivateProductResponse createActivateProductResponse() {
    return new ActivateProductResponse();
  }
  
  public PurchaseProductResponse createPurchaseProductResponse() {
    return new PurchaseProductResponse();
  }
  
  public LoanProductResponse createLoanProductResponse() {
    return new LoanProductResponse();
  }
  
  public LoanProduct createLoanProduct() {
    return new LoanProduct();
  }
  
  public SellProduct createSellProduct() {
    return new SellProduct();
  }
  
  public TransferProductResponse createTransferProductResponse() {
    return new TransferProductResponse();
  }
  
  public SellProductResponse createSellProductResponse() {
    return new SellProductResponse();
  }
  
  public PurchaseProduct createPurchaseProduct() {
    return new PurchaseProduct();
  }
  
  public SimpleOrderRequest createSimpleOrderRequest() {
    return new SimpleOrderRequest();
  }
  
  @XmlElementDecl(namespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", name = "transferProductResponse")
  public JAXBElement<TransferProductResponse> createTransferProductResponse(TransferProductResponse value) {
    return new JAXBElement<>(_TransferProductResponse_QNAME, TransferProductResponse.class, null, value);
  }
  
  @XmlElementDecl(namespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", name = "sellProduct")
  public JAXBElement<SellProduct> createSellProduct(SellProduct value) {
    return new JAXBElement<>(_SellProduct_QNAME, SellProduct.class, null, value);
  }
  
  @XmlElementDecl(namespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", name = "loanProduct")
  public JAXBElement<LoanProduct> createLoanProduct(LoanProduct value) {
    return new JAXBElement<>(_LoanProduct_QNAME, LoanProduct.class, null, value);
  }
  
  @XmlElementDecl(namespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", name = "purchaseProduct")
  public JAXBElement<PurchaseProduct> createPurchaseProduct(PurchaseProduct value) {
    return new JAXBElement<>(_PurchaseProduct_QNAME, PurchaseProduct.class, null, value);
  }
  
  @XmlElementDecl(namespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", name = "sellProductResponse")
  public JAXBElement<SellProductResponse> createSellProductResponse(SellProductResponse value) {
    return new JAXBElement<>(_SellProductResponse_QNAME, SellProductResponse.class, null, value);
  }
  
  @XmlElementDecl(namespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", name = "transferProduct")
  public JAXBElement<TransferProduct> createTransferProduct(TransferProduct value) {
    return new JAXBElement<>(_TransferProduct_QNAME, TransferProduct.class, null, value);
  }
  
  @XmlElementDecl(namespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", name = "deactivateProductResponse")
  public JAXBElement<DeactivateProductResponse> createDeactivateProductResponse(DeactivateProductResponse value) {
    return new JAXBElement<>(_DeactivateProductResponse_QNAME, DeactivateProductResponse.class, null, value);
  }
  
  @XmlElementDecl(namespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", name = "loanProductResponse")
  public JAXBElement<LoanProductResponse> createLoanProductResponse(LoanProductResponse value) {
    return new JAXBElement<>(_LoanProductResponse_QNAME, LoanProductResponse.class, null, value);
  }
  
  @XmlElementDecl(namespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", name = "purchaseProductResponse")
  public JAXBElement<PurchaseProductResponse> createPurchaseProductResponse(PurchaseProductResponse value) {
    return new JAXBElement<>(_PurchaseProductResponse_QNAME, PurchaseProductResponse.class, null, value);
  }
  
  @XmlElementDecl(namespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", name = "activateProductResponse")
  public JAXBElement<ActivateProductResponse> createActivateProductResponse(ActivateProductResponse value) {
    return new JAXBElement<>(_ActivateProductResponse_QNAME, ActivateProductResponse.class, null, value);
  }
  
  @XmlElementDecl(namespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", name = "deactivateProduct")
  public JAXBElement<DeactivateProduct> createDeactivateProduct(DeactivateProduct value) {
    return new JAXBElement<>(_DeactivateProduct_QNAME, DeactivateProduct.class, null, value);
  }
  
  @XmlElementDecl(namespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1", name = "activateProduct")
  public JAXBElement<ActivateProduct> createActivateProduct(ActivateProduct value) {
    return new JAXBElement<>(_ActivateProduct_QNAME, ActivateProduct.class, null, value);
  }
}

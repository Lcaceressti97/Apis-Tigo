package hn.com.tigo.nexus.crm.core.provider;

public class Request {

	public static String TEST = "<soap:Envelope xmlns:soap=\"http://www.w3.org/2003/05/soap-envelope\" xmlns:v1=\"http://tigo.com/common/header/transaction/v1\" xmlns:cus=\"http://siebel.com/CustomUI\" xmlns:tgq=\"http://www.siebel.com/xml/TGQueryServiceAccountRqIO\">\r\n"
			+ "   <soap:Header>\r\n"
			+ "      <v1:TransactionHeader>\r\n"
			+ "         <!--Optional:-->\r\n"
			+ "         <UTI>?</UTI>\r\n"
			+ "         <!--Optional:-->\r\n"
			+ "         <ClientApplicationId>?</ClientApplicationId>\r\n"
			+ "         <!--Optional:-->\r\n"
			+ "         <ClientTransactionId>?</ClientTransactionId>\r\n"
			+ "         <!--Optional:-->\r\n"
			+ "         <EndPointURL>?</EndPointURL>\r\n"
			+ "         <!--Optional:-->\r\n"
			+ "         <EndPointId>?</EndPointId>\r\n"
			+ "      </v1:TransactionHeader>\r\n"
			+ "   </soap:Header>\r\n"
			+ "   <soap:Body>\r\n"
			+ "      <cus:queryServiceAccounts_Input>\r\n"
			+ "         <tgq:ConsultaCuentasServicioRequest>\r\n"
			+ "            <tgq:cuenta>\r\n"
			+ "               <tgq:cuentaCliente><?></tgq:cuentaCliente>\r\n"
			+ "               <tgq:startRowNum>0</tgq:startRowNum>\r\n"
			+ "               <tgq:pageSize>100</tgq:pageSize>\r\n"
			+ "               <tgq:totalRowNum>Y</tgq:totalRowNum>\r\n"
			+ "               <!--Optional:-->\r\n"
			+ "               <tgq:status>?</tgq:status>\r\n"
			+ "            </tgq:cuenta>\r\n"
			+ "         </tgq:ConsultaCuentasServicioRequest>\r\n"
			+ "      </cus:queryServiceAccounts_Input>\r\n"
			+ "   </soap:Body>\r\n"
			+ "</soap:Envelope>";
	
}

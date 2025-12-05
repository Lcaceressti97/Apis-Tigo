/**
 * Class InvoiceUtils.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.utils;

import hn.com.tigo.core.invoice.dto.InvoiceLogProcessDTO;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Scanner;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.TransformerFactoryConfigurationError;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.json.JSONObject;
import org.json.XML;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;

import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.DETAILCHARGE;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.SUBSINFO;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.SUBSINFO.SUBSBILLEDCHARGESUMM.DISPFEECATEGORY;
import hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.SUBSINFO.SUBSBILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM;
import hn.com.tigo.core.invoice.dto.ListenerDistFileDTO;
import hn.com.tigo.core.invoice.model.DetailInvoiceItemsResponseModel;
import hn.com.tigo.core.invoice.model.DetailSubsInfoUnifiedModel;
import hn.com.tigo.core.invoice.pdf.structure.Description;
import hn.com.tigo.invoice.utils.BILLLIST;
import java.text.DecimalFormat;

/**
 * this class is used for methods utils to use in all project
 * Class InvoiceUtils.
 * 
 * @author HIGHTECH
 */
public class InvoiceUtils {

    private final JAXBContext jaxbContext;
    
    private final JAXBContext jaxbContextResume;

    private final DocumentBuilderFactory factory;

    private final Transformer transformer;

    public SimpleDateFormat dfcbs = new SimpleDateFormat(InvoiceConstantListener.DATE_TIME_FORMAT);
    public SimpleDateFormat dfcbsFecha = new SimpleDateFormat(InvoiceConstantListener.DATE_FORMAT_SLACH);
    public SimpleDateFormat dfcbsHora = new SimpleDateFormat(InvoiceConstantListener.TIME_FORMAT);

    public InvoiceUtils() throws JAXBException, TransformerConfigurationException, TransformerFactoryConfigurationError {
        jaxbContext = JAXBContext.newInstance(BILLINFO.class);
        jaxbContextResume = JAXBContext.newInstance(BILLLIST.BILLINFO.class);
        factory = DocumentBuilderFactory.newInstance();
        transformer = TransformerFactory.newInstance().newTransformer();
    }

    /**
     * Return result of an operation with BILLINFO
     * @param response
     * @return
     * @throws Exception
     */
    public BILLINFO getResult(final String response) throws Exception {
        BILLINFO result = null;
        StringReader sr = null;
        try {
            Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
            sr = new StringReader(response);
            result = (BILLINFO) jaxbUnmarshaller.unmarshal(sr);
        } catch (JAXBException e) {
            throw new Exception("Error al parsear el archivo" + e);
        } finally {
            if (sr != null) {
                sr.close();
            }
        }
        return result;
    }
    
    public BILLINFO getResult2(final InputStream response) throws Exception {
        BILLINFO result = null;
        //StringReader sr = null;
        try {
            Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
            //sr = new StringReader(response);
            result = (BILLINFO) jaxbUnmarshaller.unmarshal(response);
        } catch (JAXBException e) {
            throw new Exception("Error al parsear el archivo" + e);
        } finally {
            //if (sr != null) {
                //sr.close();
            //}
        }
        return result;
    }
    
    public BILLINFO getResultNormal(final String response) throws Exception {
            BILLINFO result = null;
            StringReader sr = null;
            try {
                    Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
                    sr = new StringReader(response);
                    result = (BILLINFO) jaxbUnmarshaller.unmarshal(sr);
            } catch (JAXBException e) {
                    throw new Exception("Error al parsear el archivo" + e);
            } finally {
                    if (sr != null) {
                            sr.close();
                    }
            }
            return result;
    }
    
    public BILLLIST.BILLINFO getResultResume(final String response) throws Exception {
            BILLLIST.BILLINFO result = null;
            StringReader sr = null;
            try {
                    Unmarshaller jaxbUnmarshaller = jaxbContextResume.createUnmarshaller();
                    sr = new StringReader(response);
                    result = (BILLLIST.BILLINFO) jaxbUnmarshaller.unmarshal(sr);
            } catch (JAXBException e) {
                    throw new Exception("Error al parsear el archivo" + e);
            } finally {
                    if (sr != null) {
                            sr.close();
                    }
            }
            return result;
    }

    /**
     * Gets the JSON response from a string.
     *
     * @param response the message response
     * @return a {@link JSONObject} instance
     * @throws Exception
     */
    public JSONObject getJsonResponse(final String response) throws Exception {
        JSONObject xmlJSONObj = null;
        try (final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(
                response.getBytes(StandardCharsets.UTF_8))) {
            final DocumentBuilder builder = factory.newDocumentBuilder();
            final Document document = builder.parse(byteArrayInputStream);
            xmlJSONObj = XML.toJSONObject(toString(document), true);
        } catch (IOException | ParserConfigurationException | SAXException e) {
            throw new Exception("Error al convertir el archivo" + e);
        }
        return xmlJSONObj;
    }

    /**
     * Convert a document to {@link String} object.
     *
     * @param doc the document to convert
     * @return the string result
     * @throws IOException
     * @throws TransformerException
     */
    private String toString(final Document doc) throws TransformerException, IOException {
        String output = null;
        final StringWriter writer = new StringWriter();
        transformer.transform(new DOMSource(doc), new StreamResult(writer));
        transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, InvoiceConstantListener.YES);
        transformer.setOutputProperty(OutputKeys.METHOD, InvoiceConstantListener.XML);
        transformer.setOutputProperty(OutputKeys.INDENT, InvoiceConstantListener.YES);
        transformer.setOutputProperty(OutputKeys.ENCODING, InvoiceConstantListener.UTF_8);
        output = writer.getBuffer().toString();
        writer.close();
        return output;
    }

    /**
     * read a inputstream like an xml file and return string with the content
     * @param inputStream
     * @param pathDir
     * @return xml content
     */
    public String readerXml(final InputStream inputStream, final boolean pathDir) {
        String xmlStr = " ";
        if (pathDir) {
            Scanner sc = new Scanner(inputStream);
            xmlStr = sc.useDelimiter(InvoiceConstantListener.Z_DELIMITER).next();
            sc.close();
        }
        return xmlStr;
    }

    /**
     * give format 2 decimal to any amount double
     * @param monto
     * @return
     */
    public String formatAmount(Double monto) {
        return String.format(InvoiceConstantListener.FORMAT_DOUBLE_2, monto);
    }
    
    /**
     * give format 4 decimal to any amount double
     * @param monto
     * @return
     */
    public String formatAmountFour(Double monto) {
        return String.format(InvoiceConstantListener.FORMAT_DOUBLE_4, monto);
    }

    /**
     * give format n decimal to any amount double
     * @param amount
     * @param cantDecimal
     * @return
     */
    public double roundOutDecimal(double amount, int cantDecimal) {
        double parteEntera, result;
        result = amount;
        parteEntera = Math.floor(result);
        result = (result - parteEntera) * Math.pow(10, cantDecimal);
        result = Math.round(result);
        result = (result / Math.pow(10, cantDecimal)) + parteEntera;
        return result;
    }

    /**
     * Convert an number to letters.
     *
     * @param monto Una cadena de texto que contiene los d�gitos de un n�mero.
     * @return Una cadena de texto que contiene la representaci�n con letra de
     * la parte entera del n�mero que se recibi� como argumento.
     */
    public String cantidadConLetra(String monto) {
        StringBuilder result = new StringBuilder();
        BigDecimal totalBigDecimal = new BigDecimal(monto).setScale(2, BigDecimal.ROUND_DOWN);
        long parteEntera = totalBigDecimal.toBigInteger().longValue();
        int triUnidades = (int) ((parteEntera % 1000));
        int triMiles = (int) ((parteEntera / 1000) % 1000);
        int triMillones = (int) ((parteEntera / 1000000) % 1000);
        int triMilMillones = (int) ((parteEntera / 1000000000) % 1000);

        if (parteEntera == 0) {
            result.append(InvoiceConstantListener.CERO);
            return result.toString();
        }

        if (triMilMillones > 0) {
            result.append(triTexto(triMilMillones).toString() + InvoiceConstantListener.MIL);
        }
        if (triMillones > 0) {
            result.append(triTexto(triMillones).toString());
        }

        if (triMilMillones == 0 && triMillones == 1) {
            result.append(InvoiceConstantListener.MILLON);
        } else if (triMilMillones > 0 || triMillones > 0) {
            result.append(InvoiceConstantListener.MILLONES);
        }

        if (triMiles > 0) {
            result.append(triTexto(triMiles).toString() + InvoiceConstantListener.MIL);
        }
        if (triUnidades > 0) {
            result.append(triTexto(triUnidades).toString());
        }

        return result.toString();
    }

    /**
     * Convert an number of tree length to letters.
     *
     * @param n La cantidad a convertir.
     * @return Una cadena de texto que contiene la representaci�n con letra del
     * n�mero que se recibi� como argumento.
     */
    private StringBuilder triTexto(int n) {
        StringBuilder result = new StringBuilder();
        int centenas = n / 100;
        int decenas = (n % 100) / 10;
        int unidades = (n % 10);
        switch (centenas) {
            case 0:
                break;
            case 1:
                if (decenas == 0 && unidades == 0) {
                    result.append(InvoiceConstantListener.CIEN);
                    return result;
                } else {
                    result.append(InvoiceConstantListener.CIENTO);
                }
                break;
            case 2:
                result.append(InvoiceConstantListener.DOSCIENTOS);
                break;
            case 3:
                result.append(InvoiceConstantListener.TRESCIENTOS);
                break;
            case 4:
                result.append(InvoiceConstantListener.CUATROCIENTOS);
                break;
            case 5:
                result.append(InvoiceConstantListener.QUINIENTOS);
                break;
            case 6:
                result.append(InvoiceConstantListener.SEISCIENTOS);
                break;
            case 7:
                result.append(InvoiceConstantListener.SETECIENTOS);
                break;
            case 8:
                result.append(InvoiceConstantListener.OCHOCIENTOS);
                break;
            case 9:
                result.append(InvoiceConstantListener.NUEVECIENTOS);
                break;
        }
        switch (decenas) {
            case 0:
                break;
            case 1:
                if (unidades == 0) {
                    result.append(InvoiceConstantListener.DIEZ);
                    return result;
                } else if (unidades == 1) {
                    result.append(InvoiceConstantListener.ONCE);
                    return result;
                } else if (unidades == 2) {
                    result.append(InvoiceConstantListener.DOCE);
                    return result;
                } else if (unidades == 3) {
                    result.append(InvoiceConstantListener.TRECE);
                    return result;
                } else if (unidades == 4) {
                    result.append(InvoiceConstantListener.CATORCE);
                    return result;
                } else if (unidades == 5) {
                    result.append(InvoiceConstantListener.QUINCE);
                    return result;
                } else {
                    result.append(InvoiceConstantListener.DIECI);
                }
                break;
            case 2:
                if (unidades == 0) {
                    result.append(InvoiceConstantListener.VEINTE);
                    return result;
                } else {
                    result.append(InvoiceConstantListener.VEINTI);
                }
                break;
            case 3:
                result.append(InvoiceConstantListener.TREINTA);
                break;
            case 4:
                result.append(InvoiceConstantListener.CUARENTA);
                break;
            case 5:
                result.append(InvoiceConstantListener.CINCUENTA);
                break;
            case 6:
                result.append(InvoiceConstantListener.SESENTA);
                break;
            case 7:
                result.append(InvoiceConstantListener.SETENTA);
                break;
            case 8:
                result.append(InvoiceConstantListener.OCHENTA);
                break;
            case 9:
                result.append(InvoiceConstantListener.NOVENTA);
                break;
        }
        if (decenas > 2 && unidades > 0) {
            result.append(InvoiceConstantListener.Y);
        }
        switch (unidades) {
            case 0:
                break;
            case 1:
                result.append(InvoiceConstantListener.UN);
                break;
            case 2:
                result.append(InvoiceConstantListener.DOS);
                break;
            case 3:
                result.append(InvoiceConstantListener.TRES);
                break;
            case 4:
                result.append(InvoiceConstantListener.CUATRO);
                break;
            case 5:
                result.append(InvoiceConstantListener.CINCO);
                break;
            case 6:
                result.append(InvoiceConstantListener.SEIS);
                break;
            case 7:
                result.append(InvoiceConstantListener.SIETE);
                break;
            case 8:
                result.append(InvoiceConstantListener.OCHO);
                break;
            case 9:
                result.append(InvoiceConstantListener.NUEVE);
                break;
        }
        return result;
    }

    /**
     * prepare data for convert a ListenerDistFileDTO
     * @param dtoProcess
     * @param startProcess
     * @param endProcess
     * @param error
     * @return
     */
    public ListenerDistFileDTO contructDistDTO(final ListenerDistFileDTO dtoProcess, final Calendar startProcess, final Calendar endProcess, final String error, final long status) {
        ListenerDistFileDTO dto = new ListenerDistFileDTO();
        dto.setId(dtoProcess.getId());
        dto.setIdDist(dtoProcess.getId());
        dto.setDateInit(startProcess.getTime());
        dto.setDateEnd(endProcess.getTime());
        dto.setCreatedDate(dtoProcess.getCreatedDate());
        dto.setFileName(dtoProcess.getFileName());
        dto.setProcessDate(dtoProcess.getProcessDate());
        dto.setStatus(status);
        dto.setError(error);
        dto.setIdDist(dtoProcess.getIdDist());
        return dto;
    }

    public String spaceFinal(String value, int space) {
        String response = value;
        for (int i = 1; i <= space; i++)
                response = response + " ";
        return response;
    }
    
    //Create a InvoiceLogProcessDTO from params
    public InvoiceLogProcessDTO constructLog(String idInvoice, String status, String message, String path) {
        InvoiceLogProcessDTO dto = new InvoiceLogProcessDTO();
        dto.setId_invoice(idInvoice);
        dto.setStatus(status);
        dto.setMessage(message);
        dto.setPath(path);
        return dto;
     }

    //Add spaces at start on string
    public String space(final String value, final int space) {
        String response = value;
        for (int i = 1; i <= space; i++) {
            response = " " + response;
        }
        return response;
    }

    //add n zeros to end of string
    public String spaceCero(final String value, final int space) {
        String response = value;
        for (int i = 1; i <= space; i++) {
            response = response + InvoiceConstantListener.CERO_1;
        }
        return response;
    }

    //add n zeros to start of string
    public String spaceCeroBefore(final String value, final int space) {
        String response = value;
        for (int i = 1; i <= space; i++) {
            response = InvoiceConstantListener.CERO_1+ response;
        }
        return response;
    }
    
    //convert a double number on a string currency formatted 
    public String decimalformatAmount(final Double value){
        DecimalFormat df = new DecimalFormat(InvoiceConstantListener.DECIMAL_FORMAT);
        return df.format(value);
    }
    
    public String returnText(final InputStream inputStream, final boolean pathDir) {
        String xmlStr = " ";
        if (pathDir) {
            Scanner sc = new Scanner(inputStream);
            xmlStr = sc.useDelimiter(InvoiceConstantListener.Z_DELIMITER).next();
            sc.close();
        }
        return xmlStr;
    }
    
    public List<DetailSubsInfoUnifiedModel> getItemsUnified(BILLINFO objBill) throws JsonProcessingException {
        List<DetailSubsInfoUnifiedModel> items = new ArrayList<>();

		if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO() != null) {
			for (SUBSINFO subs : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getSUBSINFO()) {
				DetailSubsInfoUnifiedModel detail = new DetailSubsInfoUnifiedModel();
				List<DetailInvoiceItemsResponseModel> itemDetail = new ArrayList<>();

				for (DISPFEECATEGORY dispCategory : subs.getSUBSBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
					for (CATEGORYCHARGESUMM catChargeSumm : dispCategory.getCATEGORYCHARGESUMM()) {

						DetailInvoiceItemsResponseModel item = new DetailInvoiceItemsResponseModel();
						item.setChgfeewotax(catChargeSumm.getCHGFEEWOTAX());
						item.setChgfeewtax(catChargeSumm.getCHGFEEWTAX());
						item.setDesc(catChargeSumm.getDESC());
						itemDetail.add(item);
					}
				}
				detail.setAcctCode(subs.getACCTCODE());
				detail.setPrimaryId(subs.getPRIMARYIDENTIFIER());
				detail.setItems(itemDetail);
				items.add(detail);
			}
		}
        
		if (objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS() != null) {
			for (CROSSPAYSUBS subs : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getCROSSPAYSUBS()) {
				DetailSubsInfoUnifiedModel detail = new DetailSubsInfoUnifiedModel();
				List<DetailInvoiceItemsResponseModel> itemDetail = new ArrayList<>();

				for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.CROSSPAYSUBSBILLEDCHARGESUMM.DISPFEECATEGORY dispCategory : subs
						.getCROSSPAYSUBSBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
					for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.CROSSPAYSUBS.CROSSPAYSUBSBILLEDCHARGESUMM.DISPFEECATEGORY.CATEGORYCHARGESUMM catChargeSumm : dispCategory
							.getCATEGORYCHARGESUMM()) {

						DetailInvoiceItemsResponseModel item = new DetailInvoiceItemsResponseModel();
						item.setChgfeewotax(catChargeSumm.getCHGFEEWOTAX());
						item.setChgfeewtax(catChargeSumm.getCHGFEEWTAX());
						item.setDesc(catChargeSumm.getDESC());
						itemDetail.add(item);
					}
				}
				detail.setAcctCode(subs.getACCTCODE());
				detail.setPrimaryId(subs.getPRIMARYIDENTIFIER());
				detail.setItems(itemDetail);
				items.add(detail);
			}
		}
		
		Double taxRifas = 0.0;
		for (hn.com.tigo.core.invoice.xml.jaxb.BILLINFO.BILLRUN.ACCTINFO.BILLEDCHARGESUMM.DISPFEECATEGORY objDif : objBill
				.getBILLRUN().get(0).getACCTINFO().get(0).getBILLEDCHARGESUMM().getDISPFEECATEGORY()) {
			if (objDif.getDISPFEECATEGORY().contains("C_RAFFLES")) {

				for (DETAILCHARGE taxObj : objBill.getBILLRUN().get(0).getACCTINFO().get(0).getDETAILCHARGE()) {

					if (taxObj.getCHARGECODE().contains("C_TAX_RAFFLE")) {
						taxRifas = taxRifas + Double.valueOf(taxObj.getCHGFEEWOTAX());
					}
				}

				DetailSubsInfoUnifiedModel detail = new DetailSubsInfoUnifiedModel();
				List<DetailInvoiceItemsResponseModel> itemDetail = new ArrayList<>();
				DetailInvoiceItemsResponseModel item = new DetailInvoiceItemsResponseModel();

				item.setChgfeewotax(String.valueOf(taxRifas));
				item.setChgfeewtax("0.00");
				item.setDesc("Mensajitos Recibidos Rifas y Encuestas");
				itemDetail.add(item);
				detail.setAcctCode("");
				detail.setPrimaryId("");
				detail.setItems(itemDetail);
				items.add(detail);
			}
		}
		
        return items;
    }
}

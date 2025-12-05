package hn.com.tigo.nexus.crm.core.provider;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.StringReader;
import java.net.HttpURLConnection;
import java.net.URL;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import hn.com.tigo.nexus.crm.services.soap.siebel.queryservice.CuentaCliente;

@Service
public class UtilSoap {

	private final String url;

	public UtilSoap(@Value("${siebel.service}") String url) {
		this.url = url;
	}

	public String consumeSibielQueryService(final String request) throws Exception {

		// Creamos la variable de retorno
		String retorno = "";
		String responseString = "";
		String outputString = "";

		try {

			URL urlService = new URL(url);

			ByteArrayOutputStream bout = new ByteArrayOutputStream();

			byte[] buffer = new byte[request.length()];
			buffer = request.getBytes();
			bout.write(buffer);
			byte[] b = bout.toByteArray();

			// Abrir una conexión HTTP
			HttpURLConnection connection = (HttpURLConnection) urlService.openConnection();

			// Configurar la conexión
			String soapAction = "";

			// Configurar la conexión
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
			// connection.setRequestProperty("Content-Type", "application/soap+xml;
			// charset=utf-8");
			connection.setRequestProperty("Connection", "Keep-Alive");
			// connection.setRequestProperty("Content-Length", String.valueOf(b.length));
			// connection.setRequestProperty("SOAPAction", soapAction);
			connection.setDoOutput(true);
			connection.setDoInput(true);

			// Enviar el mensaje SOAP

			try (OutputStream out = connection.getOutputStream()) {
				out.write(b);
			}

			// System.out.println("Antes de establecer la conexión");
			InputStreamReader isr;

			if (connection.getResponseCode() >= 400) {
				isr = new InputStreamReader(connection.getErrorStream());
			} else {
				isr = new InputStreamReader(connection.getInputStream());
			}

			// System.out.println("Después de establecer la conexión");
			BufferedReader in = new BufferedReader(isr);

			while ((responseString = in.readLine()) != null) {
				outputString = String.valueOf(outputString) + responseString;
			}

			retorno = outputString;
			// System.out.println(retorno);

			connection.disconnect();
			return retorno;
		} catch (IOException ex) {
			throw new Exception(ex.getMessage());
		}

	}

	public CuentaCliente XMLtoConverter(final String responseXML) {

		try {
			JAXBContext jaxbContext = JAXBContext.newInstance(CuentaCliente.class);
			Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
			StringReader reader = new StringReader(responseXML);
			CuentaCliente response = (CuentaCliente) unmarshaller.unmarshal(reader);

			return response;
		} catch (JAXBException e) {

		}

		return null;
	}

}

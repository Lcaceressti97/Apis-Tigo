package hn.com.tigo.ocep.utils;

import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerFactoryConfigurationError;
import hn.com.tigo.ocep.dto.LogProcessErrorDTO;
import hn.com.tigo.ocep.dto.LogProcessEventDTO;

public class OcepUtils {
	
	public OcepUtils() throws  TransformerConfigurationException, TransformerFactoryConfigurationError {
	}
	
	public LogProcessEventDTO contructLogProcessEvent(final String idTransaction, final String request, final String response, final String status, final String message,
			final String event, final String node) {
		LogProcessEventDTO dto = new LogProcessEventDTO();
		dto.setIdTransaction(idTransaction);
		dto.setRequest(request);
		dto.setResponse(response);
		dto.setStatus(status);
		dto.setMessage(message);
		dto.setEvent(event);
		dto.setNode(node);
		return dto;
	}
	
	public LogProcessErrorDTO contructLogProcessError(final String idTransaction, final String error) {
		LogProcessErrorDTO dto = new LogProcessErrorDTO();
		dto.setIdTransaction(idTransaction);
		dto.setError(error);
		return dto;
	}
}


package hn.com.tigo.bank.entity;

import hn.com.tigo.bank.dto.BankPayTempDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Maria Fernanda
 */
public class BankPayTempEntity extends EntityBase<BankPayTempDTO> {
    
    private String _coreSelect;
    private String _coreSelectByNumber;
    private String _coreSelectWError;
    
    public BankPayTempEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM BANK_PAY_TEMP WHERE ID_BANK_WRITE = ?";
                _coreSelectByNumber = "SELECT * FROM BANK_PAY_TEMP WHERE SUBSCRIBERID = ?";
                _coreSelectWError = "SELECT * FROM BANK_PAY_TEMP WHERE ID_BANK_WRITE = ? AND ERROR_BANK = ?";
	}

    @Override
    protected List<BankPayTempDTO> fillList(ResultSet result) throws PersistenceException {
        BankPayTempDTO dto;
		ArrayList<BankPayTempDTO> lista = new ArrayList<BankPayTempDTO>();
		try {
			while(result.next()){
				dto = new BankPayTempDTO();
				dto.setId(result.getString("ID"));
                                dto.setIdBankWrite(result.getString("ID_BANK_WRITE"));
                                dto.setCommentPay(result.getString("COMMENT_PAY"));
                                dto.setParamId(result.getString("PARAM_ID"));
                                dto.setDocumentNumber(result.getString("DOCUMENT_NUMBER"));
                                dto.setSuscriberid(result.getString("SUBSCRIBERID"));
                                dto.setParamAmount(result.getString("PARAM_AMOUNT"));
                                dto.setTrama(result.getString("TRAMA"));
                                dto.setCreated(result.getDate("CREATED"));
                                dto.setPaymentId(result.getString("PAYMENT_ID"));
                                dto.setTramaConso(result.getString("TRAMA_CONSO"));
                                dto.setErrorBank(result.getString("ERROR_BANK"));
                                dto.setStatus(result.getInt("STATUS"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
    }
    
    public final List<BankPayTempDTO> getAllByIdBankWrite(String idBankWrite) throws PersistenceException {
        return executeSelectStatement(_coreSelect,idBankWrite);
    }
    public final List<BankPayTempDTO> getAllByNumber(String number) throws PersistenceException {
        return executeSelectStatement(_coreSelectByNumber,number);
    }
    public final List<BankPayTempDTO> getAllDeleteSubscriber(String idBankWrite, String errorBank) throws PersistenceException {
        return executeSelectStatement(_coreSelectWError ,idBankWrite,errorBank);
    }

}

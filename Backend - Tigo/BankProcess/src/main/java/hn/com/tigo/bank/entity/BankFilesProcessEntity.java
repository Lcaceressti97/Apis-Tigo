package hn.com.tigo.bank.entity;

import hn.com.tigo.bank.dto.BankFilesProcessDTO;
import hn.com.tigo.bank.model.QueryBankRequest;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class BankFilesProcessEntity extends EntityBase<BankFilesProcessDTO> {
	private final String _coreSelect;
	//private final String _coreUpdate;

	public BankFilesProcessEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM BANK_FILE_PROCESS ";
		//_coreUpdate = "UPDATE LISTENER_DIST_FILE SET DATE_INIT = ?, DATE_END = ?, STATUS = ?, ERROR = ? WHERE ID = ? ";
	}

	@Override
	protected final ArrayList<BankFilesProcessDTO> fillList(ResultSet result) throws PersistenceException {
		BankFilesProcessDTO dto;
		ArrayList<BankFilesProcessDTO> lista = new ArrayList<BankFilesProcessDTO>();
		try {
			while(result.next()){
				dto = new BankFilesProcessDTO();
                                dto.setId(result.getString("ID"));
                                dto.setBankId(result.getLong("BANKID"));
                                dto.setBillingCycleId(result.getString("BILLING_CYCLE_ID"));
                                dto.setDateTime(result.getDate("DATETIME"));
                                dto.setSequence(result.getString("SEQUENCE"));
                                dto.setCreated(result.getDate("CREATED"));
				dto.setFileName(result.getString("FILE_NAME"));
                                dto.setRowsfile(result.getLong("ROWS_FILE"));
                                dto.setAmount(result.getDouble("AMOUNT"));
				dto.setStatus(result.getLong("STATUS"));
                                dto.setUuidProcessFile(result.getString("UUID_PROCESS_FILE"));
                                dto.setStatusProcess(result.getLong("STATUS_PROCESS"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}
	
            public final List<BankFilesProcessDTO> getProcessFile(final QueryBankRequest request) throws PersistenceException {
           boolean newParam = false;
            String sql = _coreSelect + " where ";
            if(request.getUuid() != null){
                sql = sql + " ID = '" + request.getUuid() + "' ";
                newParam = true;
            }
            if(request.getIdBank() > 0){
                if(newParam){
                    sql = sql + " AND BANKID = " + request.getIdBank() + " ";
                }else{
                    sql = sql + " BANKID = " + request.getIdBank() + " ";
                    newParam = true;
                }
            }
            if(request.getStatus() >= 0){
                if(newParam){
                    sql = sql + " AND STATUS = " + request.getStatus() + " ";
                }else{
                    sql = sql + " STATUS = " + request.getStatus() + " ";
                    newParam = true;
                }
            }
            if(request.getInitDate() != null && request.getEndDate() != null){
                if(newParam){
                    sql = sql + " AND CREATED BETWEEN to_date(?, 'dd-mm-yyyy') AND  to_date(?, 'dd-mm-yyyy') + INTERVAL '1' DAY  ";
                }else{
                    sql = sql + " CREATED BETWEEN to_date(?, 'dd-mm-yyyy') AND  to_date(?, 'dd-mm-yyyy') + INTERVAL '1' DAY  ";
                }
            }
            if(request.getInitDate() != null && request.getEndDate() != null){
                return executeSelectStatement(sql, request.getInitDate(), request.getEndDate());
            }else{
                return executeSelectStatement(sql);
            }
	}

}
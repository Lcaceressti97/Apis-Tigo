
package hn.tigo.com.ecofactura.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.tigo.com.ecofactura.dto.PrintInvoiceFilesDTO;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PrintInvoiceFilesEntity extends EntityBase<PrintInvoiceFilesDTO> {
	private String _coreInsert;

	public PrintInvoiceFilesEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreInsert = "INSERT INTO PRINT_INVOICE_ECOFACTURA(STATUS,ERROR,ACCTCODE,TYPE,PAG_NUM,USERNAME,CYCLE,ID_DIST) VALUES(?,?,?,?,?,?,?,?)";
	}

	@Override
	protected final ArrayList<PrintInvoiceFilesDTO> fillList(ResultSet result) throws PersistenceException {
		PrintInvoiceFilesDTO dto;
		ArrayList<PrintInvoiceFilesDTO> lista = new ArrayList<PrintInvoiceFilesDTO>();
		try {
			while(result.next()){
				dto = new PrintInvoiceFilesDTO();
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}
	
	public void insertLogPrintEco(final PrintInvoiceFilesDTO dto) throws PersistenceException {
		 executeInsertStatement(_coreInsert,dto.getStatus(),dto.getError(),dto.getAcctCode(),dto.getType(),dto.getPagNum(),dto.getUserName(),dto.getCycle(),dto.getIdDist());
	}
}
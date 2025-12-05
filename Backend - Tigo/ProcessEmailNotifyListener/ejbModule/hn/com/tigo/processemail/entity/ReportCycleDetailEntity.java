
package hn.com.tigo.processemail.entity;

import hn.com.tigo.processemail.dto.ReportCycleDetailDTO;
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
public class ReportCycleDetailEntity extends EntityBase<ReportCycleDetailDTO>{
    private final String _coreSelect;
    private final String _coreSelectExo;
    
    public ReportCycleDetailEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect="select (SELECT CYCLE from listener_process_file where id=id_process_file) AS CYCLE,FILE_NAME_DTA,ROUTE_ID, ACCOUNT_CATEGORY,listener_dist_file.primaryidentity, INVOICE_LIST.name, account_bill.billmedium, account_bill.email, account_bill.selected, invoice_notify_status.status_email, invoice_notify_status.cycle, invoice_notify_status.error_email from listener_dist_file inner join invoice_list on listener_dist_file.id = invoice_list.idprocess inner join account_bill on invoice_list.acctcode= integrationid inner join invoice_notify_status on listener_dist_file.id = invoice_notify_status.id where id_process_file = ? and status = 1 ORDER BY name ASC";
        _coreSelectExo="select (SELECT CYCLE from listener_process_file where id=id_process_file) AS CYCLE,FILE_NAME_DTA,ROUTE_ID, ACCOUNT_CATEGORY,listener_dist_file_exonerados.primaryidentity, INVOICE_LIST.name, account_bill.billmedium, account_bill.email, account_bill.selected, invoice_notify_status_exo.status_email, invoice_notify_status_exo.cycle, invoice_notify_status_exo.error_email from listener_dist_file_exonerados inner join invoice_list on listener_dist_file_exonerados.id = invoice_list.idprocess inner join account_bill on invoice_list.acctcode= integrationid inner join invoice_notify_status_exo on listener_dist_file_exonerados.id = invoice_notify_status_exo.id where id_process_file =? and status = 1 ORDER BY name ASC";
    }
    
    @Override
    protected List<ReportCycleDetailDTO> fillList(ResultSet result) throws PersistenceException {
    	ReportCycleDetailDTO dto;
        ArrayList<ReportCycleDetailDTO> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new ReportCycleDetailDTO();
                if(result.getString("FILE_NAME_DTA")==null) {
                	dto.setInfo("DTA no generado");
                	dto.setRuta("");
                }else {
                	dto.setInfo("DTA generado");
                	String loc="";
                	if("01".equalsIgnoreCase(result.getString("ROUTE_ID"))) {
                		loc="/T1/"+result.getString("CYCLE")+"/";
                	}else if("02".equalsIgnoreCase(result.getString("ROUTE_ID"))) {
                		loc="/T2/"+result.getString("CYCLE")+"/";
                	}else if ("03".equalsIgnoreCase(result.getString("ROUTE_ID"))){
                		loc="/T3/"+result.getString("CYCLE")+"/";
                	}
                	if(result.getString("ROUTE_ID").contains("R-F")) {
                		int pos = result.getString("FILE_NAME_DTA").indexOf("-");
                		loc+="BillRunResume/"+result.getString("FILE_NAME_DTA").substring(0,pos)+".DTA";
            		}else {
            			int pos = result.getString("FILE_NAME_DTA").indexOf("-");
            			loc+="BillRunNormal/"+result.getString("ACCOUNT_CATEGORY")+"/"+result.getString("FILE_NAME_DTA").substring(0,pos)+".DTA";
            		}
                	dto.setRuta(loc);
                }
                dto.setPrimaryIdentity(result.getString("PRIMARYIDENTITY"));
                dto.setName(result.getString("NAME"));
            	dto.setBillMedium(result.getString("BILLMEDIUM"));
                dto.setEmail(result.getString("EMAIL"));
                dto.setSelected(result.getString("SELECTED"));
                dto.setStatusEmail(result.getString("STATUS_EMAIL"));
                if(result.getString("ERROR_EMAIL")==null) {
                	dto.setErrorEmail("");
                }else {
                	dto.setErrorEmail(result.getString("ERROR_EMAIL"));
                }
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }
    
    public final List<ReportCycleDetailDTO> selectCycleNotifyDetail(final int idProcess,final boolean isExo) throws PersistenceException {
    	if(isExo) {
        	return executeSelectStatement(_coreSelectExo, idProcess);
        }else {
        	return executeSelectStatement(_coreSelect, idProcess);
        }
    }
    
}

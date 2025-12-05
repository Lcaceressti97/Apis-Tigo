
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.ListenerDistFileDTO;
import hn.com.tigo.invoice.dto.ListenerDistFileParamDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table LISTENER_DIST_FILE db INVOICE_CONFIG
 * Class ListenerDistFileParamEntity.
 * 
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class ListenerDistFileParamEntity extends EntityBase<ListenerDistFileParamDTO>{
    private final String _coreSmsInvoiceList;
    private final String _coreSelectCustCode;
    private final String _coreSelectSubs;
    private final String _coreSelectSubsNoCycle;
    private final String _coreInvoiceListByAcct;
    private final String _coreSelect;
    private final String _coreSelectExo;
    private final String _coreInsert;
    private final String _coreUpdate;
    private boolean xml=true;
    
     public ListenerDistFileParamEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreInvoiceListByAcct="SELECT LISTENER_DIST_FILE.id,LISTENER_DIST_FILE.DATECBS,LISTENER_DIST_FILE.id_process_file,LISTENER_DIST_FILE.id_dist,LISTENER_DIST_FILE.date_init,LISTENER_DIST_FILE.date_end,LISTENER_DIST_FILE.file_name,LISTENER_DIST_FILE.status,LISTENER_DIST_FILE.error,LISTENER_DIST_FILE.custcode,LISTENER_DIST_FILE.primaryidentity,LISTENER_PROCESS_FILE.CYCLE,LISTENER_PROCESS_FILE.PATH, LISTENER_DIST_FILE.xml FROM LISTENER_DIST_FILE JOIN INVOICE_LIST ON(LISTENER_DIST_FILE.ID=IDPROCESS) JOIN LISTENER_PROCESS_FILE ON(LISTENER_DIST_FILE.ID_PROCESS_FILE=LISTENER_PROCESS_FILE.ID)";
        _coreSmsInvoiceList = "SELECT LISTENER_DIST_FILE.ID,LISTENER_DIST_FILE.DATECBS,ID_PROCESS_FILE,LISTENER_PROCESS_FILE.CYCLE,PATH, LISTENER_DIST_FILE.id_dist,LISTENER_DIST_FILE.date_init,LISTENER_DIST_FILE.date_end,LISTENER_DIST_FILE.file_name,LISTENER_DIST_FILE.status,LISTENER_DIST_FILE.error,LISTENER_DIST_FILE.custcode,LISTENER_DIST_FILE.primaryidentity, LISTENER_DIST_FILE.xml FROM INVOICE_LIST JOIN LISTENER_DIST_FILE ON(INVOICE_LIST.IDPROCESS=LISTENER_DIST_FILE.ID) JOIN LISTENER_PROCESS_FILE ON(LISTENER_DIST_FILE.ID_PROCESS_FILE=LISTENER_PROCESS_FILE.ID) WHERE INVOICE_LIST.SMSADDR=? ORDER BY LISTENER_DIST_FILE.CREATED_DATE DESC";
        _coreSelect = "SELECT LISTENER_DIST_FILE.id,LISTENER_DIST_FILE.DATECBS,LISTENER_DIST_FILE.id_process_file,LISTENER_DIST_FILE.id_dist,LISTENER_DIST_FILE.date_init,LISTENER_DIST_FILE.date_end,LISTENER_DIST_FILE.file_name,LISTENER_DIST_FILE.status,LISTENER_DIST_FILE.error,LISTENER_DIST_FILE.custcode,LISTENER_DIST_FILE.primaryidentity,LISTENER_PROCESS_FILE.CYCLE,LISTENER_PROCESS_FILE.PATH, LISTENER_DIST_FILE.xml FROM LISTENER_DIST_FILE JOIN LISTENER_PROCESS_FILE ON(LISTENER_DIST_FILE.ID_PROCESS_FILE=LISTENER_PROCESS_FILE.ID)";
        _coreSelectExo = "SELECT LISTENER_DIST_FILE_EXONERADOS.id,LISTENER_DIST_FILE_EXONERADOS.DATECBS,LISTENER_DIST_FILE_EXONERADOS.id_process_file,LISTENER_DIST_FILE_EXONERADOS.id_dist,LISTENER_DIST_FILE_EXONERADOS.date_init,LISTENER_DIST_FILE_EXONERADOS.date_end,LISTENER_DIST_FILE_EXONERADOS.file_name,LISTENER_DIST_FILE_EXONERADOS.status,LISTENER_DIST_FILE_EXONERADOS.error,LISTENER_DIST_FILE_EXONERADOS.custcode,LISTENER_DIST_FILE_EXONERADOS.primaryidentity,LISTENER_PROCESS_FILE_EXO.CYCLE,LISTENER_PROCESS_FILE_EXO.PATH, LISTENER_DIST_FILE_EXONERADOS.xml FROM LISTENER_DIST_FILE_EXONERADOS JOIN LISTENER_PROCESS_FILE_EXO ON(LISTENER_DIST_FILE_EXONERADOS.ID_PROCESS_FILE=LISTENER_PROCESS_FILE_EXO.ID)";
        _coreSelectCustCode = "SELECT LISTENER_DIST_FILE.id,LISTENER_DIST_FILE.DATECBS,LISTENER_DIST_FILE.id_process_file,LISTENER_DIST_FILE.id_dist,LISTENER_DIST_FILE.date_init,LISTENER_DIST_FILE.date_end,LISTENER_DIST_FILE.file_name,LISTENER_DIST_FILE.status,LISTENER_DIST_FILE.error,LISTENER_DIST_FILE.custcode,LISTENER_DIST_FILE.primaryidentity,LISTENER_PROCESS_FILE.CYCLE,LISTENER_PROCESS_FILE.PATH, LISTENER_DIST_FILE.xml FROM LISTENER_DIST_FILE JOIN LISTENER_PROCESS_FILE ON(LISTENER_DIST_FILE.ID_PROCESS_FILE=LISTENER_PROCESS_FILE.ID) WHERE custcode=? AND ID_PROCESS_FILE=? ORDER BY LISTENER_DIST_FILE.CREATED_DATE DESC";
        _coreSelectSubs="SELECT LISTENER_DIST_FILE.id,LISTENER_DIST_FILE.DATECBS,LISTENER_DIST_FILE.id_process_file,LISTENER_DIST_FILE.id_dist,LISTENER_DIST_FILE.date_init,LISTENER_DIST_FILE.date_end,LISTENER_DIST_FILE.file_name,LISTENER_DIST_FILE.status,LISTENER_DIST_FILE.error,LISTENER_DIST_FILE.custcode,LISTENER_DIST_FILE.primaryidentity,LISTENER_PROCESS_FILE.CYCLE,LISTENER_PROCESS_FILE.PATH, LISTENER_DIST_FILE.xml FROM LISTENER_DIST_FILE JOIN LISTENER_PROCESS_FILE ON(LISTENER_DIST_FILE.ID_PROCESS_FILE=LISTENER_PROCESS_FILE.ID) WHERE primaryidentity=? AND ID_PROCESS_FILE=? order by LISTENER_DIST_FILE.CREATED_DATE DESC";
        _coreSelectSubsNoCycle="SELECT LISTENER_DIST_FILE.id,LISTENER_DIST_FILE.DATECBS,LISTENER_DIST_FILE.id_process_file,LISTENER_DIST_FILE.id_dist,LISTENER_DIST_FILE.date_init,LISTENER_DIST_FILE.date_end,LISTENER_DIST_FILE.file_name,LISTENER_DIST_FILE.status,LISTENER_DIST_FILE.error,LISTENER_DIST_FILE.custcode,LISTENER_DIST_FILE.primaryidentity,LISTENER_PROCESS_FILE.CYCLE,LISTENER_PROCESS_FILE.PATH, LISTENER_DIST_FILE.xml FROM LISTENER_DIST_FILE JOIN LISTENER_PROCESS_FILE ON(LISTENER_DIST_FILE.ID_PROCESS_FILE=LISTENER_PROCESS_FILE.ID) WHERE primaryidentity=? AND ROWNUM<51 order by LISTENER_DIST_FILE.CREATED_DATE DESC";
        _coreInsert = "INSERT INTO LISTENER_DIST_FILE (ID_PROCESS_FILE,ID_DIST,DATE_INIT,DATE_END,PATH,FILE_NAME,ERROR,PROCESS_DATE,CREATED_DATE, STATUS, XML) VALUES (?,?,?,?,?,?,?,?,?,?,?) ";
	_coreUpdate = "UPDATE LISTENER_DIST_FILE SET DATE_INIT = ?, DATE_END = ?, STATUS = ?, ERROR = ?, REQUESTVOUCHER = ?, SUBTOTAL = ?, TOTAL = ? WHERE ID = ? ";
        
    }
     
    @Override
    protected final ArrayList<ListenerDistFileParamDTO> fillList(ResultSet result) throws PersistenceException {
        ListenerDistFileParamDTO dto;
        ArrayList<ListenerDistFileParamDTO> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new ListenerDistFileParamDTO();
                dto.setId(result.getLong("ID"));
                dto.setIdProceso(result.getLong("ID_PROCESS_FILE"));
                dto.setHilo(result.getString("ID_DIST"));
                dto.setDateInit(result.getString("DATE_INIT"));
                dto.setDateEnd(result.getString("DATE_END"));
                dto.setFileName(result.getString("FILE_NAME"));
                dto.setStatus(result.getString("STATUS"));
                dto.setError(result.getString("ERROR"));
                dto.setCustCod(result.getString("CUSTCODE"));
                dto.setSuscriptor(result.getString("PRIMARYIDENTITY"));
                if(xml){
                    dto.setXml(result.getString("XML"));
                }
                dto.setDateCbs(result.getDate("DATECBS"));
                dto.setPath(result.getString("PATH"));
                dto.setCycle(result.getString("CYCLE"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    /*getDistParamByCustCode method: Used to obtain a List of ListenerDistFileParamDTO by customer code from LISTENER_DIST_FILE table */
    public final List<ListenerDistFileParamDTO> getDistParamByCustCode(final String param,final String cycle) throws PersistenceException {
        xml=false;
        return executeSelectStatement(_coreSelectCustCode,param,cycle);
    }
    
    /*getDistParamBySubs method: Used to obtain a List of ListenerDistFileParamDTO by subscription from LISTENER_DIST_FILE table */
    public final List<ListenerDistFileParamDTO> getDistParamBySubs(final String param,final String cycle) throws PersistenceException {
        xml=false;
        return executeSelectStatement(_coreSelectSubs,param,cycle);
    }
    
    /*getDistParamBySubs method: Used to obtain a List of ListenerDistFileParamDTO by subscription from LISTENER_DIST_FILE table */
    public final List<ListenerDistFileParamDTO> getDistParamBySubsNoCycle(final String param) throws PersistenceException {
        xml=false;
        return executeSelectStatement(_coreSelectSubsNoCycle,param);
    }
    
    /*getDistBySms method: Used to obtain a List of ListenerDistFileParamDTO by sms address from LISTENER_DIST_FILE table */
    public final List<ListenerDistFileParamDTO> getDistBySms(final String smsAdd) throws PersistenceException {
        return executeSelectStatement(_coreSmsInvoiceList,smsAdd);
    }
    
    /*selectById method: Used to obtain a ListenerDistFileParamDTO by listener file id from LISTENER_DIST_FILE table */
    public final ListenerDistFileParamDTO selectById(final long id, final boolean isExo) throws PersistenceException {
        String sql = _coreSelect + " where LISTENER_DIST_FILE.ID=?";
        if(isExo){
            sql = _coreSelectExo + " where LISTENER_DIST_FILE_EXONERADOS.ID=?";
        }
        List<ListenerDistFileParamDTO> tempDTO= executeSelectStatement(sql, id);
        return tempDTO.isEmpty()?null:tempDTO.iterator().next();
    }
    
    /*selectById method: Used to obtain a ListenerDistFileParamDTO by listener file id from LISTENER_DIST_FILE table */
    public final ListenerDistFileParamDTO selectByAcctCode(final String cycle, final String acctCode) throws PersistenceException {
        String sql = _coreInvoiceListByAcct + " WHERE ACCTCODE=? AND BILLINGCYCLEID=?";
        List<ListenerDistFileParamDTO> tempDTO= executeSelectStatement(sql, acctCode,cycle);
        return tempDTO.isEmpty()?null:tempDTO.iterator().next();
    }
    
    /*selectByIdProcessFile method: Used to obtain a ListenerDistFileParamDTO by process file id from LISTENER_DIST_FILE table */
    public final ListenerDistFileParamDTO selectByIdProcessFile(final long idProcessFile) throws PersistenceException {
        String sql = _coreSelect + " where LISTENER_DIST_FILE.ID_PROCESS_FILE = ? AND ROWNUM < 2";
        List<ListenerDistFileParamDTO> tempDTO= executeSelectStatement(sql, idProcessFile);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

    /*saveDist method: Used to save a ListenerDistFileParamDTO on LISTENER_DIST_FILE table */
    public final void saveDist(final ListenerDistFileDTO dto) throws PersistenceException {
            executeInsertStatement(_coreInsert,dto.getIdProcessFile(), dto.getIdDist(), dto.getDateInit(), dto.getDateEnd(), dto.getPath(), dto.getFileName(), dto.getError(), dto.getProcessDate(), dto.getCreatedDate(), dto.getStatus(), dto.getXml());
    }

    /*updateDist method: Used to update a ListenerDistFileParamDTO on LISTENER_DIST_FILE table */
    public final void updateDist(final ListenerDistFileDTO dto, final String request, final String subTotal, final String total) throws PersistenceException{
            executeUpdateStatement(_coreUpdate, dto.getDateInit(), dto.getDateEnd(), dto.getStatus(), dto.getError(), request, subTotal, total, dto.getId());
    }
}

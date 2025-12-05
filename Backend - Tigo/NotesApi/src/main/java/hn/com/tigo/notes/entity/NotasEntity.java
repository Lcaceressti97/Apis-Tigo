package hn.com.tigo.notes.entity;

import hn.com.tigo.notes.dto.NotasModel;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * this class is linked to the table NOTES db INVOICE_CONFIG Class NotesEntity.
 *
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class NotasEntity extends EntityBase<NotasModel> {
    private final String _coreSelect;
    private final String _coreSelectAll;    
    private final String _coreInsert;
    private final String _coreSelectByAccount;

    public NotasEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreInsert = "INSERT INTO NOTES(ID, JSON, BASE64NOTE, TYPE, RTN, TIPOCLIENTE, ID_FACTURA, TOTAL_NOTA, NOMBRE_CLIENTE, DIRECCION, CAI, CORRELATIVO_NOTA, RAZON_SOCIAL, EMAIL, MOTIVO, TOTAL_LEMPIRAS, TOTAL_LETRAS, SUCURSAL, DIRECCION_SUCURSAL, INTEGRATIONID, IDACCOUNT,TAX,ADJUSTMENT_ID) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        _coreSelect = "SELECT id,json,base64note,type,rtn,tipocliente,total_nota,nombre_cliente,direccion,cai,razon_social,email,motivo,total_lempiras,total_letras,sucursal,direccion_sucursal,integrationid,idaccount,created,correlativo_nota,tax FROM NOTES WHERE INTEGRATIONID = ? AND TYPE=? AND CREATED BETWEEN ? AND ? ORDER BY created DESC";
       _coreSelectAll = "SELECT id,json,base64note,type,rtn,tipocliente,total_nota,nombre_cliente,direccion,cai,razon_social,email,motivo,total_lempiras,total_letras,sucursal,direccion_sucursal,integrationid,idaccount,created,correlativo_nota,tax FROM NOTES WHERE INTEGRATIONID = ? AND CREATED BETWEEN ? AND ? ORDER BY created DESC";
       _coreSelectByAccount = "SELECT id,json,base64note,type,rtn,tipocliente,total_nota,nombre_cliente,direccion,cai,razon_social,email,motivo,total_lempiras,total_letras,sucursal,direccion_sucursal,integrationid,idaccount,created,correlativo_nota,tax FROM NOTES WHERE idaccount=?";
    }

    @Override
    protected final ArrayList<NotasModel> fillList(ResultSet result) throws PersistenceException {
        NotasModel dto;
        ArrayList<NotasModel> lista = new ArrayList<NotasModel>();
        try {
            while (result.next()) {
                dto = new NotasModel();
                dto.setUuid(result.getString("id"));
                dto.setJson(result.getString("json"));
                dto.setNoteB64(result.getString("base64note"));
                if("NC".equalsIgnoreCase(result.getString("type"))){
                    dto.setTypeDocument("Credit Note");
                }else if("ND".equalsIgnoreCase(result.getString("type"))){
                    dto.setTypeDocument("Debit Note");
                } 
                dto.setCustcode(result.getString("rtn"));
                dto.setTypeClient(result.getString("tipocliente"));
                dto.setCharge(result.getString("total_nota"));
                dto.setAddress(result.getString("direccion"));
                dto.setCai(result.getString("cai"));
                dto.setBusinessName(result.getString("razon_social"));
                dto.setEmail(result.getString("email"));
                dto.setReason(result.getString("motivo"));
                dto.setTotalNoteLPS(result.getString("total_lempiras"));
                dto.setTotalLetters(result.getString("total_letras"));
                dto.setBranchOffice(result.getString("sucursal"));
                dto.setAddressOffice(result.getString("direccion_sucursal"));
                dto.setIntegrationId(result.getString("integrationid"));
                dto.setCreated(result.getDate("created"));
                dto.setTax(result.getString("tax"));
                dto.setCorrelativeNote(result.getString("correlativo_nota"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    /*getAllNotes method: Used to obtain all rows as List of NotasModel by dates and integrationId from NOTES table */
    public final List<NotasModel> getAllNotes(final String integratioId,final Date dateInit,final Date dateEnd) throws PersistenceException {  
        return executeSelectStatement(_coreSelectAll, integratioId,dateInit,dateEnd);
    }
    
    /*selectByNoteId method: Used to obtain a NotasModel by id from NOTES table */
    public final NotasModel selectByNoteId(final String id) throws PersistenceException {
        String sql = "SELECT id,json,base64note,type,rtn,tipocliente,total_nota,nombre_cliente,direccion,cai,razon_social,email,motivo,total_lempiras,total_letras,sucursal,direccion_sucursal,integrationid,idaccount,created,correlativo_nota,tax FROM NOTES WHERE id =?";
        List<NotasModel> tempDTO = executeSelectStatement(sql, id);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

    /*selectByIdAccount method: Used to obtain a List of NotasModel by account id from NOTES table */
    public final List<NotasModel> selectByIdAccount(final String idAccount) throws PersistenceException {
        return executeSelectStatement(_coreSelectByAccount, idAccount);
    }
    
    /*getInvoiceReceibablePayable method: Used to obtain a List of NotasModel by customer code and dates from NOTES table */
    public final List<NotasModel> getInvoiceReceibablePayable(final String custCode, final String type, final Date dateInit, final Date dateEnd) throws PersistenceException {
        
        return executeSelectStatement(_coreSelect, custCode, type, dateInit, dateEnd);
    }
    
    /*postInvoiceReceibablePayable method: Used to obtain a List of NotasModel by customer code and dates from NOTES table */
    public final List<NotasModel> postInvoiceReceibablePayable(final String integratioId,final String tipoDocumento,final Date dateInit,final Date dateEnd) throws PersistenceException {
        
        return executeSelectStatement(_coreSelect, integratioId,tipoDocumento,dateInit,dateEnd);
    }
    
    /*insertNotes method: Used to insert one NotasModel on NOTES table */
    public final void insertNotes(NotasModel dto) throws PersistenceException {
        //ID, JSON, BASE64NOTE, TYPE, RTN, TIPOCLIENTE, ID_FACTURA, TOTAL_NOTA, NOMBRE_CLIENTE, DIRECCION, CAI, CORRELATIVO_NOTA, RAZON_SOCIAL, EMAIL, MOTIVO, TOTAL_LEMPIRAS, TOTAL_LETRAS, SUCURSAL, DIRECCION_SUCURSAL, INTEGRATIONID, IDACCOUNT
        executeInsertStatement(_coreInsert, dto.getUuid(), dto.getJson(), dto.getNoteB64(), dto.getTypeDocument(), dto.getCustcode(), dto.getTypeClient(), dto.getIdInvoice(), dto.getCharge(), dto.getName(), dto.getAddress(), dto.getCai(), dto.getCorrelativeNote(), dto.getBusinessName(), dto.getEmail(), dto.getReason(), dto.getTotalNoteLPS(), dto.getTotalLetters(), dto.getBranchOffice(), dto.getAddressOffice(), dto.getIntegrationId(), dto.getIdAccount(),dto.getTax(), dto.getAdjustmentId());
    }
}

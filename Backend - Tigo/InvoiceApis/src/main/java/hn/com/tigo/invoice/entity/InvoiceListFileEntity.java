/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.InvoiceListFileDTO;
import hn.com.tigo.invoice.dto.ReProcessFileNotifyDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


/**
 * this class is linked to the table INVOICE_LIST db INVOICE_CONFIG
 * Class InvoiceListFileEntity.
 * @author Leonardo Vijil
 * @since 15/8/2023
 */
public class InvoiceListFileEntity extends EntityBase<InvoiceListFileDTO>{
         // Attributes
    private String _coreSelect;
    private String _coreSelectById;
    
             /**
     * This constructor method helps us to initialize our session for
     * persistence, and also helps us to initialize our queries.
     *
     * @param sessionBase SessionBase
     * @throws PersistenceException
     */
    public InvoiceListFileEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        
        /**
         * Esta variables que representan el query ya están afirmado y
         * establecidos por Leonardo
         *
         */
        _coreSelect = "SELECT BILLINGTYPE,PRIMARYIDENTITY,ACCTCODE FROM (SELECT * FROM INVOICE_LIST ORDER BY INVOICE_LIST.CREATED DESC) WHERE ROWNUM <= 100";
        _coreSelectById = "SELECT BILLINGCYCLEID,PRIMARYIDENTITY,ACCTCODE FROM INVOICE_LIST WHERE BILLINGCYCLEID = ? AND PRIMARYIDENTITY =?";
    }
    

    @Override
    protected List<InvoiceListFileDTO> fillList(ResultSet resultSet) throws PersistenceException {
    
         InvoiceListFileDTO dto;
    
        ArrayList<InvoiceListFileDTO> list = new ArrayList<InvoiceListFileDTO>();

        try {

            // Bucle para recorrer el objeto de la consulta select * from
            while (resultSet.next()) {
                // Instanciamos el dto para mapear la respuesta
                dto = new InvoiceListFileDTO();

                // Seteamos el dto
                dto.setBillingType(resultSet.getString("BILLINGCYCLEID"));
                dto.setPrimaryIdentity(resultSet.getString("PRIMARYIDENTITY"));
                dto.setAcctcode(resultSet.getString("ACCTCODE"));

                // Agregamos el objeto seteado a la lista
                list.add(dto);
            }

            return list;
        } catch (SQLException ex) {
            throw new PersistenceException(PersistenceError.SQL, ex);
        }
    
    }
    
    public final InvoiceListFileDTO selectById(final String billingType, final String primaryIdentity) throws PersistenceException {
        List<InvoiceListFileDTO> tempDTO = executeSelectStatement(_coreSelectById, billingType,primaryIdentity);
                
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    
}

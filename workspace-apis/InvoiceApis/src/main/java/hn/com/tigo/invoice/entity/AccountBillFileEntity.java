package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.AccountBillFileDTO;
import hn.com.tigo.invoice.dto.InvoiceListFileDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table ACCOUNT_BILL db INVOICE_CONFIG Class
 * AccountBillFileEntity.
 *
 * @author Leonardo Vijil
 * @since 15/8/2023
 */
public class AccountBillFileEntity extends EntityBase<AccountBillFileDTO> {

    private String _coreSelect;
    private String _coreSelectByIntegrationId;

    /**
     * This constructor method helps us to initialize our session for
     * persistence, and also helps us to initialize our queries.
     *
     * @param sessionBase SessionBase
     * @throws PersistenceException
     */
    public AccountBillFileEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);

        /**
         * Esta variables que representan el query ya están afirmado y
         * establecidos por Leonardo
         *
         */
        _coreSelect = "SELECT BILLINGTYPE,PRIMARYIDENTITY,ACCTCODE FROM (SELECT * FROM INVOICE_LIST ORDER BY INVOICE_LIST.CREATED DESC) WHERE ROWNUM <= 100";
        _coreSelectByIntegrationId = "SELECT INTEGRATIONID, EMAIL,BILLMEDIUM FROM ACCOUNT_BILL WHERE INTEGRATIONID = ?";
    }

    @Override
    protected List<AccountBillFileDTO> fillList(ResultSet resultSet) throws PersistenceException {

        AccountBillFileDTO dto;

        ArrayList<AccountBillFileDTO> list = new ArrayList<AccountBillFileDTO>();

        try {

            // Bucle para recorrer el objeto de la consulta select * from
            while (resultSet.next()) {
                // Instanciamos el dto para mapear la respuesta
                dto = new AccountBillFileDTO();

                // Seteamos el dto
                dto.setIntegrationId(resultSet.getString("INTEGRATIONID"));
                dto.setEmail(resultSet.getString("EMAIL"));
                dto.setBillMedium(resultSet.getString("BILLMEDIUM"));

                // Agregamos el objeto seteado a la lista
                list.add(dto);
            }

            return list;
        } catch (SQLException ex) {
            throw new PersistenceException(PersistenceError.SQL, ex);
        }

    }

    public final AccountBillFileDTO selectByIntegrationId(final String integrationId) throws PersistenceException {
        List<AccountBillFileDTO> tempDTO = executeSelectStatement(_coreSelectByIntegrationId, integrationId);

        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

}

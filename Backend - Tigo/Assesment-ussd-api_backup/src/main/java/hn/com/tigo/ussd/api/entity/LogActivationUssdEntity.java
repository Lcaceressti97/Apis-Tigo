/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.ussd.api.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.ussd.api.dto.LogActivationUssdDTO;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Class LogActivationUssdEntity. This class is linked to the
 * LOG_ACTIVATION_USSD db OCEP_EVENTS table
 *
 * @author Laurent G. Caceres
 * @since 24/04/2023
 */
public class LogActivationUssdEntity extends EntityBase<LogActivationUssdDTO> {

    private final String _coreInsert;

    public LogActivationUssdEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);

        _coreInsert = "INSERT INTO LOG_ACTIVATION_USSD (USER_NAME,PRODUCT_ID,SERVICE,REQUEST,RESPONSE,SUBSCRIBER,NUMBERPHONE, BALANCEPREVIUS, BALANCENEW, STATUS) VALUES (?,?,?,?,?,?,?,?,?,?)";

    }

    @Override
    protected final ArrayList<LogActivationUssdDTO> fillList(ResultSet result) throws PersistenceException {
        LogActivationUssdDTO dto;
        ArrayList<LogActivationUssdDTO> lista = new ArrayList<LogActivationUssdDTO>();
        try {
            while (result.next()) {
                dto = new LogActivationUssdDTO();
                dto.setId(result.getLong("ID"));
                dto.setUser(result.getString("USER_NAME"));
                dto.setProductId(result.getString("PRODUCT_ID"));
                dto.setService(result.getString("SERVICE"));
                dto.setRequest(result.getString("REQUEST"));
                dto.setResponse(result.getString("RESPONSE"));
                dto.setSubscriber(result.getString("SUBSCRIBER"));
                dto.setNumberPhone(result.getString("NUMBERPHONE"));
                dto.setBalancePrevius(result.getString("BALANCEPREVIUS"));
                dto.setBalanceNew(result.getString("BALANCENEW"));
                dto.setStatus(result.getString("STATUS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    /*saveDist method: Used to insert LogActivationUssdDTO to LOG_ACTIVATION_USSD table */
    public final void saveLogUssd(final LogActivationUssdDTO dto) throws PersistenceException {
        executeInsertStatement(_coreInsert, dto.getUser(), dto.getProductId(), dto.getService(), dto.getRequest(), dto.getResponse(), dto.getSubscriber(), dto.getNumberPhone(), dto.getBalancePrevius(), dto.getBalanceNew(), dto.getStatus());
    }

}

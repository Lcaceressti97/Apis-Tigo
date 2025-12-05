package hn.com.tigo.invoice.entity;

import hn.com.tigo.invoice.dto.UsersProcessOceDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsersProcessOceEntity extends EntityBase<UsersProcessOceDTO> {

    private final String _coreSelectUser;

    public UsersProcessOceEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectUser = "SELECT * FROM USERS_PROCESS_OCE WHERE USUARIO=? AND STATUS=1";
    }

    @Override
    protected List<UsersProcessOceDTO> fillList(ResultSet rs) throws PersistenceException {
        UsersProcessOceDTO dto;
        ArrayList<UsersProcessOceDTO> lista = new ArrayList<UsersProcessOceDTO>();
        try {
            while (rs.next()) {
                dto = new UsersProcessOceDTO();
                dto.setId(rs.getLong("ID"));
                dto.setUsuario(rs.getString("USUARIO"));
                dto.setEmail(rs.getString("EMAIL"));
                dto.setStatus(rs.getLong("STATUS"));
                dto.setNombreCompleto(rs.getString("NOMBRE_COMPLETO"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }
    public final List<UsersProcessOceDTO> getUserProcessOce(final String user) throws PersistenceException {
        return executeSelectStatement(_coreSelectUser,user);
    }
}

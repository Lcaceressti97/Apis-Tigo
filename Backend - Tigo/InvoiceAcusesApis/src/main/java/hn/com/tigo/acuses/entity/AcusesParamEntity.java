package hn.com.tigo.acuses.entity;

import hn.com.tigo.acuses.dto.AcuseListDTO;
import hn.com.tigo.acuses.dto.DeleteAcuseDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.util.List;

/**
 * this class is linked to the table REGISTRO_ACUSES db INVOICE_CONFIG
 * Class AcusesParamEntity.
 * @author Kerim Fortin
 * @since 26/6/2020
 */

public class AcusesParamEntity extends EntityBase<AcuseListDTO> {

    private final String _coreInsert;
    private final String _coreInsert2;
    private final String _coreUpdate;
    private final String _coreDelete;

    public AcusesParamEntity(final SessionBase sessionBase) throws PersistenceException { // TO_DATE('2020-04-13 21:17:56', 'YYYY-MM-DD HH24:MI:SS')
        super(sessionBase);
        _coreInsert = "INSERT INTO REGISTRO_ACUSES(id_periodo,id_ciclo,cliente,id_motivo,id_mensajero,observacion,fecha,entregado,localidad_fk,facturas_entregadas) VALUES(?,?,?,?,?,?,?,?,?,?)";
        _coreInsert2 = "INSERT INTO REGISTRO_ACUSES(id_periodo,id_ciclo,cliente,id_motivo,id_mensajero,observacion,fecha,entregado,localidad_fk,facturas_entregadas,otro_mensajero) VALUES(?,?,?,?,?,?,?,?,?,?,?)";
        _coreUpdate = "UPDATE REGISTRO_ACUSES SET id_periodo=?,id_ciclo=?,cliente=?,id_motivo=?,id_mensajero=?,observacion=?,fecha=?,entregado=? WHERE id=?";
        _coreDelete = "DELETE FROM REGISTRO_ACUSES WHERE id=?";
    }

    @Override
    protected List<AcuseListDTO> fillList(ResultSet rs) throws PersistenceException {
        return null;
    }
    //InsertAcuseForm method: Used to insert into one or more ArrayLists of the RECORD_ACUSES table
    public final void insertAcuseForm(final AcuseListDTO dto) throws PersistenceException {
        executeInsertStatement(_coreInsert, dto.getIdPeriodo(), dto.getIdCiclo(), dto.getCliente(), dto.getIdMotivoFinal(), dto.getIdMensajero(), dto.getObservacion(), dto.getFechaParse(), dto.getEntregado(),dto.getLocalidad(),dto.getFacturas());
    }
    //insertAcuseFormOtroMensajero method: Used to insert into one or more ArrayLists of the RECORD_ACUSES table
    public final void insertAcuseFormOtroMensajero(final AcuseListDTO dto) throws PersistenceException {
        executeInsertStatement(_coreInsert2, dto.getIdPeriodo(), dto.getIdCiclo(), dto.getCliente(), dto.getIdMotivoFinal(), dto.getIdMensajero(), dto.getObservacion(), dto.getFechaParse(), dto.getEntregado(),dto.getLocalidad(),dto.getFacturas(),dto.getOtroMensajero());
    }
    //updateAcuseForm method: Used to update on one or more ArrayLists of the RECORD_ACUSES table
    public final void updateAcuseForm(final AcuseListDTO dto) throws PersistenceException {
        executeUpdateStatement(_coreUpdate, dto.getIdPeriodo(), dto.getIdCiclo(), dto.getCliente(), dto.getIdMotivoFinal(), dto.getMensajeroFinal(), dto.getObservacion(), dto.getFechaParse(), dto.getEntregado(), dto.getId());
    }
    //delete userForm method: Used to delete records in one or more ArrayLists from the RECORD_ACUSES table
    public final void deleteAcuseForm(final DeleteAcuseDTO dto) throws PersistenceException {
            executeDeleteStatement(_coreDelete, dto.getId());
    }
}

package hn.com.tigo.invoice.entity;

import hn.com.tigo.core.invoice.model.DetailInvoiceItemsResponseModel;
import hn.com.tigo.core.invoice.model.DetailInvoiceResponseModel;
import hn.com.tigo.invoice.dto.InvoiceList;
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
 * 
 * @author Fernanda Reyes
 * @since 06/7/2021
 */

public class AS400Entity extends EntityBase {

    private final String _coreSelect;
    private final String _coreSelectDei;
    private final String _coreSelectNoEBS;
    private final String _coreSelectFXX;

    public AS400Entity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);

        _coreSelect = "SELECT A.TCNFOL, A.CCTIPD, A.CCLDOC, A.CCNDOC,             \n" +
                    "CAST(trim(char(a.ccAÑDO)) ||'-'||trim(char(a.CCMEDO)) ||'-'||trim(char(A.ccdido)) AS DATE) AS FECEMI,               \n" +
                    "CAST(trim(char(a.ccAÑVE)) ||'-'||trim(char(a.CCMEVE)) ||'-'||trim(char(A.ccdiVE)) AS DATE) AS FECVEN,               \n" +
                    "A.CCVDOC,' ' AS TCCGRF, 0 AS TCASEB, 0 AS TCMSEB,  \n" +
                    "CAST(trim(char(B.FCAÑFA)) ||'-'||trim(char(B.FCMEFA))||'-'||trim(char(B.FCDIFA)) AS DATE) AS FECBIL,    \n" +
                    "A.CCIM1D AS ISV,\n" +
                    "A.CCCAEL AS TASCAMB, 		\n" +
                    "B.FCNFAC AS TCNURE, B.FCTOTF AS TCTOTB,             \n" +
                    "B.FCTFAC AS TCTFAC, B.FCNFAC AS TCNFAC,             \n" +
                    "C.FCCOFD AS TCCORB, ' ' AS TCTIPB,                  \n" +
                    "CASE \n" +
                    "	WHEN C.FCCMOD <> ' ' THEN 'EQU '||TRIM(C.FCCMOD)||' '||   \n" +
                    "       TRIM(C.FCESN)                               \n" +
                    "    ELSE 'SRV '|| DIGITS(C.FCCSER)                 \n" +
                    "END  AS DETDESC,	 \n" +
                    "C.FCPRTD AS DETVAL, B.FCTFAC AS TCTFAC,       \n" +
                    "D.VOIDTR, D.VOTIRE, D.VOCODC, D.VOCODS,     \n" +
                    "D.VOPERI, D.VOESTA, D.VOIDVO, D.VOIDRE,D.VONDEI AS SARNUM,\n" +
                    "D.VOTIPD, D.VOLDOC, D.VONDOC,\n" +
                    "E.REVACA AS NUMDEI\n" +
                    "FROM V4STCD.C1DOCTOS A \n" +
                    "INNER JOIN V4STCD.F1PRFHED B ON (A.TCNFOL = B.TCNFOL AND A.CCTIPD = B.FCTFAC AND A.CCLDOC = B.FCLFAC AND A.CCNDOC = B.FCNFAC)                       \n" +
                    "INNER JOIN V4STCD.F1PRFDET C ON (B.FCTFAC = C.FCTFAC AND B.FCLFAC = C.FCLFAC AND B.FCNFAC = C.FCNFAC)                    \n" +
                    "INNER JOIN V4STCD.ARVOUCHE D ON (C.FCTFAC = D.VOTIPD AND C.FCLFAC = D.VOLDOC AND C.FCNFAC = D.VONDOC AND A.TCNFOL = D.TCNFOL AND D.VOESTA = 2) \n" +
                    "INNER JOIN  V4STCD.ARRESPUE E ON (D.VOIDTR = E.REIDTR)		\n" +
                    "WHERE A.CCTIPD = ?\n" +
                    "AND A.CCLDOC = ? \n" +
                    "AND A.CCNDOC = ? \n" +
                    "AND A.TCNFOL = ? \n" +
                    "AND E.RECAMP=38\n" +
                    "UNION \n" +
                    "SELECT A.TCNFOL, A.CCTIPD, A.CCLDOC, A.CCNDOC, \n" +
                    "CAST(trim(char(a.ccAÑDO))||'-'||trim(char(a.CCMEDO))||'-' ||trim(char(A.ccdido))AS DATE) AS FECEMI, \n" +
                    "CAST(trim(char(A.CCAÑVE)) ||'-'||trim(char(a.CCMEVE)) || '-' ||trim(char(A.ccdiVE))AS DATE) AS FECVEN, \n" +
                    "A.CCVDOC, \n" +
                    "B.TCCGRF, B.TCASEB, B.TCMSEB, \n" +
                    "CAST(trim(char(B.TCABIL)) || '-' ||trim(char(B.TCMBIL)) || '-' ||trim(char(B.TCDBIL))AS DATE) AS FECBIL,\n" +
                    "A.CCIM1D AS ISV,\n" +
                    "A.CCCAEL AS TASCAMB, \n" +
                    "B.TCNURE, B.TCTOTB, B.TCTFAC, B.TCNFAC, C.TCCORB, C.TCTIPB, \n" +
                    "TRIM(C.TCDERB) AS DETDESC,\n" +
                    "C.TCMORB AS DETVAL,C.TCTFAC,\n" +
                    "D.VOIDTR, D.VOTIRE, D.VOCODC, D.VOCODS, D.VOPERI, D.VOESTA, D.VOIDVO, D.VOIDRE, D.VONDEI AS SARNUM, \n" +
                    "D.VOTIPD, D.VOLDOC, D.VONDOC,\n" +
                    "E.REVACA AS NUMDEI\n" +
                    "FROM V4STCD.C1DOCTOS A \n" +
                    "INNER JOIN V4STCD.V1BILHED B ON (A.TCNFOL = B.TCNFOL AND A.CCNDOC = B.TCNURE)\n" +
                    "INNER JOIN V4STCD.V1BILDET C ON (A.TCNFOL = C.TCNFOL AND B.TCASEB = C.TCASEB \n" +
                    "AND B.TCMSEB = C.TCMSEB  AND B.TCCGRF = C.TCCGRF)\n" +
                    "INNER JOIN V4STCD.ARVOUCHE D ON (A.TCNFOL = D.TCNFOL AND B.TCASEB = D.TCASEB AND B.TCMSEB = D.TCMSEB AND B.TCCGRF = D.TCCGRF AND A.CCTIPD = D.VOTIPD)\n" +
                    "INNER JOIN V4STCD.ARRESPUE E ON (D.VOIDTR = E.REIDTR)\n" +
                    "WHERE A.CCTIPD = ?\n" +
                    "AND A.CCLDOC = ? \n" +
                    "AND A.CCNDOC = ? \n" +
                    "AND A.TCNFOL = ? \n" +
                    "AND C.TCTIPB IN (' ', 'T', 'C')\n" +
                    "AND E.RECAMP=38";
        
        _coreSelectDei = "SELECT A.TCNFOL, A.CCTIPD, A.CCLDOC, A.CCNDOC, \n" +
                        "CAST(trim(char(a.ccAÑDO))||'-'||trim(char(a.CCMEDO))||'-' ||trim(char(A.ccdido))AS DATE) AS FECEMI, \n" +
                        "CAST(trim(char(A.CCAÑVE)) ||'-'||trim(char(a.CCMEVE)) || '-' ||trim(char(A.ccdiVE))AS DATE) AS FECVEN, \n" +
                        "A.CCVDOC AS SUBTOTAL, \n" +
                        "B.TCCGRF, B.TCASEB, B.TCMSEB, \n" +
                        "CAST(trim(char(B.TCABIL)) || '-' ||trim(char(B.TCMBIL)) || '-' ||trim(char(B.TCDBIL))AS DATE) AS FECBIL,\n" +
                        "A.CCIM1D AS ISV,\n" +
                        "A.CCCAEL AS TASCAMB, \n" +
                        "B.TCNURE, B.TCTOTB, B.TCTFAC, B.TCNFAC, C.TCCORB, C.TCTIPB, \n" +
                        "TRIM(C.TCDERB) AS DETDESC,\n" +
                        "C.TCMORB AS DETVAL,C.TCTFAC,\n" +
                        "D.VOIDTR, D.VOTIRE, D.VOCODC, D.VOCODS, D.VOPERI, D.VOESTA, D.VOIDVO, D.VOIDRE, D.VONDEI AS SARNUM, \n" +
                        "D.VOTIPD, D.VOLDOC, D.VONDOC,\n" +
                        "E.REVACA AS NUMDEI\n" +
                        "FROM V4STCD.C1DOCTOS A \n" +
                        "INNER JOIN V4STCD.V1BILHED B ON (A.TCNFOL = B.TCNFOL AND A.CCNDOC = B.TCNURE)\n" +
                        "INNER JOIN V4STCD.V1BILDET C ON (A.TCNFOL = C.TCNFOL AND B.TCASEB = C.TCASEB \n" +
                        "AND B.TCMSEB = C.TCMSEB  AND B.TCCGRF = C.TCCGRF)\n" +
                        "INNER JOIN V4STCD.ARVOUCHE D ON (A.TCNFOL = D.TCNFOL AND B.TCASEB = D.TCASEB AND B.TCMSEB = D.TCMSEB AND B.TCCGRF = D.TCCGRF AND A.CCTIPD = D.VOTIPD)\n" +
                        "INNER JOIN V4STCD.ARRESPUE E ON (D.VOIDTR = E.REIDTR)\n" +
                        "WHERE \n" +
                        "D.VONDEI=?\n" +
                        "AND C.TCTIPB IN (' ', 'T', 'C')\n" +
                        "AND E.RECAMP=38";
        _coreSelectNoEBS = "SELECT A.TCNFOL, A.CCTIPD, A.CCLDOC, A.CCNDOC, \n" +
                        "CAST(trim(char(a.ccAÑDO))||'-' ||trim(char(a.CCMEDO))||'-' ||trim(char(A.ccdido)) AS DATE) AS FECEMI, \n" +
                        "CAST(trim(char(a.ccAÑVE)) || '-' ||trim(char(a.CCMEVE)) || '-' ||trim(char(A.ccdiVE)) AS DATE) AS FECVEN, \n" +
                        "(A.CCVDOC-B.TCIMCM) AS SUBTOTAL,\n" +
                        "B.TCIMCM AS ISV,\n" +
                        "A.CCVDOC AS TOTAL,\n" +
                        "A.CCCAEL AS TASCAMB, \n" +
                        "B.TCCGRF, B.TCASEB, B.TCMSEB, \n" +
                        "CAST(trim(char(B.TCABIL)) || '-' ||trim(char(B.TCMBIL)) || '-' ||trim(char(B.TCDBIL)) AS  DATE) AS FECBIL,\n" +
                        "B.TCNURE, B.TCTOTB, B.TCTFAC, B.TCNFAC, C.TCCORB, C.TCTIPB, \n" +
                        "TRIM(C.TCDERB) AS DETDESC,\n" +
                        "C.TCMORB AS DETVAL, C.TCTFAC, \n" +
                        "D.VOIDTR, D.VOTIRE, D.VOCODC, D.VOCODS, D.VOPERI, D.VOESTA, D.VOIDVO, D.VOIDRE, \n" +
                        "D.VONDEI AS SARNUM, \n" +
                        "D.VOTIPD, D.VOLDOC, D.VONDOC,\n" +
                        "F.REVACA AS NUMDEI\n" +
                        "FROM\n" +
                        "V4STCD.ARDOCNAV E \n" +
                        "INNER JOIN V4STCD.ARVOUC09 D ON (E.NUMDEI = D.VONDEI)\n" +
                        "INNER JOIN V4STCD.V1BILHED B ON (D.TCNFOL = B.TCNFOL AND\n" +
                        "D.TCASEB = B.TCASEB AND D.TCMSEB = B.TCMSEB AND D.TCCGRF = B.TCCGRF)\n" +
                        "INNER JOIN V4STCD.C1DOCTOS A ON (A.TCNFOL = B.TCNFOL AND A.CCNDOC = B.TCNURE)\n" +
                        "INNER JOIN V4STCD.V1BILDET C ON (A.TCNFOL = C.TCNFOL AND B.TCASEB = C.TCASEB AND B.TCMSEB = C.TCMSEB AND B.TCMSEB = C.TCMSEB AND B.TCCGRF = C.TCCGRF)\n" +
                        "INNER JOIN V4STCD.ARRESPUE F ON (D.VOIDTR = F.REIDTR)\n" +
                        "WHERE E.NUMDOC = ? AND E.NUMDEI <> ' ' AND C.TCTIPB IN (' ', 'T', 'C')\n" +
                        "AND F.RECAMP=38";
        
        _coreSelectFXX = "SELECT A.TCNFOL, A.CCTIPD, A.CCLDOC, A.CCNDOC,\n" +
                            "CAST(trim(char(a.ccAÑDO)) || '-' ||trim(char(a.CCMEDO)) || '-' ||trim(char(A.ccdido)) AS DATE) AS FECEMI,\n" +
                            "CAST(trim(char(a.ccAÑVE)) || '-' ||trim(char(a.CCMEVE)) || '-' ||trim(char(A.ccdiVE)) AS DATE) AS FECVEN,\n" +
                            "A.CCVDOC AS SUBTOTAL, ' ' AS TCCGRF, 0 AS TCASEB, 0 AS TCMSEB,\n" +
                            "CAST(trim(char(B.FCAÑFA)) || '-' ||trim(char(B.FCMEFA)) || '-' ||trim(char(B.FCDIFA)) AS DATE) AS FECBIL,\n" +
                            "A.CCIM1D AS ISV,\n" +
                            "A.CCCAEL AS TASCAMB,\n" +
                            "B.FCNFAC AS TCNURE, B.FCTOTF AS TCTOTB,\n" +
                            "B.FCTFAC AS TCTFAC, B.FCNFAC AS TCNFAC,\n" +
                            "C.FCCOFD AS TCCORB, ' ' AS TCTIPB,\n" +
                            "CASE\n" +
                            "WHEN C.FCCMOD <> ' '\n" +
                            "THEN 'EQU ' || TRIM(C.FCCMOD) || ' ' ||\n" +
                            "TRIM(C.FCESN)\n" +
                            "ELSE\n" +
                            "'SRV ' || DIGITS(C.FCCSER)\n" +
                            "END\n" +
                            "AS DETDESC,\n" +
                            "C.FCPRTD AS DETVAL, B.FCTFAC AS TCTFAC,\n" +
                            "D.VOIDTR, D.VOTIRE, D.VOCODC, D.VOCODS,\n" +
                            "D.VOPERI, D.VOESTA, D.VOIDVO, D.VOIDRE,D.VONDEI AS SARNUM,\n" +
                            "D.VOTIPD, D.VOLDOC, D.VONDOC,\n" +
                            "E.REVACA AS NUMDEI\n" +
                            "FROM V4STCD.C1DOCTOS A JOIN V4STCD.F1PRFHED B\n" +
                            "ON (A.TCNFOL = B.TCNFOL AND\n" +
                            "A.CCTIPD = B.FCTFAC AND\n" +
                            "A.CCLDOC = B.FCLFAC AND\n" +
                            "A.CCNDOC = B.FCNFAC)\n" +
                            "JOIN V4STCD.F1PRFDET C\n" +
                            "ON (B.FCTFAC = C.FCTFAC AND\n" +
                            "B.FCLFAC = C.FCLFAC AND\n" +
                            "B.FCNFAC = C.FCNFAC)\n" +
                            "JOIN V4STCD.ARVOUCHE D\n" +
                            "ON (C.FCTFAC = D.VOTIPD AND\n" +
                            "C.FCLFAC = D.VOLDOC AND\n" +
                            "C.FCNFAC = D.VONDOC AND\n" +
                            "A.TCNFOL = D.TCNFOL AND\n" +
                            "D.VOESTA = 2)\n" +
                            "JOIN V4STCD.ARRESPUE E ON (D.VOIDTR = E.REIDTR)\n" +
                            "WHERE A.CCTIPD = 'FS2' AND\n" +
                            "A.CCLDOC = ' ' AND\n" +
                            "A.CCNDOC = 14320219 AND\n" +
                            "AND E.RECAMP=38;\n" +
                            "UNION\n" +
                            "SELECT A.TCNFOL, A.CCTIPD, A.CCLDOC, A.CCNDOC,\n" +
                            "CAST(trim(char(a.ccAÑDO)) || '-' ||trim(char(a.CCMEDO)) || '-' ||trim(char(A.ccdido)) AS DATE) AS FECEMI,\n" +
                            "CAST(trim(char(a.ccAÑVE)) || '-' ||trim(char(a.CCMEVE)) || '-' ||trim(char(A.ccdiVE)) AS DATE) AS FECVEN,\n" +
                            "A.CCVDOC AS SUBTOTAL, B.TCCGRF, B.TCASEB, B.TCMSEB,\n" +
                            "CAST(trim(char(B.TCABIL)) || '-' ||trim(char(B.TCMBIL)) || '-' ||trim(char(B.TCDBIL)) AS DATE) AS FECBIL,\n" +
                            "A.CCIM1D AS ISV,\n" +
                            "A.CCCAEL AS TASCAMB,\n" +
                            "B.TCNURE, B.TCTOTB, B.TCTFAC, B.TCNFAC, C.TCCORB,\n" +
                            "C.TCTIPB, TRIM(C.TCDERB) AS DETDESC, C.TCMORB AS DETVAL, C.TCTFAC,\n" +
                            "D.VOIDTR, D.VOTIRE, D.VOCODC, D.VOCODS,\n" +
                            "D.VOPERI, D.VOESTA, D.VOIDVO, D.VOIDRE,\n" +
                            "D.VONDEI AS SARNUM, D.VOTIPD, D.VOLDOC, D.VONDOC,\n" +
                            "E.REVACA AS NUMDEI\n" +
                            "FROM V4STCD.C1DOCTOS A JOIN V4STCD.V1BILHED B\n" +
                            "ON (A.TCNFOL = B.TCNFOL AND\n" +
                            "A.CCNDOC = B.TCNURE)\n" +
                            "JOIN V4STCD.V1BILDET C\n" +
                            "ON (A.TCNFOL = C.TCNFOL AND\n" +
                            "B.TCASEB = C.TCASEB AND\n" +
                            "B.TCMSEB = C.TCMSEB AND\n" +
                            "B.TCMSEB = C.TCMSEB AND\n" +
                            "B.TCCGRF = C.TCCGRF)\n" +
                            "JOIN V4STCD.ARVOUCHE D\n" +
                            "ON (A.TCNFOL = D.TCNFOL AND\n" +
                            "B.TCASEB = D.TCASEB AND\n" +
                            "B.TCMSEB = D.TCMSEB AND\n" +
                            "B.TCCGRF = D.TCCGRF AND\n" +
                            "A.CCTIPD = D.VOTIPD)\n" +
                            "JOIN V4STCD.ARRESPUE E ON (D.VOIDTR = E.REIDTR)\n" +
                            "WHERE A.CCTIPD = 'FS2' AND\n" +
                            "A.CCLDOC = ' ' AND\n" +
                            "A.CCNDOC = 14320219 AND\n" +
                            "C.TCTIPB IN (' ', 'T', 'C')\n" +
                            "AND E.RECAMP=38";
    }

    @Override
    protected final ArrayList<DetailInvoiceResponseModel> fillList(ResultSet result) throws PersistenceException {
        ArrayList<DetailInvoiceResponseModel> lista = new ArrayList<DetailInvoiceResponseModel>();
        try {
            DetailInvoiceResponseModel detailInvoiceResponseModel = new DetailInvoiceResponseModel();
            detailInvoiceResponseModel.setItems(new ArrayList<DetailInvoiceItemsResponseModel>());
            int records = 0;
            while(result.next()){
                records++;
                DetailInvoiceItemsResponseModel detailInvoiceItemsResponseModel = new DetailInvoiceItemsResponseModel();
                detailInvoiceResponseModel.setCai(result.getString("NUMDEI").trim());
                detailInvoiceResponseModel.setCuenta("0");
                detailInvoiceResponseModel.setImpuesto(result.getString("ISV"));
                detailInvoiceResponseModel.setInvoiceDate(result.getString("FECBIL"));
                detailInvoiceResponseModel.setInvoiceId("0");
                detailInvoiceResponseModel.setInvoiceNo("0");
                detailInvoiceResponseModel.setPrevBalance("0");
                detailInvoiceResponseModel.setNroFactura(result.getString("SARNUM").trim());
                detailInvoiceResponseModel.setSubTotal(result.getString("CCVDOC"));
                detailInvoiceResponseModel.setTasaCambio(result.getString("TASCAMB"));
                detailInvoiceItemsResponseModel.setChgfeewotax(result.getString("DETVAL"));
                detailInvoiceItemsResponseModel.setChgfeewtax(result.getString("DETVAL"));
                detailInvoiceItemsResponseModel.setDesc(result.getString("DETDESC"));
                detailInvoiceResponseModel.getItems().add(detailInvoiceItemsResponseModel);
            }
            if(records > 0)
                lista.add(detailInvoiceResponseModel);
            
            return lista;
        } catch (SQLException e) {
            System.out.println("ERROR PARAMS ==> " + e.toString());
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    
    public final DetailInvoiceResponseModel getByInvoiceNoAS400(final String CCTIPD, final String CCLDOC,final String CCNDOC, final String TCNFOL) throws PersistenceException {
        List<DetailInvoiceResponseModel> list = executeSelectStatement(_coreSelect,CCTIPD,CCLDOC,CCNDOC,TCNFOL,CCTIPD,CCLDOC,CCNDOC,TCNFOL);
        if(list.size() > 0) return list.get(0);
        else return null;
    }
    
    public final DetailInvoiceResponseModel getByInvoiceNoAS400FXX(final String CCTIPD, final String CCLDOC,final String CCNDOC, final String TCNFOL) throws PersistenceException {
        List<DetailInvoiceResponseModel> list = executeSelectStatement(_coreSelectFXX);
        if(list.size() > 0) return list.get(0);
        else return null;
    }
    
    public final DetailInvoiceResponseModel getByInvoiceNoAS400ById(final String id) throws PersistenceException {
        List<DetailInvoiceResponseModel> list = executeSelectStatement(_coreSelectDei,id.trim());
        if(list.size() > 0) return list.get(0);
        else return null;
    }
    
    public final DetailInvoiceResponseModel getByInvoiceNoAS400ByNoEBS(final String id) throws PersistenceException {
        List<DetailInvoiceResponseModel> list = executeSelectStatement(_coreSelectNoEBS,id);
        if(list.size() > 0) return list.get(0);
        else return null;
    }
}

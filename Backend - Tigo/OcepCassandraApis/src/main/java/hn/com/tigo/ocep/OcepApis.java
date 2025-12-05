package hn.com.tigo.ocep;

import com.datastax.driver.core.ConsistencyLevel;
import com.datastax.driver.core.Row;
import hn.com.tigo.ocep.dto.DataGraficosDTO;
import hn.com.tigo.ocep.dto.GeneralResponse;
import hn.com.tigo.ocep.dto.LogProcessErrorDTO;
import hn.com.tigo.ocep.entity.LogErrorEventsEntity;
import hn.com.tigo.ocep.utils.ConnectionFactory;
import hn.com.tigo.ocep.utils.OcepConstantListener;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.CacheControl;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Path("ocep")
public class OcepApis {
    @Context
    private UriInfo context;

    private static final Logger LOGGER = LoggerFactory.getLogger(OcepApis.class);
    
    @GET
    @Path("/logProcessError/{agent}/{fechaIn}/{fechaFin}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getLogProcessError(@PathParam("agent") String agent,@PathParam("fechaIn") String fechaIn,@PathParam("fechaFin") String fechaFin) {
        final GeneralResponse generalResponse = new GeneralResponse();
        try {
            final LogErrorEventsEntity entity = new LogErrorEventsEntity(ConnectionFactory.getConnectionManager());
            Timestamp tsIn = Timestamp.valueOf(fechaIn);
            Timestamp tsFin = Timestamp.valueOf(fechaFin);
            final Object[] params = {agent,tsIn,tsFin};
            List<Row> rsList = entity.execute(ConnectionFactory.getInsertLogErrorEvents(), ConsistencyLevel.ONE,params);
            if(rsList.size()>0){
                ArrayList<LogProcessErrorDTO> listDto = new ArrayList<LogProcessErrorDTO>();
                HashMap<String, HashMap<String, String>> mType = new HashMap<String, HashMap<String, String>>();
                for (Row row : rsList){
                    if (!mType.containsKey(String.valueOf(row.getInt("type")))) {
                        HashMap<String, String> nHash = new HashMap<>();
                        nHash.put((String) row.getString("error"),"1");
                        mType.put((String) String.valueOf(row.getInt("type")),nHash);
                    } else {
                        HashMap<String, String> oldHash = mType.get((String) String.valueOf(row.getInt("type")));
                        if (!oldHash.containsKey(String.valueOf(row.getString("error")))) {
                            oldHash.put((String) row.getString("error"), "1");
                            mType.put(String.valueOf(row.getInt("type")), oldHash);
                        }else{
                            int countErrors = Integer.valueOf(oldHash.get((String) row.getString("error")));
                            oldHash.put((String) row.getString("error"), String.valueOf(countErrors+1));
                            mType.put(String.valueOf(row.getInt("type")), oldHash);
                        }
                    }
                    LogProcessErrorDTO dto= new LogProcessErrorDTO();
                    dto.setId(row.getUUID("id").toString());
                    dto.setAgent(row.getString("agent"));
                    dto.setCreated(row.getTimestamp("created").toString());
                    dto.setError(row.getString("error"));
                    dto.setIdTransaccion(row.getString("transactionid"));
                    dto.setType(row.getInt("type"));
                    listDto.add(dto);
                }
                ArrayList<DataGraficosDTO> dataGraficos = new ArrayList<DataGraficosDTO>();
 		for (Entry<String, HashMap<String, String>> entry : mType.entrySet()) {
                    DataGraficosDTO dto= new DataGraficosDTO();
                    dto.setTypeError(entry.getKey());
                    int numElement=entry.getValue().size();
                    String[][] arrayElem = new String [numElement][2];
                    int i=0;
                    for (Entry<String, String> entry2 : entry.getValue().entrySet()) {
                        arrayElem[i][0]=entry2.getKey();
                        arrayElem[i][1]=entry2.getValue();
                        i++;
                    }
                    dto.setArreglo(arrayElem);
                    dataGraficos.add(dto);
                }
                generalResponse.setCode(OcepConstantListener.CODE_EXITO);
                generalResponse.setDescription(OcepConstantListener.MESSAGE_SUCESS);
                generalResponse.setDataGraficos(dataGraficos);
                generalResponse.setLogProcessErrors(listDto);
            }else{
                generalResponse.setCode(OcepConstantListener.CODE_NO_DATA);
                generalResponse.setDescription(OcepConstantListener.MESSAGE_NO_DATA);
            }
            return Response.ok(generalResponse).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).build();
        } catch (Exception e) {
            generalResponse.setCode(OcepConstantListener.CODE_ERROR);
            generalResponse.setDescription(e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).cacheControl(new CacheControl()).type(MediaType.APPLICATION_JSON).entity(generalResponse).build();
        }
    }
}

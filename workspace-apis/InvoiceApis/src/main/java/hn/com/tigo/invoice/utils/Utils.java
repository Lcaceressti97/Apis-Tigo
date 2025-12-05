package hn.com.tigo.invoice.utils;
import hn.com.tigo.invoice.dto.ReExclusionMassiveFileDTO;
import hn.com.tigo.invoice.dto.ReProcessFileNotifyDTO;
import java.util.List;

/**
 * Class Utils. This class we help validate
 *
 * @author Bass
 * @since 16/8/2023
 */
public class Utils {

    /**
     * Este método nos ayuda a agregar el corelativo al fileName
     *
     * @param fileName string
     * @param listDTO
     * @return String || null
     */
    public static String insertNumberFileName(String fileName, final List<ReProcessFileNotifyDTO> listDTO) {
        String newFileName = "";
        int corelativo = 0;
        
        /**
         * Validamos si existe el fileName, si existe se modifica el número que
         * tendrá el campo fileName, si no existe se agrega el "_001" indicando
         * que es un nuevo registro
         *
         */
        if (listDTO.isEmpty()) {
            newFileName = fileName + "_001";
        } else {

            // Obtenemos el objeto y el fileName
            ReProcessFileNotifyDTO reProcessDTO = listDTO.get(0);

            String strFileName = reProcessDTO.getFileName();

            // Dividimos el valor del fileName en dos para controlar la posición
            String[] numberCor = strFileName.split("_");
            String strNumberFile = numberCor[1];

            // Convertimos el número a un entero y aumentamos su valor
            corelativo = Integer.parseInt(numberCor[1]);
            corelativo += 1;

            // Validamos si contiene cero en la primera posición o si contiene cero en la primera y segunda posición
            if (strNumberFile.charAt(0) == '0' && strNumberFile.charAt(1) == '0') {

                // Validamos si el último digito es 9
                if (strNumberFile.charAt(2) == '9') {
                    newFileName = "_0" + String.valueOf(corelativo);
                } else {
                    newFileName = "_00" + String.valueOf(corelativo);
                }

            } else if (strNumberFile.charAt(0) == '0') {

                if (strNumberFile.charAt(2) == '9' && strNumberFile.charAt(1) == '9') {
                    newFileName = "_" + String.valueOf(corelativo);
                } else {
                    newFileName = "_0" + String.valueOf(corelativo);
                }

            } else {
                if (corelativo >= 1000) {
                    return null;
                }

                newFileName = "_" + String.valueOf(corelativo);
            }

            // Asignamos el nuevo valor del fileName
            fileName += newFileName;
        }

        //
        if (listDTO.isEmpty()) {
            fileName = newFileName;
        } 

        return fileName;
    }

    
    /**
     * Este método nos ayuda a agregar el corelativo al fileName
     *
     * @param fileName string
     * @param listDTO
     * @return String || null
     */
    public static String insertNumberFileNameReExclusionMassFile(String fileName, final List<ReExclusionMassiveFileDTO> listDTO) {
        String newFileName = "";
        int corelativo = 0;
        
        /**
         * Validamos si existe el fileName, si existe se modifica el número que
         * tendrá el campo fileName, si no existe se agrega el "_001" indicando
         * que es un nuevo registro
         *
         */
        if (listDTO.isEmpty()) {
            newFileName = fileName + "_001";
        } else {

            // Obtenemos el objeto y el fileName
            ReExclusionMassiveFileDTO reProcessDTO = listDTO.get(0);

            String strFileName = reProcessDTO.getFileName();

            // Dividimos el valor del fileName en dos para controlar la posición
            String[] numberCor = strFileName.split("_");
            String strNumberFile = numberCor[1];

            // Convertimos el número a un entero y aumentamos su valor
            corelativo = Integer.parseInt(numberCor[1]);
            corelativo += 1;

            // Validamos si contiene cero en la primera posición o si contiene cero en la primera y segunda posición
            if (strNumberFile.charAt(0) == '0' && strNumberFile.charAt(1) == '0') {

                // Validamos si el último digito es 9
                if (strNumberFile.charAt(2) == '9') {
                    newFileName = "_0" + String.valueOf(corelativo);
                } else {
                    newFileName = "_00" + String.valueOf(corelativo);
                }

            } else if (strNumberFile.charAt(0) == '0') {

                if (strNumberFile.charAt(2) == '9' && strNumberFile.charAt(1) == '9') {
                    newFileName = "_" + String.valueOf(corelativo);
                } else {
                    newFileName = "_0" + String.valueOf(corelativo);
                }

            } else {
                if (corelativo >= 1000) {
                    return null;
                }

                newFileName = "_" + String.valueOf(corelativo);
            }

            // Asignamos el nuevo valor del fileName
            fileName += newFileName;
        }

        //
        if (listDTO.isEmpty()) {
            fileName = newFileName;
        } 

        return fileName;
    }

    
}

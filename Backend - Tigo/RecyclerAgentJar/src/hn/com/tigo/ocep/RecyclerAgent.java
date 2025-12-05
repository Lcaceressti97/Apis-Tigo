
package hn.com.tigo.ocep;

/**
 *
 * @author Kerim Fortin
 */
public class RecyclerAgent {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        RecyclerThread processor = null;
        for (int i = 1; i <= 6; i++) {
          String queueRQ="";
          String queueCf="";
          String queue="";
          switch (i) {
                case 1:
                  // HPD
                  queueRQ="jms/HpdRQ";
                  queueCf="jms/HpdTCF";
                  queue="jms/HpdDQ";
                  break;
                case 2:
                  // ACCOUNT_CBS
                  queueRQ="jms/AccountCBSRQ";
                  queueCf="jms/AccountCBSTCF";
                  queue="jms/AccountCBSDQ";
                  break;
                case 3:
                  // ACTIVOS
                  queueRQ="jms/CbsRQ";
                  queueCf="jms/CbsTCF";
                  queue="jms/CbsDQ";
                  break;
                case 4:
                  // CUENTA_CLIENTE
                  queueRQ="jms/ASCCRQ";
                  queueCf="jms/ASCCTCF";
                  queue="jms/ASCCDQ";
                  break;
                case 5:
                  // CUENTA_FACTURACION
                  queueRQ="jms/ASCFRQ";
                  queueCf="jms/ASCFTCF";
                  queue="jms/ASCFDQ";
                  break;
                case 6:
                  // CUENTA_SERVICIO
                  queueRQ="jms/ASCSRQ";
                  queueCf="jms/ASCSTCF";
                  queue="jms/ASCSDQ";
                  break;
            }
          processor = new RecyclerThread(i,queueCf,queue,queueRQ);
          processor.start();
        }
    }
    
}


package hn.com.tigo.pcc;

/**
 *
 * @author Kerim Fortin
 */
public class PccProxyMain20 {
 public static void main(String[] args) {
    System.out.println("Starting TriggerServer Proxy between CBS - TriggerServer classic...");
    PccTriggerProcessorThread processor = null;
    for (int i = 0; i < 10; i++) {
      processor = new PccTriggerProcessorThread();
      processor.start();
    } 
    System.out.println("TriggerServer Proxy started." + processor.getName());
  }
}

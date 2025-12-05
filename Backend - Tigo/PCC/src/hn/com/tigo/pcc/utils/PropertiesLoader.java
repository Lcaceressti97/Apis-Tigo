
package hn.com.tigo.pcc.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PropertiesLoader {
    Logger LOGGER = Logger.getLogger("PropertiesLoader");
  
  private static final String CONF_SERVICE_PROPERTIES = "/JAR/PCC/TriggerServiceProxy.properties";
  
  private static PropertiesLoader instance;
  
  private static Properties properties = new Properties();
  
  public PropertiesLoader() {
    load();
  }
  
  public static PropertiesLoader getInstance() {
    if (instance == null)
      createNewInstance(); 
    return instance;
  }
  
  private static void createNewInstance() {
    synchronized (PropertiesLoader.class) {
      if (instance == null)
        instance = new PropertiesLoader(); 
    } 
  }
  
  public Properties load() {
    InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream("/JAR/PCC/TriggerServiceProxy.properties");
    if (in == null) {
      FileInputStream input = null;
      try {
        input = new FileInputStream("/JAR/PCC/TriggerServiceProxy.properties");
        properties.load(input);
      } catch (FileNotFoundException e) {
        System.out.println(e.getMessage());
        e.printStackTrace();
        this.LOGGER.log(Level.SEVERE, "error cargando archivo de propiedades FileNotFoundException" + e.getMessage(), e);
      } catch (IOException e) {
        this.LOGGER.log(Level.SEVERE, "error cargando archivo de propiedades IOException" + e.getMessage(), e);
      } finally {
        closeInput(input);
      } 
    } else {
      try {
        properties.load(in);
      } catch (IOException e) {
        this.LOGGER.log(Level.SEVERE, "error cargando archivo de propiedades IOException" + e.getMessage(), e);
      } 
    } 
    return properties;
  }
  
  public void closeInput(FileInputStream input) {
    if (input != null)
      try {
        input.close();
      } catch (IOException e) {
        this.LOGGER.log(Level.SEVERE, "error cerrando archivo de propiedades IOException" + e.getMessage(), e);
      }  
  }
  
  public String getProperty(String prop) {
    String value = "";
    value = properties.getProperty(prop);
    if (value == null)
      this.LOGGER.log(Level.SEVERE, "ERROR propiedad NULA " + prop); 
    return value;
  }
}

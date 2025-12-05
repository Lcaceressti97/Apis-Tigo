/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.security.util;

import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Date;
import javax.ejb.Singleton;


@Singleton
public class MiSingleton implements MiSingletonLocal {
Gson g = new Gson(); 
private int numero;
ArrayList<modelToken> usersToken = new ArrayList();
 
public MiSingleton() {
 
}

@Override
public void ingresarToken(final String uuid,final String user,final Date created){
   boolean existe = false;
    ArrayList<modelToken> cpUsersToken = usersToken;
    modelToken userToken = new modelToken();
    userToken.setUuid(uuid);
    userToken.setUsuario(user);
    userToken.setFechaCreacion(created);
    usersToken.add(userToken);
}

@Override
public String verUserTokens() {
    return g.toJson(usersToken);
}

@Override
public boolean buscarUser(final String user){
    boolean existe = false;
    ArrayList<modelToken> cpUsersToken = usersToken;
    for (modelToken token : cpUsersToken) {
        if(token.getUsuario().equals(user)){
          existe=true;
          break;
        }
    }
    return existe;
    
}

@Override
public long validarToken(final String uuid){
    boolean tokenValido = false;
    ArrayList<modelToken> cpUsersToken = usersToken;
    long dif = 0;
    for (modelToken token : cpUsersToken) {
        if(token.getUuid().equals(uuid)){
          Date fechaActual = new Date();  
          dif = Math.abs(token.getFechaCreacion().getTime() - fechaActual.getTime());
          dif = dif / (60 * 1000) + 1;
        }
    }
    return dif;
}

@Override
public void updateToken(final String uuid,final String user,final Date created){
    boolean tokenValido = false;
    ArrayList<modelToken> cpUsersToken = usersToken;
    for (modelToken token : cpUsersToken) {
        if(token.getUsuario().equals(user)){
           token.setUuid(uuid);
           token.setFechaCreacion(created);
           break;
        }
    }
}

@Override
public void limpiarTokens(){
    long dif = 0;
    ArrayList<modelToken> cpUsersToken = usersToken;
    Date fechaActual = new Date(); 
    int i=0;
    for (modelToken token : cpUsersToken) {
        dif = Math.abs(token.getFechaCreacion().getTime() - fechaActual.getTime());
        dif = dif / (60 * 1000);
        if(dif>15){
           usersToken.remove(i);
        }
        i++;
    }
}

}
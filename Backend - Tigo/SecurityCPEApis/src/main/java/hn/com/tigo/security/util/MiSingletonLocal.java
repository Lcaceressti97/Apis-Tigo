/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.security.util;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import javax.ejb.Local;

@Local
public interface MiSingletonLocal {
    public void ingresarToken(final String uuid,final String user,final Date created);
    public String verUserTokens();
    public boolean buscarUser(final String user);
    public long validarToken(final String uuid);
    public void updateToken(final String uuid,final String user,final Date created);
    public void limpiarTokens();
    /*public void incrementar();
    public void ingresarToken();
    public int getNumero();*/
}

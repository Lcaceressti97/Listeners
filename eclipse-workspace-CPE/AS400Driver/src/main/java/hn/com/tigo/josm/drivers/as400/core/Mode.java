/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package hn.com.tigo.josm.drivers.as400.core;

/**
 *
 * @author Admin
 */
public enum Mode {
    READ("read"),
    WRITE("write");
    
    private Mode(String value) {
    }

    public static Mode parse(String s) {
        s = s.trim().toUpperCase();
        if (s.toLowerCase().equals(READ.toString().toLowerCase())) {
            return READ;
        } else if (s.toLowerCase().equals(WRITE.toString().toLowerCase())) {
            return WRITE;
        } else{
            return WRITE;
        }
    }
}

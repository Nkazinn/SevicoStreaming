package Validacao;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Duwann
 */
public class ValidadorID {
    
    public static boolean validarID(String id) {
    if (id == null || id.isEmpty()) return false;
    try {
        Integer.parseInt(id);
        return true;
    } catch (NumberFormatException e) {
        return false;
    }
  }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Validacao;

/**
 *
 * @author Duwann
 */
public class ValidadorAvaliacao {
    
    public static boolean validarNota(String nota) {
        return nota != null && !nota.isEmpty() && nota.matches("[1-5]");
    }
    
}

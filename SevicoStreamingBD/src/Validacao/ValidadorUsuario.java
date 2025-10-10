/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Validacao;

/**
 *
 * @author Duwann
 */
public class ValidadorUsuario {
    
    public static boolean validarNome(String nome) {
        return nome != null && !nome.isEmpty() && nome.matches("[a-zA-Z0-9_]+");
    }

    public static boolean validarEmail(String email) {
        return email != null && !email.isEmpty() && email.matches("^[\\w.-]+@[a-zA-Z\\d.-]+\\.[a-zA-Z]{2,}$");
    }

    public static boolean validarSenha(String senha) {
        return senha != null && senha.length() >= 4;
    }

    public static boolean confirmarSenha(String senha, String confirmar) {
        return senha.equals(confirmar);
    }
    
}

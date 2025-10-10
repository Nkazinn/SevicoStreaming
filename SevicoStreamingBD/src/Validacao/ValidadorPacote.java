/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Validacao;

/**
 *
 * @author Duwann
 */
public class ValidadorPacote {
    
    public static boolean validarNumero(String numero) {
        return numero.matches("\\d{1,19}");
    }

    public static boolean validarCodigo(String codigo) {
        return codigo.matches("\\d{3,4}");
    }

    public static boolean validarValidade(String validade) {
        if (!validade.matches("[0-9]{2}/[0-9]{4}")) return false;
        String[] partes = validade.split("/");
        int mes = Integer.parseInt(partes[0]);
        return mes >= 1 && mes <= 12;
    }

    public static boolean validarCPF(String cpf) {
        return cpf.matches("\\d{11}|\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}");
    }

    public static boolean validarTelefone(String telefone) {
        return telefone.matches("\\+55\\s?\\d{2}\\s?\\d{5}-\\d{4}");
    }

    public static boolean validarDataNascimento(String data) {
        return data.matches("\\d{2}/\\d{2}/\\d{4}");
    }
}

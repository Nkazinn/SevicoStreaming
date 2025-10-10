/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Validacao;

/**
 *
 * @author Duwann
 */
public class ValidadorSerie {
    
    public static boolean validarCampos(String nome, String episodios, String data, String autor, String descricao) {
        if (nome.isEmpty() || episodios.isEmpty() || data.isEmpty() || autor.isEmpty() || descricao.isEmpty())
            return false;
        return true;
    }

    public static boolean validarEpisodios(String episodios) {
        try {
            Integer.parseInt(episodios);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean validarData(String data) {
        return data.matches("[0-9]{2}/[0-9]{2}/[0-9]{4}");
    }

    public static boolean validarAutor(String autor) {
        return !autor.matches(".*\\d.*");
    }
    
}

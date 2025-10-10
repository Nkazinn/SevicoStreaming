    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Dao.SugestaoDao;
import br.com.senac.servicostreaming.model.Sugestao;
import java.util.List;

/**
 *
 * @author Duwann
 */
public class SugestaoService {
    
    private SugestaoDao sugestaoDao = new SugestaoDao();

    public boolean enviarSugestao(int usuarioId, String nomeUsuario, String descricao) {
        // Validação da descrição
        if (descricao == null || descricao.trim().isEmpty()) {
            return false;
        }
        // Chamando o DAO e verificando se o insert foi bem-sucedido
        int status = sugestaoDao.addSugestao(usuarioId, nomeUsuario, descricao);
        return status > 0; // true se inseriu, false se falhou
    }

    public List<Sugestao> listarSugestoes() {
        return sugestaoDao.getSugestoes();
    }

    public void desconectar() {
        sugestaoDao.desconectar();
    }
    
}

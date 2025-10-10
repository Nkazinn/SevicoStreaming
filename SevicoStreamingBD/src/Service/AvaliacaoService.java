/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Dao.AvaliarDao;
import br.com.senac.servicostreaming.model.Avaliacaom;
import br.com.senac.servicostreaming.model.Conteudo;

/**
 *
 * @author Duwann
 */
public class AvaliacaoService {
    
    private AvaliarDao avaliarDao ;
    
    public AvaliacaoService() {
        this.avaliarDao = new AvaliarDao();
    }

    public Conteudo buscarConteudoPorId(int id) {
        return avaliarDao.getConteudoId(id);
    }

    public void salvarAvaliacao(Avaliacaom avaliacao) {
        avaliarDao.atualizar(avaliacao);
    }
    
        public void desconectar() {
        avaliarDao.desconectar();
    }
    
}

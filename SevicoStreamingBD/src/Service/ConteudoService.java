/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Dao.CadastrarDao;
import br.com.senac.servicostreaming.model.Conteudo;
import java.util.List;

/**
 *
 * @author Duwann
 */
public class ConteudoService {
    
    private CadastrarDao cadastrarDao;

    public ConteudoService() {
        this.cadastrarDao = new CadastrarDao();
    }

    public List<Conteudo> listarConteudos(String titulo) {
        return cadastrarDao.getConteudos(titulo);
    }
    
    public int cadastrarConteudo(Conteudo conteudo) {
        return cadastrarDao.salvar(conteudo);
    } 

    public void desconectar() {
        cadastrarDao.desconectar();
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Dao.CartaoDao;
import Dao.PacoteDao;
import Dao.UserDao;
import br.com.senac.servicostreaming.model.Cartao;
import br.com.senac.servicostreaming.model.PacoteM;
import br.com.senac.servicostreaming.model.Usuario;

/**
 *
 * @author Duwann
 */
public class PacoteService {
    
    private final PacoteDao pacoteDao = new PacoteDao();
    private final UserDao userDao = new UserDao();
    private final CartaoDao cartaoDao = new CartaoDao();

    public boolean comprarPacote(Usuario usuario, String nomePacote, Cartao cartao) {
        try {
            // Buscar pacote
            PacoteM pacote = pacoteDao.buscarPacotePorNome(nomePacote);
            if (pacote == null) {
                return false; // Pacote inexistente
            }

            // Buscar usuário
            Usuario usuarioRecuperado = userDao.buscarPorId(usuario.getId());
            if (usuarioRecuperado == null) {
                return false; // Usuário não existe
            }

            // Atualizar dados do usuário
            usuarioRecuperado.setPossuiPacote("Sim");
            usuarioRecuperado.setPacote(pacote);

            // Vincular cartão ao usuário
            cartao.setUsuario(usuarioRecuperado);

            // Salvar no banco
            int statusCartao = cartaoDao.addCartao(cartao);
            boolean statusUsuario = userDao.atualizar(pacote, usuarioRecuperado);

            return statusCartao == 1 && statusUsuario;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            userDao.desconectar();
        }
    }
    
     /**
     * Calcula o valor final do pacote conforme a forma de pagamento.
     * Se for crédito, o preço aumenta 10%. Caso contrário, permanece igual.
     */
    public double calcularValorFinal(PacoteM pacote, String formaPagamento) {
        if (pacote == null || formaPagamento == null) {
            throw new IllegalArgumentException("Pacote e forma de pagamento não podem ser nulos");
        }

        double valorBase = pacote.getValor();
        if (formaPagamento.equalsIgnoreCase("Crédito")) {
            return valorBase * 1.10; // aumento de 10%
        }
        return valorBase;
    }
    
}

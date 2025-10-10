/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Dao.UserDao;
import Persistence.Criptografia;
import Validacao.ValidadorUsuario;
import br.com.senac.servicostreaming.model.Usuario;
import javax.swing.JOptionPane;

/**
 *
 * @author Duwann
 */
public class UsuarioService {
    
   private UserDao userDao = new UserDao();

    public String cadastrarUsuario(Usuario user, String confirmarSenha) {
        if (!ValidadorUsuario.validarNome(user.getNome())) 
            return "Nome de usuário inválido! Apenas letras, números e _ são permitidos.";

        if (!ValidadorUsuario.validarEmail(user.getEmail())) 
            return "Email inválido! Use um formato válido (exemplo@dominio.com).";

        if (!ValidadorUsuario.validarSenha(user.getSenha())) 
            return "Senha inválida! Deve ter no mínimo 4 caracteres.";

        if (!ValidadorUsuario.confirmarSenha(user.getSenha(), confirmarSenha)) 
            return "As senhas não coincidem!";

        user.setSenha(Criptografia.getSHA(user.getSenha()));

        if (userDao.cadastrar(user) > 0) {
            return "SUCESSO";
        } else {
            return "Erro ao cadastrar usuário no banco de dados.";
        }
    }

    public Usuario login(String email, String senha) {
        String senhaCriptografada = Criptografia.getSHA(senha);
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setSenha(senhaCriptografada);

        return userDao.validar(usuario); // Retorna o usuário se login correto ou null se inválido
    }

    public void desconectar() {
        userDao.desconectar();
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import Service.PacoteService;
import br.com.senac.servicostreaming.model.PacoteM;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
/**
 *
 * @author Duwann
 */
public class PacoteServiceTest {
    
    
    private PacoteService pacoteService;
    private PacoteM pacoteBase;

    @Before
    public void setUp() {
        pacoteService = new PacoteService();
        pacoteBase = new PacoteM();
        pacoteBase.setValor(100.0); // valor base do pacote
    }

    @Test
    public void deveAumentarPrecoEm10PorCentoQuandoCredito() {
        double resultado = pacoteService.calcularValorFinal(pacoteBase, "Crédito");
        assertEquals(110.0, resultado, 0.01);
    }

    @Test
    public void deveManterPrecoQuandoDebito() {
        double resultado = pacoteService.calcularValorFinal(pacoteBase, "Débito");
        assertEquals(100.0, resultado, 0.01);
    }

    @Test(expected = IllegalArgumentException.class)
    public void deveLancarExcecaoSePacoteForNulo() {
        pacoteService.calcularValorFinal(null, "Crédito");
    }

    @Test(expected = IllegalArgumentException.class)
    public void deveLancarExcecaoSeFormaPagamentoForNula() {
        pacoteService.calcularValorFinal(pacoteBase, null);
    }
}

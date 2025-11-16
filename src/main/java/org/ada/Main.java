package org.ada;


import org.junit.Assert;
import org.junit.Test;

import static org.junit.Assert.assertThrows;

public class Main {
    /**
     * Um carro tem os seguintes atributos:
     * <p>
     * - cor
     * <p>
     * - marca
     * <p>
     * - ligado
     * <p>
     * - velocidadeAtual
     * <p>
     * - velocidadeMaxima
     * <p>
     * <p>
     * <p>
     * Enquanto o carro estiver desligado deve ser capaz de:
     * <p>
     * - Ligar
     * <p>
     * - Motrar estado atual (toString())
     * <p>
     * <p>
     * <p>
     * Enquanto o carro estiver ligado deve ser capaz de:
     * <p>
     * - Desligar
     * <p>
     * - Acelerar
     * <p>
     * - Frear
     * <p>
     * - Motrar estado atual (toString())
     * <p>
     * <p>
     * <p>
     * Regras:
     * <p>
     * - Só podemos desligar o carro quando ele parar (velocidadeAtual = 0)
     * <p>
     * - Não existe velocidade negativa
     * <p>
     * - Um carro tem por padrão velocidade máx = 100
     * <p>
     * - O carro não pode passar de sua velocidade máxima
     */
    public static void main(String[] args) throws Exception {
        // Gherkin

        // Given (Dado) - When (Quando) - Then (Entao)

        System.out.println("Teste 1 - Deve Ligar um carro corretamente");

        // Given

        Carro carroT1 = new Carro();


        // When

        carroT1.ligar();


        // Entao

        System.out.println(carroT1.getLigado());


        System.out.println("-----------------");


        // Gherkin

        // Given (Dado) - When (Quando) - Then (Entao)

        System.out.println("Teste 2 - Deve acelerar um carro corretamente");

        // Given

        Carro carroT2 = new Carro();

        carroT2.ligar();


        // When

        carroT2.acelerar();


        // Then

        System.out.println(carroT2.getVelocidadeAtual() > 0);


        System.out.println("-----------------");


        // Gherkin

        // Given (Dado) - When (Quando) - Then (Entao)

        System.out.println("Teste 3 - Deve iniciar com o carro desligado");

        // Given

        Carro carroT3 = new Carro();


        // When

        // Then

        System.out.println(carroT3.getLigado() == false);


        System.out.println("-----------------");
        System.out.println("Teste 4 - Não deve permitir velocidade negativa");

        // Given

        Carro carroT4 = new Carro();

        // When
        carroT4.ligar();
        carroT4.frear();

        // Then
        System.out.println(carroT4.getVelocidadeAtual() == 0);


        System.out.println("-----------------");
        System.out.println("Teste 5 - Deve Desligar um carro corretamente");

        // Given

        Carro carroT6 = new Carro();
        carroT6.ligar();

        // When
//        carroT6.desligar();

        // Then
        System.out.println(carroT6.getLigado() == false);

        System.out.println("-----------------");
        System.out.println("Teste 6 - Não deve passar de velocidade máxima");

        // Given

        Carro carroT5 = new Carro();

        // When
        carroT5.ligar();
        carroT5.acelerar();
        carroT5.acelerar();
        carroT5.acelerar();

        // Then
        System.out.println(carroT5.getVelocidadeAtual() <= carroT5.getVelocidadeMaxima());
    }

    @Test
    public void verificarAsserts() {
        // Gherkin

        // Given (Dado) - When (Quando) - Then (Então)

        // Given

        Carro carroT1 = new Carro();
        Carro carroT2 = new Carro();
        Carro carroT3 = carroT1;


        // When

        carroT1.ligar();
        carroT2.desligar();


        // Then

        // assertTrue
        Assert.assertTrue(carroT1.getLigado());

        // assertFalse
        Assert.assertFalse(carroT2.getLigado());

        // assertEqual
        Assert.assertEquals(carroT1.getVelocidadeAtual() == 0, carroT1.getLigado());

        // assertNull
        Assert.assertNotNull(carroT1);

        // assertNotNull
        Assert.assertNotNull(carroT1);

        // assertSame
        Assert.assertSame(carroT1, carroT3);

        // assertNotSame
        Assert.assertNotSame(carroT1, carroT2);

    }

    @Test
    public void deveLancarExcecaoAoAcelerarAcimaDaVelocidadeMaxima() {

        Carro carroT1 = new Carro();
        carroT1.ligar();

        assertThrows(Exception.class, () -> {
            carroT1.acelerar();
            carroT1.acelerar();
            carroT1.acelerar(); // Deveria lançar a exceção aqui!
        });

//        Captura a exceção retornada pelo assertThrows
        Exception excecao = assertThrows(Exception.class, carroT1::acelerar);

//         Verificar a mensagem da exceção é a esperada.
        Assert.assertEquals("Velocidade máxima atingida!", excecao.getMessage());
    }
}

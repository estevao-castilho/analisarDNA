package com.estevao.analisardna;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


public class AnalisarDnaTest {

    @BeforeAll
    public static void setUpClass() {
        // Executa uma vez antes de todos os testes
    }

    @AfterAll
    public static void tearDownClass() {
        // Executa uma vez depois de todos os testes
    }

    @BeforeEach
    public void setUp() {
        // Executa antes de cada teste
    }

    @AfterEach
    public void tearDown() {
        // Executa depois de cada teste
    }

    @Test
    @DisplayName("Deve contar nucleotídeos em uma sequência simples")
    public void testSequenciaSimples() {
        // A=2, C=1, G=1, T=2, Erros=0
        String dna = "AACGTT";
        int[] esperado = {2, 1, 1, 2, 0};
        int[] resultado = AnalisarDna.calculoDeNucleotideos(dna);
        assertArrayEquals(esperado, resultado);
    }

    @Test
    @DisplayName("Deve lidar com sequências em letras minúsculas")
    public void testSequenciaComMinusculas() {
        // A=1, C=1, G=1, T=1, Erros=0
        String dna = "acgt";
        int[] esperado = {1, 1, 1, 1, 0};
        int[] resultado = AnalisarDna.calculoDeNucleotideos(dna);
        assertArrayEquals(esperado, resultado);
    }

    @Test
    @DisplayName("Deve contar caracteres inválidos como erros")
    public void testSequenciaComErro() {
        // X é inválido → vai para Erros
        // A=1, C=0, G=0, T=0, Erros=1
        String dna = "AX";
        int[] esperado = {1, 0, 0, 0, 1};
        int[] resultado = AnalisarDna.calculoDeNucleotideos(dna);
        assertArrayEquals(esperado, resultado);
    }

    @Test
    @DisplayName("Deve retornar zero para uma sequência vazia")
    public void testSequenciaVazia() {
        // Nenhuma letra → tudo zero
        String dna = "";
        int[] esperado = {0, 0, 0, 0, 0};
        int[] resultado = AnalisarDna.calculoDeNucleotideos(dna);
        assertArrayEquals(esperado, resultado);
    }
    @Test
    @DisplayName("Deve contar todos os caracteres como erros em uma sequência inválida")
    public void testSequenciaApenasComErros() {
        // Sequência contém apenas caracteres que não são A, C, G ou T
        String dna = "B123_Z";
        int[] esperado = {0, 0, 0, 0, 6};
        int[] resultado = AnalisarDna.calculoDeNucleotideos(dna);
        assertArrayEquals(esperado, resultado);
    }
}
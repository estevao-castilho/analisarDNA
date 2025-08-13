/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.estevao.analisardna;

/**
 *
 * @author Estevão Castilho Soares Aquino 
 */
import java.util.Scanner;

public class AnalisarDna {
    
    // Método que recebe uma sequência de DNA e conta quantas vezes cada nucleotídeo aparece
    // Retorna um array de inteiros onde:
    // posição 0 → quantidade de 'A'
    // posição 1 → quantidade de 'C'
    // posição 2 → quantidade de 'G'
    // posição 3 → quantidade de 'T'
    // posição 4 → quantidade de caracteres inválidos (erros)
    public static int[] calculoDeNucleotideos(String sequenciaDna) {
        int[] contagem = new int[5]; // Array para armazenar a contagem de cada nucleotídeo + erros

        // Percorre cada caractere da sequência de DNA
        for (int i = 0; i < sequenciaDna.length(); i++) {
            // Converte o caractere para maiúsculo para evitar problemas com letras minúsculas
            char c = Character.toUpperCase(sequenciaDna.charAt(i));
            
            // Verifica qual nucleotídeo é e incrementa o contador correto
            switch (c) {
                case 'A': contagem[0]++; break; // Incrementa contador de 'A'
                case 'C': contagem[1]++; break; // Incrementa contador de 'C'
                case 'G': contagem[2]++; break; // Incrementa contador de 'G'
                case 'T': contagem[3]++; break; // Incrementa contador de 'T'
                default: contagem[4]++; break;  // Qualquer outro caractere conta como erro
            }
        }
        return contagem; // Retorna o array com as contagens
    }
   
    public static void main(String[] args) {
        // Usando try-with-resources para fechar o Scanner automaticamente
        try (Scanner scanner = new Scanner(System.in)) {
            // Solicita ao usuário a sequência de DNA
            System.out.print("Digite a sequência de DNA: ");
            String dna = scanner.nextLine();
            
            // Chama o método para calcular os nucleotídeos e armazena o resultado
            int[] resultado = calculoDeNucleotideos(dna);
            
            // Exibe o resultado da contagem
            System.out.println("Resultados:");
            System.out.println("A: " + resultado[0]);
            System.out.println("C: " + resultado[1]);
            System.out.println("G: " + resultado[2]);
            System.out.println("T: " + resultado[3]);
            System.out.println("Erros: " + resultado[4]);
        }
    }
}

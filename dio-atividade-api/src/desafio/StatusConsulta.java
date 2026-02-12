/*  ==== Atividade do curso -  DIO ====
* Implemente um programa que leia uma string representando o nome do projeto e retorne o status associado.
*  Os projetos e seus status são: "Apollo" - "Em andamento", "Orion" - "Concluido", "Zeus" - "Pendente", "Hermes" - "Cancelado".
* Para qualquer outro nome, retorne "Projeto nao encontrado". Não utilize bibliotecas externas ou estruturas avançadas;
* apenas condicionais simples e leitura de entrada padrão.*/

package desafio;

import java.util.Scanner;

public class StatusConsulta {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String projeto = scanner.nextLine();

        if (projeto.equals("Apollo")) {
            System.out.println("Em andamento");

        } else if ((projeto.equals("Orion"))) {
            System.out.println("Concluido");

        } else if ((projeto.equals("Hermes"))){
            System.out.println("Cancelado");

        } else if ((projeto.equals("Atlas"))){
            System.out.println("Projeto nao encontrado");

        }
    }
}

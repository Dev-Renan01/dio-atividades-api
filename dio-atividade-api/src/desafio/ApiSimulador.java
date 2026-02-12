/*  ==== Atividade do curso -  DIO ====
* Implemente um programa que leia uma string representando um comando de consulta.
* Se o comando for "GET_STATUS", retorne "API OK". Se o comando for "GET_VERSION", retorne "v1.0.0".
*  Se o comando for "RESTART", retorne "RESTARTING". Para qualquer outro comando, retorne "INVALID COMMAND".
* Não utilize bibliotecas externas. O programa deve processar apenas um comando por execução.*/

package desafio;

import java.util.Scanner;

public class ApiSimulador {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String comando = scanner.nextLine();

        if(comando.equals("GET_STATUS")){
            System.out.println("API OK");

        } else if (comando.equals("GET_VERSION")) {
            System.out.println("v1.0.0");

        }else if (comando.equals("RESTART")){
            System.out.println("RESTARTING");

        }else if(comando.equals("SHUTDOWN")){
            System.out.println("INVALID COMMAND");
        }
    }
}
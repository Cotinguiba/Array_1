//Exercício 3 — Lista de tarefas
//     Crie um programa que:
//     permita cadastrar tarefas;
//     finalize quando o usuário digitar “fim”;
//     exiba todas as tarefas.

import static java.lang.IO.*;

void main() {

    //Menu do app
    println("Lista de tarefas !");
    println("Ao terminar digite 'fim' para salvar !");

    //Criação do Array infinito
    ArrayList<String> tarefas = new ArrayList<>();

    for (int i = 0;; i++){

            String tarefa1 = readln("Informe a " + (i + 1) + "° tarefa :");

            //Finalizar o Array ao digitar fim
            if (tarefa1.equalsIgnoreCase("fim")) {
                break;
            }
            tarefas.add(tarefa1);
    }

    //Lista de tarefas
    println("--Lista de tarefas--");
    for (int i = 0; i < tarefas.size(); i++) {
        println((i + 1) + "° tarefa: " + tarefas.get(i));
    }

    //Total de tarefas
    print("total de trafefas: " + tarefas.size());
}
//Exercício 1 — Lista de convidados
//Crie um programa que:
//     Cadastre 5 convidados;
//     Exiba todos os convidados;
//     Informe quantos convidados existem.

import static java.lang.IO.*;

void main() {

    //Armazenamento dos convidados
    String [] convidados = new String[5];

    //Cadastro dos convidados
    for (int i = 0; i < convidados.length; i++) {
        convidados[i] = readln("Informe o nome do " + (i + 1) + "° convidado: ");
    }

    //Lista dos convidados
    println("---Lista de convidados---");
    for (int i = 0; i < convidados.length; i++) {
        println((i + 1) + "° convidado: " + convidados[i]);
    }

    //Convidado dos convidados
    println("---Quantidade de convidados---");
    print("Quantidade de convidados da lista: " + convidados.length);
}
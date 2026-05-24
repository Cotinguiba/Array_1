//Exercício 2 — Controle de preços
//     Solicite 5 preços e:
//     armazene em uma lista;
//     exiba o maior preço;
//     exiba o menor preço.


import static java.lang.IO.*;

void main() {
    int [] precos = new int[5];
    int maior = Integer.MIN_VALUE;
    int menor = Integer.MAX_VALUE;

    //Cadastro de preços
    for (int i = 0; i < precos.length; i++) {
        precos[i] = Integer.parseInt(readln("Informe o " + (i + 1) + "° preço: R$ "));

        //Maior valor
        if (precos[i] > maior) {
            maior = precos[i];
        }

        //Menor valor
        if (precos[i] < menor){
            menor = precos[i];
        }
    }

    //Lista de preços
    println("--Lista de preços--");
    for (int i = 0; i < precos.length; i++) {
        println((i + 1) + "° preço: R$ " + precos[i]);
    }
    println("O maior valor da lista é : R$ " + maior);
    println("O menor valor da lista é : R$ " + menor);
    
}
//Controle de temperaturas
//     Solicite temperaturas em graus Celsius até o usuário digitar "sair";
//     Converta as temperaturas da lista em graus Celsius para uma nova lista de temperaturas em graus Fahrenheit;
//     Calcule e exiba as médias de ambas as temperaturas.


import static java.lang.IO.*;

void main() {

    //Menu do programa
    println("Informe a temperatura em graus celcius !");

    //Criação das listas
    ArrayList<Float> celcius = new ArrayList<>();
    ArrayList<Float> fahrenheit = new ArrayList<>();

    //Criação do loop infinito
    for (int i = 0;; i++){

        String celcius1 = readln("Informe a " + (i+1) + "° temperatura: ");


        // Criação da interupção do loop
        if (celcius1.equalsIgnoreCase("sair")){
            break;
        }


        // Transformação de String para Float
        try{
            float temp1 = Float.parseFloat(celcius1);
            celcius.add(temp1);

            // Conversão da temperatura °C para °F
            float temp2 = (temp1 * 9 / 5) + 32;

            fahrenheit.add(temp2);

            //Tratamento do dado para que seja adicionado somente numeros
        } catch (NumberFormatException e){
            println("Somente numeros !!!");
        }
    }

    //Criação das medias
    float somacelcius = 0;
    float somafahrenheit = 0;

    for (int i = 0; i < celcius.size(); i++){
        somacelcius += celcius.get(i);
    }

    for(int i = 0; i < fahrenheit.size(); i++){
        somafahrenheit += fahrenheit.get(i);
    }

    //Criação da trava para que so exiba resultado celcius for maior que 0
    if (celcius.size() > 0) {

        float mediacelcius = somacelcius / celcius.size();
        float mediafahrenheit = somafahrenheit / fahrenheit.size();


        println("-- Temperaturas em °C --");
        println(celcius);

        println("-- Temperaturas em °F --");
        println(fahrenheit);

        println("-- Média °C --");
        println(String.format("%.2f", mediacelcius));

        println("-- Média °F --");
        println(String.format("%.2f", mediafahrenheit));
    }else {
        println("Nenhuma temperatura informada !!!");
    }
}
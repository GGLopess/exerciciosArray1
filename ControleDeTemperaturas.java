import static java.lang.IO.*;
void main() {
    int i = 0;
    double somaC = 0, somaF = 0;
    //Variável indexada de gráus Fahrenheit
    double [] fah = new double[100];
    //Variável indexada para receber a temperatura em gráus Célsius como String
    String [] temperatura = new String[100];
    while (i < temperatura.length ){
        temperatura[i] = readln("Digite a " + (i +1) + "ª temperatura em graus Célsius: ");
        //If para parar o loop caso seja digitada a palavra chave (sair)
        if (temperatura[i].equals ("sair")){
            break;
        }
        //Convertendo as temperaturas de String para float
        float celsius = Float.parseFloat(temperatura[i]);
        //Convertendo de gráus Celsius para Fahrenheit e fazendo as somas
        fah [i] = (celsius * 1.8) + 32;
        somaC += celsius;
        somaF += fah[i];
        i++;
    }
    //Calculando as médias e exibindo
    double mediaC = somaC/ i;
    double mediaF = somaF/ i;
    println("Média Célsius: " + mediaC);
    println("Média Fahrenheit: " + mediaF);
}
import static java.lang.IO.*;
void main() {
    double[] preco = new double[5];
    double maior = Double.MIN_VALUE;
    double menor = Double.MAX_VALUE;
    for(int i = 0; i < preco.length; i ++){
        preco[i] = Double.parseDouble(readln("Digite o " + (i+1) + "º preço: R$" ));

        if (preco[i] > maior){
            maior = preco[i];
        }else if (preco[i] < menor){
            menor = preco[i];
        }
    }
    println("Maior preço: R$" + maior);
    println("Menor preço: R$" + menor);
}
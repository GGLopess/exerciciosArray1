import static java.lang.IO.*;
void main() {
    String[] convidados = new String[5];
    int numConvidados = 0;
    for(int i = 0; i < convidados.length; i ++){
        convidados[i] = readln("Digite o " + (i+1) + "º nome de convidado: ");
    }
    for(int i = 0; i < convidados.length; i ++){
        println((i+1) + "º Convidado: " + convidados[i]);
        numConvidados++;
    }
    println("Número de convidados: " + numConvidados);
}

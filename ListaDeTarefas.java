import static java.lang.IO.*;
void main() {
    int contador = 0;
    String[] tarefas = new String[999999999];
    while (contador < tarefas.length ){
        tarefas[contador] = readln("Digite a " + (contador+1) + "ª tarefa: ");
        if (tarefas[contador].equals("fim")){
            break;
        }
        contador++;
    }
    int i = 0;
    while (i < contador){
        println((i+1) + "ª tarefa: " + tarefas[i]);
        i++;
    }
}
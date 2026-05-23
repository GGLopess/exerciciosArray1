import static java.lang.IO.*;
void main() {
    int i = 0;
    int opcao = 0;
    //Variável indexada da lista de produtos
    String [] produtos = new String[100];
    String [] entrada = new String[100];
    String pesquisa = "0";
    while (i < produtos.length ){
        i = 0;
        opcao = Integer.parseInt(readln("Lista de Compras:\n1 - Adicionar a lista\n2 - Pesquisar item\n3 - Remover item\n4 - Alterar item\n5 - Listar produtos\n6 - Sair\n"));
        if (opcao == 1){
            while (i < produtos.length){
                entrada[i] = readln("Digite os produtos que gostaria de adicionar a lista (sair para voltar): ");
                if (entrada[i].equals("sair")){
                    break;
                }
                produtos[i] = entrada[i];
                i++;
            }
        }
        if (opcao == 2){
            pesquisa = readln("Digite o produto que gostaria de pesquisar na lista: ");
            boolean encontrou = false;
            while (i < produtos.length) {
                if (pesquisa.equals(produtos[i])) {
                    println("O produto " + pesquisa + " está na lista");
                    encontrou = true;
                    break;
                }
                i++;
            }
            if (!encontrou){
                println("Produto não encontrado");
                i = 0;
            }
        }
        if (opcao == 3){
            pesquisa = readln("Digite o produto que gostaria de remover da lista: ");
            boolean encontrou = false;
            while (i < produtos.length) {
                if (pesquisa.equals(produtos[i])) {
                    println("O produto  " + pesquisa + " foi removido da lista");
                    encontrou = true;
                    produtos[i] = null;
                    break;
                }
                i++;
            }
            if (!encontrou){
                println("Produto não encontrado");
                i = 0;
            }
        }
        if (opcao == 4){
            pesquisa = readln("Digite o produto que gostaria de alterar na lista: ");
            boolean encontrou = false;
            while (i < produtos.length) {
                if (pesquisa.equals(produtos[i])) {
                    String nProduto = readln("Digite o novo produto: ");
                    produtos[i] = nProduto;
                    println("O produto  " + pesquisa + " foi alterado para " + nProduto);
                    encontrou = true;
                    break;
                }
                i++;
            }
            if (!encontrou){
                println("Produto não encontrado");
                i = 0;
            }
        }
        if (opcao == 5){
            boolean vazio = true;
            while (i < produtos.length){
                if (produtos[i] != null) {
                    vazio = false;
                    println(produtos[i]);
                }
                i++;
            }
            if (vazio){
                println("Lista vazia");
            }
        }
        if (opcao == 6){
            println("Programa encerrado com sucesso!");
            break;
        }
        }
    }
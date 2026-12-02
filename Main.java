import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        Produto[] produtos = new Produto[3];

        for (int i = 0; i < produtos.length; i++) {
            System.out.print("Nome: ");
            String nome = leitura.next();
            System.out.print("Quantidade: ");
            int qtd = lerQuantidade(leitura);
            produtos[i] = new Produto(nome, qtd);
        }

        int total = 0;
        int repor = 0;
        for (Produto produto : produtos) {
            total += produto.getQuantidade();
            boolean precisaReposicao = produto.precisaReposicao();
            String situacao = precisaReposicao ? "Repor" : "Estoque OK";
            if (precisaReposicao) {
                repor++;
            }
            System.out.println(produto.getNome() + " | "
                    + produto.getQuantidade() + " | " + situacao);
        }
        System.out.println("Total: " + total + " | Para repor: " + repor);
        leitura.close();
    }

    private static int lerQuantidade(Scanner leitura) {
        while (!leitura.hasNextInt()) {
            leitura.next();
            System.out.print("Quantidade inválida, digite de novo: ");
        }

        int qtd = leitura.nextInt();
        while (qtd < 0) {
            System.out.print("Quantidade inválida, digite de novo: ");
            while (!leitura.hasNextInt()) {
                leitura.next();
                System.out.print("Quantidade inválida, digite de novo: ");
            }
            qtd = leitura.nextInt();
        }
        return qtd;
    }
}
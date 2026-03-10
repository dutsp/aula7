package Produtinho;
class Produto {
    private String nome;
    private double preco;

    public Produto() {
        this("desconnhecido", 0.0);
    }

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;

        if (preco < 0) {
            this.preco = 0.0;
            System.out.println("Preço invalido");
        }
    }
}
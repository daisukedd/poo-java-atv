public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double calcularValorTotalEstoque() {
        return preco * quantidade;
    }

    public static void main(String[] args) {
        Produto produto = new Produto("Notebook", 2500.0, 5);
        System.out.println("Produto: " + produto.getNome());
        System.out.println("Preço Unitário: R$ " + produto.getPreco());
        System.out.println("Quantidade em Estoque: " + produto.getQuantidade());
        System.out.println("Valor Total do Estoque: R$ " + produto.calcularValorTotalEstoque());
    }
}

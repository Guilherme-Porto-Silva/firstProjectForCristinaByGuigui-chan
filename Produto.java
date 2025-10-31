public abstract class Produto {

    private int codigo, quantidade;

    private String descricao;

    private double preco;

    public Produto (int codigoParametro, String descricaoParametro) {

        codigo = codigoParametro;

        descricao = descricaoParametro;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void mudaEstoque (int acrescimo) { quantidade += acrescimo; }

    public abstract void imprimeProduto();

    public String getDescricao () { return descricao; }
}
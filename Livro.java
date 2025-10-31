public class Livro extends Produto {

    private String autor;

    private int numeroPaginas;

    public Livro (int codigoParametro, String descricaoParametro, String autorParametro, int numeroPaginasParametro) {

        super(codigoParametro, descricaoParametro);

        autor = autorParametro;

        numeroPaginas = numeroPaginasParametro;
    }

    public Livro (int codigoParametro, String descricaoParametro) {

        super(codigoParametro, descricaoParametro);
    }

    @Override public void imprimeProduto () {

        System.out.println("\n" + autor + " criou um livro com " + numeroPaginas + " páginas. A descrção dele é a seguinte:\n\n" + this.getDescricao());
    }
}
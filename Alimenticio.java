public class Alimenticio extends Produto {

    private String validade;

    public Alimenticio (int codigoParametro, String descricaoParametro, String validadeParametro) {

        super(codigoParametro, descricaoParametro);

        validade = validadeParametro;
    }

    public Alimenticio (int codigoParametro, String descricaoParametro) {

        super(codigoParametro, descricaoParametro);
    }

    @Override public void imprimeProduto() {

        System.out.println("\nProduto alimentício válido até " + validade);
    }
}
public class PecaCarro extends Produto {

    private String tipoCarro, marca;

    public PecaCarro (int codigoParametro, String descricaoParametro, String tipoCarroParametro, String marcaParametro) {

        super(codigoParametro, descricaoParametro);

        tipoCarro = tipoCarroParametro;

        marca = marcaParametro;
    }

    public PecaCarro (int codigoParametro, String descricaoParametro) {

        super(codigoParametro, descricaoParametro);
    }

    @Override public void imprimeProduto() {

        System.out.println("\nUm carro do tipo " + tipoCarro + " da marca " + marca);
    }
}

package impressao;

// Design Pattern: DECORATOR
public class ImpressoraDecoratorComTraducao extends Impressora {

    // Guarda uma referência para instância criada externamente
    private Impressora impressora;

    public ImpressoraDecoratorComTraducao(Impressora impressora) {
        this.impressora = impressora;
    }

    @Override
    public void imprimir(String texto) {
        String textoTraduzido = traduzir(texto);
        impressora.imprimir(textoTraduzido);
    }

    private String traduzir(String texto) {
        return "Translated text: INGLES(" + texto + ")";
    }
}


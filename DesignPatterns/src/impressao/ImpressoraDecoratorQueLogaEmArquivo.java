package impressao;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class ImpressoraDecoratorQueLogaEmArquivo extends Impressora {

    private Path arquivoDeLog;
    private Impressora impressora;

    public ImpressoraDecoratorQueLogaEmArquivo(String pathDoArquivo, Impressora impressora) {
        this.arquivoDeLog = Path.of(pathDoArquivo);
        this.impressora = impressora;
    }

    @Override
    public void imprimir(String texto) {
        impressora.imprimir(texto);
        try {
            Files.writeString(arquivoDeLog, texto + "\n", StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("Impossível logar em arquivo!");
            throw new RuntimeException(e);
        }
    }
}

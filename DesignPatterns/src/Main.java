import impressao.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        GerenciadorImpressao meuGerenciador = GerenciadorImpressao.getInstance();

        ImpressoraFactory impressoraFactory = meuGerenciador.getImpressoraFactory();
        Impressora minhaImpressora = impressoraFactory.createImpressora(false);
        // minhaImpressora poderá ser impressao.ImpressoraJatoDeTinta, impressao.ImpressoraLaser, etc.
        // dependendo do "estado da computação"

//        Impressora minhaJato = new ImpressoraMatricial();  // --  ISSO FALHA A COMPILAÇÃO!!

//        Impressora impressoraQueTraduz = new ImpressoraDecoratorComTraducao(minhaImpressora);
//        impressoraQueTraduz.imprimir("oi mundo");

//        Impressora impressoraQueLoga = new ImpressoraDecoratorQueLogaEmArquivo("log.txt", minhaImpressora);
//        impressoraQueLoga.imprimir("segunda impressao");

//        Impressora impressoraQueTraduzEDepoisLoga =
//                new ImpressoraDecoratorComTraducao(
//                        new ImpressoraDecoratorQueLogaEmArquivo(
//                                "log.txt", minhaImpressora));
//
//        impressoraQueTraduzEDepoisLoga.imprimir("um texto qualquer");

//        Impressora impressoraQueLogaOriginalEDepoisTraduzParaImprimir =
//                new ImpressoraDecoratorQueLogaEmArquivo(
//                        "log.txt",
//                        new ImpressoraDecoratorComTraducao(minhaImpressora));
//
//        impressoraQueLogaOriginalEDepoisTraduzParaImprimir.imprimir("um texto qualquer");
//
        Impressora impressoraQueLogaOriginalETraduzidoEmArquivosSeparados =
                new ImpressoraDecoratorQueLogaEmArquivo(
                        "log.txt",
                        new ImpressoraDecoratorComTraducao(
                                new ImpressoraDecoratorQueLogaEmArquivo("outrolog.txt", minhaImpressora)));

        impressoraQueLogaOriginalETraduzidoEmArquivosSeparados.imprimir("ultimo texto dessd teste");


        // Scanner normal lendo do teclado
        System.out.println("Qual o seu nome?");
        Scanner scanner = new Scanner(System.in);
        String nome = scanner.nextLine();
        System.out.println("Oi, " + nome);

        // Scanner apontando para arquivo
        System.out.println("Agora vou imprimir todas as linhas do arquivo de log...");
        try {
            Scanner scanner2 = new Scanner(new File("log.txt"));
            while (scanner2.hasNextLine()) {
                System.out.println(scanner2.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado");
        }

        String texto = "começo\n";
        for (int i = 1; i <= 1000; i++) {
            texto = texto + i;
        }
        System.out.println(texto);

        // MELHOR: usando StringBuilder
        StringBuilder sb = new StringBuilder();
        sb.append("começo\n");
        for (int i = 1; i <= 1000; i++) {
            sb.append(i);
        }
        String textoTodoConcatenado = sb.toString();
        System.out.println(textoTodoConcatenado);
    }

}
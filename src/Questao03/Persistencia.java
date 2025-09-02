package Questao03;

public class Persistencia {
    private XStream xstream;

    public Persistencia(){
        this.xstream = new XStream(new StaxDriver());

        this.xstream.alias("CentralDeInformacoes", CentralDeInformacoes.class);
        this.xstream.alias("Passageiro", Passageiro.class);
    }

    public boolean salvarCentral(CentralDeInformacoes central, String nomeArquivo) {
        try (FileWalker writer = new FileWriter(nomeArquivo)) {
            xstream.toXML(central, writer);
            return true;
        } catch (IOException e){
            System.err.println("Erro ao salvar o arquivo: " + e.getMessage());
            return false;
        }
    }

    public CentralDeInformacoes recuperarCentral(String nomeArquivo){
        File arquivo = new File(nomeArquivo);
        if (arquivo.exists()) {
            try (FileReader reader = new FileReader(arquivo)) {
                return (CentralDeInformacoes) xstream.fromXML(reader);
            } catch (IOException e) {
                System.err.println("Erro ao ler o arquivo: " + e.getMessage());
            }
        }
        System.out.println("Arquivo nao encontrado ou erro de leitura. Criando nova central");
        return new CentralDeInformacoes();
    }
}

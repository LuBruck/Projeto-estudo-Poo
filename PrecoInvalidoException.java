// Nome:Lucas Bruck; RA:2612259

public class PrecoInvalidoException extends Exception{

    Leitura l = new Leitura();
    public void impPrecoInvalido(){
        System.out.println("\nPreco invalido!");
    }

    public Agendamento corPreco(Agendamento agend){
        try{
            impPrecoInvalido();
            agend.setPreco(l.entDadosFLot());
        }
        catch(PrecoInvalidoException pie){
            agend = corPreco(agend);
        }
        finally{
            System.gc();
        }
        return agend;
    }
}

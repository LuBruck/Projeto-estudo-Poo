// Nome:Lucas Bruck; RA:2612259

public class EspecialidadeInvalidaException extends Exception{
    Leitura l = new Leitura();
    public void impEspecialidadeInvalida(){
        System.out.println("\n Especialidade invalida!");
    }

    public Atendente corEspecialidade(Atendente atende){
        try{
            impEspecialidadeInvalida();
            atende.setEspecialidade(l.entDados());
        }
        catch(EspecialidadeInvalidaException eie){
            atende = corEspecialidade(atende);
        }
        finally{
            System.gc();
        }
        return atende;
    }
}


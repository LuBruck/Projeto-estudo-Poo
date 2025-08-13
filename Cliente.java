// Nome:Lucas Bruck; RA:2612259
public class Cliente extends Pessoa {
    private int telefone;

// =============================================================================
    //Sobrecarga
    public Cliente(){
        super();
        telefone = 0;
    }
    //Sobrecarga
    public Cliente(int cpf, String nome,int tele){
        super(cpf, nome);
        this.telefone = tele;
    }

// =============================================================================

    public void setTelefone(int tel){
        this.telefone = tel;
    }
    public int getTelefone(){
        return telefone;
    }
}
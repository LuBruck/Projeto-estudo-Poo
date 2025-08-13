// Nome:Lucas Bruck; RA:2612259


public class Atendente extends Pessoa{
    private String especialidade;
    private int cod_atendente;

// ================================================================================

    //Sobrecarga
    public Atendente(){
        super();
        especialidade = "";
        cod_atendente = 0;
    }
    //Sobrecarga
    public Atendente( int cpf, String nome,String espc, int cod_espc){
        super(cpf, nome);
        this.cod_atendente = cod_espc;
        this.especialidade = espc;
    }

// ================================================================================

    public void setEspecialidade(String espc) throws EspecialidadeInvalidaException{
        if(espc == null || espc.trim().isEmpty()){
            throw new EspecialidadeInvalidaException();
        }
        
        this.especialidade = espc;
    }
    public String getEspecialidade(){
        return especialidade;
    }

    public void setCodAtendente(int cod){
        this.cod_atendente = cod;
    }
    public int getCodAtendente(){
        return cod_atendente;
    }
}

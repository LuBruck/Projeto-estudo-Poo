// Nome: Lucas Bruck ; RA: 2612259

public class Menu {
    static Leitura leit = new Leitura();

    public static void main(String[] args) {
        int qntAgendamentos = 0, qntAtendentes = 0, qntClientes=0;
        Agendamento[] agenda = new Agendamento[9999];
        Atendente[] atendentes = new Atendente[20];
        Cliente[] clientes = new Cliente[9999];
        boolean clienteEncontrado = false;

        int opcao = 1;
        while (opcao != 0) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1 - Adicionar Agendamento");
            System.out.println("2 - Listar Agendamentos ");
            System.out.println("3 - Listar Atendentes");

            System.out.println("4 - Adicionar Atendente");
            System.out.println("0 - Sair");
            opcao = leit.entDadosInt("Escolha uma opção:");

            switch (opcao) {
                case 1:
                    agenda[qntAgendamentos] = criarAgendamento();
                    agenda[qntAgendamentos].setCodAgendamento(qntAgendamentos);//Reflexividade
                    for (int i = 0; i < qntClientes;i++){
                        if (clientes[i].getCpf() == agenda[qntAgendamentos].getCliente().getCpf()){//Reflexividade
                            clienteEncontrado = true;
                            agenda[qntAgendamentos].getCliente().setNome(clientes[i].getNome());//Reflexividade
                            agenda[qntAgendamentos].getCliente().setTelefone(clientes[i].getTelefone());//Reflexividade
                            break;
                        }
                        }
                    if (!clienteEncontrado){
                        System.out.println("Cliente não cadastrado");
                        clientes[qntClientes] = criarCliente(agenda[qntAgendamentos].getCliente().getCpf());//Reflexividade
                        qntClientes++;
                    }
                    qntAgendamentos++;
                    System.out.println("Agendamento adicionado com sucesso");
                    break;

                case 2:
                    listarAgendamentos(agenda, qntAgendamentos);
                                        
                    break;

                case 3:
                    listarAtendentes(atendentes, qntAtendentes);

                    break;
                
                case 4:
                    atendentes[qntAtendentes] = criarAtendente();
                    atendentes[qntAtendentes].setCodAtendente(qntAtendentes);//Reflexividade

                    qntAtendentes++;
                    System.out.println("Atendente criado com sucesso");

                    break;

                case 0:
                    System.out.println("Saindo do programa...");
                    break;

                default:
                    System.out.println("Opção invalida");
            }
        }
    }

    public static Agendamento criarAgendamento() {
        Agendamento agenda = new Agendamento();

        System.out.println("\n=== CRIAR AGENDAMENTO ===");
        try{
            agenda.setData(leit.entDados("Digite a data do agendamento (dd/mm/aaaa):"));//Reflexividade
            agenda.setDescricao(leit.entDados("Digite a descrição do serviço:")); //Reflexividade
            agenda.setPreco(leit.entDadosFLot("Digite o preço do serviço:"));//Reflexividade
            agenda.getCliente().setCpf(leit.entDadosInt("Digite o CPF do cliente:"));//Reflexividade
            agenda.getAtendente().setCodAtendente(leit.entDadosInt("Coloque o codigo do atendente"));//Reflexividade
        }
        catch(PrecoInvalidoException pie){
            agenda = pie.corPreco(agenda);
            
        }
        return agenda;
    }

    public static void listarAgendamentos(Agendamento[] agenda, int qntAgendamentos) {
        System.out.println("\n=== LISTA DE AGENDAMENTOS ===");
        if (qntAgendamentos == 0) {
            System.out.println("Nenhum agendamento cadastrado.");
        } else {
            for (int i = 0; i < qntAgendamentos; i++) {
                System.out.println("Agendamento " + i + ":");
                System.out.println("  Data: " + agenda[i].getData());//Reflexividade
                System.out.println("  Descrição: " + agenda[i].getDescricao());//Reflexividade
                System.out.println("  Preço: " + agenda[i].getPreco());//Reflexividade
                System.out.println("  Cliente: " + agenda[i].getCliente().getNome() + " (CPF: " + agenda[i].getCliente().getCpf() + ")");//Reflexividade
                System.out.println("  Telefone: " + agenda[i].getCliente().getTelefone());//Reflexividade
                System.out.println("  Atendente:"+agenda[i].getAtendente().getNome()+"(Cod atendente: "+agenda[i].getAtendente().getCodAtendente()+")");;//Reflexividade
                System.out.println("---------------------------");
            }
        }
    }

    public static void listarAtendentes(Atendente[] atend, int qntAtendentes){
        System.out.println("\n=== LISTA DE ATENDENTES ===");
        if (qntAtendentes == 0){
            System.out.println("Nenhum atendente cadastrado");
        }
        else{
            for (int i =0; i<qntAtendentes;i++){
                System.out.println("Nome do atendente:"+atend[i].getNome());//Reflexividade
                System.out.println("Codigo do atendente:"+atend[i].getCodAtendente());//Reflexividade
                System.out.println("especialidade do atendente:"+atend[i].getEspecialidade());//Reflexividade
                System.out.println("Cpf do atendente:"+atend[i].getCpf());//Reflexividade
                System.out.println("---------------------------------------");
            }
        }
    }

    public static Atendente criarAtendente(){
        Atendente atend = new Atendente();
        try{
            atend.setCpf(leit.entDadosInt("Qual o cpf do atendente?"));//Reflexividade
            atend.setNome(leit.entDados("Qual o nome do atendente?"));//Reflexividade
            atend.setEspecialidade(leit.entDados("Qual a especialidade do atendente?"));//Reflexividade
        }
        catch(EspecialidadeInvalidaException eie){
            atend = eie.corEspecialidade(atend);
        }
        return atend;
    }

    public static Cliente criarCliente(int cpf){
        Cliente cli = new Cliente();
        cli.setCpf(cpf);//Reflexividade
        cli.setNome(leit.entDados("Qual o nome do cliente?"));//Reflexividade
        cli.setTelefone(leit.entDadosInt("Qual o numero de telefone do cliente?"));//Reflexividade

        return cli;
    }
}

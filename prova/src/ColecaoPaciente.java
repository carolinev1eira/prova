import java.util.ArrayList;

public class ColecaoPaciente {

    private ArrayList<Paciente> pacientes;

    public ColecaoPaciente (){
        pacientes = new ArrayList<>();
    }

    public void cadastrarPaciente (Paciente paciente){
        pacientes.add(paciente);
        System.out.println("O paciente foi cadastrado com sucesso.");
    }

    public void cadastrarPacientePorPosicao (Paciente paciente, int posicao){
        if (posicao >= 0 && posicao <= pacientes.size()){ 
            pacientes.add(posicao,paciente);
            System.out.println("O paciente foi corretamente cadastrado na posição " +  posicao + ":");
        }
        else{
            System.out.println("Digite uma posição válida.");
        }
    }
    
    public void listarPaciente (){
        for (int i = 0; i < pacientes.size(); i++) { 
            System.out.println("Posição " + i + ": " + pacientes.get(i)); 
        }
    }
    
    public void procurarPacientePorPosicao ( Paciente paciente, int posicao){
        if (posicao >= 0 && posicao < pacientes.size()) {
            pacientes.get(posicao);
        }
    }
    
    public Paciente procurarPacientePorNome(String nome){
        for (int i = 0; i < pacientes.size(); i++) {
            if (pacientes.get(i).getNome().equalsIgnoreCase(nome)) {
                return pacientes.get(i);
            }
        }
        return null;
    }

    public void removerPacientePorPosicao (Paciente paciente, int posicao){
        if (posicao >= 0 && posicao < pacientes.size()) { 
            Paciente removido = pacientes.remove(posicao);
            System.out.println("O paciente foi removido:" + removido); 
        }
        else{
            System.out.println("A posição é inválida, digite outra posição.");
        }
    }
  
}

public class Principal {
        public static void main(String[] args) {

            ColecaoPaciente c = new ColecaoPaciente();
    
            c.cadastrarPaciente(new Paciente("Morgana", "135.999.746-00", 12));
            c.cadastrarPaciente(new Paciente("Jhonathan", "231.039.635-99", 50));
    
            System.out.println("Lista com todos os pacientes:");
            c.listarPaciente();
    
            System.out.println("Inserindo um paciente na posição 1:");
            c.cadastrarPacientePorPosicao(new Paciente("Diego", "987.634.876-66", 29), 1);
            c.listarPaciente();
    
            System.out.println("Procurando um paciente chamado 'Jhonathan':");
            Paciente p = c.procurarPacientePorNome("Jhonathan");
            if (p != null) {
                p.toString();
            } else {
                System.out.println("O paciente não foi encontrado.");
            }
    
            System.out.println("Removendo o paciente da posição 2:");
            c.removerPacientePorPosicao(2);
            c.listarPaciente();
        }
    }
    



    
    

    





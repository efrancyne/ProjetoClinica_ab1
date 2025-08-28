import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Consulta> consultas = new ArrayList<>();

        Medico medicoUm = new Medico("CRM: 4351", "Dr. Emanuel Castro", "Clínico Geral", "terça-feira");
        Medico medicoDois = new Medico("CRM: 2253", "Dr. Pedro Silva", "Ortopedista", "Sábado");
        Medico medicoTres = new Medico("CRM: 1215", "Dr. Daniela Lima", "Dermatologista", "Terça-feira");
        Medico medicoQuatro = new Medico("CRM: 9861", "Dr. Luciano Chagas", "Angiologista", "Quinta-feira");
        Medico medicoCinco = new Medico("CRM: 7425", "Dr. Carol Lessa", "Psiquiatra", "Segunda-feira");
        Medico medicoSeis = new Medico("CRM: 3221", "Dr. Wesley Vilela", "Otorrinolaringologista", "Segunda-feira");
        Medico medicoSete = new Medico("CRM: 4554", "Dr. Monica Amelia", "Pediatra", "Terça-feira");
        Medico medicoOito = new Medico("CRM: 3614", "Dr. Fernanda Leila", "Ginecologista", "Sexta-feira");
        Medico medicoNove = new Medico("CRM: 2120", "Dr. Eduardo Nunes", "Cardiologista", "Quarta-feira");
        Medico medicoDez = new Medico("CRM: 3690", "Dr. Camila Gerbi", "Pediatra", "Quinta-feira");
        int opcao = 0;

        while(opcao != 4) {
            System.out.println("=== Escolha uma opção: ===");
            System.out.println("1. Agendar uma nova consulta");
            System.out.println("2. Listar consultas agendadas");
            System.out.println("3. Listar médicos");
            System.out.println("4. Sair");

            opcao = scanner.nextInt();
            scanner.nextLine();

            if(opcao == 1) {
                System.out.println("Nome do paciente: ");
                String nome = scanner.nextLine();
                System.out.println("CPF: ");
                String cpf = scanner.nextLine();
                System.out.println("Data de nascimento: ");
                String dataNascimento = scanner.nextLine();
                System.out.println("Sexo: ");
                String sexo = scanner.nextLine();
                System.out.println("Plano de saúde: ");
                String planoSaude = scanner.nextLine();
                System.out.println("Alergia");
                String alergia = scanner.nextLine();
                System.out.println("Telefone: ");
                String telefone = scanner.nextLine();

                Paciente novoPaciente = new Paciente(cpf, nome, dataNascimento, sexo, planoSaude, alergia, telefone);
                System.out.println("\n=== Médicos Disponíveis ===");
                System.out.println("1. " + medicoUm.getNome() + " (" + medicoUm.getEspecialidade() + ") Atende: " + medicoUm.getHorariosDisponiveis());
                System.out.println("2. " + medicoDois.getNome() + " (" + medicoDois.getEspecialidade() + ") Atende: " + medicoDois.getHorariosDisponiveis());
                System.out.println("3. " + medicoTres.getNome() + " (" + medicoTres.getEspecialidade() + ") Atende: " + medicoTres.getHorariosDisponiveis());
                System.out.println("4. " + medicoQuatro.getNome() + " (" + medicoQuatro.getEspecialidade() + ") Atende: " + medicoQuatro.getHorariosDisponiveis());
                System.out.println("5. " + medicoCinco.getNome() + " (" + medicoCinco.getEspecialidade() + ") Atende: " + medicoCinco.getHorariosDisponiveis());
                System.out.println("6. " + medicoSeis.getNome() + " (" + medicoSeis.getEspecialidade() + ") Atende: " + medicoSeis.getHorariosDisponiveis());
                System.out.println("7. " + medicoSete.getNome() + " (" + medicoSete.getEspecialidade() + ") Atende: " + medicoSete.getHorariosDisponiveis());
                System.out.println("8. " + medicoOito.getNome() + " (" + medicoOito.getEspecialidade() + ") Atende: " + medicoOito.getHorariosDisponiveis());
                System.out.println("9. " + medicoNove.getNome() + " (" + medicoNove.getEspecialidade() + ") Atende: " + medicoNove.getHorariosDisponiveis());
                System.out.println("10. " + medicoDez.getNome() + " (" + medicoDez.getEspecialidade() + ") Atende: " + medicoDez.getHorariosDisponiveis());
                System.out.print("Escolha o médico (1 a 10): ");
                int escolhaMedico = scanner.nextInt();
                scanner.nextLine();

                Medico  medicoEscolhido;

                if (escolhaMedico == 1) {
                    medicoEscolhido = medicoUm;
                } else if (escolhaMedico == 2) {
                    medicoEscolhido = medicoDois;
                } else if (escolhaMedico == 3) {
                    medicoEscolhido = medicoTres;
                } else if (escolhaMedico == 4) {
                    medicoEscolhido = medicoQuatro;
                } else if (escolhaMedico == 5) {
                    medicoEscolhido = medicoCinco;
                } else if (escolhaMedico == 6) {
                    medicoEscolhido = medicoSeis;
                } else if (escolhaMedico == 7) {
                    medicoEscolhido = medicoSete;
                } else if (escolhaMedico == 8) {
                    medicoEscolhido = medicoOito;
                } else if (escolhaMedico == 9) {
                    medicoEscolhido = medicoNove;
                } else if (escolhaMedico == 10) {
                    medicoEscolhido = medicoDez;
                } else {
                    System.out.println("Opção de médico inválida!");
                    continue;
                }

                Consulta novaConsulta = new Consulta(novoPaciente, medicoEscolhido);
                consultas.add(novaConsulta);
                System.out.println("\nConsulta agendada com sucesso!");
            }else if (opcao == 2) {
                System.out.println("\n=== LISTA DE CONSULTAS ===");
                if (consultas.isEmpty()) {
                    System.out.println("Nenhuma consulta agendada.");
                } else {
                    for (Consulta c : consultas) {

                        System.out.println("Paciente: " + c.getPaciente().getNome() + " (CPF: " + c.getPaciente().getCpf() + ")");
                        System.out.println("Médico: " + c.getMedico().getNome() + " (" + c.getMedico().getEspecialidade() + ")");
                        System.out.println("Dia de Atendimento: " + c.getMedico().getHorariosDisponiveis());

                    }
                }
            } else if (opcao == 3) {
                System.out.println("\n=== LISTA DE MÉDICOS===");
                System.out.println("1. " + medicoUm.getNome() + " (" + medicoUm.getEspecialidade() + ")");
                System.out.println("2. " + medicoDois.getNome() + " (" + medicoDois.getEspecialidade() + ")");
                System.out.println("3. " + medicoTres.getNome() + " (" + medicoTres.getEspecialidade() + ")");
                System.out.println("4. " + medicoQuatro.getNome() + " (" + medicoQuatro.getEspecialidade() + ")");
                System.out.println("5. " + medicoCinco.getNome() + " (" + medicoCinco.getEspecialidade() + ")");
                System.out.println("6. " + medicoSeis.getNome() + " (" + medicoSeis.getEspecialidade() + ")");
                System.out.println("7. " + medicoSete.getNome() + " (" + medicoSete.getEspecialidade() + ")");
                System.out.println("8. " + medicoOito.getNome() + " (" + medicoOito.getEspecialidade() + ")");
                System.out.println("9. " + medicoNove.getNome() + " (" + medicoNove.getEspecialidade() + ")");
                System.out.println("10. " + medicoDez.getNome() + " (" + medicoDez.getEspecialidade() + ")");

            } else if (opcao == 4) {
                System.out.println("Saindo do sistema...");
            } else {
                System.out.println("Opção inválida. Tente novamente.");
            }
        }

        scanner.close();

        }
}

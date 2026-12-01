import java.util.Scanner;

/**
 * TP1 - Sistema de Agendamento da Clínica Veterinária VidaPet
 * Programa standalone inicial sem POO
 * Aplica apenas tipos primitivos, String, operadores e estruturas de controle de fluxo.
 */
public class Clinica {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Data de referência para validar RN03
        final int DATA_ATUAL_NUMERICA = 20261130; // 30/11/2026

        // Variáveis do Animal
        boolean animalCadastrado = false;
        String nomeAnimal = "";
        int especieAnimal = 0; // 1 = Cão, 2 = Gato
        int idadeAnimal = 0;
        String nomeTutor = "";
        String telefoneTutor = "";

        // Variáveis do Veterinário
        boolean veterinarioCadastrado = false;
        String nomeVeterinario = "";
        int crmvVeterinario = 0;

        // situacaoConsulta: 0 = Nenhuma, 1 = Agendada, 2 = Realizada, 3 = Cancelada
        int situacaoConsulta = 0;
        int diaConsulta = 0;
        int mesConsulta = 0;
        int anoConsulta = 0;
        int diaSemanaConsulta = 0; // 1 = Seg .. 5 = Sex, 6 = Sáb, 7 = Dom
        int horaConsulta = 0;
        int minutoConsulta = 0;
        String observacoesConsulta = "";

        int opcao = -1;

        System.out.println("==============================================");
        System.out.println("  CLINICA VETERINARIA VIDAPET - SISTEMA TP1");
        System.out.println("==============================================");

        do {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1 - Cadastrar Animal "); // Recep.
            System.out.println("2 - Cadastrar Veterinario "); // Recep.
            System.out.println("3 - Agendar Consulta "); // Recep.
            System.out.println("4 - Cancelar Consulta "); // Recep.
            System.out.println("5 - Marcar Consulta como Realizada "); // Veterinario
            System.out.println("6 - Consultar Resumo");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Erro: digite apenas numeros para escolher uma opcao.");
                scanner.nextLine(); // limpa entrada invalida
                continue;
            }
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpa o Enter (\n) deixado pelo nextInt()

            switch (opcao) {
                case 1 -> {
                    // RF01 + RN06
                    System.out.println("\n--- CADASTRO DE ANIMAL ---");
                    System.out.print("Nome do animal: ");
                    String nomeTemp = scanner.nextLine();

                    System.out.print("Especie (1 - Cao | 2 - Gato): ");
                    int especieTemp = scanner.hasNextInt() ? scanner.nextInt() : -1;
                    scanner.nextLine();

                    System.out.print("Idade do animal (em anos): ");
                    int idadeTemp = scanner.hasNextInt() ? scanner.nextInt() : -1;
                    scanner.nextLine();

                    System.out.print("Nome do tutor: ");
                    String tutorTemp = scanner.nextLine();

                    System.out.print("Telefone do tutor: ");
                    String telefoneTemp = scanner.nextLine();

                    if (especieTemp != 1 && especieTemp != 2) {
                        System.out.println("Erro (RN06): A clinica atende somente caes (1) ou gatos (2).");
                    } else if (idadeTemp < 0) {
                        System.out.println("Erro: A idade do animal nao pode ser negativa.");
                    } else {
                        nomeAnimal = nomeTemp;
                        especieAnimal = especieTemp;
                        idadeAnimal = idadeTemp;
                        nomeTutor = tutorTemp;
                        telefoneTutor = telefoneTemp;
                        animalCadastrado = true;
                        System.out.println("Animal cadastrado com sucesso!");
                    }
                }

                case 2 -> {
                    // RF03 + RN07
                    System.out.println("\n--- CADASTRO DE VETERINARIO ---");
                    System.out.print("Nome do veterinario: ");
                    String vetNomeTemp = scanner.nextLine();

                    System.out.print("Numero do CRMV (apenas numeros positivos): ");
                    int crmvTemp = scanner.hasNextInt() ? scanner.nextInt() : -1;
                    scanner.nextLine();

                    if (crmvTemp <= 0) {
                        System.out.println("Erro (RN07): Informe um numero de CRMV valido e positivo.");
                    } else {
                        nomeVeterinario = vetNomeTemp;
                        crmvVeterinario = crmvTemp;
                        veterinarioCadastrado = true;
                        System.out.println("Veterinario cadastrado com sucesso!");
                    }
                }

                case 3 -> {
                    // RF05 + RN01 + RN02 + RN03
                    System.out.println("\n--- AGENDAR CONSULTA (DURACAO: 30 MIN) ---");
                    if (!animalCadastrado || !veterinarioCadastrado) {
                        System.out.println("Erro: Cadastre um animal e um veterinario antes de agendar.");
                        break;
                    }

                    System.out.print("Dia (1 a 31): ");
                    int diaTemp = scanner.hasNextInt() ? scanner.nextInt() : -1;
                    System.out.print("Mes (1 a 12): ");
                    int mesTemp = scanner.hasNextInt() ? scanner.nextInt() : -1;
                    System.out.print("Ano (ex: 2026): ");
                    int anoTemp = scanner.hasNextInt() ? scanner.nextInt() : -1;
                    System.out.print("Dia da semana (1-Seg, 2-Ter, 3-Qua, 4-Qui, 5-Sex, 6-Sab, 7-Dom): ");
                    int diaSemTemp = scanner.hasNextInt() ? scanner.nextInt() : -1;
                    System.out.print("Hora (8 a 17): ");
                    int horaTemp = scanner.hasNextInt() ? scanner.nextInt() : -1;
                    System.out.print("Minuto (0 ou 30): ");
                    int minTemp = scanner.hasNextInt() ? scanner.nextInt() : -1;
                    scanner.nextLine();

                    // Converte data para inteiro AAAAMMDD
                    int dataInformadaNumerica = (anoTemp * 10000) + (mesTemp * 100) + diaTemp;

                    boolean dataBasicaValida = (diaTemp >= 1 && diaTemp <= 31) && (mesTemp >= 1 && mesTemp <= 12);
                    boolean dataNaoPassada = dataInformadaNumerica >= DATA_ATUAL_NUMERICA; // RN03
                    boolean diaUtil = (diaSemTemp >= 1 && diaSemTemp <= 5);               // RN01
                    boolean horarioPermitido = (horaTemp >= 8 && horaTemp <= 17)
                            && (minTemp == 0 || minTemp == 30);                           // RN01
                    boolean conflitoHorario = (situacaoConsulta == 1)
                            && (diaConsulta == diaTemp && mesConsulta == mesTemp && anoConsulta == anoTemp)
                            && (horaConsulta == horaTemp && minutoConsulta == minTemp);   // RN02

                    if (!dataBasicaValida) {
                        System.out.println("Erro: Data informada invalida.");
                    } else if (!dataNaoPassada) {
                        System.out.println("Erro (RN03): Nao e possivel agendar consultas em datas que ja passaram.");
                    } else if (!diaUtil || !horarioPermitido) {
                        System.out.println("Erro (RN01): Consultas apenas de seg a sex, das 08h00 as 17h30.");
                    } else if (conflitoHorario) {
                        System.out.println("Erro (RN02): Este veterinario ja possui uma consulta agendada neste horario.");
                    } else {
                        diaConsulta = diaTemp;
                        mesConsulta = mesTemp;
                        anoConsulta = anoTemp;
                        diaSemanaConsulta = diaSemTemp;
                        horaConsulta = horaTemp;
                        minutoConsulta = minTemp;
                        situacaoConsulta = 1; // Agendada
                        observacoesConsulta = "";
                        System.out.println("Consulta agendada com sucesso! Situacao: AGENDADA.");
                    }
                }

                case 4 -> {
                    // RF06 + RN04 (so cancela se estiver agendada)
                    System.out.println("\n--- CANCELAR CONSULTA ---");
                    if (situacaoConsulta == 1) {
                        situacaoConsulta = 3; // Cancelada
                        System.out.println("Consulta cancelada com sucesso! Horario liberado na agenda.");
                    } else if (situacaoConsulta == 0) {
                        System.out.println("Erro: Nao ha consulta registrada para cancelar.");
                    } else {
                        System.out.println("Erro (RN04): Somente consultas com situacao AGENDADA podem ser canceladas.");
                    }
                }

                case 5 -> {
                    // RF09 + RN05 (so realizada se agendada e pelo veterinario da consulta)
                    System.out.println("\n--- REGISTRAR CONSULTA COMO REALIZADA ---");
                    if (situacaoConsulta != 1) {
                        System.out.println("Erro (RN05): Somente consultas com situacao AGENDADA podem ser marcadas como realizadas.");
                        break;
                    }

                    System.out.print("Confirme seu CRMV (Veterinario responsavel): ");
                    int crmvInformado = scanner.hasNextInt() ? scanner.nextInt() : -1;
                    scanner.nextLine();

                    if (crmvInformado != crmvVeterinario) {
                        System.out.println("Erro (RN05): Apenas o veterinario vinculado a consulta (CRMV " + crmvVeterinario + ") pode finaliza-la.");
                    } else {
                        System.out.print("Observacoes do atendimento: ");
                        observacoesConsulta = scanner.nextLine();
                        situacaoConsulta = 2; // Realizada
                        System.out.println("Consulta marcada como REALIZADA com sucesso!");
                    }
                }

                case 6 -> {
                    // RF02, RF04, RF07, RF08 - Resumo atual em memoria
                    System.out.println("\n--- RESUMO ATUAL DA CLINICA VIDAPET ---");
                    if (animalCadastrado) {
                        String textoEspecie = (especieAnimal == 1) ? "Cao" : "Gato";
                        System.out.println("Animal: " + nomeAnimal + " (" + textoEspecie + ", " + idadeAnimal + " anos)");
                        System.out.println("Tutor: " + nomeTutor + " | Tel: " + telefoneTutor);
                    } else {
                        System.out.println("Animal: [Nenhum cadastrado]");
                    }

                    if (veterinarioCadastrado) {
                        System.out.println("Veterinario: " + nomeVeterinario + " (CRMV: " + crmvVeterinario + ")");
                    } else {
                        System.out.println("Veterinario: [Nenhum cadastrado]");
                    }

                    if (situacaoConsulta == 0) {
                        System.out.println("Consulta: [Nenhuma agendada]");
                    } else {
                        String textoSituacao;
                        if (situacaoConsulta == 1) {
                            textoSituacao = "AGENDADA";
                        } else if (situacaoConsulta == 2) {
                            textoSituacao = "REALIZADA";
                        } else {
                            textoSituacao = "CANCELADA";
                        }

                        System.out.printf("Consulta: %02d/%02d/%04d (Dia sem: %d) as %02dh%02d | Situacao: %s%n",
                                diaConsulta, mesConsulta, anoConsulta, diaSemanaConsulta,
                                horaConsulta, minutoConsulta, textoSituacao);

                        if (situacaoConsulta == 2) {
                            System.out.println("Observacoes: " + observacoesConsulta);
                        }
                    }
                }

                case 0 -> System.out.println("Encerrando o sistema VidaPet. Ate logo!");

                default -> System.out.println("Opcao invalida. Tente novamente.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}

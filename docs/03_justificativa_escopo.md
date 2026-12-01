# Justificativa de Escopo e Suposições — Clínica Veterinária VidaPet

- **Aluno(a):** `Mateus Vaz Da Silva`
- **Disciplina:** `Projeto de Bloco Desenvolvimento Back-End` (`[Código da Disciplina]`)
- **Entrega:** TP1 | **Trilha:** Java 21 (LTS) → Spring Boot | **Versão:** 1.0

---

## 1. O que ficou DENTRO do escopo do TP1

O recorte do TP1 priorizou a base conceitual e a validação do ambiente antes de introduzir complexidade técnica:
- **Levantamento de requisitos completo do domínio** (RF, RN e RNF), servindo como referência para todo o bloco.
- **Modelagem UML de casos de uso** (atores Recepcionista e Veterinário + fluxos principais e alternativos).
- **Configuração da trilha Java 21 (LTS) + IntelliJ IDEA**, validada com compilação e execução local.
- **Programa standalone procedural em console (`src/Clinica.java`)**, sem POO, aplicando tipos primitivos, operadores e controle de fluxo para validar as regras de negócio da clínica em memória.

---

## 2. O que foi deixado para as próximas entregas (e por quê)

| Item fora do TP1 | Justificativa do Recorte |
| :--- | :--- |
| **Orientação a Objetos (classes `Animal`, `Veterinario`, `Consulta`)** | Deliberadamente adiada para a próxima etapa para respeitar a evolução incremental proposta na disciplina. |
| **Persistência em Banco de Dados** | No TP1 os dados permanecem apenas em memória; banco de dados e ORM serão integrados após a modelagem OO. |
| **API REST** | Será construída quando as regras de domínio estiverem estruturadas e testadas. |
| **Autenticação e Autorização real (Login/JWT)** | Documentada como RNF06 para a etapa web; no TP1 a verificação do veterinário (RN05) é simulada via confirmação do CRMV no console. |
| **Notificações automáticas (WhatsApp/E-mail)** | Embora o contexto cite consultas esquecidas, envios externos dependem de integrações fora do MVP; o sistema ataca o problema centralizando a agenda. |
| **Financeiro, prontuário completo e estoque** | Fora do domínio de agendamento especificado pelo professor. |

---

## 3. Suposições e Casos de Borda Interpretados

Como alguns detalhes operacionais ficaram implícitos na especificação, adotaram-se as seguintes suposições (sujeitas à calibração com o professor ao longo do bloco):

| Ponto da Especificação | Suposição Adotada | Motivo |
| :--- | :--- | :--- |
| **Expediente 08h–18h e duração de 30 min (RN01)** | Último início permitido às **17h30**, em blocos fixos de 30 min (`:00` e `:30`). | Garante que a consulta termine até as 18h00 e evita intervalos quebrados na agenda. |
| **Feriados e horário de almoço** | Não há bloqueio automático de feriados nem pausa de almoço nesta etapa; apenas dias úteis (seg–sex). | Não mencionados na especificação inicial; podem ser parametrizados futuramente. |
| **Datas que já passaram (RN03)** | Considera-se inválido tanto dia anterior quanto horário já transcorrido no dia atual. | Impede agendamentos impossíveis no mesmo dia. |
| **Horário de consulta cancelada (RN02)** | Ao cancelar uma consulta, o horário volta a ficar livre para o veterinário. | A regra restringe apenas duas consultas com situação `agendada` no mesmo horário. |
| **Unicidade do CRMV (RN07)** | Cada veterinário deve possuir CRMV único e positivo. | Evita ambiguidade na identificação da agenda e na RN05. |
| **Tutor como atributo de Animal** | Nome e telefone do tutor mantidos dentro de `Animal`, sem entidade `Tutor` separada inicialmente. | Segue fielmente o enunciado; eventual normalização ficará para a modelagem de banco de dados. |
| **Observações no atendimento (RN05)** | Texto livre registrado pelo veterinário ao concluir a consulta (obrigatoriedade a confirmar com o professor). | Atende ao fluxo descrito mantendo flexibilidade operacional. |

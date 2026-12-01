# Especificação de Casos de Uso (UML) - Clínica Veterinária VidaPet

- **Aluno(a):** `Mateus Vaz Da Silva`
- **Disciplina:** `Projeto de Bloco Desenvolvimento Back-End` (`[Código da Disciplina]`)
- **Entrega:** TP1 | **Trilha:** Java 21 (LTS) → Spring Boot | **Versão:** 1.0

---

## 1. Diagrama de Casos de Uso (UML)

![Diagrama de Casos de Uso - Clínica Veterinária VidaPet](diagrama_casos_de_uso.svg)

### Atores e Responsabilidades

| Ator | Casos de Uso Associados |
| :--- | :--- |
| **Recepcionista** | UC01 (Cadastrar Animal), UC02 (Cadastrar Veterinário), UC03 (Agendar Consulta), UC04 (Cancelar Consulta) |
| **Veterinário** | UC05 (Consultar Agenda do Dia), UC06 (Registrar Consulta Realizada) |

---

## 2. Especificação dos Cenários Principais

### UC03 - Agendar Consulta
- **Ator:** Recepcionista | **Referências:** RF05, RN01, RN02, RN03
- **Pré-condição:** Animal e veterinário já cadastrados no sistema.
- **Pós-condição:** Consulta registrada com duração de 30 min e situação `agendada`.

**Fluxo Principal:**
1. A recepcionista inicia o agendamento de consulta.
2. O sistema solicita animal, veterinário, data e horário.
3. A recepcionista informa os dados e confirma.
4. O sistema valida que a data/horário não estão no passado (RN03).
5. O sistema valida que é dia útil (seg–sex) entre 08h00 e 17h30, em blocos de 30 min (RN01).
6. O sistema verifica que o veterinário não possui outra consulta `agendada` no mesmo horário (RN02).
7. O sistema grava a consulta como `agendada` e exibe confirmação.

**Fluxos Alternativos:**
- **FA01 - Data no passado (Passo 4):** O sistema rejeita a data/horário, exibe mensagem de erro (RN03) e retorna ao Passo 2.
- **FA02 - Fora do expediente (Passo 5):** O sistema informa o horário de funcionamento (seg–sex, 08h–18h, 30 min) (RN01) e retorna ao Passo 2.
- **FA03 - Conflito de horário (Passo 6):** O sistema informa que o veterinário já está ocupado nesse horário (RN02) e retorna ao Passo 2.

---

### UC04 - Cancelar Consulta
- **Ator:** Recepcionista | **Referências:** RF06, RN04
- **Pré-condição:** Consulta cadastrada no sistema.
- **Pós-condição:** Consulta alterada para `cancelada` e horário liberado na agenda do veterinário.

**Fluxo Principal:**
1. A recepcionista seleciona a consulta que deseja cancelar.
2. O sistema verifica se a situação atual é `agendada` (RN04).
3. O sistema solicita confirmação e a recepcionista confirma.
4. O sistema altera a situação para `cancelada`, libera o horário e exibe confirmação.

**Fluxos Alternativos:**
- **FA01 - Consulta não está agendada (Passo 2):** Se a consulta já estiver `realizada` ou `cancelada`, o sistema bloqueia a operação, informa a regra (RN04) e encerra sem alterar dados.
- **FA02 - Desistência (Passo 3):** A recepcionista não confirma; o sistema mantém a consulta como `agendada`.

---

### UC06 - Registrar Consulta Realizada
- **Ator:** Veterinário | **Referências:** RF08, RF09, RN05
- **Pré-condição:** Veterinário identificado no sistema e consulta cadastrada.
- **Pós-condição:** Consulta alterada para `realizada` com as observações do atendimento registradas.

**Fluxo Principal:**
1. O veterinário seleciona uma consulta da sua agenda do dia.
2. O sistema verifica se o veterinário solicitante é o titular da consulta (RN05).
3. O sistema verifica se a situação atual é `agendada` (RN05).
4. O sistema solicita as observações do atendimento; o veterinário preenche e confirma.
5. O sistema altera a situação para `realizada`, salva as observações e exibe confirmação.

**Fluxos Alternativos:**
- **FA01 - Veterinário não é o titular (Passo 2):** O sistema bloqueia a ação, informa que apenas o veterinário da consulta pode finalizá-la (RN05) e encerra.
- **FA02 - Consulta não está agendada (Passo 3):** O sistema impede a alteração por já estar `realizada` ou `cancelada` (RN05) e encerra.

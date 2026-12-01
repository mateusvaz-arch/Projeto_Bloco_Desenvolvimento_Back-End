# Documento de Requisitos — Clínica Veterinária VidaPet

- **Aluno(a):** `Mateus Vaz Da Silva` 
- **Disciplina:** `Projeto de Bloco Desenvolvimento Back-End`
- **Entrega:** TP1 
- **Trilha:** Java 21 (LTS) → Spring Boot 
- **Versão:** 1.0

---

## 1. Objetivo
Informatizar o cadastro de **animais** e **veterinários** e a **agenda de consultas** da Clínica Veterinária VidaPet (cães e gatos), eliminando horários duplicados e consultas esquecidas causados pelo controle manual em caderno.

---

## 2. Entidades e Atores

- **Entidades:**
  - **Animal:** nome, espécie (`cão` ou `gato`), idade, nome do tutor e telefone do tutor.
  - **Veterinário:** nome e CRMV (único).
  - **Consulta:** animal, veterinário, data, horário, situação (`agendada`, `realizada` ou `cancelada`) e observações.
- **Atores:**
  - **Recepcionista:** cadastra animais e veterinários; agenda e cancela consultas.
  - **Veterinário:** consulta sua agenda do dia e registra consultas como realizadas com observações.

---

## 3. Requisitos Funcionais (RF)

| Código | Descrição | Ator | Regras | Prioridade |
| :--- | :--- | :--- | :--- | :--- |
| **RF01** | Cadastrar animal (nome, espécie cão/gato, idade, nome e telefone do tutor). | Recepcionista | RN06 | Essencial |
| **RF02** | Listar/consultar animais cadastrados. | Recepcionista | — | Essencial |
| **RF03** | Cadastrar veterinário (nome e CRMV). | Recepcionista | RN07 | Essencial |
| **RF04** | Listar/consultar veterinários cadastrados. | Recepcionista | — | Essencial |
| **RF05** | Agendar consulta (animal, veterinário, data e horário) com situação inicial `agendada`. | Recepcionista | RN01, RN02, RN03 | Essencial |
| **RF06** | Cancelar consulta agendada, alterando situação para `cancelada` e liberando o horário. | Recepcionista | RN04 | Essencial |
| **RF07** | Consultar lista de consultas cadastradas para conferência e localização. | Recepcionista | — | Importante |
| **RF08** | Consultar agenda do dia filtrada para o próprio veterinário. | Veterinário | — | Essencial |
| **RF09** | Marcar consulta como `realizada` registrando observações do atendimento. | Veterinário | RN05 | Essencial |

---

## 4. Regras de Negócio (RN)

| Código | Regra |
| :--- | :--- |
| **RN01** | Consultas duram 30 minutos, de segunda a sexta, das 08h00 às 18h00 (último início às 17h30). |
| **RN02** | Um veterinário não pode ter duas consultas `agendadas` na mesma data e horário. |
| **RN03** | Não é permitido agendar consultas em datas/horários que já passaram. |
| **RN04** | Só é possível cancelar uma consulta se ela estiver como `agendada`. |
| **RN05** | Só é possível marcar como `realizada` se estiver `agendada` e apenas pelo veterinário da consulta. |
| **RN06** | Apenas animais das espécies `cão` ou `gato` podem ser cadastrados. |
| **RN07** | O número de CRMV deve ser único por veterinário cadastrado. |

---

## 5. Requisitos Não Funcionais (RNF)

| Código | Categoria | Descrição | Prioridade |
| :--- | :--- | :--- | :--- |
| **RNF01** | Restrição Técnica | Desenvolver em **Java 21 (LTS)** evoluindo para **Spring Boot**. | Essencial |
| **RNF02** | Arquitetura | Evolução incremental: console procedural (TP1) → POO → banco de dados → API REST. | Essencial |
| **RNF03** | Usabilidade | Menus e mensagens de erro claros em português indicando a regra violada. | Essencial |
| **RNF04** | Desempenho | Consulta de agenda e validação de horários com resposta inferior a 2 segundos. | Importante |
| **RNF05** | Integridade | Impedir transições de estado inválidas e agendamentos duplicados. | Essencial |
| **RNF06** | Segurança | Autenticação e autorização por perfil (`Recepcionista`/`Veterinário`) na etapa web (RN05). | Essencial (Web) |
| **RNF07** | Portabilidade | Execução multiplataforma via JVM (Windows, Linux e macOS). | Importante |
| **RNF08** | Manutenibilidade | Boas práticas Java e versionamento no GitHub com pastas `docs/` e `src/`. | Essencial |

---

## 6. Matriz de Rastreabilidade (Referências do Enunciado)

| Entidade / Fluxo do Enunciado | Requisitos Funcionais | Regras de Negócio |
| :--- | :--- | :--- |
| Cadastro e consulta de **Animal** | RF01, RF02 | RN06 |
| Cadastro e consulta de **Veterinário** | RF03, RF04 | RN07 |
| Agendamento de **Consulta** | RF05, RF07 | RN01, RN02, RN03 |
| Cancelamento de **Consulta** | RF06, RF07 | RN04 |
| Agenda do dia e finalização pelo **Veterinário** | RF08, RF09 | RN05 |


### Referências: 

link: https://www.visual-paradigm.com/guide/uml-unified-modeling-language/what-is-uml/ \
link: https://www.markdownguide.org/basic-syntax/
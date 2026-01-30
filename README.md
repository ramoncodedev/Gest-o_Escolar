                                                                                                                                                                                                                                                                                     # 🎓 Sistema de Gestão Escolar

Um sistema completo de gestão escolar desenvolvido em Java, utilizando programação orientada a objetos e boas práticas de desenvolvimento.

## 📋 Sobre o Projeto

O **Sistema de Gestão Escolar** é uma aplicação console que permite gerenciar alunos, professores, turmas e notas de uma instituição de ensino. O sistema foi desenvolvido com foco em organização de código, uso de enums para type-safety, e arquitetura em camadas.

## ✨ Funcionalidades

### 👨‍🎓 Gestão de Alunos
- ✅ Cadastro de alunos com ID único automático
- ✅ Armazenamento de dados pessoais (nome, CPF, data de nascimento)
- ✅ Controle de status (ativo/inativo)
- ✅ Associação com turmas
- ✅ Histórico de notas

### 👨‍🏫 Gestão de Professores
- ✅ Cadastro de professores
- ✅ Associação com disciplinas (usando enum)
- ✅ Dados pessoais completos

### 🏫 Gestão de Turmas
- ✅ Criação de turmas em salas específicas
- ✅ Atribuição de professores às turmas
- ✅ Matrícula de alunos
- ✅ Controle de status (ativa/inativa)
- ✅ Encerramento de turmas

### 📊 Gestão de Notas
- ✅ Lançamento de notas por bimestre
- ✅ Visualização de boletim completo
- ✅ Cálculo automático de média
- ✅ Indicação de status (aprovado/recuperação/reprovado)

## 🏗️ Arquitetura do Projeto

O projeto segue uma arquitetura em camadas bem definida:

```
src/
├── app/                    # Camada de aplicação
│   ├── Main.java          # Ponto de entrada do sistema
│   └── TesteEnum.java     # Demonstração de uso de enums
│
├── model/                  # Camada de modelo (entidades)
│   ├── Aluno.java         # Entidade Aluno
│   ├── Professor.java     # Entidade Professor
│   ├── Turma.java         # Entidade Turma
│   ├── Disciplina.java    # Entidade Disciplina
│   └── Notas.java         # Entidade Notas
│
├── enums/                  # Enumerações
│   ├── MenuOpcao.java     # Opções do menu principal
│   ├── Disciplina.java    # Disciplinas disponíveis
│   ├── Sala.java          # Salas de aula
│   ├── Bimestre.java      # Bimestres escolares
│   └── Status.java        # Status (ativo/inativo)
│
├── service/                # Camada de serviço (lógica de negócio)
│   ├── AlunoService.java
│   ├── ProfessorService.java
│   ├── TurmaService.java
│   └── NotaService.java
│
├── repository/             # Camada de persistência (em memória)
│   ├── AlunoRepository.java
│   ├── Repository.java    # Repository de Professor
│   └── TurmaRepository.java
│
└── util/                   # Utilitários
    ├── EnumHelper.java    # Helper para trabalhar com enums
    └── IdGenerator.java   # Gerador de IDs únicos
```

## 🎯 Conceitos Aplicados

### 1. **Programação Orientada a Objetos**
- Encapsulamento (getters/setters)
- Herança e composição
- Polimorfismo (toString override)

### 2. **Enums com Comportamento**
- Enums com atributos e métodos
- Busca por código
- Exibição formatada de opções

### 3. **Arquitetura em Camadas**
- **Model**: Entidades de domínio
- **Repository**: Persistência de dados (em memória)
- **Service**: Lógica de negócio
- **App**: Interface com usuário

### 4. **Boas Práticas**
- Separação de responsabilidades
- Type-safety com enums
- Validação de dados
- Feedback claro ao usuário
- Geração automática de IDs

## 🚀 Como Executar

### Pré-requisitos
- Java JDK 8 ou superior
- IDE Java (IntelliJ IDEA, Eclipse, VS Code, etc.)

### Passos para Execução

1. **Clone ou baixe o projeto**
   ```bash
   cd Gestao_escolar
   ```

2. **Compile o projeto**
   ```bash
   javac -d out src/**/*.java
   ```

3. **Execute a aplicação**
   ```bash
   java -cp out app.Main
   ```

   Ou execute diretamente pela sua IDE, rodando a classe `Main.java`.

## 📖 Guia de Uso

### Menu Principal

Ao iniciar o sistema, você verá o seguinte menu:

```
========================
     GESTÃO ESCOLAR
========================
[1] - Cadastrar aluno
[2] - Cadastrar professor
[3] - Criar turma
[4] - Criar disciplina
[5] - Matricular aluno
[6] - Lançar nota
[7] - Ver boletim do aluno
[8] - Encerrar turma
[0] - Sair
============================
Escolha uma opção:
```

### Fluxo Recomendado

1. **Cadastre professores** (opção 2)
   - Informe nome, CPF, data de nascimento
   - Escolha a disciplina que o professor leciona

2. **Cadastre alunos** (opção 1)
   - Informe nome, CPF, data de nascimento
   - O sistema gera automaticamente um ID único

3. **Crie turmas** (opção 3)
   - Escolha uma sala disponível
   - Atribua um professor à turma

4. **Matricule alunos** (opção 5)
   - Selecione um aluno sem turma
   - Escolha a turma para matrícula

5. **Lance notas** (opção 6)
   - Selecione o aluno
   - Escolha o bimestre
   - Informe a nota (0 a 10)

6. **Visualize boletins** (opção 7)
   - Selecione o aluno
   - Veja todas as notas e a média final

## 📚 Disciplinas Disponíveis

O sistema possui as seguintes disciplinas pré-cadastradas:

1. Matemática
2. Português
3. Geografia
4. Educação Física
5. Inglês
6. Física

## 🏫 Salas Disponíveis

- 1º Ano A, B, C
- 2º Ano A, B, C
- 3º Ano A, B, C

## 📊 Sistema de Avaliação

- **Aprovado**: Média ≥ 7.0
- **Recuperação**: 5.0 ≤ Média < 7.0
- **Reprovado**: Média < 5.0

## 🔧 Tecnologias Utilizadas

- **Linguagem**: Java
- **Paradigma**: Orientação a Objetos
- **Persistência**: Em memória (ArrayList)
- **Interface**: Console (Scanner)
- **Gerenciamento de Datas**: java.time (LocalDate)

## 📝 Estrutura de Dados

### Aluno
```java
- id: Long (gerado automaticamente)
- nome: String
- cpf: String
- dataNascimento: LocalDate
- turma: Turma
- notas: List<Notas>
- status: Status
```

### Professor
```java
- nome: String
- cpf: String
- dataNascimento: LocalDate
- disciplina: Disciplina (enum)
```

### Turma
```java
- sala: Sala (enum)
- professor: Professor
- alunos: List<Aluno>
- status: Status
```

### Notas
```java
- aluno: Aluno
- bimestre: Bimestre (enum)
- valor: double (0-10)
```

## 🎓 Aprendizados e Destaques

### 1. **Uso Avançado de Enums**
O projeto demonstra como usar enums além de simples constantes:
- Enums com atributos (código, descrição)
- Métodos estáticos para busca
- Métodos de exibição formatada

### 2. **Geração Automática de IDs**
Implementação de um gerador de IDs thread-safe usando `synchronized`.

### 3. **Relacionamentos entre Entidades**
- Aluno ↔ Turma (bidirecional)
- Turma → Professor (unidirecional)
- Aluno → Notas (composição)

### 4. **Validações**
- Verificação de sala já ocupada
- Validação de notas (0-10)
- Verificação de alunos sem turma
- Validação de turmas ativas

## 🔮 Possíveis Melhorias Futuras

- [ ] Persistência em banco de dados
- [ ] Interface gráfica (JavaFX ou Swing)
- [ ] Relatórios em PDF
- [ ] Sistema de login e autenticação
- [ ] Histórico de alterações
- [ ] Exportação de dados (CSV, Excel)
- [ ] API REST para integração
- [ ] Testes unitários (JUnit)

## 👨‍💻 Autor

Ramonocode
Desenvolvido como projeto de estudo de Java e Programação Orientada a Objetos.

## 📄 Licença

Este projeto é de código aberto e está disponível para fins educacionais.

---

**Desenvolvido com ☕ e Java**

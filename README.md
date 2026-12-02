# Sistema de Gestão Educacional (SGE)

Atividade MAPA - Sistema de Gestão Educacional orientado a objetos

## Estrutura do Projeto

```
src/
├── model/
│   ├── Aluno.java
│   ├── Professor.java
│   ├── Curso.java
│   ├── CursoPresencial.java
│   ├── CursoEAD.java
│   ├── Turma.java
│   ├── Avaliacao.java
│   ├── Usuario.java
│   ├── AlunoUsuario.java
│   ├── ProfessorUsuario.java
│   └── AdministradorUsuario.java
├── service/
│   └── SistemaEducacional.java
└── ui/
    ├── MenuPrincipal.java
    └── TestSystem.java
```

## Compilacao

```bash
javac "src/model/*.java" "src/service/*.java" "src/ui/*.java" -d bin
```

## Execubcao

```bash
# Testes automatizados
java -cp bin ui.TestSystem

# Menu interativo
java -cp bin ui.MenuPrincipal
```

## Fases Implementadas

1. Fase 1: Modelagem Inicial (Classes e Objetos)
2. Fase 2: Estrutura Academica (associacoes e Relacionamentos)
3. Fase 3: Controle de Avaliacoes (Encapsulamento)
4. Fase 4: Diferentes Tipos de Cursos (Heranca e Polimorfismo)
5. Fase 5: Autenticacao e Perfis (Interfaces e Abstracao)
6. Fase 6: Relatorios e Estatisticas (Polimorfismo e Lacoss)
7. Fase 7: Arquitetura em Camadas

## Autores

Desenvolvido por: MIGUE

# Sistema de Gestão Educacional (SGE) - Spring Boot 3.4.0

Atividade MAPA - Sistema de Gestão Educacional orientado a objetos com Spring Boot 3.4.0

## Estrutura do Projeto

```
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── sistema/
│   │           └── educacional/
│   │               ├── EducacionalApplication.java
│   │               ├── model/
│   │               │   ├── Aluno.java
│   │               │   ├── Professor.java
│   │               │   ├── Curso.java
│   │               │   ├── CursoPresencial.java
│   │               │   ├── CursoEAD.java
│   │               │   ├── Turma.java
│   │               │   ├── Avaliacao.java
│   │               │   ├── Usuario.java
│   │               │   └── AdministradorUsuario.java
│   │               ├── repository/
│   │               │   ├── RepositorioDados.java
│   │               │   └── AdministradorRepositoryImpl.java
│   │               ├── service/
│   │               │   └── SistemaEducacional.java
│   │               └── ui/
│   │                   └── MenuPrincipal.java
│   └── resources/
└── test/
    └── java/
```

## Compilação e Execução

### Pré-requisitos
- Maven 3.6+ instalado
- Java 17+

### Compilação
```bash
mvn clean compile
```

### Execução
```bash
mvn spring-boot:run
```

### Testes
```bash
mvn test
```

## Fases Implementadas

1. Fase 1: Modelagem Inicial (Classes e Objetos)
2. Fase 2: Estrutura Acadêmica (associações e Relacionamentos)
3. Fase 3: Controle de Avaliações (Encapsulamento)
4. Fase 4: Diferentes Tipos de Cursos (Herança e Polimorfismo)
5. Fase 4: Autenticação e Perfis (Interfaces e Abstração)
6. Fase 6: Relatórios e Estatísticas (Polimorfismo e Listas)
7. Fase 7: Arquitetura em Camadas (Spring Boot)

## Desenvolvido por: Miguel Stael


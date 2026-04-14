# Teste Prático - Iniflex (Sistema de Gestão de Funcionários)

Este projeto foi desenvolvido como parte do teste prático para a vaga de **Desenvolvedor de Software Júnior**. O objetivo do sistema é gerenciar uma lista de funcionários, realizando operações de inserção, remoção, agrupamento e cálculos financeiros.

## Tecnologias e Conceitos Utilizados

* **Linguagem:** Java 17.0.18
* **Arquitetura:** MVC (Model-View-Controller) para separação de responsabilidades.
* **Manipulação de Datas:** API `java.time` (`LocalDate`).
* **Precisão Numérica:** `BigDecimal` para cálculos monetários (seguindo boas práticas contábeis).
* **Estruturas de Dados:** `List`, `Map` e `Stream API` para manipulação e agrupamento de dados.

##  Estrutura do Projeto

O projeto está organizado da seguinte forma para facilitar a manutenção:

* `model`: Contém as entidades básicas (`Pessoa` e `Funcionario`).
* `controller`: Centraliza a lógica de negócio e processamento dos dados.
* `view`: Classe `Principal` que interage com o usuário e exibe os resultados.

##  Como Executar

Certifique-se de ter o JDK instalado em sua máquina.

1. Clone o repositório ou baixe os arquivos.
2. Acesse o diretório `src`:
     ```bash
     cd src
3. Compile o projeto:
     ```bash
     javac model/*.java controller/*.java view/*.java

4. Execute a aplicação:
    ```bash
   java view.Principal

##  Requisitos Implementados
* Inserção de funcionários com nomes, datas e salários específicos.

* Remoção de funcionário por nome.

* Formatação de saída para datas (dd/mm/aaaa) e valores monetários (padrão brasileiro).

* Atualização salarial (aumento de 10%).

* Agrupamento de funcionários por função (Map).

* Filtro de aniversariantes (meses 10 e 12).

* Identificação do funcionário com maior idade.

* Ordenação alfabética da lista.

* Cálculo do total da folha de pagamento.

* Cálculo de equivalência em salários mínimos por funcionário.

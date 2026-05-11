klelson rodrigues-recuperacao-c24-tdwm-efg
# SmartTask - Gerenciador de Tarefas 📝

## 1. Descrição do Aplicativo
O **SmartTask** é um aplicativo Android funcional desenvolvido como projeto final da disciplina de Desenvolvimento Android. Ele permite que o usuário gerencie as suas tarefas diárias de forma eficiente, simulando um cenário de desenvolvimento profissional real.

## 2. Funcionalidades Implementadas
Seguindo os requisitos mínimos obrigatórios do projeto, o aplicativo conta com:
* Cadastrar novas tarefas: Interface dedicada para inclusão de itens.
* Visualizar lista: Exibição dinâmica de todas as tarefas cadastradas na tela inicial.
* Editar tarefas: Possibilidade de alterar informações de tarefas existentes.
* Excluir tarefas: Remoção de itens da lista.
* Marcar como concluídas: Controle de status com alteração visual para diferenciar tarefas pendentes de concluídas.
* Persistência de dados: Armazenamento local utilizando **Room (SQLite)**.
* Navegação intuitiva: Uso de Activities para transição organizada entre as telas de listagem e cadastro.

## 3. Tecnologias e Ferramentas
* Linguagem: Kotlin.
* Ferramenta de Desenvolvimento: Android Studio.
* Banco de Dados: SQLite.
 

## 4. Organização do Projeto
O código foi organizado seguindo a separação de responsabilidades em pacotes, conforme exigido nas diretrizes:
* activities: Contém as classes das telas do aplicativo.
* models: Define a estrutura de dados da Tarefa (Task).
* database: Gerencia a persistência de dados e a configuração do banco de dados.
* utils: Classes e funções utilitárias de suporte ao código principal.

## 5. Instruções para Execução
1. Clone este repositório do GitHub.
2. Abra o projeto no Android Studio.
3. Aguarde a sincronização do Gradle para descarregar as dependências necessárias.
4. Execute o aplicativo num emulador ou dispositivo físico através do botão "Run".

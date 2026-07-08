# Sistema de Gestão

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/javafx-%23FF0000.svg?style=for-the-badge&logo=javafx&logoColor=white)
![Windows](https://img.shields.io/badge/Windows-0078D6?style=for-the-badge&logo=windows&logoColor=white)
![JavaFX](https://img.shields.io/badge/javafx-%23FF0000.svg?style=for-the-badge&logo=javafx&logoColor=white)

<details>
  <summary><h2>Português</h2></summary>

  <br>

  <h1>Sistema de Gestão</h1>

  Este repositório contém o código-fonte de um sistema de gerenciamento baseado em Java, estruturado como um projeto do Apache NetBeans. O projeto, denominado `project-ERP`, encontra-se em fase inicial de desenvolvimento, fornecendo uma estrutura base para uma aplicação de ERP (*Enterprise Resource Planning*) ou de gerenciamento de ordens de serviço.
  
  ## Estrutura do Projeto
  
  O código-fonte está organizado em diversos pacotes, delineando a arquitetura pretendida para o sistema:
  ```plaintext
  ├── Source Packages
  │ │
  │ ├── br.com.infox.icones
  │ │ (Ícones utilizados pela interface)
  │ │
  │ ├── br.com.infox.model
  │ │ └── ModuloConexao.java
  │ │
  │ ├── br.com.infox.view
  │ │ ├── TelaLogin.java
  │ │ ├── TelaPrincipal.java
  │ │ ├── TelaCliente.java
  │ │ ├── TelaUsuario.java
  │ │ ├── TelaOS.java
  │ │ └── TelaSobre.java
  │ │
  │ └── reports
  │ (Relatórios do sistema)
  │
  └── Librar
  ```

  ## Primeiros Passos
  
  Este projeto está configurado para ser compilado e executado utilizando a IDE Apache NetBeans.
  
  ### Pré-requisitos
  
  -   Java Development Kit (JDK)
  -   [Apache NetBeans IDE](https://netbeans.apache.org/)
  
  ### Compilando o Projeto
  
  1.  Clone o repositório para sua máquina local:
      ```sh
      git clone https://github.com/gabrielnatpr0/management-system.git
      ```
  2.  Abra a IDE Apache NetBeans.
  3.  Vá em `File` > `Open Project...` (Arquivo > Abrir Projeto...).
  4.  Navegue até o diretório raiz do repositório clonado e selecione-o.
  5.  A IDE reconhecerá automaticamente a estrutura do projeto.
  6.  Para compilar o projeto, clique com o botão direito no projeto `project-ERP` no navegador "Projects" (Projetos) e escolha **Clean and Build** (Limpar e Construir).
  
  O processo de compilação é gerenciado pelo Apache Ant, utilizando o arquivo `build.xml`. Uma build bem-sucedida criará um diretório `dist` contendo o arquivo JAR distribuível.

</details>

<details>
  <summary><h2>inglês</h2></summary>

  <br>

  <h1>Management System</h1>
  
  This repository contains the source code for a Java-based management system, structured as an Apache NetBeans project. The project, named `project-ERP`, is in its initial development phase, providing a foundational structure for an Enterprise Resource Planning (ERP) or service order management application.
  
  ## Project Structure
  
  The source code is organized into several packages, outlining the intended architecture of the system:

  src:
  ```plaintext
  ├── Source Packages
  │ │
  │ ├── br.com.infox.icones
  │ │ (Ícones utilizados pela interface)
  │ │
  │ ├── br.com.infox.model
  │ │ └── ModuloConexao.java
  │ │
  │ ├── br.com.infox.view
  │ │ ├── TelaLogin.java
  │ │ ├── TelaPrincipal.java
  │ │ ├── TelaCliente.java
  │ │ ├── TelaUsuario.java
  │ │ ├── TelaOS.java
  │ │ └── TelaSobre.java
  │ │
  │ └── reports
  │ (Relatórios do sistema)
  │
  └── Libraries
  ```

  ## Getting Started
  
  This project is configured to be built and run using the Apache NetBeans IDE.
  
  ### Prerequisites
  
  -   Java Development Kit (JDK)
  -   [Apache NetBeans IDE](https://netbeans.apache.org/)
  
  ### Building the Project
  
  1.  Clone the repository to your local machine:
      ```sh
      git clone https://github.com/gabrielnatpr0/management-system.git
      ```
  2.  Open Apache NetBeans IDE.
  3.  Go to `File` > `Open Project...`.
  4.  Navigate to the cloned repository's root directory and select it.
  5.  The IDE will automatically recognize the project structure.
  6.  To build the project, right-click on the `project-ERP` project in the "Projects" navigator and choose **Clean and Build**.
  
  The build process is managed by Apache Ant, using the `build.xml` file. A successful build will create a `dist` directory containing the distributable JAR file.

</details>


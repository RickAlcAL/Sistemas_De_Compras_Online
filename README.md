# Sistema de Compra Online 🛒

Um sistema de terminal simples e eficiente para simulação de finalização de compras em uma loja virtual, desenvolvido em Java. O projeto foca nos pilares da Programação Orientada a Objetos (POO), utilizando a separação de responsabilidades entre entidades, regras de negócio e a interface com o usuário.

## 🛠️ Tecnologias Utilizadas

* **Java SE** (Versão 11 ou superior)
* **Scanner** (Captura de dados no console)
* **Random** (Simulação de geração de dados do pedido)

## 📐 Arquitetura do Projeto

O sistema é dividido em pacotes para garantir a organização e modularidade do código:

* **`Entities`**: Contém as classes que representam o núcleo do sistema (`Produto`, `Cliente`, `Carrinho`, `Pagamento`).
* **`MenuCompra`**: Objeto responsável por gerenciar a interface de usuário (CLI) e orquestrar o fluxo de compra.
* **`Main`**: Classe de entrada que apenas instancia o objeto do menu e inicia a aplicação.

## 🚀 Como Executar o Projeto

1. Certifique-se de ter o **JDK** instalado em sua máquina.
2. Clone o repositório:
   ```bash
   git clone [https://github.com/RickAlcAL/Sistemas_De_Compras_Online.git](https://github.com/RickAlcAL/Sistemas_De_Compras_Online.git)

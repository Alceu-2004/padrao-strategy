# 🍽️ Sistema de Recomendação de Alimentação

## 📌 Descrição do Projeto

Este projeto consiste em um sistema simples de recomendação de dietas baseado no perfil do usuário. A aplicação permite selecionar diferentes estratégias de recomendação alimentar em tempo de execução, retornando sugestões de dieta conforme a estratégia escolhida.

O objetivo principal desse projeto e demonstrar, de forma prática, a aplicação do Padrão Strategy, que permite encapsular diferentes algoritmos de recomendação alimentar, permitindo que eles sejam trocados dinamicamente durante a execução do sistema.

---

## 🖼️ Diagrama de Classes

![Diagrama de Classes](docs/diagrama-classe.png)

---

## 📁 Estrutura do Projeto

```
src/
└── main/
    ├── app/
    │   └── Main.java
    │
    ├── context/
    │   └── RecomendadorAlimentar.java
    │
    ├── strategy/
    │   ├── DietStrategy.java
    │   ├── DietFitnessStrategy.java
    │   ├── DietEconomicaStrategy.java
    │   ├── DietVeganaStrategy.java
    │   └── DietCaloricaStrategy.java
    │
    └── model/
        └── Usuario.java

└── test/
    ├── context/
    ├── strategy/
    └── model/
```

---

## ▶️ Como Executar o Projeto

### ✔ Pré-requisitos

* Java JDK 8 ou superior
* IntelliJ IDEA (ou outra IDE Java)

---

### 🚀 Executando a aplicação

1. Abra o projeto na IntelliJ
2. Navegue até o arquivo:

```
src/main/app/Main.java
```

3. Clique com o botão direito → **Run 'Main.main()'**

---

### 📌 Saída esperada

```
Recomendação para Alceu:
Dieta Fitness: Frango, batata doce, ovos e vegetais.
----------------------
Recomendação para Alceu:
Dieta Econômica: Arroz, feijão, ovos e legumes.
----------------------
Recomendação para Alceu:
Dieta Vegana: Grãos, tofu, vegetais e frutas.
----------------------
Recomendação para Alceu:
Dieta Calórica: Controle de calorias com base no peso e altura.
```

---

## 🧪 Como Executar os Testes

### ✔ Usando IntelliJ

1. Navegue até a pasta:

```
src/test/
```

2. Clique com o botão direito na pasta `test`
3. Selecione: **Run Tests**

---

### ✔ Alternativa (classe específica)

* Clique com botão direito em qualquer classe de teste
* Selecione: **Run 'NomeDaClasseTest'**

---

## 📊 Cobertura de Testes

O projeto possui testes para:

* ✔ Estratégias de dieta
* ✔ Classe de contexto (RecomendadorAlimentar)
* ✔ Modelo de usuário

Os testes garantem que:

* As estratégias retornam resultados esperados
* O padrão Strategy funciona corretamente
* A troca de estratégias ocorre em tempo de execução

# 💼 Sistema de Folha de Pagamento em Java

Este projeto foi desenvolvido com o objetivo de praticar **Programação Orientada a Objetos (POO)**, aplicando conceitos fundamentais como **herança, polimorfismo, encapsulamento e abstração**.  
O sistema simula um **módulo de folha de pagamento**, onde diferentes tipos de empregados são tratados de forma genérica, demonstrando o poder do **polimorfismo** em Java.

---

## 📚 Conceitos aplicados

- **Herança:** as classes específicas (`SalariedEmployee`, `HourlyEmployee`, `CommissionEmployee`, `BasePlusCommissionEmployee`) herdam atributos e comportamentos da superclasse `Employee`.  
- **Polimorfismo:** permite tratar objetos de diferentes subclasses de maneira uniforme, chamando métodos que se comportam de forma distinta conforme o tipo real do objeto.  
- **Encapsulamento:** os atributos são protegidos e acessados via getters e setters, garantindo segurança e consistência dos dados.  
- **Abstração:** a classe `Employee` define uma estrutura genérica para todos os tipos de empregados.

---

## 🧩 Estrutura do projeto

```
├── Employee.java
├── SalariedEmployee.java
├── HourlyEmployee.java
├── CommissionEmployee.java
├── BasePlusCommissionEmployee.java
├── PayrollSystemTest.java
└── PolymorphismTest.java
```

**Descrição das principais classes:**
- **Employee:** classe base que representa um funcionário genérico.  
- **SalariedEmployee:** funcionário assalariado, com pagamento fixo semanal.  
- **HourlyEmployee:** funcionário horista, com pagamento baseado em horas trabalhadas.  
- **CommissionEmployee:** funcionário comissionado, cujo pagamento depende das vendas.  
- **BasePlusCommissionEmployee:** funcionário comissionado que também recebe um salário-base.  
- **PayrollSystemTest / PolymorphismTest:** classes de teste para demonstrar o uso do polimorfismo e calcular pagamentos de diferentes tipos de empregados.

---

## 💡 O que este projeto demonstra

- Como o **polimorfismo** simplifica o código, permitindo usar um mesmo método (`earnings()`, por exemplo) para diferentes tipos de empregados.  
- A importância da **organização hierárquica de classes** para representar entidades do mundo real.  
- O uso prático de **sobrescrita de métodos** e **chamadas dinâmicas** em Java.

---

## 🖥️ Tecnologias utilizadas

- **Java 11**
- **IntelliJ IDEA**

---

## 🚀 Como executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/SEU_USUARIO/payroll-system-java.git
   ```
2. Abra o projeto na **IntelliJ IDEA**.
3. Compile e execute a classe `PayrollSystemTest` ou `PolymorphismTest`.
4. Observe os diferentes cálculos de pagamento exibidos no console.

---

## 🧠 Autor

Desenvolvido por **Gabriel Almeida** 💻  
📌 Projeto de estudo sobre **Polimorfismo e Herança em Java**, aplicado a um sistema de folha de pagamento.  

---

## 📖 Créditos

Este projeto foi inspirado em um exercício presente no livro  
**_Java: Como Programar_ — Paul Deitel & Harvey Deitel**,  
referência fundamental para o aprendizado de Programação Orientada a Objetos com Java.

---

### 🏷️ Tags
`Java` `POO` `Polimorfismo` `Herança` `Abstração` `Encapsulamento` `Back-End` `Estudos` `Deitel`

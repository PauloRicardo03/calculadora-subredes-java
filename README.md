#Calculadora de Sub-redes IPv4 em Java

## Objetivo do Projeto
Este projeto é uma aplicação de terminal em Java desenvolvida para automatizar cálculos de infraestrutura de redes. O objetivo principal é receber o prefixo CIDR de uma rede e retornar imediatamente a Máscara de Sub-rede correspondente e o número de Hosts Válidos, facilitando o planejamento de endereçamento IP.

##  Ferramentas Utilizadas
* **Linguagem:** Java (JDK)
* **Conceitos Aplicados:** Lógica de programação, manipulação de entradas do usuário (Scanner) e operadores *bitwise* (deslocamento de bits).

##  Como Executar
1. Certifique-se de ter o Java (JDK) instalado na sua máquina.
2. Clone este repositório ou baixe o arquivo `CalculadoraSubrede.java`.
3. Abra o terminal na pasta do arquivo e compile o código:
   `javac CalculadoraSubrede.java`
4. Execute a aplicação:
   `java CalculadoraSubrede`
5. Siga as instruções no terminal informando o prefixo da rede.

##  Principais Aprendizados
* Consolidação dos fundamentos da linguagem Java (estruturas de controle, métodos estáticos e I/O).
* Compreensão profunda de como as máscaras de rede funcionam em nível binário, aplicando operadores *bitwise* (`<<`, `&`) para converter inteiros em formato decimal pontuado (IPv4).
* Integração de conhecimentos de Infraestrutura e Redes com a lógica de Desenvolvimento de Software.

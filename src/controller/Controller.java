package controller;

public class Controller {
    public int factorial(int value) {
        /*
            CONDIÇÃO DE PARADA:
                Caso o valor da variável "value" seja 1.

            COMO ESCREVER A FUNÇÃO PARA O TERMO N EM FUNÇÃO DO TERMO ANTERIOR:
                "n", no caso, "value", se for, por exemplo, 10, será para "value * factorial(--value)" como
                "10 * factorial (9)", e quando o valor chegar a 1 ele voltará o próprio valor, ou seja, a chamada anterior da função
                receberá "return 2 * 1". E a anterior receberá "return 3 * factorial(--3)", ou seja, "return 3 * (o resultado da anterior,
                no caso, 2)" e assim por diante.
        */
        return value == 1 ? 1 : value * factorial(--value);
        /*
        if (value == 2) {
            return 1;
        }
        
        return value * factorial(--value);
        */
    }
}
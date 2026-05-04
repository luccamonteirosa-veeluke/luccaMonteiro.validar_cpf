import static java.lang.IO.*;
void main() {
String cpf = readln("insira um CPF:  ");
if (cpf.length() != 11){
    println("CPF invalido");
    return;
}
//primeiro digito//
    int soma = 0;

for (int i =0 ; i < 9; i++  ){
    int numero = cpf.charAt(i) - '0';
    soma += numero * (10- i);
}
    int resto = soma % 11;
    int dig1;

    if (resto < 2) {
        dig1 = 0;
    } else {
        dig1 = 11 - resto;
    }

    // 2º dígito
    soma = 0;

    for (int i = 0; i < 10; i++) {
        int numero = cpf.charAt(i) - '0';
        soma += numero * (11 - i);
    }

    resto = soma % 11;

    int dig2;

    if (resto < 2) {
        dig2 = 0;
    } else {
        dig2 = 11 - resto;
    }

    // comparação
    int ultimo1 = cpf.charAt(9) - '0';
    int ultimo2 = cpf.charAt(10) - '0';

    if (dig1 == ultimo1 && dig2 == ultimo2) {
        println("CPF válido!");
    } else {
        println("CPF inválido!");
    }
}

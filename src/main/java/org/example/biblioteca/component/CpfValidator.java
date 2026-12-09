package org.example.biblioteca.component;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class CpfValidator {
    public boolean validator(String cpf) {
        if (cpf == null) {
            log.debug("Validador de CPF falhou: Valor nulo recebido");
            return false;
        }

        String digits = cpf.replaceAll("\\D", "");

        if (digits.length() != 11) {
            log.debug("Validador de CPF falhou: Tamanho invalido (lenght={})", digits.length());
            return false;
        }

        if (digits.chars().distinct().count() == 1) {
            log.debug("Validador de CPF falhou: Sequência de dígitos repetidos");
            return false;
        }

        boolean isValid = calculateDigits(digits);
        if (!isValid) {
            log.debug("Validação de CPF falhou no calculo dos dígitos verificadores. prefixo={}***", digits.substring(0, 3));
        }
        return isValid;

    }

    private boolean calculateDigits(String digits) {
        int soma = 0;
        int peso = 10;
        for (int i = 0; i < 9; i++) {
            int num = Character.getNumericValue(digits.charAt(i));
            soma += (num * peso);
            peso--;
        }

        int resto = 11 - (soma % 11);
        char digito10 = (resto == 10 || resto == 11) ? '0' : (char) (resto + '0');

        soma = 0;
        peso = 11;
        for (int i = 0; i < 10; i++) {
            int num = Character.getNumericValue(digits.charAt(i));
            soma += (num * peso);
            peso--;
        }

        resto = 11 - (soma % 11);
        char digito11 = (resto == 10 || resto == 11) ? '0' : (char) (resto + '0');

        return (digito10 == digits.charAt(9)) && (digito11 == digits.charAt(10));
    }
}

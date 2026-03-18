package com.proxaniversario;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.Period;

public class proxaniversario {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        LocalDate dataAtual = LocalDate.now();
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        System.out.print("Digite sua data de nascimento (dd/mm/aaaa): ");
        String dataInput = leitor.nextLine();
        leitor.close();
        
        LocalDate dataNascimento = LocalDate.parse(dataInput, formatador);
        
        Period idade = Period.between(dataNascimento, dataAtual); 
        System.out.println("Voce tem " + idade.getYears() + " anos " + idade.getMonths() + " meses " + "e " + idade.getDays() + " dias."); 
        
        LocalDate aniversarioEsteAno = dataNascimento.withYear(dataAtual.getYear());
        LocalDate proximoAniversario;
        
        if (aniversarioEsteAno.isBefore(dataAtual)) {
    proximoAniversario = aniversarioEsteAno.plusYears(1);
    } else {
    proximoAniversario = aniversarioEsteAno;   
    }

    Period tempoRestante = Period.between(dataAtual, proximoAniversario);
    System.out.println("Faltam " + tempoRestante.getMonths() + " meses e " + tempoRestante.getDays() + " dias para seu próximo aniversário.");

 }
}

package br.com.wsousa;

import java.util.HashSet;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            listaDePessoas();
    }

    private static void listaDePessoas() {
        Set<Pessoa> povo = new HashSet<>();
        System.out.println("**** Todas as pessoas ****");

        Pessoa a = new Pessoa("João", "Masculino");
        Pessoa b = new Pessoa("Rita", "Feminino");
        Pessoa c = new Pessoa("José", "Masculino");
        Pessoa d = new Pessoa("Florentina", "Feminino");
        Pessoa e = new Pessoa("João", "Masculino");
        Pessoa f = new Pessoa("Cassia", "Feminino");
        Pessoa j = new Pessoa("Maria", "Feminino");

        povo.add(a);
        povo.add(b);
        povo.add(c);
        povo.add(d);
        povo.add(e);
        povo.add(f);
        povo.add(j);

        povo.forEach(p -> System.out.println(p.getNome()));

        Set<Pessoa> masculinos = new HashSet<>();
        Set<Pessoa> femininos = new HashSet<>();

       for(Pessoa p : povo){
           if(p.getSexo().equalsIgnoreCase("Masculino")){
               masculinos.add(p);
           } else if(p.getSexo().equalsIgnoreCase("Feminino")){
               femininos.add(p);
           }
       }

       System.out.println("\n Pessoas do sexo Masculino: ");
       masculinos.forEach(p -> System.out.println(p.getNome()));

       System.out.println("\n Pessoas do sexo Feminino: ");
       femininos.forEach(p -> System.out.println(p.getNome()));

    }
}
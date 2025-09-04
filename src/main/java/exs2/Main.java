package exs2;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Aluno> turmaBD = new HashSet<>();
        turmaBD.add(new Aluno("A", 10,"A"));
        turmaBD.add(new Aluno("B", 20,"C"));
        turmaBD.add(new Aluno("C", 30,"E"));

        Set<Aluno> turmaED = new HashSet<>();
        turmaED.add(new Aluno("B",20, "C"));
        turmaED.add(new Aluno("F",30, "F"));

        turmaBD.forEach(aluno -> System.out.println(aluno));
    }
}

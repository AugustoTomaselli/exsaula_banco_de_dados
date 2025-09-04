package exs1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Candidato> lista = new ArrayList<>();
        lista.add(new Candidato("Augusto" ,6.5,12));
        lista.add(new Candidato("davi" ,3.5,2));
        lista.add(new Candidato("cesar" ,4.5,12));
        lista.add(new Candidato("vovó" ,5.5,20));

        //criterio de ordenção

        Comparator<Candidato>criterio = Comparator.comparing(Candidato::getNotatecnica)
                .thenComparing(Candidato::getAnosExperiencia).reversed()
                .thenComparing(Candidato::getNome);

        //aplicar  o criterio de ordenação

        lista.sort(criterio);

        //lista de candidatos apos aplicar o criterio de ordenação
        lista.forEach(candidato -> System.out.println(candidato));
    }
}

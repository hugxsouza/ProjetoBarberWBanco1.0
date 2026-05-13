package model;
import java.util.List;
import java.util.ArrayList;

public class Agenda {
    private static List<String> agendaLista = new ArrayList<>();

    public static List<String> getAgendaLista() {
        return agendaLista;
    }

    public static void setAgendaLista(List<String> novaLista) {
        agendaLista = novaLista;
    }

    public static void adicionarItem(String item) {
        agendaLista.add(item);
    }

    public static void exibirItens() {
        for (String item : agendaLista) {
            System.out.println(item);
        }
   }

    //CLASSE FEITA JUNTO A PROFESSORA.
}

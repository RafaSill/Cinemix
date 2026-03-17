package Classes;

import java.util.ArrayList;
import java.util.List;

public class ListaFilmes {
    private static final List<Filmes> lista =  new ArrayList();
    
    //METODO PARA ACESSAR A LISTA E ADICIONARMOS NOVOS ITENS
    public static List<Filmes> listar(){
        return lista;
    }
    //METODO PARA ADICIONAR NOVOS FILMES
    public static void adicionar(Filmes filmes){
        lista.add(filmes);
    }
    public static void remover(int index){
        lista.remove(index);
        if (index >= 0 && index < lista.size()) {
            lista.remove(index);
        }
    }
}

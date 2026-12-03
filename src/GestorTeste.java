package src;

/**
 * Verificação rápida sem interface gráfica: java -ea -cp out src.GestorTeste (a partir da raiz)
 */
public class GestorTeste {
    public static void main(String[] args) {
        GestorEmpresas gestor = new GestorEmpresas();
        gestor.carregarDadosTexto();
        assert gestor.getEmpresas().size() == 18;

        Empresa cafe = gestor.getEmpresas().stream().filter(e -> e instanceof Cafe).findFirst().orElseThrow();
        // fórmula do enunciado: cafés por dia x faturação anual por café vendido por dia
        assert cafe.receitaAnual() == ((Cafe) cafe).getNumMedCafes() * cafe.getFaturacaoMedia();

        String indicadores = gestor.indicadores();
        assert indicadores.contains("Restaurante Fast-Food") && indicadores.contains("capacidade de clientes");
        System.out.println(indicadores);
        System.out.println("OK");
    }
}

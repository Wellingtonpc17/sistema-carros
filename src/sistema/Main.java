package sistema;

public class Main {
    public static void main(String[] args) {
        Vendedor vendedor1 = new Vendedor("Jairo", 5001);
        Vendedor vendedor2 = new Vendedor("Kauan", 5002);

        Cliente cliente1 = new Cliente("Matheus", 101);
        Cliente cliente2 = new Cliente("Wellington", 102);

        Automovel carro = new Carro();
        Automovel caminhao = new Caminhao();

        Venda venda1 = new Venda(cliente1, carro, 1, 55000.00);
        Venda venda2 = new Venda(cliente2, caminhao, 1, 135000.00);

        System.out.println("--- SISTEMA VIA CARROS ---");
        System.out.println("=== OPERACAO 1 ===");
        System.out.println("Vendedor: " + vendedor1.getNome() + " (Cod: " + vendedor1.getCodFunc() + ")");
        System.out.println("Cliente: " + venda1.getCliente().getNome());
        System.out.println("Veiculo: " + venda1.getAutomovel().getClass().getSimpleName());
        System.out.println("Valor da Venda: R$ " + venda1.calcularTotal());
        
        System.out.println("\n===================\n");
        
        System.out.println("=== OPERACAO 2 ===");
        System.out.println("Vendedor: " + vendedor2.getNome() + " (Cod: " + vendedor2.getCodFunc() + ")");
        System.out.println("Cliente: " + venda2.getCliente().getNome());
        System.out.println("Veiculo: " + venda2.getAutomovel().getClass().getSimpleName());
        System.out.println("Valor da Venda: R$ " + venda2.calcularTotal());
    }
}
public class Main {
    public static void main(String[] args) {
        FabricaConexion sqlite = new FabricaSQLite();
        FabricaConexion postgres = new FabricaPostgreSQL();
        System.out.println(sqlite.construir().probarConsulta());
        System.out.println(postgres.construir().probarConsulta());
    }
}

public class FabricaPostgreSQL extends FabricaConexion { protected ConexionBD crearConexion() { return new ConexionPostgreSQL(); } }

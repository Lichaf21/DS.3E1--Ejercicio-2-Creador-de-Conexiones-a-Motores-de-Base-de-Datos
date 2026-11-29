public abstract class FabricaConexion {
    protected abstract ConexionBD crearConexion();
    public final ConexionBD construir() { ConexionBD c = crearConexion(); if (c == null) throw new IllegalStateException("Conexión nula"); return c; }
}

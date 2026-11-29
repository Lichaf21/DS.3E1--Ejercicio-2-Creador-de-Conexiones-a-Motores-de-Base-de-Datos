# DS.3E1--Ejercicio-2-Creador-de-Conexiones-a-Motores-de-Base-de-Datos

#### **Explicación y Razonamiento de la Solución**

&gt; **Razonamiento:** Para desacoplar la lógica de negocio de la instanciación concreta de motores de base de datos, se aplicó el patrón **Factory Method**:

* **Interfaz de Producto (** **ConexionBD** **):** Define el contrato uniforme (`ejecutarConsultaPrueba()`) para que los clientes interactúen con cualquier motor sin conocer sus detalles internos.
* **Productos Concretos (** **ConexionSQLite** **y** **ConexionPostgreSQL** **):** Implementan los conectores específicos para cada motor de base de datos.
* **Creador Abstracto (** **CreadorConexion** **):** Define la firma del método de fábrica `protected abstract ConexionBD crearConexion()` y proporciona el método de plantilla `obtenerConexion()`, aislando la lógica de validación de instancias.
* **Creadores Concretos (** **CreadorConexionSQLite** **y** **CreadorConexionPostgreSQL** **):** Sobrescriben el método de fábrica para instanciar el motor adecuado según la especialidad del creador.

<img width="1280" height="226" alt="captura" src="https://github.com/user-attachments/assets/1e0481dd-fcb8-441a-b7a8-6057b5cf7b48" />

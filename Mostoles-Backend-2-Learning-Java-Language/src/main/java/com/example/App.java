import java.math.BigDecimal;

void main() {
	
	/**
	 * Creacion o Instanciacion de nuestro primer objeto de tipo Persona
	 * 
	 * ¿Como se crea o instancia un objeto?
	 * 
	 * Utilizando un operador llamado new como prefijo de un constructor 
	 * (metodo que tiene el mismo nombre de la clase)
	 */
	
	/* La sentencia siguiente crea un objeto al cual no es posible acceder
	 * porque no se le ha asignado a ninguna variable la direccion, la referencia, 
	 * de la zona de memoria donde ha sido creado el objeto, por una parte, y 
	 * por otra, el objeto creado tendria una vida muy efimera porque el mecanismo
	 * de recoleccion de basura (garbage collector) de la JVM entraria y eliminaria
	 * el objeto del HEAP al no estar siendo referenciado por nadie. */
	new Persona();
	
	/* ¿Como tener una referencia del objeto creado? 
	 * Pues, declarando una variable del mismo tipo del objeto que se va crear */
	
	Persona persona1 = new Persona();
	
	/* Puedo accedar ahora a las propiedades del objeto creado porque tengo
	 * una referecia, tengo su direccion, en la variable persona1 */
	
	persona1.nombre = "Belen";
	persona1.primerApellido = "Peñas";
	
	IO.println("Nombre del objeto persona1: " + persona1.nombre);
	
	Persona persona2 = new Persona("Vivian", 1.65);
}
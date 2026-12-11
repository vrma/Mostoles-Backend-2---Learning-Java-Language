import com.example2.Coche;
import com.example2.Modelo;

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
	Persona persona3 = new Persona("Vivian", 1.65);
	
	if (persona2 == persona3) 
		IO.println("Las referencias apuntan a la misma zona de memoria");
	else 
		IO.println("Las referencias apuntan a zonas diferentes en la memoria");
	
	/* Quiero imprimir en la consola las propiedades del objeto que se le ha 
	 * asignado a la variable de referencia persona3 */
	IO.println("Imprimiendo persona3");
	IO.println(persona3.toString());
	
	// Comparar persona2 y persona3, es decir, el contenido para ver si son iguales 
	
	if (persona2.equals(persona3))
		IO.println("El mismo contendido");
	else 
		IO.println("No tienen el mismo contenido");
	
	/* Los MODIFICADORES DE ACCESO 
	 * 
	 * 1- public
	 * 2- private
	 * 3- protected
	 * 4- package private (privado del paquete) (por defecto) */
	
	Coche coche1 = new Coche();
	
	// Asignarle un nombre al propietario del coche
	
	/* El modificador de acceso privado (private) implica que el elemento
	 * (variable miembro o metodo de la clase) solamente puede ser accedido
	 * dentro de la propia clase, fuera de la clase NI tan siquiera por
	 * una instancia de la misma clase */
	
	/* IMPORTANTE !!! 
	 * 
	 * Una clase bien diseñada es aquella que tiene todas sus propiedades
	 * con modificador de acceso private y que solamente se relaciona con el 
	 * mundo exterior a través de metodos publicos, denominados getter and 
	 * setter, que acceden a dichas propiedades privadas */
	
	coche1.setMarca("Renault");
	
	/* Para establecer el propietario del coche
	 * 
	 * */
	
	// VARIANTE # 1. Instanciando un objeto Persona, previamente
	// y pasandolo como parametro al metod publico setPropietario
	Persona propietarioCoche1 = new Persona();
	
	// Intentamos agregar un nombre al propietario del coche1,
	// y hemos podido porque estamos en el mismo paquete que la 
	// la clase Persona
	propietarioCoche1.nombre = "Eliso";
	
	coche1.setPropietario(propietarioCoche1);
	
	// Definir el modelo del coche 1
	coche1.setModelo(Modelo.RAFALE);
	
	
	IO.println("Datos del coche 1");
	IO.println(coche1);
	
	
	
	// VARIANTE # 2. Pasando directamente el objeto Persona al metodo 
	// setPropietario, SIN instanciar o crear el objeto previamente.
	Coche coche2 = new Coche();
	
	coche2.setPropietario(new Persona("Julian", 1.70));
	
	/* Cuando se va a declarar una variable, si el compilador puede
	 * inferir el tipo de dato de dicha variable, es preferible a especificar
	 * explicitamente el tipo de dato, y aqui les presentamos la palabra 
	 * reservada var, que no es de Java 8 sino de versiones posteriores */
	
	var coche3 = new Coche();
	
}














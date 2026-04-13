package Main;

import Dominio.Zapatos;
import LogicaInterface.Implementacion;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Crear mi coleccion de objeto
		Zapatos zapato1 = new Zapatos("flexi", 27f, 2500f, "Formal");
		Zapatos zapato2 = new Zapatos("Adidas", 26.5f, 2000f, "Casual");
		Zapatos zapato3 = new Zapatos("Nike", 26f, 24000f, "Casual");
		
		//Instanciar clase implementacion
		Implementacion imp = new Implementacion();
		
		//Metodos del crud ---- guardar
		imp.guardar(zapato1);
		imp.guardar(zapato2);
		imp.guardar(zapato3);
		
		//Mostrar
		System.out.println(imp.mostrar());
		
		//Buscar
		Zapatos zapatoEncontra = imp.buscar(0);
		System.out.println("Se encontro el registro " +zapatoEncontra);
		
		//Editar ---- primero se realiza la busqueda
		
		//Actualizar el objeto
		zapatoEncontra.setPrecio(3000);
		zapatoEncontra.setTalla(27.5f);
		
		//Actualizar el objeto
		imp.editar(0, zapatoEncontra);
		
		//Mostrar
		System.out.println("Registros actualizados");
		System.out.println(imp.mostrar());
		
		//Eliminar
		imp.eliminar(1);
		
		//Mostrar
		System.out.println("Datos despues de la eliminacion");
		System.out.println(imp.mostrar());
		

	}

}

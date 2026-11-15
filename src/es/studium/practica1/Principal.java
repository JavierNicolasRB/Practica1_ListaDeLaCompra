package es.studium.practica1;

import java.io.IOException;

/**
 * Prueba del modelo: crea dos listas de la compra con varios artículos, las
 * muestra antes y después de eliminar algunos, las guarda en ficheros y las
 * recupera para comprobar que la persistencia funciona.
 */
public class Principal {

	public static void main(String[] args) {
		// 1. Dos listas: una con cada constructor
		ListaDeLaCompra mercadona = new ListaDeLaCompra("Mercadona");
		ListaDeLaCompra carrefour = new ListaDeLaCompra();
		carrefour.setNombreLista("Carrefour");

		// 2. Ocho artículos a comprar
		mercadona.agregarProductoAComprar(new ArticuloAComprar("Paquete de arroz de 1 Kg.", 3, "Kg"));
		mercadona.agregarProductoAComprar(new ArticuloAComprar("Brik de leche entera de 1 L", 6, "L"));
		mercadona.agregarProductoAComprar(new ArticuloAComprar("Barra de pan", 2, "U"));
		mercadona.agregarProductoAComprar(new ArticuloAComprar("Tomates", 1.5, "Kg"));
		mercadona.agregarProductoAComprar(new ArticuloAComprar("Docena de huevos", 1, "U"));
		carrefour.agregarProductoAComprar(new ArticuloAComprar("Botella de aceite de oliva de 1 L", 2, "L"));
		carrefour.agregarProductoAComprar(new ArticuloAComprar("Paquete de papel higiénico", 1, "U"));
		carrefour.agregarProductoAComprar(new ArticuloAComprar("Detergente líquido", 3, "L"));

		System.out.println("=== ANTES de eliminar artículos ===");
		System.out.println(mercadona);
		System.out.println(carrefour);

		// 3. Eliminar artículos (también uno que no existe y una lista vacía: no pasa nada)
		mercadona.eliminarArticulo("Barra de pan");
		mercadona.eliminarArticulo("tomates"); // sin distinguir mayúsculas
		mercadona.eliminarArticulo("Caviar"); // no existe
		carrefour.eliminarArticulo("Detergente líquido");
		new ListaDeLaCompra("Vacía").eliminarArticulo("Cualquier cosa");

		System.out.println("\n=== DESPUÉS de eliminar artículos ===");
		System.out.println(mercadona);
		System.out.println(carrefour);

		// 4. Persistencia: guardar y recuperar
		try {
			PersistenciaListas.guardar(mercadona);
			PersistenciaListas.guardar(carrefour);
			System.out.println("\n=== Listas guardadas en " + PersistenciaListas.ficheroDe("Mercadona") + " y "
					+ PersistenciaListas.ficheroDe("Carrefour") + " ===");

			ListaDeLaCompra mercadonaRecuperada = PersistenciaListas.cargar("Mercadona");
			ListaDeLaCompra carrefourRecuperada = PersistenciaListas.cargar("Carrefour");
			System.out.println("\n=== Listas RECUPERADAS de los ficheros ===");
			System.out.println(mercadonaRecuperada);
			System.out.println(carrefourRecuperada);

			boolean iguales = mercadona.getArticulos().equals(mercadonaRecuperada.getArticulos())
					&& carrefour.getArticulos().equals(carrefourRecuperada.getArticulos());
			System.out.println("\n¿Lo recuperado es igual a lo guardado? " + (iguales ? "SÍ" : "NO"));
		} catch (IOException e) {
			System.err.println("Error de entrada/salida: " + e.getMessage());
		}
	}
}

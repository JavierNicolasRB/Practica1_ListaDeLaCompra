package es.studium.practica1;

import java.util.ArrayList;
import java.util.List;

/**
 * Lista de la compra para una tienda concreta.
 * Tiene un nombre (que sirve para distinguirla y para nombrar su fichero) y la
 * lista de artículos que hay que comprar.
 */
public class ListaDeLaCompra {
	private String nombreLista;
	private final List<ArticuloAComprar> articulos = new ArrayList<>();

	/** Constructor por defecto: lista sin nombre y sin artículos. */
	public ListaDeLaCompra() {
		this.nombreLista = "";
	}

	/** Constructor que recibe el nombre de la lista, ej.: Mercadona. */
	public ListaDeLaCompra(String nombreLista) {
		this.nombreLista = normalizar(nombreLista);
	}

	/** Obtiene el nombre de la lista. */
	public String getNombreLista() {
		return nombreLista;
	}

	/** Asigna el nombre de la lista. */
	public void setNombreLista(String nombreLista) {
		this.nombreLista = normalizar(nombreLista);
	}

	/** Agrega un nuevo artículo al final de la lista de la compra. */
	public void agregarProductoAComprar(ArticuloAComprar articulo) {
		if (articulo == null) {
			throw new IllegalArgumentException("El artículo no puede ser nulo.");
		}
		articulos.add(articulo);
	}

	/**
	 * Elimina los artículos cuya descripción coincide con la indicada (sin
	 * distinguir mayúsculas de minúsculas). Si no hay ninguno que coincida, o la
	 * lista está vacía, no pasa nada.
	 */
	public void eliminarArticulo(String descripcionArticulo) {
		if (descripcionArticulo == null) {
			return;
		}
		String buscada = descripcionArticulo.trim();
		articulos.removeIf(articulo -> articulo.getDescripcion().equalsIgnoreCase(buscada));
	}

	/** Devuelve una copia de la lista con todos los artículos (no se puede modificar). */
	public List<ArticuloAComprar> getArticulos() {
		return List.copyOf(articulos);
	}

	private static String normalizar(String nombre) {
		if (nombre == null) {
			throw new IllegalArgumentException("El nombre de la lista no puede ser nulo.");
		}
		return nombre.trim();
	}

	@Override
	public String toString() {
		StringBuilder texto = new StringBuilder("Lista de la compra: " + nombreLista + " (" + articulos.size()
				+ (articulos.size() == 1 ? " artículo)" : " artículos)"));
		if (articulos.isEmpty()) {
			texto.append("\n   (vacía)");
		}
		for (int i = 0; i < articulos.size(); i++) {
			texto.append("\n   ").append(i + 1).append(". ").append(articulos.get(i));
		}
		return texto.toString();
	}
}

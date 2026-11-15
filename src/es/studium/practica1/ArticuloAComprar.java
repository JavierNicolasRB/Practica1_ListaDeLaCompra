package es.studium.practica1;

import java.util.Objects;

/**
 * Artículo que se puede comprar en una tienda.
 * Solo tiene tres atributos: la descripción, la cantidad orientativa que se
 * suele comprar y la unidad de medida de esa cantidad.
 * Es inmutable: una vez creado no cambia, así se puede compartir sin riesgos.
 */
public class ArticuloAComprar {
	private final String descripcion;
	private final double cantidad;
	private final String unidad;

	/**
	 * @param descripcion descripción textual del artículo, ej.: Paquete de arroz de 1 Kg.
	 * @param cantidad    cantidad orientativa (mayor que cero), ej.: 3
	 * @param unidad      unidad de medida de la cantidad, ej.: Kg, L o U (unidades)
	 */
	public ArticuloAComprar(String descripcion, double cantidad, String unidad) {
		if (descripcion == null || descripcion.isBlank()) {
			throw new IllegalArgumentException("La descripción del artículo no puede estar vacía.");
		}
		if (!(cantidad > 0)) {
			throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
		}
		if (unidad == null || unidad.isBlank()) {
			throw new IllegalArgumentException("La unidad del artículo no puede estar vacía.");
		}
		this.descripcion = descripcion.trim();
		this.cantidad = cantidad;
		this.unidad = unidad.trim();
	}

	public String getDescripcion() {
		return descripcion;
	}

	public double getCantidad() {
		return cantidad;
	}

	public String getUnidad() {
		return unidad;
	}

	@Override
	public boolean equals(Object otro) {
		if (this == otro) {
			return true;
		}
		if (!(otro instanceof ArticuloAComprar)) {
			return false;
		}
		ArticuloAComprar articulo = (ArticuloAComprar) otro;
		return Double.compare(cantidad, articulo.cantidad) == 0 && descripcion.equals(articulo.descripcion)
				&& unidad.equals(articulo.unidad);
	}

	@Override
	public int hashCode() {
		return Objects.hash(descripcion, cantidad, unidad);
	}

	/** Ej.: "Paquete de arroz de 1 Kg. - 3 Kg" (sin decimales si la cantidad es entera). */
	@Override
	public String toString() {
		String cantidadTexto = cantidad == Math.rint(cantidad) ? String.valueOf((long) cantidad)
				: String.valueOf(cantidad);
		return descripcion + " - " + cantidadTexto + " " + unidad;
	}
}

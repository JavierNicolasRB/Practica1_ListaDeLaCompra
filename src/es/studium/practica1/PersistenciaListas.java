package es.studium.practica1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * Guarda y recupera una lista de la compra en un fichero de texto.
 * El fichero se llama como la lista (ej.: Mercadona.txt) y está en la carpeta "datos".
 * Formato:
 * <pre>
 * Mercadona                              <- primera línea: nombre de la lista
 * Paquete de arroz de 1 Kg.;3.0;Kg       <- un artículo por línea: descripción;cantidad;unidad
 * </pre>
 */
public final class PersistenciaListas {
	private static final String CARPETA = "datos";
	private static final String EXTENSION = ".txt";
	private static final String SEPARADOR = ";";
	private static final int NUM_CAMPOS = 3;

	private PersistenciaListas() {
	}

	/** Devuelve el fichero que corresponde a una lista (el nombre se limpia de caracteres no válidos). */
	public static File ficheroDe(String nombreLista) {
		if (nombreLista == null || nombreLista.isBlank()) {
			throw new IllegalArgumentException("La lista necesita un nombre para poder guardarse.");
		}
		String nombreFichero = nombreLista.trim().replaceAll("[\\\\/:*?\"<>|]", "_");
		return new File(CARPETA, nombreFichero + EXTENSION);
	}

	/** Guarda la lista en su fichero. Si ya existía, se sobrescribe. */
	public static void guardar(ListaDeLaCompra lista) throws IOException {
		File fichero = ficheroDe(lista.getNombreLista());
		fichero.getParentFile().mkdirs();
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(fichero, StandardCharsets.UTF_8))) {
			bw.write(lista.getNombreLista());
			bw.newLine();
			for (ArticuloAComprar articulo : lista.getArticulos()) {
				// El separador no puede aparecer dentro de un campo
				bw.write(articulo.getDescripcion().replace(SEPARADOR, ",") + SEPARADOR + articulo.getCantidad()
						+ SEPARADOR + articulo.getUnidad().replace(SEPARADOR, ","));
				bw.newLine();
			}
		}
	}

	/**
	 * Recupera la lista guardada con ese nombre. Las líneas con campos incompletos
	 * o con una cantidad no válida se avisan y se ignoran, sin que el programa termine.
	 */
	public static ListaDeLaCompra cargar(String nombreLista) throws IOException {
		File fichero = ficheroDe(nombreLista);
		try (BufferedReader br = new BufferedReader(new FileReader(fichero, StandardCharsets.UTF_8))) {
			String nombre = br.readLine();
			if (nombre == null) {
				throw new IOException("El fichero está vacío: " + fichero);
			}
			ListaDeLaCompra lista = new ListaDeLaCompra(nombre);
			String linea;
			int numeroLinea = 1;
			while ((linea = br.readLine()) != null) {
				numeroLinea++;
				if (linea.isBlank()) {
					continue;
				}
				String[] campos = linea.split(SEPARADOR, -1);
				if (campos.length != NUM_CAMPOS) {
					System.err.println("Línea " + numeroLinea + " ignorada (campos incompletos): " + linea);
					continue;
				}
				try {
					lista.agregarProductoAComprar(
							new ArticuloAComprar(campos[0], Double.parseDouble(campos[1]), campos[2]));
				} catch (IllegalArgumentException e) {
					System.err.println("Línea " + numeroLinea + " ignorada (" + e.getMessage() + "): " + linea);
				}
			}
			return lista;
		}
	}
}

# Práctica 1: Lista de la compra (Persistencia en ficheros)

Práctica del Tema 1 de **Acceso a datos** (2º DAM). Modelo en Java para gestionar listas de la compra
adaptadas a una tienda, con persistencia en un archivo de texto.

## Clases (`src/es/studium/practica1`)

| Clase | Qué hace |
|---|---|
| `ArticuloAComprar` | Un artículo de la tienda: `descripcion`, `cantidad` y `unidad`. Es inmutable. |
| `ListaDeLaCompra` | Lista con nombre: constructores, `getNombreLista`, `setNombreLista`, `agregarProductoAComprar`, `eliminarArticulo` y `getArticulos`. |
| `PersistenciaListas` | Guarda y recupera una lista en `datos/<nombre de la lista>.txt`. |
| `Principal` | Prueba: 2 listas y 8 artículos, muestra el contenido antes y después de eliminar, guarda y recupera. |

## Formato del fichero

El fichero se llama como la lista (por ejemplo `datos/Mercadona.txt`). La primera línea es el nombre de la lista
y cada una de las demás es un artículo con el formato `descripción;cantidad;unidad`:

```
Mercadona
Paquete de arroz de 1 Kg.;3.0;Kg
Brik de leche entera de 1 L;6.0;L
Docena de huevos;1.0;U
```

## Cómo ejecutarlo

- **Eclipse:** importar el proyecto y ejecutar `Principal` con *Run As → Java Application*.
- **Consola** (Java 11 o superior), desde la carpeta del proyecto:

```
javac -encoding UTF-8 -d bin src/es/studium/practica1/*.java
java -cp bin es.studium.practica1.Principal
```

Los ficheros se crean en la carpeta `datos`.

## Salida de ejemplo

```
=== ANTES de eliminar artículos ===
Lista de la compra: Mercadona (5 artículos)
   1. Paquete de arroz de 1 Kg. - 3 Kg
   2. Brik de leche entera de 1 L - 6 L
   3. Barra de pan - 2 U
   4. Tomates - 1.5 Kg
   5. Docena de huevos - 1 U
...
=== DESPUÉS de eliminar artículos ===
Lista de la compra: Mercadona (3 artículos)
...
¿Lo recuperado es igual a lo guardado? SÍ
```

## RetroNexus

![RetroNexus](src/main/resources/assets/imagenes/logo.png)

### Descripción: 
Importa y reacondiciona consolas retro (NES, SNES, N64, Game Cube, etc).
Y las vende a tiendas de videojuegos. Hoy lleva el inventario en plantillas,
lo que genera códigos repetidos, productos repetidos, y precios mal calculados. 
Necesita una aplicación de escritorio para registrar las consolas, conocer 
su estado y calcular su precio de venta.

### Elemento principal, sus datos comunes y sus tipos, con los datos propios de cada tipo y su rango o lista de opciones (C1):
**Elemento principal:** 
- Consolas

**Datos comunes:**
- **Modelo:** NES, SNES, Nintendo 64, Game Cube, PlayStation
- **Región:** NTSC-U, NTSC-J, PAL
- **Costo de compra:** 10000 a 1200000

### Tipos:

- **Original de época:** Año de lanzamiento de la consola y estado de conservación (Excelente, Buena, Regular).
- **Reacondicionada:** meses de garantía (entre 2 a 12) y cantidad de piezas reemplazadas (entre 1 a 10).
- **Réplica moderna:** Cantidad de juegos aceptados y tipo de salida de video (HDMI, AV, o ambas).

### Valor calculado y regla de cálculo de cada tipo (C2):
- **Original:** costo de compra * 1.60, se agregan $25.000 si su conservación es Excelente y se descuentan $15.000 si es Regular. Si es buena no tiene modificaciones originales.
- **Reacondicionada:** costo de compra * 1,35 más $4000 por cada mes de garantía.
- **Réplica moderna:** costo de compra * 1,25. Se agregan $8000 si tiene salida HDMI.


### Comportamiento común y tipos que lo comparten (C3):
Una interfaz llamada **"Garantizable"** que maneja los meses de garantía.

- **Reacondicionada:** Devuelve los meses de garantía ingresados en el sistema.
- **Réplica moderna:** Devuelve 6 meses fijos.
- **Original:** No usa esta interfaz (al ser original de época no tiene garantía).

### Entidad relacionada y sus datos (C4): 
Tienda con RUT, nombre del local, y teléfono de 9 dígitos. 
Una tienda puede tener varias consolas.

### Identificador único: formato y dos ejemplos válidos (C5):
Cada consola tendrá un código único compuesto por un prefix de tres letras 
según su tipo, un guion y cuatro dígitos; El identificador no puede repetirse 
ni modificarse una vez registrada la consola:

- **ORI:** Original de época
- **REA:** Reacondicionada
- **REP:** Replica Moderna

**Ejemplo:** 
- ORI-0175
- REA-0327
- REP-0616

### Valores del estado, en orden (C6):
Los estados de las consolas, en orden, serán:
1. Ingresada
2. En revisión
3. Lista para despacho
4. Despachada

### Variantes:
- **R2:** 
Límite por entidad relacionada: Una misma entidad relacionada puede tener como 
máximo la cantidad de elementos indicada en la ficha. Un registro que supere ese 
límite se rechaza con un mensaje que indica el motivo.

- **I1:** 
Tema acorde al contexto: Deben integrar un diseño simple con colores y tonalidades
acorde al contexto desarrollado.
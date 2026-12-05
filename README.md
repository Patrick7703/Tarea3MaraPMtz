# Tarea 3. Estructura de datos: Validador de registros y modelado de entidades

## Descripción de la tarea
Programa en Java para gestionar y validar registros de sensores ambientales, contrastando el uso de tipos de datos primitivos aislados frente a clases/objetos compuestos (`RegistroSensor`) agrupados en un arreglo (`RegistroSensor[]`).

### Tabla comparativa de memoria y rango
| Tipo | Categoría | Memoria | Rango / Capacidad | Uso en el programa |
| :--- | :--- | :--- | :--- | :--- |
| `int` | Primitivo | 32 bits (4 bytes) | $-2^{31}$ a $2^{31}-1$ | `idSensor`: identificador entero positivo |
| `double` | Primitivo | 64 bits (8 bytes) | $\pm 4.9 \times 10^{-324}$ a $\pm 1.7 \times 10^{308}$ | `temperatura`: precisión decimal de lectura |
| `boolean` | Primitivo | 1 bit lógico | `true` / `false` | `activo`: indica si el sensor está encendido |
| `char` | Primitivo | 16 bits (2 bytes) | `'\u0000'` a `'\uffff'` | `zona`: sector (`'N'`, `'S'`, `'E'`, `'O'`) |
| `String` | Compuesto | Variable | Texto Unicode inmutable | `ubicacion` y `marcaTiempo` |
| `RegistroSensor` | Compuesto | Referencia + atributos | Agrupa datos de una lectura | Modela cada registro completo |
| `RegistroSensor[]` | Arreglo | Referencia + $N$ elementos | Tamaño fijo (`5`) | Almacena el lote de registros a validar |

## Flujo del programa
1. Muestra un ejemplo rápido con variables primitivas sueltas.
2. Crea un arreglo de 5 objetos `RegistroSensor` con casos válidos e inválidos.
3. Recorre el arreglo con un ciclo `for` y valida cada registro.
4. Imprime si cada registro es válido o el motivo por el que falló, y muestra el conteo final.

## Descripción de los pasos que sigue el programa
- **Paso 1:** Declara variables primitivas (`int`, `double`, `boolean`, `char`) para contrastar su manejo individual.
- **Paso 2:** Instancia `RegistroSensor[]` con 5 lecturas de prueba (una correcta y cuatro con errores intencionales: ID negativo, temperatura fuera de rango, zona no permitida y ubicación vacía).
- **Paso 3:** Llama a `procesarRegistros`, un método finito que recorre el arreglo de inicio a fin.
- **Paso 4:** Para cada elemento, `validarRegistro` comprueba en orden que no sea nulo, que el ID sea mayor a 0, que la temperatura esté entre `-50.0` y `100.0`, que la zona sea `N`, `S`, `E` u `O`, que la ubicación no esté vacía y que la fecha cumpla `YYYY-MM-DD HH:MM`.
- **Paso 5:** Imprime el resumen total de registros válidos e inválidos.

## Cómo se debe ejecutar
1. Clona el repositorio y entra a la carpeta del código fuente:
   ```bash
   git clone <URL_DE_TU_REPOSITORIO>
   cd <CARPETA_DEL_PROYECTO>/src
   ```

2. Compila:
```bash
javac RegistroSensor.java Main.java
```

3. Ejecuta:
```bash
java Main
```
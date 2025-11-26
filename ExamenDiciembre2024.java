/**
 * IFC33W PROGRAMACIÓN - EXAMEN DICIEMBRE 2024
 * Solución de los ejercicios con comentarios.
 */
public class ExamenDiciembre2024 {

    // =========================================================================
    // EJERCICIO 1: Método buscar
    // =========================================================================
    /**
     * Busca una matrícula en un array y devuelve su posición.
     * 
     * CONCEPTO CLAVE: Recorrido de un array.
     * Recorremos el array elemento por elemento hasta encontrar coincidencia.
     */
    static int buscar(String matricula, String[] matriculas) {
        // Recorremos todas las posiciones del array
        for (int i = 0; i < matriculas.length; i++) {
            // equals() compara el CONTENIDO de los Strings (no usar ==)
            if (matriculas[i].equals(matricula)) {
                return i; // Encontrada: devolvemos la posición
            }
        }
        // Si el bucle termina sin encontrarla, devolvemos -1 (convenio estándar)
        return -1;
    }

    // =========================================================================
    // EJERCICIO 2: Método losAlquilados
    // =========================================================================
    /**
     * Devuelve un array con las matrículas que tienen recaudación > 0,
     * junto con su recaudación.
     * 
     * CONCEPTO CLAVE: Crear un array de tamaño desconocido.
     * Solución: primero contamos cuántos elementos necesitamos.
     */
    static String[] losAlquilados(int[] recaudacion, String[] matriculas) {
        // PASO 1: Contar cuántos coches tienen recaudación > 0
        int contador = 0;
        for (int i = 0; i < recaudacion.length; i++) {
            if (recaudacion[i] > 0) {
                contador++;
            }
        }

        // PASO 2: Crear el array resultado con el tamaño exacto
        String[] resultado = new String[contador];

        // PASO 3: Rellenar el array resultado
        int indice = 0; // Índice independiente para el array resultado
        for (int i = 0; i < recaudacion.length; i++) {
            if (recaudacion[i] > 0) {
                // Concatenamos matrícula + espacio + recaudación
                resultado[indice] = matriculas[i] + " " + recaudacion[i];
                indice++;
            }
        }

        return resultado;
    }

    // =========================================================================
    // EJERCICIO 3: Método actualizar
    // =========================================================================
    /**
     * Actualiza la recaudación de un coche sumando el nuevo valor.
     * 
     */
    static void actualizar(int[] recaudacion, String[] matriculas, 
                           String matricula, int valor) {
        // Reutilizamos el método buscar (divide y vencerás)
        int pos = buscar(matricula, matriculas);
        
        // Si encontramos la matrícula, sumamos el valor a su recaudación
        if (pos != -1) {
            recaudacion[pos] += valor; // Equivale a: recaudacion[pos] = recaudacion[pos] + valor
        }
    }

    // =========================================================================
    // EJERCICIO 4: Método losAlquiladosOrden
    // =========================================================================
    /**
     * Devuelve las matrículas alquiladas ordenadas por recaudación decreciente.
     * 
     */
    static String[] losAlquiladosOrden(int[] recaudacion, String[] matriculas) {
        // PASO 1: Contar elementos con recaudación > 0
        int contador = 0;
        for (int i = 0; i < recaudacion.length; i++) {
            if (recaudacion[i] > 0) {
                contador++;
            }
        }

        // PASO 2: Crear copias para no modificar los arrays originales
        int[] copiaRecaudacion = new int[recaudacion.length];
        for (int i = 0; i < recaudacion.length; i++) {
            copiaRecaudacion[i] = recaudacion[i];
        }

        // PASO 3: Construir resultado extrayendo siempre el máximo
        String[] resultado = new String[contador];
        for (int i = 0; i < contador; i++) {
            // Encontrar la posición del más rentable
            int posMax = posMasRentable(copiaRecaudacion);
            
            // Añadir al resultado
            resultado[i] = matriculas[posMax] + " " + copiaRecaudacion[posMax];
            
            // "Eliminar" el elemento marcándolo con 0 para que no se vuelva a elegir
            copiaRecaudacion[posMax] = 0;
        }

        return resultado;
    }

    /**
     * Método auxiliar proporcionado en el enunciado.
     * Devuelve la posición del elemento con mayor valor.
     */
    static int posMasRentable(int[] valor) {
        int maxPos = 0;
        for (int i = 1; i < valor.length; i++) {
            if (valor[i] > valor[maxPos]) {
                maxPos = i;
            }
        }
        return maxPos;
    }

    // =========================================================================
    // EJERCICIO 5: Método multiplicar (matrices)
    // =========================================================================
    /**
     * Multiplica dos matrices y devuelve el resultado.
     * 
     * CONCEPTO CLAVE: Matrices como arrays bidimensionales.
     * - matriz[i] accede a la fila i
     * - matriz[i][j] accede al elemento en fila i, columna j
     * - matriz.length = número de filas
     * - matriz[0].length = número de columnas
     */
    static int[][] multiplicar(int[][] a, int[][] b) {
        int filasA = a.length;
        int columnasA = a[0].length;
        int columnasB = b[0].length;

        // La matriz resultado tiene: filas de A × columnas de B
        int[][] resultado = new int[filasA][columnasB];

        // Triple bucle: recorremos cada celda del resultado
        for (int i = 0; i < filasA; i++) {           // Para cada fila del resultado
            for (int j = 0; j < columnasB; j++) {    // Para cada columna del resultado
                // Cada celda[i][j] = suma de productos de fila i de A por columna j de B
                int suma = 0;
                for (int k = 0; k < columnasA; k++) {
                    suma += a[i][k] * b[k][j];
                }
                resultado[i][j] = suma;
            }
        }

        return resultado;
    }

    /**
     * Método auxiliar para imprimir matrices de forma legible.
     * Aplicamos "divide y vencerás" como pide el enunciado.
     */
    static void pintarMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            System.out.print("[ ");
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println("]");
        }
    }

    // =========================================================================
    // PROGRAMA PRINCIPAL
    // =========================================================================
    public static void main(String[] args) {
        // Datos de prueba
        String[] matriculas = {"1234-ABC", "1234-DEF", "1234-XYZ"};
        int[] recaudacion = {100, 0, 200};

        System.out.println("=== EJERCICIO 1: buscar ===");
        System.out.println("Buscar '1234-XYZ': " + buscar("1234-XYZ", matriculas)); // 2
        System.out.println("Buscar '1278-XYB': " + buscar("1278-XYB", matriculas)); // -1

        System.out.println("\n=== EJERCICIO 2: losAlquilados ===");
        String[] alquilados = losAlquilados(recaudacion, matriculas);
        for (String s : alquilados) {
            System.out.println(s);
        }

        System.out.println("\n=== EJERCICIO 3: actualizar ===");
        int[] rec = {0, 150, 300};
        actualizar(rec, matriculas, "1234-DEF", 50);
        System.out.print("Tras actualizar DEF +50: ");
        System.out.println("[" + rec[0] + ", " + rec[1] + ", " + rec[2] + "]"); // [0, 200, 300]

        System.out.println("\n=== EJERCICIO 4: losAlquiladosOrden ===");
        String[] ordenados = losAlquiladosOrden(recaudacion, matriculas);
        for (String s : ordenados) {
            System.out.println(s);
        }

        System.out.println("\n=== EJERCICIO 5: multiplicar matrices ===");
        int[][] a = {{1, 2, 3}, {4, 5, 6}};
        int[][] b = {{7}, {8}, {9}};
        System.out.println("Matriz A (2x3) × Matriz B (3x1):");
        pintarMatriz(multiplicar(a, b)); // {{50}, {122}}

        int[][] c = {{1, 2}, {2, 1}};
        int[][] d = {{3, 1}, {1, 0}};
        System.out.println("\nMatriz C (2x2) × Matriz D (2x2):");
        pintarMatriz(multiplicar(c, d)); // {{5, 1}, {7, 2}}
    }
}

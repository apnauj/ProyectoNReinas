public class ReinasLogica {
	private int N;
	private int[][] tablero;
	
	public ReinasLogica(int n) {
		this.N = n;
		this.tablero = new int[N][N];
	}
	
	/*
	 * Este método se encarga de:
	 * 1. Verificar la diagonal izquierda
	 * 2. Verificar la diagonal derecha
	 * 3. Verificar la columna 
	 * Nota: No se hace una verificación de la fila pues
	 * según la lógica de la función solución nunca se va
	 * a colocar una reina en la misma fila que otra
	 */
	public boolean validarPosicion(int fila, int columna) {
		
		//Las direcciones posibles que se pueden tomar para la busqueda sobre el tablero
		int[][] direcciones = { 
				{-1, 0},  //Columna Superior
				{-1, 1},  //Diagonal Superior Derecha
				{-1, -1}, //Diagonal Superior Izquierda
				};
		
		//Un ciclo while que usa cada una de las diferentes direcciones
		int k = 0;
		//Flag para salir en caso de encontrar una reina
		boolean salir = false;
		//El ciclo sigue mientras queden direcciones por examinar o se encuentre la reina
		while (k < direcciones.length && !salir) {
			//Inicia iterando sobre las diferentes direcciones
			//(Empezando desde la siguiente posición a partir de la actual)
			int i = fila + direcciones[k][0];
			int j = columna + direcciones[k][1];
			
			//Moviendose hasta salirse del tablero
			while(i > -1 && i < tablero.length && j < tablero[i].length && j > -1 && !salir) {
				if(tablero[i][j] == 1) salir = true;	
				i+=direcciones[k][0];
				j+=direcciones[k][1];	
			}
			k++;
		}
		
		//Si nunca se salió devuelve true, sino devuelve false
		return !salir;
	}
	
	/*
	 * Este método resuelve el backtracking y imprime las soluciones al 
	 * encontrarlas. TODO: Implementar la persistencia de las soluciones.
	 */
	
	public void resolver(int fila) {
		//Si logramos llegar a la última fila es porque encontramos una solución válida
		if(fila >= N) {
			imprimirTablero();
			//Hacemos return para probar con el siguiente camino
			return;
		} 
		//Probamos las diferentes columnas en la fila actual
		for (int columna = 0; columna < tablero.length; columna++) {
			//Si es valida colocamos la reina
			if (validarPosicion(fila, columna)) {
				tablero[fila][columna] = 1;	
				//Avanzamos a la siguiente fila
	            resolver(fila + 1);
	        }
			//Para probar con la siguiente posibilidad hacemos el backtracking
		    tablero[fila][columna] = 0;
		}
	}
	
	public void setPosicion(int i, int j) {
		tablero[i][j] = 1;
	}
	
	public void imprimirTablero() {
		for (int i = 0; i < tablero.length; i++) {
			for (int j = 0; j < tablero.length; j++) {
				System.out.print(tablero[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println();
	}
}
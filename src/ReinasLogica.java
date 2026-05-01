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
		
		int[][] direcciones = { 
				{-1, 0},  //Columna Superior
				{-1, 1},  //Diagonal Superior Derecha
				{-1, -1}, //Diagonal Superior Izquierda
				};
		
		int k = 0;
		boolean salir = false;
		while (k < direcciones.length && !salir) {
			int i = fila + direcciones[k][0];
			int j = columna + direcciones[k][1];
			
			while(i > -1 && i < tablero.length && j < tablero[i].length && j > -1 && !salir) {
				if(tablero[i][j] == 1) salir = true;	
				i+=direcciones[k][0];
				j+=direcciones[k][1];	
			}
			k++;
		}
		
		return !salir;
	}
	
	public void resolver(int fila) {
		if(fila >= N) {
			imprimirTablero();
			return;
		} 
		for (int columna = 0; columna < tablero.length; columna++) {
			if (validarPosicion(fila, columna)) {
				tablero[fila][columna] = 1;	
	            resolver(fila + 1);
	        }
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
import java.util.Scanner;

public class PASAPALABRA {

	private static String PREGUNTA_A = "Insecto volador que poliniza las plantas";

	private static String RESPUESTA_A = "abeja";

	private static String PREGUNTA_E = "Animal grande con trompa";

	private static String RESPUESTA_E = "elefante";

	private static String PREGUNTA_I = "Cuál es la capital de Roma";

	private static String RESPUESTA_I = "Italia";

	private static String PREGUNTA_O = "Parte del cuerpo que usamos para ver";

	private static String RESPUESTA_O = "Ojo";

	private static String PREGUNTA_U = "Fruta que se usa para elaborar el vino";

	private static String RESPUESTA_U = "Uva";

	private static String PASAPALABRA = "Pasapalabra";

	private static int ESTADO_SIN_CONTESTAR = 0;
	private static int ESTADO_ACERTADA = 1;
	private static int ESTADO_FALLIDA = 2;

	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {

		int estadoPreguntaA = ESTADO_SIN_CONTESTAR;
		int estadoPreguntaE = ESTADO_SIN_CONTESTAR;
		int estadoPreguntaI = ESTADO_SIN_CONTESTAR;
		int estadoPreguntaO = ESTADO_SIN_CONTESTAR;
		int estadoPreguntaU = ESTADO_SIN_CONTESTAR;

		int contadorAciertos = 0;
		int contadorFallos = 0;
		
		System.out.println("Bienvenido a pasapalabra");

		String respuesta;

		do {

			if (estadoPreguntaA == ESTADO_SIN_CONTESTAR) {
				System.out.println(PREGUNTA_A);
				respuesta = teclado.nextLine();
				if (respuesta.equalsIgnoreCase(PASAPALABRA)) {
					System.out.println("Siguiente pregunta");

				} else {
					if (respuesta.equalsIgnoreCase(RESPUESTA_A)) {
						System.out.println("CORRECTO");
						estadoPreguntaA = ESTADO_ACERTADA;
						contadorAciertos ++;
					} else {
						System.out.println("Casi, pero no");
						estadoPreguntaA = ESTADO_FALLIDA;
					}
				}
			}

			if (estadoPreguntaE == ESTADO_SIN_CONTESTAR) {

				System.out.println(PREGUNTA_E);
				respuesta = teclado.nextLine();

				if (respuesta.equalsIgnoreCase(PASAPALABRA)) {
					System.out.println("Siguiente pregunta");
					System.out.println(ESTADO_SIN_CONTESTAR);

				} else {

					if (respuesta.equalsIgnoreCase(RESPUESTA_E)) {
						System.out.println("CORRECTO");
						estadoPreguntaE = ESTADO_ACERTADA;
						contadorAciertos ++;
					} else {
						System.out.println("Casi, pero no");
						estadoPreguntaE = ESTADO_FALLIDA;

					}
				}
			}

			if (estadoPreguntaI == ESTADO_SIN_CONTESTAR) {

				System.out.println(PREGUNTA_I);
				respuesta = teclado.nextLine();

				if (respuesta.equalsIgnoreCase(PASAPALABRA)) {
					System.out.println("Siguiente pregunta");
					System.out.println(ESTADO_SIN_CONTESTAR); 

				} else {

					if (respuesta.equalsIgnoreCase(RESPUESTA_I)) {
						System.out.println("CORRECTO");
						estadoPreguntaI = ESTADO_ACERTADA;

					} else {
						System.out.println("Casi, pero no");
						estadoPreguntaI = ESTADO_FALLIDA;
						contadorFallos ++;
					}
				}
			}

			if (estadoPreguntaO == ESTADO_SIN_CONTESTAR) {

				System.out.println(PREGUNTA_O);
				respuesta = teclado.nextLine();

				if (respuesta.equalsIgnoreCase(PASAPALABRA)) {
					System.out.println("Siguiente pregunta");
					System.out.println(ESTADO_SIN_CONTESTAR);

				} else {

					if (respuesta.equalsIgnoreCase(RESPUESTA_O)) {
						System.out.println("CORRECTO");
						estadoPreguntaO = ESTADO_ACERTADA;

					} else {
						System.out.println("Casi, pero no");
						estadoPreguntaO = ESTADO_FALLIDA;

					}
				}
			}

			if (estadoPreguntaU == ESTADO_SIN_CONTESTAR) {

				System.out.println(PREGUNTA_U);
				respuesta = teclado.nextLine();

				if (respuesta.equalsIgnoreCase(PASAPALABRA)) {
					System.out.println("Siguiente pregunta");
					System.out.println(ESTADO_SIN_CONTESTAR);

				} else {

					if (respuesta.equalsIgnoreCase(RESPUESTA_U)) {
						System.out.println("CORRECTO");
						estadoPreguntaU = ESTADO_ACERTADA;

					} else {
						System.out.println("Casi, pero no");
						estadoPreguntaU = ESTADO_FALLIDA;
						
					}
				}
			}

		} while (estadoPreguntaA == ESTADO_SIN_CONTESTAR || estadoPreguntaE == ESTADO_SIN_CONTESTAR
				|| estadoPreguntaI == ESTADO_SIN_CONTESTAR || estadoPreguntaO == ESTADO_SIN_CONTESTAR
				|| estadoPreguntaU == ESTADO_SIN_CONTESTAR);
		
		
	}
}

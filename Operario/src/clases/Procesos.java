package clases;

import entidades.Operario;

public class Procesos {
	
	public Procesos(){ /*se crea una instancia vacia*/
		
	}
	
	public void calcularSueldoNuevo(Operario operario){  /*se crea la refrencia que se recibe parametros con retorno desde registrar*/
		
		double por = 0;
		
		if (operario.getSueldo()<500 && operario.getAntiguedad()>=10) {
			por = 0.2;
		}else if (operario.getSueldo()<500 && operario.getAntiguedad() < 10) {
			por = 0.05;
		}else if (operario.getSueldo() >=500) {
			por = 0;
		}
		
		double sueldoNuevo = operario.getSueldo() + (operario.getSueldo() * por);
		
		operario.setSaldoNuevo(sueldoNuevo);
		operario.setAumento(por*100);
	}
		
}

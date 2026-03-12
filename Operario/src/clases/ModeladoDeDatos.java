package clases;

import java.util.HashMap;

import entidades.Operario;

public class ModeladoDeDatos {
	
	HashMap<String, Operario> mapaOperario;
	
	public ModeladoDeDatos() {
		mapaOperario = new HashMap<String, Operario>();	
	}

	public String registrarOperario(Operario miOperario) {
		
		if (!mapaOperario.containsKey(miOperario.getId())){
			mapaOperario.put(miOperario.getId(),miOperario);
			return "ok";
		}else {
			return "existe";
		}
		
	}
	
	public Operario ConsultarOprerioPorId(String id) {
		
		Operario operadorTemporal = null ;
		
		if (mapaOperario.containsKey(id)) {
			operadorTemporal = mapaOperario.get(id);
		}
		
		return operadorTemporal;
	}
	
	public void ConsultarOperarioPorLista() {
		System.out.println(mapaOperario);
				
	}
	
	public String ActualizarOperario(Operario estActualizado) {
		
		if(mapaOperario.containsKey(estActualizado.getId())) {
			mapaOperario.put(estActualizado.getId(),estActualizado);
			return "ok";
		}else {
			
			return "El operario no existe";
		}
	}
	
	public String EliminarOperario(String id) {
		
		if (mapaOperario.containsKey(id)) {
			mapaOperario.remove(id);
			return "ok";
		}else {
			return "El operario no existe";
	
		}
	}

}

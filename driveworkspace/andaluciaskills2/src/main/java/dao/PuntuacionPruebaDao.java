package dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.TypedQuery;

import domain.Competidor;
import domain.PuntuacionPrueba;

public class PuntuacionPruebaDao extends AbstractDao<PuntuacionPrueba> {

	public PuntuacionPruebaDao() {
		setClazz(PuntuacionPrueba.class);
	}

	// Consulta para recuperar las puntuaciones con los nombres de las pruebas y
	// competidores
	public String obtenerPuntuacionesPorCompetidor() {
		String jpql = "SELECT c.nombre, p.nombre, pp.puntuacion "
				+ "FROM "+Competidor.class.getName()+" c " + "JOIN c.pruebas p "
				+ "JOIN "+PuntuacionPrueba.class.getName()+" pp ON c.id = pp.competidor.id AND p.id = pp.prueba.id";

		TypedQuery<Object[]> query = getEntityManager().createQuery(jpql, Object[].class);
		List<Object[]> results = query.getResultList();
		String resultados = "";
		for (Object[] result : results) {
			String competidorNombre = (String) result[0];
			String pruebaNombre = (String) result[1];
			int puntuacion = (int) result[2];

			resultados += "Competidor: " + competidorNombre + ", Prueba: " + pruebaNombre + ", Puntuación: "
					+ puntuacion + "\n";
		}
		return resultados;
	}
	
	public String obtenerPuntuacionesPorCompetidorCriteria() {
		String res="";
		
		PuntuacionPruebaDao puntuacionPruebaDao=new PuntuacionPruebaDao();
		List<PuntuacionPrueba> puntuaciones=puntuacionPruebaDao.getAll();
		
		//formateo
		for(PuntuacionPrueba pp: puntuaciones) {
			res+="\nCompetidor: "+pp.getCompetidor().getNombre()+", Prueba: "+pp.getPrueba().getNombre()+", Puntuaci�n: "+pp.getPuntuacion() ;
		}
		
		return res;
	}
}

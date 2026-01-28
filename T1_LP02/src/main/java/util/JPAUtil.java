package util;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {
	private static final EntityManagerFactory emf =
			Persistence.createEntityManagerFactory("T1_LP02");
	public static EntityManagerFactory getEntityManagerFactory() {
		return emf;
	}
	
	public static void cerrar() {
		if (emf != null && emf.isOpen()) {
			emf.close();
			System.out.println("El EntityManagerFactory fue cerrado correctamente");
		}
	}
}

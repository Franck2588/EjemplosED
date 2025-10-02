package MultiplesPilasEstudiantes;
public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		PilaEstudiante w =  new PilaEstudiante();
		
		Estudiante x1 = new Estudiante("orlando", "inf-111");
		Estudiante x2 = new Estudiante("luis", "inf-121");
		Estudiante x3 = new Estudiante("elba", "inf-131");
		
		w.adi(x1);
		w.adi(x2);
		w.adi(x3);
			
		w.mostrar();
		
		PilaEstudiante z = new PilaEstudiante();
		Estudiante t1 = new Estudiante("sonia", "info");
		Estudiante t2 = new Estudiante("lucia", "fis");
		Estudiante t3 = new Estudiante("juan", "info");
		Estudiante t4 = new Estudiante("marco", "est");
		z.adi(t1);
		z.adi(t2);
		z.adi(t3);
		z.adi(t4);
		
		z.mostrar();
		
		Mp_PilaEstudiante B = new Mp_PilaEstudiante(2);
		B.vaciar(0, w);
		B.vaciar(1, z);
		B.mostrar();	
	}
}

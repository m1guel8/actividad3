package actividad3;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Persona persona1 = new Persona();
		persona1.setNombre("Miguel");
		persona1.setApellidos("Serrudo");
		persona1.setEdad(17);
		persona1.setNombre("49122210");
		persona1.setCasado(false);

		System.out.println("Nombre: " + persona1.getNombre() + "Apellido" + persona1.getApellidos() + " Edad: "
				+ persona1.getEdad() + " DNI:" + persona1.getNumeroDocumentoIdentidad() + " Estado Civil:"
				+ persona1.casado);
		Persona persona2 = new Persona();
		persona2.setNombre("Milagro");
		persona2.setApellidos("Flores");
		persona2.setEdad(17);
		persona2.setNombre("49321821");
		persona2.setCasado(false);
		System.out.println("Nombre: " + persona2.getNombre() + "Apellido" + persona2.getApellidos() + " Edad: "
				+ persona2.getEdad() + " DNI:" + persona2.getNumeroDocumentoIdentidad() + " Estado Civil:"
				+ persona2.casado);
		Persona persona3 = new Persona();
		persona3.setNombre("Lucas");
		persona3.setApellidos("MARTINEZ");
		persona3.setEdad(17);
		persona3.setNombre("49228312");
		persona3.setCasado(false);
		System.out.println("Nombre: " + persona3.getNombre() + "Apellido" + persona3.getApellidos() + " Edad: "
				+ persona3.getEdad() + " DNI:" + persona3.getNumeroDocumentoIdentidad() + " Estado Civil:"
				+ persona3.casado);
	}

}

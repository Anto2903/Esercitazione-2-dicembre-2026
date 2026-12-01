package dic02;

public class Data {
	
	public int giorniSettimana;
	
	public void giorno() {
		
		switch (giorniSettimana) {
			case 1:
				System.out.println("Lunedì");
				break; // fine switch
			case 2:
				System.out.println("Martedì");
				break; // fine switch
			case 3:
				System.out.println("Mercoledì");
				break; // fine switch
			case 4:
				System.out.println("Giovedì");
				break; // fine switch
			case 5:
				System.out.println("Venerdì");
				break; // fine switch
			case 6:
				System.out.println("Sabato");
				break; // fine switch
			case 7:
				System.out.println("Domenica");
				break; // fine switch
			default:
				System.out.println("Giorno della settimana inesistente");
				break;
				
		} //fine switch
		
	} //fine void
	
} //fine class

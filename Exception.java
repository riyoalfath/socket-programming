public class Exception {
	public static void main(String[] args) {
		System.out.println("Menggunakan try catch: ");
		handleException();
		
		System.out.println("Menggunakan throws: ");
        try {
            // coba lakukan pemanggilan method
        	throwsException();
            // jika salah, lakukan catch di main, bukan otomatis di method
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println(e);
        }
        System.out.println("\nProgram selesai.");
	}

	public static void handleException() {
        String[] nama = {"Prabowo", "Jokowi", "Fufufafa"};
        try {
            System.out.println("Mencoba mengakses elemen array...");
            System.out.println("Mengakses indeks ke-10: " + nama[10]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println(e);    
        }

	}
		
	public static void throwsException() throws ArrayIndexOutOfBoundsException{
		String[] data = {"Alpha", "Beta", "Charlie", "Delta", "Echo"};
		System.out.println("Mencoba mengakses elemen array...");
		System.out.println(data[5]);
	}
}
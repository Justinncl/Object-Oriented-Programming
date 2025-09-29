// Concrete class Audiobook
class Audiobook extends LibraryItem {
	private double duration;
	
	// Constructor untuk Audiobook
	public Audiobook(String title, String author, double duration) {
		super(title, author);
		this.duration = duration;
	}
	
	// Getter untuk duration
	public double getDuration() {
		return duration;
	}
	
	// Setter untuk duration dengan validasi
	public void setDuration(double duration) {
	    try {
	        if (duration < 0) {
	            throw new IllegalArgumentException("Duration cannot be negative.");
	        }
	        this.duration = duration;
	    } catch (IllegalArgumentException e) {
	        System.err.println("Error: " + e.getMessage());
	    }
	}

	// Override method untuk display()  [Digunakan untuk output informasi yang terkandung dalam Audiobook seperti judul, penulis, dll..]
	@Override
	public void display() {
		// TODO Auto-generated method stub
		System.out.println("Judul: " + title);
		System.out.println("Penulis: " + author);
		System.out.println("Durasi: " + duration + " jam");
		System.out.println("Status: " + (borrowed ? "Dipinjam" : "Tersedia"));
		System.out.println();
	}

	// Override method untuk calculateLateFee [Menghitung denda tergantung berapa hari telat]
	@Override
	public int calculateLateFee(int days) {
		// TODO Auto-generated method stub
		return days*1000;
	}

}

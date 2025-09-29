// Concrete class DigitalJournal
public class DigitalJournal extends LibraryItem{
	private String publisher;
	
	// Constructor untuk DigitalJournal
	public DigitalJournal(String title, String author, String publisher) {
		super(title, author);
		this.setPublisher(publisher);
	}
	
	// Getter untuk publisher
	public String getPublisher() {
		return publisher;
	}

	// Setter untuk publisher dengan validasi
	public void setPublisher(String publisher) {
	    try {
	        if (publisher == null || publisher.trim().isEmpty()) {
	            throw new IllegalArgumentException("Publisher name cannot be null or empty.");
	        }
	        this.publisher = publisher;
	    } catch (IllegalArgumentException e) {
	        System.err.println("Error: " + e.getMessage());
	    }
	}

	// Override method untuk display()  [Digunakan untuk output informasi yang terkandung dalam DigitalJournal seperti judul, penulis, dll..]
	@Override
	public void display() {
		// TODO Auto-generated method stub
		System.out.println("Judul: " + title);
		System.out.println("Penulis: " + author);
		System.out.println("Penerbit: " + publisher);
		System.out.println("Status: " + (borrowed ? "Dipinjam" : "Tersedia"));
	}

	// Override method untuk calculateLateFee [Menghitung denda tergantung berapa hari telat]
	@Override
	public int calculateLateFee(int days) {
		// TODO Auto-generated method stub
		return days*5000;
	}

}

// Concrete class Ebook
class Ebook extends LibraryItem{
	private int pageCount;
	
	// Constructor untuk Ebook
	public Ebook(String title, String author, int pageCount) {
		super(title,author);
		this.pageCount = pageCount;
	}
	
	// Getter untuk pageCount
	public int getPageCount() {
		return pageCount;
	}
	
	// Setter untuk pageCount dengan validasi
	public void setPageCount(int pageCount) {
	    try {
	        if (pageCount <= 0) {
	            throw new IllegalArgumentException("Page count must be greater than 0.");
	        }
	        this.pageCount = pageCount;
	    } catch (IllegalArgumentException e) {
	        System.out.println("Error: " + e.getMessage());
	    }
	}

	// Override method untuk display()  [Digunakan untuk output informasi yang terkandung dalam Ebook seperti judul, penulis, dll..]
	@Override
	public void display() {
		// TODO Auto-generated method stub
		System.out.println("Judul: " + title);
		System.out.println("Penulis: " + author);
		System.out.println("Jumlah Halaman: " + pageCount);
		System.out.println("Status: " + (borrowed ? "Dipinjam" : "Tersedia"));
		System.out.println();
	}

	// Override method untuk calculateLateFee [Menghitung denda tergantung berapa hari telat]
	@Override
	public int calculateLateFee(int days) {
		// TODO Auto-generated method stub
		return days*2000;
	}
}

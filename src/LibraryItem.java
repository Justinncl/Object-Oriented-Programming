// Abstract class untuk LibraryItem
public abstract class LibraryItem implements DigitalContent{
	protected String title;
	protected String author;
	protected boolean borrowed;
	
	// Constructor untuk LibraryItem
	public LibraryItem(String title, String author) {
		this.title = title;
		this.author = author;
		this.borrowed = false;
	}

	// Override method untuk isAvailable()
	@Override
	public boolean isAvailable() {
		return !borrowed;
	}

	// Override method untuk borrow()
	@Override
	public void borrow() {
		if(isAvailable()) {
			 borrowed = true;
			 System.out.println("Tersedia");
		}
		else {
			System.out.println("Dipinjam");
		}
	}

	// Override method untuk returnContent()
	@Override
	public void returnContent() {
		if(borrowed) {
			borrowed = false;
			System.out.println("Tersedia");
		}
		else {
			System.out.println("Dipinjam");
		}
	}

	// Abstract method untuk calculateLateFee (Menghitung denda tergantung berapa hari telat)
	public abstract int calculateLateFee(int days);
}

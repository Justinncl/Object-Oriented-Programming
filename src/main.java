// Main
public class main {

    public static void main(String[] args) {
    	// Input data Ebook, Audiobook, DigitalJournal
        Ebook ebook = new Ebook("Java Programming", "John Doe", 500);
        Audiobook audiobook = new Audiobook("Clean Code", "Robert C. Martin", 5.5);
        DigitalJournal digitaljournal = new DigitalJournal("Software Engineering Trends 2024", "Jane Smith", "IEEE");
        
        // Output informasi Ebook
        System.out.println("Contoh E-book:");
        ebook.display();
        
        // Output informasi Audiobook
        System.out.println("Contoh Audio Book:");
        audiobook.borrow();
        audiobook.display();
        
        // Output informasi DigitalJournal
        System.out.println("Contoh Digital Journal:");
        digitaljournal.display();

        // Menghitung denda keterlambatan untuk DigitalJournal
        int lateDays = 7;
        System.out.println("Denda Keterlambatan (" + lateDays + " hari): Rp " + digitaljournal.calculateLateFee(lateDays));
    }
}
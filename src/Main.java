public class Main {
    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 1 | Şevval Tutal | 250053440");
        System.out.println();

        // --- 1. TARAYICI GEÇMİŞİ SENARYOSU ---
        System.out.println("=== Tarayıcı Geçmişi ===");
        BrowserHistory browser = new BrowserHistory("https://www.alanya.edu.tr");
        browser.printState();

        browser.visit("https://www.github.com");
        browser.printState();

        browser.visit("https://docs.oracle.com");
        browser.printState();

        browser.visit("https://www.wikipedia.org");
        browser.printState();

        browser.visit("https://stackoverflow.com");
        browser.printState();

        System.out.println("Geri (1): " + browser.back());
        browser.printState();

        System.out.println("Geri (2): " + browser.back());
        browser.printState();

        System.out.println("İleri (1): " + browser.forward());
        browser.printState();

        browser.visit("https://www.jetbrains.com");
        browser.printState();

        while (browser.back()) {
            System.out.println("Geri gidildi:");
            browser.printState();
        }
        System.out.println("Geri gidilemiyor (false): " + browser.back());
        browser.printState();

        try {
            browser.visit("http://guvensiz-site.com");
        } catch (IllegalArgumentException e) {
            System.out.println("Hata yakalandı: " + e.getMessage());
        }
        browser.printState();

        System.out.println();

        // --- 2. İNDİRME YÖNETİCİSİ SENARYOSU ---
        System.out.println("=== İndirme Yöneticisi ===");
        DownloadManager manager = new DownloadManager();

        manager.add(new Download("arsiv.zip", 25));
        manager.printState();
        manager.add(new Download("belge.pdf", 12));
        manager.printState();
        manager.add(new Download("cizim.png", 8));
        manager.printState();
        manager.add(new Download("ders_notu.docx", 15));
        manager.printState();
        manager.add(new Download("egitim.mp4", 120)); // Kapasite 4'ten 8'e çıkar
        manager.printState();
        manager.add(new Download("fatura.pdf", 5));
        manager.printState();

        manager.processNext();
        manager.printState();
        manager.processNext();
        manager.printState();
        manager.processNext();
        manager.printState();

        manager.add(new Download("grafik.svg", 3));
        manager.printState();
        manager.add(new Download("harita.kml", 18));
        manager.printState();
        manager.add(new Download("indeks.html", 2));
        manager.printState();

        while (manager.getPendingMb() > 0) {
            manager.processNext();
            manager.printState();
        }

        // Boş kuyrukta bir kez daha processNext()
        manager.processNext();
        manager.printState();
    }
}
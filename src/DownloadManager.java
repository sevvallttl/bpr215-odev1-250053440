public class DownloadManager {
    private final CircularArrayQueue<Download> queue;
    private int pendingMb;

    public DownloadManager() {
        this.queue = new CircularArrayQueue<>();
        this.pendingMb = 0;
    }

    public void add(Download download) {
        if (download == null) {
            throw new IllegalArgumentException("İndirme nesnesi null olamaz.");
        }
        queue.enqueue(download);
        pendingMb += download.getSizeMb();
    }

    public void processNext() {
        if (queue.isEmpty()) {
            System.out.println("Bekleyen indirme yok.");
            return;
        }
        Download current = queue.dequeue();
        pendingMb -= current.getSizeMb();
        System.out.println(current.getFileName() + " indirildi (" + current.getSizeMb() + " MB)");
    }

    public int getPendingMb() {
        return pendingMb;
    }

    public void printState() {
        System.out.println("Kuyruk: " + queue +
                " | Size: " + queue.size() +
                " | Capacity: " + queue.capacity() +
                " | Bekleyen: " + pendingMb + " MB");
    }
}
public class HashTableLinearProbing {
    private int size;
    private int[] table;
    private boolean[] isOccupied;

    public HashTableLinearProbing(int capacity) {
        this.size = capacity;
        this.table = new int[capacity];
        this.isOccupied = new boolean[capacity];
    }

    // Fungsi Hash h(k) = k mod size
    private int hashFunction(int key) {
        return key % size;
    }

    // Method untuk memasukkan data dengan Linear Probing
    public void insert(int key) {
        int hashIndex = hashFunction(key);
        int index = hashIndex;
        int i = 0;

        // Linear probing jika terjadi collision
        while (isOccupied[index]) {
            i++;
            if (i == size) {
                System.out.println("Tabel Hash Penuh! Tidak dapat memasukkan data: " + key);
                return;
            }
            index = (hashIndex + i) % size;
        }

        table[index] = key;
        isOccupied[index] = true;
        System.out.println("Data " + key + " berhasil dimasukkan pada Indeks " + index);
    }

    // Method untuk menampilkan isi tabel hash
    public void displayTable() {
        System.out.println("\n--- Isi Tabel Hash ---");
        System.out.println("Indeks | Data");
        System.out.println("----------------");
        for (int i = 0; i < size; i++) {
            if (isOccupied[i]) {
                System.out.printf("  %d    |  %d\n", i, table[i]);
            } else {
                System.out.printf("  %d    |  [Kosong]\n", i);
            }
        }
    }

    public static void main(String[] args) {
        int tableSize = 8;
        HashTableLinearProbing hashTable = new HashTableLinearProbing(tableSize);

        int[] keys = {72, 27, 36, 45, 63, 82, 94, 105};

        System.out.println("=== Proses Insertion ke Hash Table ===");
        for (int key : keys) {
            hashTable.insert(key);
        }

        hashTable.displayTable();
    }
}
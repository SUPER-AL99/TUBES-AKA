import java.util.Arrays;

public class AnalisisBinarySearch {

    // 1. Algoritma Iteratif
    public static int iterativeBinarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    // 2. Algoritma Rekursif
    public static int recursiveBinarySearch(int[] arr, int low, int high, int target) {
        if (high >= low) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] > target) return recursiveBinarySearch(arr, low, mid - 1, target);
            return recursiveBinarySearch(arr, mid + 1, high, target);
        }
        return -1;
    }

    public static void main(String[] args) {
        // Variasi ukuran input sesuai rubrik
        int[] sizes = {10, 100, 1000, 10000, 100000, 1000000}; 
        
        // Header Tabel (4 Kolom)
        System.out.println("-------------------------------------------------------------------------");
        System.out.printf("| %-10s | %-13s | %-13s | %-13s |%n", "UKURAN (N)", "ITERATIF (ns)", "REKURSIF (ns)", "SELISIH (ns)");
        System.out.println("-------------------------------------------------------------------------");

        // Loop untuk setiap ukuran input
        for (int size : sizes) {
            
            // 1. Persiapan Data (Worst Case: Target -1 tidak ditemukan)
            int[] data = new int[size];
            for (int i = 0; i < size; i++) {
                data[i] = i * 2; 
            }
            int target = -1; 

            // Agar hasil stabil, kita ulang tesnya 1000 kali lalu ambil rata-ratanya
            // Ini teknik standar untuk benchmarking algoritma super cepat
            int iterations = 1000;

            // --- UJI ITERATIF ---
            long startIter = System.nanoTime();
            for (int k = 0; k < iterations; k++) {
                iterativeBinarySearch(data, target);
            }
            long endIter = System.nanoTime();
            long avgTimeIter = (endIter - startIter) / iterations; // Ambil rata-rata

            // --- UJI REKURSIF ---
            long startRec = System.nanoTime();
            for (int k = 0; k < iterations; k++) {
                recursiveBinarySearch(data, 0, data.length - 1, target);
            }
            long endRec = System.nanoTime();
            long avgTimeRec = (endRec - startRec) / iterations; // Ambil rata-rata
            
            // --- HITUNG SELISIH ---
            long selisih = avgTimeRec - avgTimeIter;

            // --- CETAK HASIL ---
            // Format tabel agar rapi
            System.out.printf("| %-10d | %-13d | %-13d | %-13d |%n", size, avgTimeIter, avgTimeRec, selisih);
        }
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("*Waktu dalam nanoseconds (ns), rata-rata dari 1000x eksekusi.");
    }
}
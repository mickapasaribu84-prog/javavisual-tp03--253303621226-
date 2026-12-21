
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.service.CharacterManager;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Character Manager Sprint #2 (TP5) ===");

        CharacterManager manager = new CharacterManager();

        // 1. Uji Tambah & Validasi Duplikat
        System.out.println("\n--- 1. Uji Tambah & Validasi Duplikat ---");

        try {
            manager.addCharacter(new Character("Arjuna", CharacterType.WARRIOR, 5));
            manager.addCharacter(new Character("Merlin", CharacterType.MAGE, 3));
            manager.addCharacter(new Character("Robin", CharacterType.ARCHER, 4));

            manager.addCharacter(new Character("arjuna", CharacterType.ROGUE, 2));

        } catch (IllegalArgumentException e) {
            System.out.println("Gagal (Tertolak dengan benar): " + e.getMessage());
        }

        // 2. Daftar Seluruh Karakter
        System.out.println("\n--- 2. Daftar Seluruh Karakter ---");

        for (Character c : manager.getAllCharacters()) {
            System.out.println(" - " + c);
        }

        System.out.println("Total Karakter: " + manager.getTotalCharacters());

        // 3. Uji Mini-Challenge
        System.out.println("\n--- 3. Uji Mini-Challenge ---");

        System.out.println("Rata-rata Level Karakter: " + manager.getAverageLevel());

        System.out.println("Pencarian Karakter Bertipe MAGE:");

        ArrayList<Character> mages = manager.findByType(CharacterType.MAGE);

        for (Character m : mages) {
            System.out.println(" - " + m);
        }

        // 4. Uji findByName()
        System.out.println("\n--- 4. Uji Pencarian Karakter ---");

        Character found = manager.findByName("Arjuna");

        if (found != null) {
            System.out.println("Karakter ditemukan: " + found);
        } else {
            System.out.println("Karakter tidak ditemukan.");
        }

        // 5. Uji Defensive Copy
        System.out.println("\n--- 5. Uji Defensive Copy ---");

        List<Character> copiedList = manager.getAllCharacters();

        System.out.println("Jumlah karakter sebelum perubahan salinan: "
                + manager.getTotalCharacters());

        copiedList.clear();

        System.out.println("Jumlah karakter setelah salinan dikosongkan: "
                + manager.getTotalCharacters());

        // 6. Uji Fitur Mandiri
        System.out.println("\n--- 6. Uji Fitur Mandiri (renameCharacter) ---");

        System.out.println("Mencoba rename Merlin menjadi Arjuna (harus gagal):");
        manager.renameCharacter("Merlin", "Arjuna");

        System.out.println("\nMengubah nama Robin menjadi Legolas:");

        if (manager.renameCharacter("Robin", "Legolas")) {
            System.out.println("Berhasil rename Robin menjadi Legolas!");
        }

        // 7. Uji removeCharacter()
        System.out.println("\n--- 7. Uji Penghapusan Karakter ---");

        if (manager.removeCharacter("Legolas")) {
            System.out.println("Karakter Legolas berhasil dihapus.");
        } else {
            System.out.println("Karakter Legolas tidak ditemukan.");
        }

        System.out.println("Total karakter setelah penghapusan: "
                + manager.getTotalCharacters());

        // 7A. Uji Object Reference dan Shallow Copy
        System.out.println("\n--- 7A. Uji Object Reference dan Shallow Copy ---");

        Character asli = manager.findByName("Arjuna");
        Character duplikatReferensi = asli;

        System.out.println("Level Arjuna sebelum: " + asli.getLevel());

        duplikatReferensi.setLevel(99);

        System.out.println("Level Arjuna sesudah: " + asli.getLevel());
        System.out.println("asli == duplikatReferensi? "
                + (asli == duplikatReferensi));

        ArrayList<Character> salinanList =
                new ArrayList<>(manager.getAllCharacters());

        salinanList.add(new Character("Hantu", CharacterType.MAGE, 1));

        System.out.println("Total di manager asli: "
                + manager.getTotalCharacters());
        System.out.println("Total di salinan list: "
                + salinanList.size());
        // 8. Uji Kondisi Daftar Kosong
        System.out.println("\n--- 8. Uji Kondisi Daftar Kosong ---");

        CharacterManager emptyManager = new CharacterManager();

        System.out.println("Total karakter pada daftar kosong: "
                + emptyManager.getTotalCharacters());

        System.out.println("Rata-rata level pada daftar kosong: "
                + emptyManager.getAverageLevel());

        System.out.println("Hasil pencarian pada daftar kosong: "
                + emptyManager.findByName("Arjuna"));

        System.out.println("Hasil penghapusan pada daftar kosong: "
                + emptyManager.removeCharacter("Arjuna"));

        // 9. Daftar Karakter Akhir
        System.out.println("\n--- 9. Daftar Karakter Akhir ---");

        for (Character c : manager.getAllCharacters()) {
            System.out.println(" - " + c);
        }

        System.out.println("\nTotal Karakter Akhir: "
                + manager.getTotalCharacters());
    }
}


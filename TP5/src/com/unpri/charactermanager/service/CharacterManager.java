
package com.unpri.charactermanager.service;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import java.util.ArrayList;
import java.util.List;

/**
 * Mengelola kumpulan karakter dalam aplikasi Character Manager.
 * Menyediakan fitur penambahan, pencarian, penghapusan,
 * perhitungan statistik, dan pencarian berdasarkan tipe karakter.
 */
public class CharacterManager {

    private List<Character> characters;

    /**
     * Membuat CharacterManager dengan daftar karakter kosong.
     */
    public CharacterManager() {
        this.characters = new ArrayList<>();
    }

    /**
     * Menambahkan karakter baru ke dalam daftar.
     *
     * @param c karakter yang akan ditambahkan
     * @throws IllegalArgumentException jika karakter null atau namanya duplikat
     */
    public void addCharacter(Character c) {
        if (c == null) {
            throw new IllegalArgumentException("Karakter tidak boleh null.");
        }

        for (Character existing : characters) {
            if (existing.equals(c)) {
                throw new IllegalArgumentException(
                    "Karakter dengan nama '" + c.getName() + "' sudah ada!"
                );
            }
        }

        characters.add(c);
    }

    /**
     * Mencari karakter berdasarkan nama tanpa membedakan huruf besar dan kecil.
     *
     * @param name nama karakter yang dicari
     * @return karakter yang ditemukan, atau null jika tidak ditemukan
     */
    public Character findByName(String name) {
        for (Character c : characters) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }

    /**
     * Menghapus karakter berdasarkan nama.
     *
     * @param name nama karakter yang akan dihapus
     * @return true jika berhasil dihapus, false jika tidak ditemukan
     */
    public boolean removeCharacter(String name) {
        Character c = findByName(name);

        if (c != null) {
            characters.remove(c);
            return true;
        }

        return false;
    }

    /**
     * Menghitung jumlah karakter yang tersimpan.
     *
     * @return jumlah seluruh karakter
     */
    public int getTotalCharacters() {
        return characters.size();
    }

    /**
     * Mengambil seluruh karakter dalam bentuk salinan daftar.
     * Perubahan pada daftar hasil tidak memengaruhi daftar internal.
     *
     * @return salinan daftar karakter
     */
    public List<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    /**
     * Menghitung rata-rata level seluruh karakter.
     *
     * @return rata-rata level, atau 0.0 jika daftar kosong
     */
    public double getAverageLevel() {
        if (characters.isEmpty()) {
            return 0.0;
        }

        int total = 0;

        for (Character c : characters) {
            total += c.getLevel();
        }

        return (double) total / characters.size();
    }

    /**
     * Mencari seluruh karakter berdasarkan tipe tertentu.
     *
     * @param type tipe karakter yang dicari
     * @return daftar karakter yang memiliki tipe tersebut
     */
    public ArrayList<Character> findByType(CharacterType type) {
        ArrayList<Character> result = new ArrayList<>();

        for (Character c : characters) {
            if (c.getType() == type) {
                result.add(c);
            }
        }

        return result;
    }

    /**
     * Mengubah nama karakter dengan memeriksa nama yang sudah digunakan.
     *
     * @param oldName nama karakter sebelumnya
     * @param newName nama karakter yang baru
     * @return true jika berhasil, false jika karakter tidak ditemukan
     *         atau nama baru sudah digunakan
     */
    public boolean renameCharacter(String oldName, String newName) {
        Character target = findByName(oldName);

        if (target == null) {
            System.out.println(
                "Gagal: Karakter '" + oldName + "' tidak ditemukan."
            );
            return false;
        }

        if (findByName(newName) != null) {
            System.out.println(
                "Gagal: Nama '" + newName + "' sudah digunakan oleh karakter lain."
            );
            return false;
        }

        target.setName(newName);
        return true;
    }
}

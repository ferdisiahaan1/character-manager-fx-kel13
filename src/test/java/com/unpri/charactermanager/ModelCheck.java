package com.unpri.charactermanager;

import java.util.List;
import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

public class ModelCheck {

    public static void main(String[] args) {
        checkEmptyManagerAndAverageLevel();
        checkAddValidCharacterAndGetters();
        checkDuplicateNameRejected();
        checkAverageLevelWithMultipleCharacters();
        checkInvalidLevelBelowMinimum();
        checkInvalidLevelAboveMaximum();
        checkGetAllCharactersReturnsCopy();

        System.out.println("Semua pemeriksaan ModelCheck berhasil!");
    }

    // 1. Daftar kosong harus mengembalikan total 0 dan rata-rata level 0.0
    private static void checkEmptyManagerAndAverageLevel() {
        CharacterManager manager = new CharacterManager();
        assertEqualsInt(0, manager.getTotalCharacters(), "Total karakter awal harus 0");
        assertEqualsDouble(0.0, manager.getAverageLevel(), 0.0001, "Rata-rata level saat kosong harus 0.0");
    }

    // 2. Menambah karakter valid harus berhasil dan menyimpan atribut sesuai input
    private static void checkAddValidCharacterAndGetters() {
        CharacterManager manager = new CharacterManager();
        Character hero = new Character("Arjuna", CharacterType.WARRIOR, 5);

        boolean added = manager.addCharacter(hero);
        assertTrue(added, "Karakter valid harus berhasil ditambahkan");
        assertEqualsInt(1, manager.getTotalCharacters(), "Total karakter harus menjadi 1");
        assertEqualsString("Arjuna", hero.getName(), "Nama karakter harus sesuai");
        assertEqualsType(CharacterType.WARRIOR, hero.getType(), "Role karakter harus WARRIOR");
        assertEqualsInt(5, hero.getLevel(), "Level karakter harus 5");
        assertTrue(hero.getHitPoints() > 0, "HitPoints harus bernilai positif");
        assertTrue(hero.getAttackPower() > 0, "AttackPower harus bernilai positif");
    }

    // 3. Nama karakter yang sudah ada harus terdeteksi isNameTaken dan ditolak addCharacter
    private static void checkDuplicateNameRejected() {
        CharacterManager manager = new CharacterManager();
        manager.addCharacter(new Character("Merlin", CharacterType.MAGE, 4));

        assertTrue(manager.isNameTaken("Merlin"), "isNameTaken harus mengembalikan true untuk nama yang sudah ada");
        boolean duplicateAdded = manager.addCharacter(new Character("Merlin", CharacterType.ARCHER, 8));
        assertFalse(duplicateAdded, "addCharacter harus mengembalikan false untuk nama duplikat");
        assertEqualsInt(1, manager.getTotalCharacters(), "Jumlah karakter tidak boleh bertambah saat duplikat ditolak");
    }

    // 4. getAverageLevel() harus menghitung rata-rata level dari beberapa karakter
    private static void checkAverageLevelWithMultipleCharacters() {
        CharacterManager manager = new CharacterManager();
        manager.addCharacter(new Character("Arjuna", CharacterType.WARRIOR, 4));
        manager.addCharacter(new Character("Merlin", CharacterType.MAGE, 6));
        manager.addCharacter(new Character("Athena", CharacterType.ARCHER, 8));

        assertEqualsDouble(6.0, manager.getAverageLevel(), 0.0001, "Rata-rata level (4 + 6 + 8) / 3 harus 6.0");
    }

    // 5. Level di bawah batas minimum (0) harus melempar IllegalArgumentException
    private static void checkInvalidLevelBelowMinimum() {
        boolean threwException = false;
        try {
            new Character("Bima", CharacterType.WARRIOR, 0);
        } catch (IllegalArgumentException ex) {
            threwException = true;
        }
        assertTrue(threwException, "Level 0 harus melempar IllegalArgumentException");
    }

    // 6. Level di atas batas maksimum (100) harus melempar IllegalArgumentException
    private static void checkInvalidLevelAboveMaximum() {
        boolean threwException = false;
        try {
            new Character("Karna", CharacterType.ARCHER, 100);
        } catch (IllegalArgumentException ex) {
            threwException = true;
        }
        assertTrue(threwException, "Level 100 harus melempar IllegalArgumentException");
    }

    // 7. getAllCharacters() mengembalikan salinan list agar mutasi dari luar tidak merusak data internal
    private static void checkGetAllCharactersReturnsCopy() {
        CharacterManager manager = new CharacterManager();
        manager.addCharacter(new Character("Srikandi", CharacterType.ARCHER, 10));

        List<Character> snapshot = manager.getAllCharacters();
        snapshot.clear();

        assertEqualsInt(1, manager.getTotalCharacters(), "Menghapus isi salinan list tidak boleh menghapus data di Model");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("GAGAL: " + message);
        }
    }

    private static void assertFalse(boolean condition, String message) {
        if (condition) {
            throw new AssertionError("GAGAL: " + message);
        }
    }

    private static void assertEqualsInt(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError("GAGAL: " + message + " (diharapkan: " + expected + ", aktual: " + actual + ")");
        }
    }

    private static void assertEqualsDouble(double expected, double actual, double delta, String message) {
        if (Math.abs(expected - actual) > delta) {
            throw new AssertionError("GAGAL: " + message + " (diharapkan: " + expected + ", aktual: " + actual + ")");
        }
    }

    private static void assertEqualsString(String expected, String actual, String message) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError("GAGAL: " + message + " (diharapkan: " + expected + ", aktual: " + actual + ")");
        }
    }

    private static void assertEqualsType(CharacterType expected, CharacterType actual, String message) {
        if (expected != actual) {
            throw new AssertionError("GAGAL: " + message + " (diharapkan: " + expected + ", aktual: " + actual + ")");
        }
    }
}
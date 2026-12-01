# CONTRACT — Character Manager v0.7

## 1. Model (milik: Ketua - Model Manager)
Package: com.unpri.charactermanager.model

| Class            | Anggota yang dipakai Controller                          |
|------------------|----------------------------------------------------------|
| Character        | new Character(name, type, level) -> IllegalArgumentException |
|                  | jika nama kosong / type null / level di luar 1-99        |
|                  | getName(), getType(), getLevel(), getHitPoints(),        |
|                  | getAttackPower()                                         |
| CharacterType    | enum (sama persis dengan v0.6)                           |
| CharacterManager | boolean addCharacter(Character)  (false jika duplikat)   |
|                  | ArrayList getAllCharacters()  (salinan)       |
|                  | int getTotalCharacters()                                 |
|                  | boolean isNameTaken(String)                              |
|                  | double getAverageLevel()  (0 bila kosong)                |

## 2. View / FXML (milik: Anggota 1 - View Manager)
Berkas: src/main/resources/com/unpri/charactermanager/view/CharacterView.fxml
fx:controller = com.unpri.charactermanager.view.CharacterController

| fx:id          | Tipe node  | Fungsi                                  |
|----------------|------------|-----------------------------------------|
| nameField      | TextField  | Input nama (onAction = #handleSave)     |
| typeCombo      | ComboBox   | Pilihan CharacterType                   |
| levelSpinner   | Spinner    | Input level                             |
| messageLabel   | Label      | Pesan error / sukses                    |
| cardsBox       | VBox       | Wadah kartu karakter                    |
| countLabel     | Label      | Jumlah karakter                         |
| avgLevelLabel  | Label      | Rata-rata level                         |
| statusLabel    | Label      | Ringkasan status di bar bawah           |

| Tombol | onAction       |
|--------|----------------|
| Simpan | #handleSave    |
| Reset  | #handleReset   |

## 3. Controller (milik: Anggota 2 - Controller Manager)
Class: com.unpri.charactermanager.view.CharacterController

| Method                           | Keterangan                                   |
|----------------------------------|----------------------------------------------|
| initialize()                     | Isi typeCombo, atur Spinner                  |
| setManager(CharacterManager)     | Dipanggil oleh CharacterManagerApp           |
| handleSave()                     | Baca input -> Model -> refreshList()         |
| handleReset()                    | Kosongkan input dan pesan                    |
| refreshList()                    | Bangun ulang kartu + countLabel + avgLevelLabel |
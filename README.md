# UAS-Instalasi-Lab-505http

<h3>Tema</h3>
Instalasi lab

<h3>Anggota</h3>

<ul>
    <li>
        <strong>Jeffrey Deryata [2511500007]</strong>
        <p>Tugas:</p>
        <ul>
            <li>Membuat repository GitHub</li>
            <li>Setup Android Studio dan koneksi</li>
            <li>Membuat ApiInterface</li>
        </ul>
    </li>
    <li>
        <strong>Widya Serena Mulyaputeri [2511500020]</strong>
        <p>Tugas:</p>
        <ul>
            <li>Membuat Get All (List)</li>
            <li>Membuat Get ID (Detail)</li>
            <li>Membuat Get Search</li>
        </ul>
    </li>
    <li>
        <strong>Aditya Ihsani Wijaya [2511500055]</strong>
        <p>Tugas:</p>
        <ul>
            <li>Membuat form tambah instalasi</li>
            <li>Membuat POST dan error handling</li>
        </ul>
    </li>
    <li>
        <strong>Monika Aldesia Plaron [2511500030]</strong>
        <p>Tugas:</p>
        <ul>
            <li>Membuat form edit</li>
            <li>Membuat bagian PUT</li>
            <li>Membuat konfirmasi hapus</li>
            <li>Membuat bagian DELETE</li>
        </ul>
    </li>
</ul>

<h3>Link Repository UTS (REST API)</h3>
Link: https://github.com/2511500055-dev/uts-instalasi-lab <br>
Endpoint utama yang dipakai: api/instalasi.php

<h3>Tabel Mapping Field API</h3>

<table>
    <thead>
        <tr>
            <th>Peran Field</th>
            <th>Maksud</th>
            <th>API Instalasi</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <td>Field utama (teks)</td>
            <td>
                Ditampilkan paling menonjol sebagai informasi
                utama pada daftar instalasi. Didapatkan dari hasil JOIN dengan tabel mahasiswa
            </td>
            <td>nama_mahasiswa</td>
        </tr>
        <tr>
            <td>Field unik</td>
            <td>
                Tidak duplikat dan increment sehingga ketika menambahkan data instalasi akan otomatis berbeda
            </td>
            <td>no_instalasi</td>
        </tr>
        <tr>
            <td>Field FK</td>
            <td>
                Dikirim sebagai id_software dan id_mahasiswa yang mengacu pada
                tabel software dan tabel mahasiswa, kemudian ditampilkan sebagai nama_software dan nama_mahasiswa
                melalui JOIN.
            </td>
            <td>id_software + id_mahasiswa</td>
        </tr>
    </tbody>
</table>

<h3>BASEURL dan Perangkat yang Digunakan</h3>
BASEURL (menyesuaikan): <br>
http://192.168.100.102/pdcs-uts/uts-instalasi-lab/api/ <br>
http://192.168.100.86/pdcs-uts/uts-instalasi-lab/api/ <br>
http:/172.26.219.7/uts-instalasi-lab/api/ <br><br>

Perangkat: <br>
Emulator <br>

IP (menyesuaikan): <br>
192.168.100.102 <br>
192.168.100.86 <br>
172.26.219.7 <br>

<h3>Cara Menjalankan</h3>

<ol>
    <li>
        Buka Laragon, kemudian nyalakan server dengan menekan tombol
        Start All untuk menjalankan Apache dan MySQL.
    </li>
    <li>
        Buka Android Studio, lalu pilih dan buka folder project aplikasi
        yang ingin dijalankan.
    </li>
    <li>
        Buka Command Prompt (CMD), kemudian ketik perintah
        ipconfig untuk mengecek alamat IP yang digunakan.
    </li>
    <li>
        Cari bagian IPv4 Address pada koneksi jaringan
        yang sedang digunakan, lalu catat alamat IP tersebut.
    </li>
    <li>
        Buka file konfigurasi API di Android Studio, kemudian sesuaikan
        Base URL dengan alamat IP yang telah diperoleh.
    </li>
    <li>
        Pastikan alamat IP dan port pada Base URL sudah sesuai dengan
        konfigurasi server Laragon.
    </li>
    <li>
        Setelah konfigurasi selesai, klik tombol <strong>Run App</strong>
        di Android Studio untuk menjalankan aplikasi.
    </li>
    <li>
        Tunggu hingga proses instalasi selesai, kemudian aplikasi akan
        terbuka dan siap digunakan.
    </li>
</ol>

<h3>Screenshots</h3>

<h4>1. Koneksi dan Tampilan Data</h4>
<img src="Screenshot/01-koneksi.png" width="250">
<img src="Screenshot/02-list.png" width="250">
<img src="Screenshot/03-detail.png" width="250">

<h4>2. Tambah Data (POST)</h4>
<img src="Screenshot/04-form-tambah.png" width="250">
<img src="Screenshot/05a-post-201.png" width="250">
<img src="Screenshot/05b-toast-list-Tambah.png" width="250">

<h4>3. Edit Data (PUT)</h4>
<img src="Screenshot/06a-form-edit.png" width="250">
<img src="Screenshot/06b-put-200.png" width="250">
<img src="Screenshot/06c-toast-berhasil-edit.png" width="250">

<h4>4. Hapus Data (DELETE)</h4>
<img src="Screenshot/07a-konfirmasi-hapus.png" width="250">
<img src="Screenshot/07b-delete-200.png" width="250">
<img src="Screenshot/07c-list-toast-dihapus.png" width="250">

<h4>5. Pengujian Error</h4>
<img src="Screenshot/08-gagal(404).png" width="250">

<h3>Penjelasan Error 404</h3>
Error 404 terjadi karena data yang dicari tidak ditemukan di server.


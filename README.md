# UAS-Instalasi-Lab-505http


<h3>Field API</h3>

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

<h3>Penjelasan Error 404</h3>
Error 404 terjadi karena data yang dicari tidak ditemukan di server.
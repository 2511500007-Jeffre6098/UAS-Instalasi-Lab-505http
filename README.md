# UAS-Instalasi-Lab-505http


<h3>Field API</h3>

<table>
    <thead>
        <tr>
            <th>Peran Field</th>
            <th>Maksud</th>
            <th>Contoh pada API Instalasi</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <td>Field utama (teks)</td>
            <td>
                Ditampilkan paling menonjol sebagai informasi
                utama pada daftar instalasi.
            </td>
            <td>nama_mahasiswa</td>
        </tr>
        <tr>
            <td>Field unik</td>
            <td>
                Tidak boleh duplikat dan dapat
                digunakan untuk pengujian error 409.
            </td>
            <td>no_instalasi</td>
        </tr>
        <tr>
            <td>Field FK</td>
            <td>
                Dikirim sebagai id_software yang mengacu pada
                tabel software, kemudian ditampilkan sebagai nama_software
                melalui JOIN.
            </td>
            <td>id_software</td>
        </tr>
    </tbody>
</table>

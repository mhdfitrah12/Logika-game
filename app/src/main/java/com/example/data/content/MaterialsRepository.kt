package com.example.data.content

import com.example.data.model.MaterialTopic

object MaterialsRepository {
    val topics: List<MaterialTopic> = listOf(
        MaterialTopic(
            id = "proposisi",
            order = 1,
            title = "Proposisi & Nilai Kebenaran",
            symbolBadge = "p, q, r | B / S",
            definition = "Proposisi adalah kalimat deklaratif (berita) yang bernilai benar (B) atau salah (S), tetapi tidak keduanya sekaligus. Kalimat tanya, perintah, harapan, atau kalimat terbuka (mengandung variabel tanpa nilai) bukan merupakan proposisi.",
            symbolsGuide = listOf(
                "p, q, r" to "Variabel proposisional untuk menyatakan pernyataan tunggal.",
                "B (True)" to "Nilai kebenaran jika pernyataan sesuai fakta atau definisi.",
                "S (False)" to "Nilai kebenaran jika pernyataan bertentangan dengan fakta."
            ),
            formulas = listOf(
                "Proposisi Sederhana (Atomik): satu pernyataan tunggal tanpa perangkai logika.",
                "Proposisi Majemuk: gabungan dua atau lebih proposisi dengan operator logika (¬, ∧, ∨, →, ↔)."
            ),
            rules = listOf(
                "1. Harus berbentuk kalimat deklaratif yang dapat diuji kebenarannya.",
                "2. Nilai kebenaran bersifat tunggal: hanya Benar (B) atau Salah (S), tidak ambigu.",
                "3. Kalimat perintah ('Tutup pintu itu!'), tanya ('Siapa pencuri kristal?'), atau kalimat terbuka ('x + 3 = 7') bukan proposisi."
            ),
            exampleCase = "Contoh PGMI: 'Jumlah sudut dalam segitiga adalah 180°' → Proposisi bernilai Benar (B). '9 adalah bilangan prima' → Proposisi bernilai Salah (S). 'Bacalah basmalah sebelum belajar!' → Bukan proposisi (kalimat perintah).",
            miniPracticeQuestion = "Manakah di antara pernyataan berikut yang merupakan proposisi bernilai Salah (S)?",
            miniPracticeOptions = listOf(
                "Apakah laboratorium sudah dikunci?",
                "Semua bilangan prima adalah bilangan ganjil.",
                "x + 5 = 12 untuk suatu x yang belum diketahui.",
                "2 + 3 × 4 = 14."
            ),
            miniPracticeCorrectIndex = 1,
            miniPracticeExplanation = "'Semua bilangan prima adalah bilangan ganjil' merupakan kalimat deklaratif yang dapat dinilai salah karena angka 2 adalah bilangan prima genap. Pilihan lainnya adalah kalimat tanya, kalimat terbuka, dan proposisi bernilai benar."
        ),
        MaterialTopic(
            id = "negasi",
            order = 2,
            title = "Negasi (Ingkaran) Proposisi",
            symbolBadge = "¬p | ~p",
            definition = "Negasi atau ingkaran dari suatu proposisi p adalah proposisi baru yang menyatakan 'tidak benar bahwa p' atau menyangkal nilai kebenaran p. Jika p bernilai B, maka ¬p bernilai S; jika p bernilai S, maka ¬p bernilai B.",
            symbolsGuide = listOf(
                "¬p" to "Dibaca: 'tidak p' atau 'bukan p'.",
                "¬(¬p) ≡ p" to "Hukum Negasi Ganda: ingkaran dari ingkaran kembali ke pernyataan awal.",
                "¬(∀x, P(x)) ≡ ∃x, ¬P(x)" to "Negasi kuantor universal ('semua') menjadi eksistensial ('ada/beberapa ... tidak')."
            ),
            formulas = listOf(
                "Tabel Dasar: p = B ⇒ ¬p = S  |  p = S ⇒ ¬p = B",
                "Negasi Konjungsi: ¬(p ∧ q) ≡ ¬p ∨ ¬q",
                "Negasi Disjungsi: ¬(p ∨ q) ≡ ¬p ∧ ¬q"
            ),
            rules = listOf(
                "1. Menegasikan pernyataan bukan sekadar menambah kata 'tidak' di tempat sembarangan, melainkan membalik nilai kebenarannya secara logis.",
                "2. Negasi dari 'Semua siswa hadir' adalah 'Ada siswa yang tidak hadir' (bukan 'Semua siswa tidak hadir').",
                "3. Pada proposisi majemuk, gunakan Hukum De Morgan saat menegasikan konjungsi atau disjungsi."
            ),
            exampleCase = "Kasus Detektif: p = 'Semua kunci ruangan tersimpan di lemari'. Maka ¬p = 'Ada kunci ruangan yang tidak tersimpan di lemari'. Jika ditemukan 1 kunci di meja, maka p salah dan ¬p benar.",
            miniPracticeQuestion = "Tentukan negasi yang tepat dari pernyataan: 'Semua mahasiswa PGMI membawa modul logika.'",
            miniPracticeOptions = listOf(
                "Semua mahasiswa PGMI tidak membawa modul logika.",
                "Tidak ada mahasiswa PGMI yang membawa modul logika.",
                "Ada mahasiswa PGMI yang tidak membawa modul logika.",
                "Sebagian mahasiswa PGMI membawa modul logika."
            ),
            miniPracticeCorrectIndex = 2,
            miniPracticeExplanation = "Negasi kuantor universal 'Semua A adalah B' adalah kuantor eksistensial 'Ada A yang bukan B' atau 'Tidak semua A adalah B'."
        ),
        MaterialTopic(
            id = "konjungsi_disjungsi",
            order = 3,
            title = "Konjungsi (∧) & Disjungsi (∨)",
            symbolBadge = "p ∧ q | p ∨ q",
            definition = "Konjungsi (p ∧ q, 'p dan q') menggabungkan dua proposisi dan bernilai Benar hanya jika KEDUANYA bernilai Benar. Disjungsi inklusif (p ∨ q, 'p atau q') bernilai Benar jika MINIMAL SATU di antara p atau q bernilai Benar.",
            symbolsGuide = listOf(
                "p ∧ q" to "Konjungsi ('dan', 'tetapi', 'serta'). Benar hanya bila p=B dan q=B.",
                "p ∨ q" to "Disjungsi inklusif ('atau'). Salah hanya bila p=S dan q=S.",
                "p ⊕ q" to "Disjungsi eksklusif (XOR): benar jika salah satu benar, tetapi tidak keduanya."
            ),
            formulas = listOf(
                "Konjungsi: B ∧ B = B; selain itu S (B∧S=S, S∧B=S, S∧S=S).",
                "Disjungsi: S ∨ S = S; selain itu B (B∨B=B, B∨S=B, S∨B=B)."
            ),
            rules = listOf(
                "1. Dalam bahasa Indonesia, kata 'tetapi' dan 'meskipun' pada logika proposisional dipetakan sebagai konjungsi (∧).",
                "2. Disjungsi standar matematika bersifat inklusif (boleh keduanya benar).",
                "3. Evaluasi tanda kurung atau negasi (¬) lebih dahulu sebelum operator ∧ dan ∨."
            ),
            exampleCase = "Panel Lab: Sensor A (p) = B (gerbang tertutup) dan Sensor B (q) = S (lampu mati). Maka p ∧ q = S (alarm tetap terkunci), sedangkan p ∨ q = B (salah satu indikator aktif).",
            miniPracticeQuestion = "Jika p bernilai Benar (B) dan q bernilai Salah (S), bagaimanakah nilai kebenaran dari (¬p ∨ q) ∧ p?",
            miniPracticeOptions = listOf(
                "Benar (B)",
                "Salah (S)",
                "Tidak dapat ditentukan",
                "Benar hanya jika q diubah menjadi ¬q"
            ),
            miniPracticeCorrectIndex = 1,
            miniPracticeExplanation = "Karena p = B maka ¬p = S. Diketahui q = S, sehingga (¬p ∨ q) = (S ∨ S) = S. Lalu S ∧ B = S."
        ),
        MaterialTopic(
            id = "implikasi_biimplikasi",
            order = 4,
            title = "Implikasi (→) & Biimplikasi (↔)",
            symbolBadge = "p → q | p ↔ q",
            definition = "Implikasi (p → q, 'Jika p maka q') menyatakan hubungan kondisional dari anteseden (p) ke konsekuen (q). Implikasi HANYA bernilai Salah jika p Benar dan q Salah. Biimplikasi (p ↔ q, 'p jika dan hanya jika q') bernilai Benar apabila p dan q memiliki nilai kebenaran yang SAMA.",
            symbolsGuide = listOf(
                "p → q" to "Implikasi: 'jika p maka q', 'p mengakibatkan q', 'q jika p', 'p syarat cukup bagi q'.",
                "p ↔ q" to "Biimplikasi: 'p jika dan hanya jika q', 'p syarat perlu dan cukup bagi q'.",
                "q → p" to "Konvers dari p → q; ¬p → ¬q adalah Invers; ¬q → ¬p adalah Kontraposisi."
            ),
            formulas = listOf(
                "p → q ≡ ¬p ∨ q ≡ ¬q → ¬p (ekuivalen dengan kontraposisi)",
                "p ↔ q ≡ (p → q) ∧ (q → p)",
                "Negasi Implikasi: ¬(p → q) ≡ p ∧ ¬q"
            ),
            rules = listOf(
                "1. Implikasi hanya salah pada pola B → S = S. Jika anteseden p salah, maka p → q otomatis bernilai Benar (vacuously true).",
                "2. Kontraposisi (¬q → ¬p) selalu memiliki nilai kebenaran yang sama dengan implikasi asalnya (p → q).",
                "3. Biimplikasi bernilai Benar ketika (B ↔ B) atau (S ↔ S), dan Salah jika nilainya berbeda."
            ),
            exampleCase = "Jembatan Terkunci: 'Jika tuas emas ditarik (p), maka gerbang terbuka (q).' Aturan hanya dilanggar jika tuas emas ditarik (B) tetapi gerbang tidak terbuka (S).",
            miniPracticeQuestion = "Pernyataan manakah yang nilai kebenarannya selalu SAMA (ekuivalen) dengan 'Jika hujan turun, maka halaman sekolah basah'?",
            miniPracticeOptions = listOf(
                "Jika halaman sekolah basah, maka hujan turun.",
                "Jika hujan tidak turun, maka halaman sekolah tidak basah.",
                "Jika halaman sekolah tidak basah, maka hujan tidak turun.",
                "Hujan turun dan halaman sekolah tidak basah."
            ),
            miniPracticeCorrectIndex = 2,
            miniPracticeExplanation = "Suatu implikasi (p → q) selalu ekuivalen dengan kontraposisinya (¬q → ¬p): 'Jika halaman sekolah tidak basah, maka hujan tidak turun.'"
        ),
        MaterialTopic(
            id = "tabel_kebenaran",
            order = 5,
            title = "Tabel Kebenaran & Klasifikasi Hasil",
            symbolBadge = "Tautologi | Kontradiksi",
            definition = "Tabel kebenaran adalah metode sistematis untuk menentukan nilai kebenaran suatu proposisi majemuk pada seluruh kemungkinan kombinasi nilai kebenaran komponennya (sebanyak 2ⁿ baris untuk n variabel berbeda).",
            symbolsGuide = listOf(
                "2ⁿ baris" to "Untuk 2 variabel (p, q) terdapat 4 baris; untuk 3 variabel (p, q, r) terdapat 8 baris.",
                "Tautologi" to "Proposisi majemuk yang seluruh baris hasil akhirnya bernilai Benar (B).",
                "Kontradiksi" to "Proposisi majemuk yang seluruh baris hasil akhirnya bernilai Salah (S).",
                "Kontingensi" to "Proposisi majemuk yang hasil akhirnya memuat campuran Benar (B) dan Salah (S)."
            ),
            formulas = listOf(
                "Urutan Prioritas Operator: (1) Tanda kurung, (2) Negasi ¬, (3) Konjungsi ∧ / Disjungsi ∨, (4) Implikasi →, (5) Biimplikasi ↔.",
                "Contoh Tautologi: p ∨ ¬p  dan  ((p → q) ∧ p) → q",
                "Contoh Kontradiksi: p ∧ ¬p"
            ),
            rules = listOf(
                "1. Susun kolom variabel dasar secara teratur (mis. p: B,B,S,S dan q: B,S,B,S).",
                "2. Hitung sub-ekspresi dari bagian paling dalam menuju operator utama.",
                "3. Periksa kolom akhir untuk menyimpulkan apakah rumus termasuk tautologi, kontradiksi, atau kontingensi."
            ),
            exampleCase = "Ruang Kebenaran: Untuk menguji (p ∧ q) → p pada 4 kombinasi (B,B), (B,S), (S,B), (S,S), seluruh baris menghasilkan B, sehingga rumus ini merupakan Tautologi.",
            miniPracticeQuestion = "Jika suatu proposisi majemuk memiliki 3 variabel berbeda (p, q, r), berapa banyak baris kombinasi nilai kebenaran pada tabel kebenarannya?",
            miniPracticeOptions = listOf(
                "4 baris",
                "6 baris",
                "8 baris",
                "9 baris"
            ),
            miniPracticeCorrectIndex = 2,
            miniPracticeExplanation = "Banyaknya baris pada tabel kebenaran untuk n variabel proposisi adalah 2ⁿ. Untuk n = 3, maka 2³ = 8 baris."
        ),
        MaterialTopic(
            id = "ekuivalensi_hukum",
            order = 6,
            title = "Ekuivalensi & Hukum Logika",
            symbolBadge = "≡ | De Morgan",
            definition = "Dua proposisi majemuk P dan Q dikatakan ekuivalen secara logis (ditulis P ≡ Q) apabila keduanya memiliki nilai kebenaran yang identik di setiap baris tabel kebenarannya, atau P ↔ Q merupakan tautologi.",
            symbolsGuide = listOf(
                "P ≡ Q" to "P ekuivalen logis dengan Q.",
                "T / B" to "Konstanta Tautologi (selalu benar).",
                "F / S" to "Konstanta Kontradiksi (selalu salah)."
            ),
            formulas = listOf(
                "Hukum De Morgan: ¬(p ∧ q) ≡ ¬p ∨ ¬q  dan  ¬(p ∨ q) ≡ ¬p ∧ ¬q",
                "Hukum Identitas: p ∧ B ≡ p  dan  p ∨ S ≡ p",
                "Hukum Dominasi: p ∨ B ≡ B  dan  p ∧ S ≡ S",
                "Hukum Komutatif: p ∧ q ≡ q ∧ p  dan  p ∨ q ≡ q ∨ p",
                "Hukum Asosiatif: (p ∧ q) ∧ r ≡ p ∧ (q ∧ r)  dan  (p ∨ q) ∨ r ≡ p ∨ (q ∨ r)",
                "Hukum Distributif: p ∧ (q ∨ r) ≡ (p ∧ q) ∨ (p ∧ r)"
            ),
            rules = listOf(
                "1. Hukum De Morgan mendistribusikan negasi sekaligus membalik ∧ menjadi ∨ (dan sebaliknya).",
                "2. Hukum Identitas mempertahankan nilai p, sedangkan Hukum Dominasi langsung mengunci hasil menjadi B atau S.",
                "3. Hukum Ekuivalensi sangat berguna untuk menyederhanakan syarat rumit pada dokumen hukum atau algoritma."
            ),
            exampleCase = "Perpustakaan Terlupakan: Catatan berbunyi 'Tidak benar bahwa gerbang terkunci dan alarm berbunyi' → ¬(p ∧ q). Menurut De Morgan, bentuk yang sah adalah 'Gerbang tidak terkunci atau alarm tidak berbunyi' (¬p ∨ ¬q).",
            miniPracticeQuestion = "Berdasarkan Hukum Identitas dan Hukum Dominasi, penyederhanaan dari ekspresi (p ∧ B) ∨ S adalah...",
            miniPracticeOptions = listOf(
                "B (selalu Benar)",
                "S (selalu Salah)",
                "p",
                "¬p"
            ),
            miniPracticeCorrectIndex = 2,
            miniPracticeExplanation = "Menurut Hukum Identitas, p ∧ B ≡ p. Kemudian p ∨ S ≡ p juga berdasarkan Hukum Identitas untuk disjungsi."
        ),
        MaterialTopic(
            id = "inferensi",
            order = 7,
            title = "Aturan Inferensi (Penarikan Kesimpulan)",
            symbolBadge = "∴ | MP · MT · HS",
            definition = "Inferensi logis adalah proses menurunkan kesimpulan (konklusi) yang sah (valid) dari sekumpulan premis yang dianggap benar. Argumen valid menjamin bahwa jika seluruh premis benar, kesimpulannya tidak mungkin salah.",
            symbolsGuide = listOf(
                "∴" to "Dibaca: 'jadi' atau 'oleh karena itu' (penanda kesimpulan).",
                "MP" to "Modus Ponens: Premis p → q dan p, maka ∴ q.",
                "MT" to "Modus Tollens: Premis p → q dan ¬q, maka ∴ ¬p.",
                "HS" to "Silogisme Hipotetis: Premis p → q dan q → r, maka ∴ p → r."
            ),
            formulas = listOf(
                "Modus Ponens: [(p → q) ∧ p] → q",
                "Modus Tollens: [(p → q) ∧ ¬q] → ¬p",
                "Silogisme: [(p → q) ∧ (q → r)] → (p → r)",
                "Disjunctive Syllogism: [(p ∨ q) ∧ ¬p] → q"
            ),
            rules = listOf(
                "1. Waspadai kesesatan berpikir (fallacy): dari p → q dan q TIDAK sah menyimpulkan p (affirming the consequent).",
                "2. Dari p → q dan ¬p juga TIDAK sah menyimpulkan ¬q (denying the antecedent).",
                "3. Pada pembuktian berantai, hubungkan beberapa aturan inferensi langkah demi langkah."
            ),
            exampleCase = "Markas Detektif: Premis 1: Jika pelaku masuk lewat jendela (p), kaca pecah (q). Premis 2: Jika kaca pecah (q), alarm berbunyi (r). Premis 3: Alarm tidak berbunyi (¬r). Dengan Silogisme diperoleh p → r, lalu dengan Modus Tollens disimpulkan ¬p (pelaku tidak masuk lewat jendela).",
            miniPracticeQuestion = "Diketahui Premis 1: Jika praktikum dimulai (p), maka lampu lab menyala (q). Premis 2: Lampu lab tidak menyala (¬q). Kesimpulan yang sah adalah...",
            miniPracticeOptions = listOf(
                "Praktikum dimulai (p)",
                "Praktikum tidak dimulai (¬p)",
                "Lampu lab menyala (q)",
                "Tidak dapat ditarik kesimpulan"
            ),
            miniPracticeCorrectIndex = 1,
            miniPracticeExplanation = "Menggunakan aturan Modus Tollens: dari p → q dan ¬q, kesimpulan yang sah adalah ¬p ('Praktikum tidak dimulai')."
        ),
        MaterialTopic(
            id = "integrasi",
            order = 8,
            title = "Integrasi Penalaran Logis 6 Tahap",
            symbolBadge = "Σ | 6 Tahap Kritis",
            definition = "Pemecahan masalah logika matematika tingkat lanjut memadukan pengenalan proposisi, pemodelan simbolik, analisis nilai kebenaran, ekuivalensi, inferensi berantai, dan evaluasi reflektif terhadap solusi yang dihasilkan.",
            symbolsGuide = listOf(
                "Tahap 1-2" to "Identifikasi fakta & tetapkan variabel proposisi (p, q, r).",
                "Tahap 3-4" to "Terapkan operator logika & uji nilai kebenaran setiap premis.",
                "Tahap 5-6" to "Tarik kesimpulan deduktif & evaluasi kelayakan/konsistensi argumen."
            ),
            formulas = listOf(
                "Alur Lengkap: Fakta Kasus → Simbol Proposisi → Model Operator → Uji Kebenaran → Inferensi (∴) → Evaluasi Solusi."
            ),
            rules = listOf(
                "1. Pastikan setiap simbol (p, q, r) didefinisikan secara konsisten dari awal hingga akhir.",
                "2. Periksa ulang apakah kesimpulan benar-benar diturunkan dari premis, bukan asumsi pribadi.",
                "3. Dalam pembelajaran PGMI, jelaskan alasan langkah demi langkah agar peserta didik memahami proses berpikir logis."
            ),
            exampleCase = "Final Mystery: Untuk memulihkan The Logic Crystal, detektif wajib memetakan alibi tiga saksi ke simbol proposisi, menguji kontradiksi menggunakan hukum De Morgan & tabel kebenaran, lalu membuktikan pelaku dengan Modus Tollens serta menuliskan argumentasi tertulis.",
            miniPracticeQuestion = "Mengapa tahap 'Mengevaluasi Solusi' penting setelah menarik kesimpulan dalam investigasi logika?",
            miniPracticeOptions = listOf(
                "Agar bisa mengabaikan premis yang kurang sesuai dengan dugaan awal.",
                "Untuk memverifikasi tidak ada kontradiksi dengan seluruh fakta dan aturan inferensi yang digunakan sah.",
                "Supaya semua proposisi selalu berubah menjadi tautologi.",
                "Karena nilai kebenaran suatu proposisi dapat dipilih secara acak."
            ),
            miniPracticeCorrectIndex = 1,
            miniPracticeExplanation = "Evaluasi solusi memastikan konsistensi kesimpulan terhadap seluruh fakta kasus serta keabsahan langkah aturan logika yang diterapkan."
        )
    )
}

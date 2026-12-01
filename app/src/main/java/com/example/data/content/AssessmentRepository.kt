package com.example.data.content

import com.example.data.model.AssessmentQuestion
import com.example.data.model.LogicalIndicator

object AssessmentRepository {

    val pretestQuestions: List<AssessmentQuestion> = listOf(
        // 1 - IND-1 (Proposisi)
        AssessmentQuestion(
            id = 1,
            questionText = "Manakah di antara kalimat berikut yang merupakan proposisi bernilai Benar (B)?",
            options = listOf(
                "Tolong kerjakan latihan logika di halaman 12!",
                "Hasil kali dua bilangan ganjil selalu merupakan bilangan genap.",
                "Jumlah sudut dalam sebuah segitiga siku-siku adalah 180 derajat.",
                "Berapakah hasil dari 3p + 2 jika p = 4?"
            ),
            correctIndex = 2,
            explanation = "Kalimat 'Jumlah sudut dalam sebuah segitiga siku-siku adalah 180 derajat' adalah kalimat deklaratif yang pasti bernilai Benar. Kalimat perintah dan tanya bukan proposisi, sedangkan hasil kali dua bilangan ganjil adalah ganjil (Salah).",
            indicator = LogicalIndicator.IDENTIFY_PROBLEM,
            topicTag = "Proposisi"
        ),
        // 2 - IND-1 (Bukan Proposisi)
        AssessmentQuestion(
            id = 2,
            questionText = "Mengapa kalimat '2x - 5 = 11' dalam modul matematika MI belum digolongkan sebagai proposisi?",
            options = listOf(
                "Karena memuat tanda operasi pengurangan.",
                "Karena masih berupa kalimat terbuka yang kebenarannya bergantung pada nilai x.",
                "Karena angka 11 adalah bilangan prima.",
                "Karena kalimat tersebut berbentuk kalimat larangan."
            ),
            correctIndex = 1,
            explanation = "Kalimat terbuka mengandung peubah (x) yang belum diketahui nilainya sehingga belum dapat ditetapkan Benar atau Salah.",
            indicator = LogicalIndicator.IDENTIFY_PROBLEM,
            topicTag = "Proposisi"
        ),
        // 3 - IND-2 (Negasi Kuantor)
        AssessmentQuestion(
            id = 3,
            questionText = "Tentukan negasi yang paling tepat dari pernyataan berikut:\n'Semua siswa kelas V MI telah menghafal tabel perkalian.'",
            options = listOf(
                "Semua siswa kelas V MI belum menghafal tabel perkalian.",
                "Tidak ada siswa kelas V MI yang menghafal tabel perkalian.",
                "Ada siswa kelas V MI yang belum menghafal tabel perkalian.",
                "Sebagian besar siswa kelas V MI sudah menghafal tabel perkalian."
            ),
            correctIndex = 2,
            explanation = "Negasi pernyataan kuantor universal 'Semua A adalah B' adalah kuantor eksistensial 'Ada/Terdapat A yang bukan B'.",
            indicator = LogicalIndicator.ANALYZE_INFO,
            topicTag = "Negasi"
        ),
        // 4 - IND-3 (Negasi Majemuk)
        AssessmentQuestion(
            id = 4,
            questionText = "Jika proposisi p = Benar dan q = Salah, bagaimanakah nilai kebenaran dari ¬(p ∧ ¬q)?",
            options = listOf(
                "Benar (B), karena p ∧ ¬q bernilai Benar sehingga negasinya Salah.",
                "Salah (S), karena p = B dan ¬q = B sehingga p ∧ ¬q = B dan ¬(B) = S.",
                "Benar (B), karena q bernilai Salah.",
                "Salah (S), karena q bernilai Salah sehingga konjungsi selalu Salah."
            ),
            correctIndex = 1,
            explanation = "Karena q = S maka ¬q = B. Dengan p = B, diperoleh p ∧ ¬q = B ∧ B = B. Negasi dari B adalah Salah (S).",
            indicator = LogicalIndicator.APPLY_RULES,
            topicTag = "Negasi & Konjungsi"
        ),
        // 5 - IND-2 (Pemodelan Konjungsi/Disjungsi)
        AssessmentQuestion(
            id = 5,
            questionText = "Diketahui s = 'Siswa rajin membaca' dan t = 'Siswa aktif berdiskusi'. Kalimat 'Siswa rajin membaca, tetapi tidak aktif berdiskusi' dinyatakan dalam simbol logika sebagai...",
            options = listOf(
                "s ∨ ¬t",
                "s ∧ ¬t",
                "¬s ∧ t",
                "s → ¬t"
            ),
            correctIndex = 1,
            explanation = "Kata 'tetapi' menyatakan hubungan konjungsi (∧) antara pernyataan pertama (s) dan negasi pernyataan kedua (¬t).",
            indicator = LogicalIndicator.ANALYZE_INFO,
            topicTag = "Konjungsi"
        ),
        // 6 - IND-3 (Konjungsi & Disjungsi)
        AssessmentQuestion(
            id = 6,
            questionText = "Diketahui p = Salah, q = Benar, dan r = Salah. Ekspresi manakah di bawah ini yang bernilai BENAR (B)?",
            options = listOf(
                "(p ∨ r) ∧ q",
                "p ∧ (q ∨ ¬r)",
                "(¬p ∧ q) ∨ r",
                "¬q ∨ (p ∧ r)"
            ),
            correctIndex = 2,
            explanation = "Karena p = S maka ¬p = B. Pada opsi C: (¬p ∧ q) = (B ∧ B) = B, dan B ∨ S = B.",
            indicator = LogicalIndicator.APPLY_RULES,
            topicTag = "Konjungsi & Disjungsi"
        ),
        // 7 - IND-1 (Identifikasi Implikasi)
        AssessmentQuestion(
            id = 7,
            questionText = "Pada pernyataan 'Syarat perlu agar sebuah bangun disebut persegi adalah memiliki empat sisi sama panjang', jika p = 'Bangun itu persegi' dan q = 'Memiliki empat sisi sama panjang', maka bentuk implikasinya adalah...",
            options = listOf(
                "q → p",
                "p → q",
                "¬p → q",
                "¬q → p"
            ),
            correctIndex = 1,
            explanation = "'q adalah syarat perlu bagi p' berarti jika p terjadi maka q pasti terpenuhi, yaitu p → q.",
            indicator = LogicalIndicator.IDENTIFY_PROBLEM,
            topicTag = "Implikasi"
        ),
        // 8 - IND-3 (Nilai Implikasi)
        AssessmentQuestion(
            id = 8,
            questionText = "Suatu pernyataan implikasi 'Jika hari ini tanggal merah (p), maka sekolah libur (q)' hanya akan dinilai BERBOHONG (bernilai Salah) apabila...",
            options = listOf(
                "Hari ini bukan tanggal merah dan sekolah tetap libur.",
                "Hari ini bukan tanggal merah dan sekolah tidak libur.",
                "Hari ini tanggal merah dan sekolah tidak libur.",
                "Hari ini tanggal merah dan sekolah libur."
            ),
            correctIndex = 2,
            explanation = "Implikasi p → q bernilai Salah hanya ketika anteseden p = Benar dan konsekuen q = Salah.",
            indicator = LogicalIndicator.APPLY_RULES,
            topicTag = "Implikasi"
        ),
        // 9 - IND-2 (Biimplikasi)
        AssessmentQuestion(
            id = 9,
            questionText = "Tentukan nilai kebenaran dari biimplikasi: '8 adalah bilangan kubik jika dan hanya jika 9 adalah bilangan prima.'",
            options = listOf(
                "Benar (B), karena kedua pernyataan bernilai Benar.",
                "Salah (S), karena 8 = 2³ (Benar) tetapi 9 bukan bilangan prima (Salah).",
                "Benar (B), karena salah satu pernyataan bernilai Benar.",
                "Salah (S), karena kedua pernyataan bernilai Salah."
            ),
            correctIndex = 1,
            explanation = "'8 adalah bilangan kubik' bernilai B (2³ = 8), sedangkan '9 adalah bilangan prima' bernilai S (9 = 3×3). Karena nilainya berbeda (B ↔ S), biimplikasi bernilai Salah.",
            indicator = LogicalIndicator.ANALYZE_INFO,
            topicTag = "Biimplikasi"
        ),
        // 10 - IND-4 (Kontraposisi)
        AssessmentQuestion(
            id = 10,
            questionText = "Kalimat manakah yang merupakan kontraposisi (dan ekuivalen) dari implikasi 'Jika materi dipahami dengan baik, maka nilai ujian meningkat'?",
            options = listOf(
                "Jika nilai ujian meningkat, maka materi dipahami dengan baik.",
                "Jika materi tidak dipahami dengan baik, maka nilai ujian tidak meningkat.",
                "Jika nilai ujian tidak meningkat, maka materi tidak dipahami dengan baik.",
                "Materi dipahami dengan baik dan nilai ujian tidak meningkat."
            ),
            correctIndex = 2,
            explanation = "Kontraposisi dari p → q adalah ¬q → ¬p: 'Jika nilai ujian tidak meningkat, maka materi tidak dipahami dengan baik.'",
            indicator = LogicalIndicator.DRAW_CONCLUSION,
            topicTag = "Implikasi"
        ),
        // 11 - IND-2 (Tabel Kebenaran)
        AssessmentQuestion(
            id = 11,
            questionText = "Sebuah proposisi majemuk dibangun dari 4 variabel proposisi yang berbeda (p, q, r, s). Berapakah total baris kombinasi pada tabel kebenarannya?",
            options = listOf(
                "8 baris",
                "12 baris",
                "16 baris",
                "32 baris"
            ),
            correctIndex = 2,
            explanation = "Jumlah baris tabel kebenaran untuk n variabel adalah 2ⁿ. Untuk n = 4, maka 2⁴ = 16 baris.",
            indicator = LogicalIndicator.ANALYZE_INFO,
            topicTag = "Tabel Kebenaran"
        ),
        // 12 - IND-5 (Evaluasi Tabel Kebenaran)
        AssessmentQuestion(
            id = 12,
            questionText = "Perhatikan hasil kolom akhir suatu tabel kebenaran 2 variabel untuk rumus (p ∧ q) → (p ∨ q). Klasifikasi apakah rumus tersebut?",
            contextBlock = "Baris 1 (B,B): B→B = B\nBaris 2 (B,S): S→B = B\nBaris 3 (S,B): S→B = B\nBaris 4 (S,S): S→S = B",
            options = listOf(
                "Kontingensi",
                "Kontradiksi",
                "Tautologi",
                "Ekuivalensi parsial"
            ),
            correctIndex = 2,
            explanation = "Karena seluruh baris kolom akhir bernilai Benar (B), maka proposisi majemuk tersebut adalah Tautologi.",
            indicator = LogicalIndicator.EVALUATE_SOLUTION,
            topicTag = "Tabel Kebenaran"
        ),
        // 13 - IND-3 (Hukum De Morgan)
        AssessmentQuestion(
            id = 13,
            questionText = "Menurut Hukum De Morgan, bentuk penyederhanaan yang ekuivalen dengan ¬(p ∨ ¬q) adalah...",
            options = listOf(
                "¬p ∨ q",
                "¬p ∧ q",
                "p ∧ ¬q",
                "¬p ∧ ¬q"
            ),
            correctIndex = 1,
            explanation = "¬(p ∨ ¬q) ≡ ¬p ∧ ¬(¬q) ≡ ¬p ∧ q.",
            indicator = LogicalIndicator.APPLY_RULES,
            topicTag = "Ekuivalensi Logika"
        ),
        // 14 - IND-5 (Evaluasi Hukum Identitas/Dominasi)
        AssessmentQuestion(
            id = 14,
            questionText = "Seorang mahasiswa menyederhanakan ekspresi (p ∧ B) ∨ (q ∧ S) menjadi p ∨ q. Apakah langkah penyederhanaan tersebut benar?",
            options = listOf(
                "Benar, karena B dan S dapat langsung dihapus.",
                "Salah, karena q ∧ S menghasilkan S (Hukum Dominasi), sehingga hasil akhirnya adalah p ∨ S ≡ p.",
                "Salah, karena p ∧ B menghasilkan B.",
                "Benar, berdasarkan Hukum Asosiatif."
            ),
            correctIndex = 1,
            explanation = "p ∧ B ≡ p (Identitas), sedangkan q ∧ S ≡ S (Dominasi). Maka (p) ∨ (S) ≡ p (Identitas), bukan p ∨ q.",
            indicator = LogicalIndicator.EVALUATE_SOLUTION,
            topicTag = "Hukum Logika"
        ),
        // 15 - IND-4 (Modus Ponens)
        AssessmentQuestion(
            id = 15,
            questionText = "Diketahui premis:\nP1: Jika media pembelajaran menarik, maka siswa antusias.\nP2: Media pembelajaran menarik.\nKesimpulan yang sah adalah...",
            options = listOf(
                "Siswa tidak antusias.",
                "Siswa antusias.",
                "Jika siswa antusias, media menarik.",
                "Tidak dapat disimpulkan."
            ),
            correctIndex = 1,
            explanation = "Dengan Modus Ponens: dari p → q dan p, disimpulkan q ('Siswa antusias').",
            indicator = LogicalIndicator.DRAW_CONCLUSION,
            topicTag = "Inferensi"
        ),
        // 16 - IND-4 (Modus Tollens)
        AssessmentQuestion(
            id = 16,
            questionText = "Diketahui:\nP1: Jika praktikum IPA dibatalkan (p), maka alat peraga dikembalikan ke gudang (q).\nP2: Alat peraga tidak dikembalikan ke gudang (¬q).\nDengan Modus Tollens, kesimpulannya adalah...",
            options = listOf(
                "Praktikum IPA dibatalkan (p).",
                "Praktikum IPA tidak dibatalkan (¬p).",
                "Alat peraga hilang di gudang.",
                "Jika alat peraga dikembalikan, praktikum batal."
            ),
            correctIndex = 1,
            explanation = "Modus Tollens: (p → q) ∧ ¬q ∴ ¬p, yaitu praktikum IPA tidak dibatalkan.",
            indicator = LogicalIndicator.DRAW_CONCLUSION,
            topicTag = "Inferensi"
        ),
        // 17 - IND-4 (Silogisme)
        AssessmentQuestion(
            id = 17,
            questionText = "Perhatikan rangkaian premis:\nP1: Jika guru merancang rubrik jelas (a), penilaian berlangsung objektif (b).\nP2: Jika penilaian berlangsung objektif (b), kepercayaan siswa meningkat (c).\nP3: Kepercayaan siswa tidak meningkat (¬c).\nKesimpulan deduktif akhir yang sah adalah...",
            options = listOf(
                "Guru merancang rubrik jelas (a).",
                "Penilaian berlangsung objektif (b).",
                "Guru tidak merancang rubrik jelas (¬a).",
                "Tidak ada hubungan antara a dan c."
            ),
            correctIndex = 2,
            explanation = "Silogisme dari P1 & P2 menghasilkan a → c. Lalu dengan P3 (¬c) dan Modus Tollens disimpulkan ¬a.",
            indicator = LogicalIndicator.DRAW_CONCLUSION,
            topicTag = "Silogisme & MT"
        ),
        // 18 - IND-5 (Deteksi Fallacy)
        AssessmentQuestion(
            id = 18,
            questionText = "Perhatikan argumen berikut:\n'Jika jalanan banjir (p), lalu lintas macet (q). Hari ini lalu lintas macet (q). Jadi, pasti jalanan sedang banjir (p).'\nMengapa argumen tersebut TIDAK VALID?",
            options = listOf(
                "Karena menggunakan kata hubung implikasi.",
                "Karena melakukan kesesatan menegaskan konsekuen (affirming the consequent); macet bisa disebabkan hal lain.",
                "Karena lalu lintas tidak bisa dimodelkan sebagai proposisi.",
                "Karena melanggar Hukum Komutatif."
            ),
            correctIndex = 1,
            explanation = "Dari p → q dan q tidak sah menyimpulkan p. Aturan yang sah jika diketahui ¬q (Modus Tollens) atau p (Modus Ponens).",
            indicator = LogicalIndicator.EVALUATE_SOLUTION,
            topicTag = "Evaluasi Argumen"
        ),
        // 19 - IND-1 (Identifikasi Pemecahan Masalah)
        AssessmentQuestion(
            id = 19,
            questionText = "Dalam soal cerita investigasi: 'Perpustakaan buka jika dan hanya jika petugas hadir (b ↔ h). Hari ini petugas tidak hadir (¬h).' Langkah identifikasi pertama yang tepat untuk mengecek status perpustakaan adalah...",
            options = listOf(
                "Mengabaikan tanda biimplikasi karena petugas tidak hadir.",
                "Memetakan hubungan b ↔ h dengan fakta ¬h = Benar (h = Salah) untuk menguji konsistensi nilai b.",
                "Menganggap perpustakaan pasti tetap buka.",
                "Mengubah biimplikasi menjadi disjungsi b ∨ h."
            ),
            correctIndex = 1,
            explanation = "Memetakan simbol b ↔ h dan fakta h = S membantu menyimpulkan bahwa agar biimplikasi bernilai B, b juga harus bernilai S (perpustakaan tutup).",
            indicator = LogicalIndicator.IDENTIFY_PROBLEM,
            topicTag = "Integrasi Masalah"
        ),
        // 20 - IND-5 (Evaluasi Solusi Terpadu)
        AssessmentQuestion(
            id = 20,
            questionText = "Diketahui tiga fakta konsisten: (1) p ∨ q = B, (2) p → r = B, (3) r = S. Jika seorang mahasiswa menyimpulkan q = S, bagaimanakah hasil evaluasi Anda?",
            options = listOf(
                "Tepat, karena r = S langsung memaksa q = S.",
                "Keliru; karena r = S dan p → r = B memaksa p = S (Modus Tollens), sehingga agar p ∨ q = B haruslah q = B.",
                "Tepat, karena disjungsi tidak bergantung pada p.",
                "Tidak dapat dievaluasi karena kurang variabel s."
            ),
            correctIndex = 1,
            explanation = "Dari p → r (B) dan r = S diperoleh p = S (MT). Agar p ∨ q bernilai B dengan p = S, maka wajib q = B. Jadi kesimpulan q = S keliru.",
            indicator = LogicalIndicator.EVALUATE_SOLUTION,
            topicTag = "Integrasi & Evaluasi"
        )
    )

    val posttestQuestions: List<AssessmentQuestion> = listOf(
        // 101 - IND-1 (Proposisi)
        AssessmentQuestion(
            id = 101,
            questionText = "Manakah di antara kalimat berikut yang BUKAN merupakan proposisi dalam Logika Matematika?",
            options = listOf(
                "Bilangan 21 habis dibagi oleh 7.",
                "Setiap persegi adalah belah ketupat.",
                "Semoga seluruh mahasiswa PGMI lulus dengan nilai memuaskan!",
                "15 lebih kecil daripada 10."
            ),
            correctIndex = 2,
            explanation = "Kalimat harapan/doa ('Semoga...') bukan kalimat deklaratif sehingga tidak memiliki nilai kebenaran Benar atau Salah.",
            indicator = LogicalIndicator.IDENTIFY_PROBLEM,
            topicTag = "Proposisi"
        ),
        // 102 - IND-1 (Proposisi Sederhana vs Majemuk)
        AssessmentQuestion(
            id = 102,
            questionText = "Dari daftar pernyataan berikut, manakah yang termasuk PROPOSISI MAJEMUK?",
            options = listOf(
                "Indonesia terletak di garis khatulistiwa.",
                "Sebuah kubus memiliki enam bidang sisi berbentuk persegi.",
                "Mahasiswa PGMI menyusun RPP dan menyiapkan alat peraga.",
                "Hasil dari 12² adalah 144."
            ),
            correctIndex = 2,
            explanation = "Kalimat 'Mahasiswa PGMI menyusun RPP dan menyiapkan alat peraga' menggabungkan dua proposisi dengan operator konjungsi ('dan').",
            indicator = LogicalIndicator.IDENTIFY_PROBLEM,
            topicTag = "Proposisi Majemuk"
        ),
        // 103 - IND-2 (Negasi Kuantor Eksistensial)
        AssessmentQuestion(
            id = 103,
            questionText = "Tentukan negasi dari pernyataan: 'Tidak ada bilangan prima yang lebih besar dari 100 dan genap.' (atau dalam bentuk setara: 'Semua bilangan genap lebih dari 100 bukan bilangan prima.')",
            options = listOf(
                "Ada bilangan genap lebih dari 100 yang merupakan bilangan prima.",
                "Semua bilangan genap lebih dari 100 adalah bilangan prima.",
                "Tidak ada bilangan prima yang genap.",
                "Beberapa bilangan ganjil bukan bilangan prima."
            ),
            correctIndex = 0,
            explanation = "Negasi dari 'Semua X bukan Y' adalah 'Ada X yang merupakan Y'. Jadi negasinya: 'Ada bilangan genap lebih dari 100 yang merupakan bilangan prima.'",
            indicator = LogicalIndicator.ANALYZE_INFO,
            topicTag = "Negasi Kuantor"
        ),
        // 104 - IND-3 (Negasi Ganda & Majemuk)
        AssessmentQuestion(
            id = 104,
            questionText = "Diketahui a = Salah dan b = Benar. Berapakah nilai kebenaran dari ekspresi ¬(¬a ∨ b)?",
            options = listOf(
                "Benar (B)",
                "Salah (S)",
                "Bergantung pada nilai c",
                "Tidak terdefinisi"
            ),
            correctIndex = 1,
            explanation = "Karena a = S maka ¬a = B. Lalu (¬a ∨ b) = (B ∨ B) = B. Terakhir ¬(B) = Salah (S).",
            indicator = LogicalIndicator.APPLY_RULES,
            topicTag = "Negasi Majemuk"
        ),
        // 105 - IND-2 (Pemodelan Bahasa ke Simbol)
        AssessmentQuestion(
            id = 105,
            questionText = "Misalkan k = 'Komputer terhubung jaringan' dan d = 'Data tersimpan otomatis'. Terjemahan simbolik dari 'Komputer tidak terhubung jaringan atau data tersimpan otomatis' adalah...",
            options = listOf(
                "¬(k ∨ d)",
                "¬k ∧ d",
                "¬k ∨ d",
                "k → d"
            ),
            correctIndex = 2,
            explanation = "'Komputer tidak terhubung jaringan' = ¬k, dihubungkan dengan kata 'atau' (∨) ke 'data tersimpan otomatis' (d), menjadi ¬k ∨ d.",
            indicator = LogicalIndicator.ANALYZE_INFO,
            topicTag = "Disjungsi"
        ),
        // 106 - IND-3 (Kombinasi Operator)
        AssessmentQuestion(
            id = 106,
            questionText = "Jika x = Benar, y = Benar, dan z = Salah, tentukan nilai kebenaran dari (x ∧ z) ∨ (y ∧ ¬z)!",
            options = listOf(
                "Salah (S), karena x ∧ z bernilai Salah.",
                "Benar (B), karena (y ∧ ¬z) = (B ∧ B) = B sehingga S ∨ B = B.",
                "Salah (S), karena z bernilai Salah.",
                "Benar (B), karena x ∧ z bernilai Benar."
            ),
            correctIndex = 1,
            explanation = "x ∧ z = B ∧ S = S. Sedangkan ¬z = B sehingga y ∧ ¬z = B ∧ B = B. Gabungan disjungsi: S ∨ B = Benar (B).",
            indicator = LogicalIndicator.APPLY_RULES,
            topicTag = "Kombinasi Operator"
        ),
        // 107 - IND-1 (Identifikasi Anteseden & Konsekuen)
        AssessmentQuestion(
            id = 107,
            questionText = "Dalam kalimat 'Lampu ruangan padam jika sekring utama putus', apabila p = 'Sekring utama putus' dan q = 'Lampu ruangan padam', manakah pemodelan implikasi yang benar?",
            options = listOf(
                "q → p",
                "p → q",
                "p ↔ ¬q",
                "¬p → q"
            ),
            correctIndex = 1,
            explanation = "Bentuk 'q jika p' bermakna 'jika p maka q', sehingga antesedennya adalah p ('Sekring utama putus') dan konsekuennya q: p → q.",
            indicator = LogicalIndicator.IDENTIFY_PROBLEM,
            topicTag = "Implikasi"
        ),
        // 108 - IND-3 (Negasi Implikasi)
        AssessmentQuestion(
            id = 108,
            questionText = "Apakah ingkaran (negasi) yang sah dari pernyataan implikasi: 'Jika siswa aktif bertanya, maka suasana kelas hidup'?",
            options = listOf(
                "Jika siswa tidak aktif bertanya, maka suasana kelas tidak hidup.",
                "Siswa tidak aktif bertanya atau suasana kelas hidup.",
                "Siswa aktif bertanya dan suasana kelas tidak hidup.",
                "Jika suasana kelas tidak hidup, maka siswa tidak aktif bertanya."
            ),
            correctIndex = 2,
            explanation = "Ingkaran dari implikasi ¬(p → q) ekuivalen dengan p ∧ ¬q: 'Siswa aktif bertanya DAN suasana kelas tidak hidup.'",
            indicator = LogicalIndicator.APPLY_RULES,
            topicTag = "Negasi Implikasi"
        ),
        // 109 - IND-2 (Biimplikasi)
        AssessmentQuestion(
            id = 109,
            questionText = "Diketahui biimplikasi (p ↔ ¬q) bernilai BENAR. Apabila p diketahui bernilai Benar (B), maka nilai kebenaran q wajib bernilai...",
            options = listOf(
                "Benar (B)",
                "Salah (S)",
                "Bisa Benar maupun Salah",
                "Tidak dapat ditentukan"
            ),
            correctIndex = 1,
            explanation = "Agar (p ↔ ¬q) bernilai B ketika p = B, maka ¬q harus bernilai B. Oleh karena itu q wajib bernilai Salah (S).",
            indicator = LogicalIndicator.ANALYZE_INFO,
            topicTag = "Biimplikasi"
        ),
        // 110 - IND-4 (Invers, Konvers, Kontraposisi)
        AssessmentQuestion(
            id = 110,
            questionText = "Diketahui pernyataan: 'Jika suatu bilangan habis dibagi 4, maka bilangan tersebut habis dibagi 2.' Pernyataan manakah yang dijamin selalu bernilai sama dengannya?",
            options = listOf(
                "Jika suatu bilangan habis dibagi 2, maka bilangan tersebut habis dibagi 4.",
                "Jika suatu bilangan tidak habis dibagi 4, maka bilangan tersebut tidak habis dibagi 2.",
                "Jika suatu bilangan tidak habis dibagi 2, maka bilangan tersebut tidak habis dibagi 4.",
                "Suatu bilangan habis dibagi 4 dan tidak habis dibagi 2."
            ),
            correctIndex = 2,
            explanation = "Kontraposisi (¬q → ¬p) selalu ekuivalen dengan implikasi asal (p → q), sedangkan konvers dan inversnya belum tentu benar (contoh angka 6).",
            indicator = LogicalIndicator.DRAW_CONCLUSION,
            topicTag = "Kontraposisi"
        ),
        // 111 - IND-2 (Analisis Tabel Kebenaran)
        AssessmentQuestion(
            id = 111,
            questionText = "Pada tabel kebenaran untuk ekspresi (p → q) ∧ (q → p), pada kondisi manakah ekspresi tersebut bernilai SALAH (S)?",
            options = listOf(
                "Ketika p = B dan q = B",
                "Ketika p = S dan q = S",
                "Ketika nilai p dan q berbeda (salah satu B dan lainnya S)",
                "Tidak pernah bernilai Salah karena merupakan tautologi"
            ),
            correctIndex = 2,
            explanation = "(p → q) ∧ (q → p) ekuivalen dengan biimplikasi p ↔ q, yang bernilai Salah setiap kali nilai p dan q berbeda.",
            indicator = LogicalIndicator.ANALYZE_INFO,
            topicTag = "Tabel Kebenaran"
        ),
        // 112 - IND-5 (Evaluasi Kontradiksi vs Kontingensi)
        AssessmentQuestion(
            id = 112,
            questionText = "Periksa rumus majemuk: (p ∧ ¬p) ∧ (q ∨ ¬q). Tanpa membuat tabel lengkap pun, apakah sifat rumus ini?",
            options = listOf(
                "Tautologi, karena (q ∨ ¬q) selalu benar.",
                "Kontradiksi, karena (p ∧ ¬p) selalu Salah dan S ∧ B = S (Hukum Dominasi).",
                "Kontingensi, karena nilai akhirnya bergantung pada q.",
                "Ekuivalen dengan p ∨ q."
            ),
            correctIndex = 1,
            explanation = "p ∧ ¬p selalu bernilai Salah (S), sementara q ∨ ¬q selalu Benar (B). Menurut Hukum Dominasi, S ∧ B = S di setiap baris sehingga rumus adalah Kontradiksi.",
            indicator = LogicalIndicator.EVALUATE_SOLUTION,
            topicTag = "Tabel Kebenaran"
        ),
        // 113 - IND-3 (Hukum De Morgan)
        AssessmentQuestion(
            id = 113,
            questionText = "Terapkan Hukum De Morgan untuk menyederhanakan ekspresi ¬(¬p ∧ q)!",
            options = listOf(
                "p ∧ ¬q",
                "p ∨ ¬q",
                "¬p ∨ ¬q",
                "p ∨ q"
            ),
            correctIndex = 1,
            explanation = "¬(¬p ∧ q) ≡ ¬(¬p) ∨ ¬q ≡ p ∨ ¬q.",
            indicator = LogicalIndicator.APPLY_RULES,
            topicTag = "De Morgan"
        ),
        // 114 - IND-5 (Evaluasi Hukum Distributif & Identitas)
        AssessmentQuestion(
            id = 114,
            questionText = "Dalam sebuah pembuktian aljabar proposisi, tertulis langkah:\np ∨ (¬p ∧ q) ≡ (p ∨ ¬p) ∧ (p ∨ q) ≡ B ∧ (p ∨ q) ≡ p ∨ q.\nHukum apa saja yang digunakan secara berurutan?",
            options = listOf(
                "Komutatif → Dominasi → De Morgan",
                "Distributif → Hukum Komplemen/Tautologi → Identitas",
                "Asosiatif → Negasi Ganda → Dominasi",
                "De Morgan → Distributif → Kontradiksi"
            ),
            correctIndex = 1,
            explanation = "Langkah 1 memecah ∨ terhadap ∧ (Distributif), langkah 2 mengganti p ∨ ¬p menjadi B (Hukum Komplemen/Negasi), dan langkah 3 B ∧ X ≡ X (Hukum Identitas).",
            indicator = LogicalIndicator.EVALUATE_SOLUTION,
            topicTag = "Hukum Ekuivalensi"
        ),
        // 115 - IND-4 (Modus Ponens)
        AssessmentQuestion(
            id = 115,
            questionText = "Diketahui:\nP1: Jika perangkat lunak diperbarui (p), bug keamanan tertambal (q).\nP2: Perangkat lunak diperbarui (p).\nKesimpulan sah menurut Modus Ponens adalah...",
            options = listOf(
                "Bug keamanan tertambal (q).",
                "Bug keamanan tidak tertambal (¬q).",
                "Perangkat lunak belum diperbarui (¬p).",
                "Jika bug tertambal, perangkat lunak diperbarui."
            ),
            correctIndex = 0,
            explanation = "Modus Ponens menyatakan dari p → q dan p, kesimpulan deduktif yang sah adalah q.",
            indicator = LogicalIndicator.DRAW_CONCLUSION,
            topicTag = "Modus Ponens"
        ),
        // 116 - IND-4 (Modus Tollens)
        AssessmentQuestion(
            id = 116,
            questionText = "Premis 1: Jika bel istirahat berbunyi (p), seluruh siswa keluar kelas (q).\nPremis 2: Tidak seluruh siswa keluar kelas (¬q).\nKesimpulan yang tepat adalah...",
            options = listOf(
                "Bel istirahat berbunyi (p).",
                "Bel istirahat tidak berbunyi (¬p).",
                "Siswa keluar kelas sebelum bel.",
                "Premis tidak cukup untuk menyimpulkan apa pun."
            ),
            correctIndex = 1,
            explanation = "Dengan Modus Tollens: (p → q) ∧ ¬q ∴ ¬p ('Bel istirahat tidak berbunyi').",
            indicator = LogicalIndicator.DRAW_CONCLUSION,
            topicTag = "Modus Tollens"
        ),
        // 117 - IND-4 (Silogisme + Disjunctive Syllogism)
        AssessmentQuestion(
            id = 117,
            questionText = "Diketahui 3 premis:\nP1: Jika cuaca cerah (c), pengamatan lapangan dilaksanakan (l).\nP2: Jika pengamatan lapangan dilaksanakan (l), siswa membawa kompas (k).\nP3: Siswa tidak membawa kompas (¬k).\nApakah kesimpulan akhir yang sah?",
            options = listOf(
                "Cuaca cerah (c).",
                "Pengamatan lapangan dilaksanakan (l).",
                "Cuaca tidak cerah (¬c).",
                "Siswa lupa membawa alat tulis."
            ),
            correctIndex = 2,
            explanation = "Silogisme P1 & P2 memberi c → k. Bersama P3 (¬k), Modus Tollens menurunkan ¬c ('Cuaca tidak cerah').",
            indicator = LogicalIndicator.DRAW_CONCLUSION,
            topicTag = "Inferensi Berantai"
        ),
        // 118 - IND-5 (Evaluasi Argumen Tidak Sah)
        AssessmentQuestion(
            id = 118,
            questionText = "Perhatikan argumen: 'Jika Rani belajar hingga larut (p), Rani mengantuk di kelas (q). Rani tidak belajar hingga larut (¬p). Jadi, Rani tidak mengantuk di kelas (¬q).' Evaluasi yang benar terhadap argumen ini adalah...",
            options = listOf(
                "Valid, menggunakan aturan Modus Tollens.",
                "Valid, menggunakan aturan Silogisme.",
                "Tidak valid (denying the antecedent), karena Rani tetap bisa mengantuk karena sebab lain meski ¬p.",
                "Valid, karena nilai p dan q selalu berbanding lurus."
            ),
            correctIndex = 2,
            explanation = "Menyimpulkan ¬q dari p → q dan ¬p merupakan kesesatan denying the antecedent. Implikasi p → q bernilai Benar bahkan ketika p = S dan q = B.",
            indicator = LogicalIndicator.EVALUATE_SOLUTION,
            topicTag = "Evaluasi Argumen"
        ),
        // 119 - IND-1 (Identifikasi Masalah Kompleks)
        AssessmentQuestion(
            id = 119,
            questionText = "Dalam seleksi lomba olimpiade: 'Peserta lolos ke final jika mendapat nilai ≥ 85 (m) ATAU memenangkan babak esai (e).' Diketahui Andi tidak memenangkan babak esai (¬e), tetapi ia lolos ke final. Fakta logis apa yang harus diidentifikasi?",
            options = listOf(
                "Andi pasti mendapat nilai ≥ 85 (m = Benar).",
                "Andi tidak mendapat nilai ≥ 85 (m = Salah).",
                "Syarat disjungsi berubah menjadi konjungsi.",
                "Andi lolos tanpa memenuhi satu pun syarat."
            ),
            correctIndex = 0,
            explanation = "Karena syarat lolos adalah (m ∨ e) = B dan diketahui e = S (¬e), maka dengan Disjunctive Syllogism wajiblah m = B (nilai ≥ 85).",
            indicator = LogicalIndicator.IDENTIFY_PROBLEM,
            topicTag = "Integrasi Masalah"
        ),
        // 120 - IND-5 (Evaluasi Kasus Saksi)
        AssessmentQuestion(
            id = 120,
            questionText = "Dua catatan arsip: Catatan 1 menyatakan 'Jika berkas dipindahkan (p), segel arsip rusak (q).' Catatan 2 menyatakan 'Berkas dipindahkan dan segel arsip utuh (p ∧ ¬q).' Jika Catatan 2 terbukti benar, apa evaluasi Anda terhadap Catatan 1?",
            options = listOf(
                "Catatan 1 tetap Benar.",
                "Catatan 1 terbukti Salah, karena p ∧ ¬q adalah negasi tepat dari implikasi p → q.",
                "Kedua catatan saling menguatkan.",
                "Catatan 2 merupakan kontraposisi dari Catatan 1."
            ),
            correctIndex = 1,
            explanation = "Karena ¬(p → q) ≡ p ∧ ¬q, kebenaran Catatan 2 (p = B, q = S) membuktikan bahwa implikasi Catatan 1 bernilai Salah.",
            indicator = LogicalIndicator.EVALUATE_SOLUTION,
            topicTag = "Integrasi & Evaluasi"
        )
    )
}

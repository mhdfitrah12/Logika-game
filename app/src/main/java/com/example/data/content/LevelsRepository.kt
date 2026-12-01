package com.example.data.content

import com.example.data.model.ChallengeStep
import com.example.data.model.CharacterDialog
import com.example.data.model.EvidenceItem
import com.example.data.model.HotspotIconType
import com.example.data.model.LevelDefinition
import com.example.data.model.LogicalIndicator
import com.example.data.model.RoomHotspot

object LevelsRepository {
    val levels: List<LevelDefinition> = listOf(
        // LEVEL 1: THE ABANDONED ACADEMY
        LevelDefinition(
            id = 1,
            codeName = "KASUS 01",
            title = "The Abandoned Academy",
            subtitle = "Proposisi & Nilai Kebenaran",
            topicTag = "Proposisi, Bukan Proposisi, Sederhana & Majemuk",
            storyIntro = "Hujan gerimis membasahi gerbang Logic Academy yang terbengkalai sejak The Logic Crystal lenyap. Di aula utama, lembaran arsip dosen berserakan dengan kode segel yang hanya merespons pernyataan logika yang valid.",
            missionGoal = "Periksa 3 titik bukti di aula, dengarkan kesaksian Penjaga Arsip, lalu klasifikasikan pernyataan rahasia dan tentukan nilai kebenarannya untuk membuka brankas aula.",
            mentorDialog = CharacterDialog(
                characterName = "Pak Arsyad",
                role = "Penjaga Arsip Logic Academy",
                portraitId = "archivist",
                quote = "Selamat datang, Detektif! Sebelum The Logic Crystal hilang, Dekan memecah catatan keamanan menjadi dua: kalimat bermakna logis (proposisi) dan kalimat pengecoh berupa perintah atau pertanyaan.",
                clueSummary = "Hanya kalimat deklaratif yang pasti bernilai Benar (B) atau Salah (S) yang boleh dimasukkan ke kunci arsip.",
                formulaTip = "Tips: Periksa apakah kalimat mengandung kata tanya, seru/perintah, atau variabel terbuka (misal x + 2 = 5). Jika ya, itu BUKAN proposisi."
            ),
            hotspots = listOf(
                RoomHotspot(
                    id = "l1_h1",
                    title = "Meja Arsip Retak",
                    relX = 0.24f,
                    relY = 0.63f,
                    iconType = HotspotIconType.DOCUMENT,
                    discoveryText = "Anda menemukan Memo Segel #1: '17 adalah bilangan prima' tertera di pojok kertas, sedangkan kalimat 'Siapa yang memadamkan lampu?' dicoret merah.",
                    evidenceId = "ev_l1_1"
                ),
                RoomHotspot(
                    id = "l1_h2",
                    title = "Papan Tulis Berdebu",
                    relX = 0.68f,
                    relY = 0.36f,
                    iconType = HotspotIconType.ARCHIVE,
                    discoveryText = "Di papan tulis tertulis perbandingan: kalimat tunggal vs kalimat yang dihubungkan kata 'dan' serta 'jika... maka...'.",
                    evidenceId = "ev_l1_2"
                ),
                RoomHotspot(
                    id = "l1_h3",
                    title = "Brankas Segel Aula",
                    relX = 0.48f,
                    relY = 0.54f,
                    iconType = HotspotIconType.LOCK,
                    discoveryText = "Panel brankas meminta verifikasi nilai kebenaran dari dua proposisi matematika dasar sebelum engselnya terbuka.",
                    evidenceId = "ev_l1_3"
                )
            ),
            evidenceList = listOf(
                EvidenceItem(
                    id = "ev_l1_1",
                    levelId = 1,
                    title = "Memo Segel #1",
                    category = "Dokumen Aula",
                    summary = "Catatan berisi campuran kalimat berita, perintah, dan persamaan terbuka.",
                    logicClue = "Kalimat tanya & perintah bukan proposisi; kalimat terbuka 'x - 4 = 9' belum memiliki nilai kebenaran pasti.",
                    symbolTag = "p ∈ {B, S}"
                ),
                EvidenceItem(
                    id = "ev_l1_2",
                    levelId = 1,
                    title = "Skema Papan Tulis",
                    category = "Catatan Akademik",
                    summary = "Membedakan proposisi sederhana (1 pernyataan tunggal) dan proposisi majemuk (menggunakan kata hubung logika).",
                    logicClue = "Kata hubung seperti 'dan', 'atau', 'jika... maka...' menandai proposisi majemuk.",
                    symbolTag = "Atomik vs Majemuk"
                ),
                EvidenceItem(
                    id = "ev_l1_3",
                    levelId = 1,
                    title = "Kode Angka Brankas",
                    category = "Artefak Kunci",
                    summary = "Terdapat dua klausa kunci: '2 adalah satu-satunya bilangan prima genap' dan '5 × 4 = 25'.",
                    logicClue = "Uji masing-masing fakta secara objektif untuk menentukan kombinasi B dan S.",
                    symbolTag = "Uji Fakta"
                )
            ),
            steps = listOf(
                ChallengeStep.CategoryMatching(
                    id = "l1_s1",
                    title = "Tahap 1: Pemilahan Memo Rahasia",
                    gameplayModeLabel = "Evidence Matching",
                    instruction = "Kelompokkan keempat kalimat dari Memo Segel #1 ke kategori yang tepat (ketuk kartu pernyataan lalu ketuk kategorinya).",
                    categories = listOf("Proposisi", "Bukan Proposisi"),
                    items = listOf(
                        "29 adalah bilangan prima.",
                        "Tutup jendela aula sekarang juga!",
                        "x + 7 = 15 (nilai x belum diketahui).",
                        "Semua persegi panjang memiliki empat sudut siku-siku."
                    ),
                    correctCategoryIndexPerItem = listOf(0, 1, 1, 0),
                    indicator = LogicalIndicator.IDENTIFY_PROBLEM,
                    hint = "Ingat temuan Memo Segel #1: kalimat perintah dan kalimat terbuka yang masih memuat variabel x tidak dapat ditentukan Benar/Salah-nya.",
                    explanation = "'29 adalah bilangan prima' (B) dan 'Semua persegi panjang memiliki empat sudut siku-siku' (B) adalah kalimat deklaratif bernilai pasti, sehingga termasuk proposisi. Kalimat perintah dan 'x + 7 = 15' bukan proposisi."
                ),
                ChallengeStep.MultipleChoice(
                    id = "l1_s2",
                    title = "Tahap 2: Struktur Proposisi Majemuk",
                    gameplayModeLabel = "Investigation Quiz",
                    instruction = "Berdasarkan Skema Papan Tulis, manakah pernyataan berikut yang merupakan PROPOSI SEDERHANA (atomik)?",
                    scenarioBox = "Arsip mencatat 4 petunjuk ruang:\nA. Gerbang terkunci dan lampu aula padam.\nB. Jika alarm berbunyi, maka satpam datang.\nC. Jumlah bilangan prima antara 1 dan 10 adalah 17.\nD. Mahasiswa PGMI mempelajari aljabar atau logika matematika.",
                    options = listOf(
                        "A — Gerbang terkunci dan lampu aula padam.",
                        "B — Jika alarm berbunyi, maka satpam datang.",
                        "C — Jumlah bilangan prima antara 1 dan 10 adalah 17.",
                        "D — Mahasiswa PGMI mempelajari aljabar atau logika matematika."
                    ),
                    correctIndex = 2,
                    indicator = LogicalIndicator.ANALYZE_INFO,
                    hint = "Perhatikan kata hubung logika ('dan', 'atau', 'jika... maka...') pada setiap opsi. Proposisi sederhana tidak memuat operator penghubung antarklausa.",
                    explanation = "Opsi C hanya terdiri atas satu kalimat deklaratif tunggal tanpa perangkai logika (2 + 3 + 5 + 7 = 17, bernilai Benar). Opsi A (dan), B (jika-maka), serta D (atau) merupakan proposisi majemuk."
                ),
                ChallengeStep.MultipleChoice(
                    id = "l1_s3",
                    title = "Tahap 3: Verifikasi Segel Brankas",
                    gameplayModeLabel = "Logic Escape Lock",
                    instruction = "Brankas menuntut pasangan nilai kebenaran berturut-turut untuk proposisi p dan q agar segel terbuka.",
                    scenarioBox = "p : '2 adalah bilangan prima yang genap.'\nq : 'Semua kelipatan 3 merupakan bilangan ganjil.'\nr : 'Ibu kota Provinsi Jawa Timur adalah Surabaya.'",
                    options = listOf(
                        "p = Benar, q = Benar, r = Benar",
                        "p = Benar, q = Salah, r = Benar",
                        "p = Salah, q = Salah, r = Benar",
                        "p = Salah, q = Benar, r = Salah"
                    ),
                    correctIndex = 1,
                    indicator = LogicalIndicator.EVALUATE_SOLUTION,
                    hint = "Cek contoh penyangkal pada q: angka 6 dan 12 adalah kelipatan 3, apakah keduanya ganjil?",
                    explanation = "p bernilai Benar (2 memang bilangan prima genap). q bernilai Salah karena 6 adalah kelipatan 3 yang genap. r bernilai Benar. Jadi kombinasinya adalah (Benar, Salah, Benar)."
                )
            ),
            rewardTitle = "Lencana Pemilah Fakta",
            rewardXp = 120
        ),

        // LEVEL 2: THE SILENT ROOM
        LevelDefinition(
            id = 2,
            codeName = "KASUS 02",
            title = "The Silent Room",
            subtitle = "Negasi Proposisi & Ingkaran Bertingkat",
            topicTag = "Negasi (¬), Negasi Kuantor, Negasi Majemuk",
            storyIntro = "Di balik brankas aula tersembunyi Ruang Senyap. Seluruh pesan di dinding ruangan ini ditulis terbalik oleh sang penyusup: setiap petunjuk benar justru disamarkan melalui ingkaran berlapis.",
            missionGoal = "Kumpulkan bukti cermin sandi dan memo ruangan, lalu susun negasi yang akurat untuk mematahkan pengunci kata sandi.",
            mentorDialog = CharacterDialog(
                characterName = "Ibu Naila",
                role = "Dosen Pembimbing Logika PGMI",
                portraitId = "mentor",
                quote = "Hati-hati di Ruang Senyap, Detektif. Banyak peneliti terjebak mengira negasi dari 'Semua saksi jujur' adalah 'Semua saksi berbohong'. Padahal dalam logika, cukup satu saksi tidak jujur untuk mematahkan klaim 'semua'!",
                clueSummary = "Negasi dari kuantor universal ('Semua...') adalah eksistensial ('Ada/Beberapa... tidak...').",
                formulaTip = "Rumus Penting: ¬(¬p) ≡ p, dan untuk gabungan: ¬(p ∧ q) ≡ ¬p ∨ ¬q."
            ),
            hotspots = listOf(
                RoomHotspot(
                    id = "l2_h1",
                    title = "Cermin Sandi Perak",
                    relX = 0.22f,
                    relY = 0.38f,
                    iconType = HotspotIconType.SCALE,
                    discoveryText = "Di bingkai cermin terukir: 'Jika ¬p = Benar, maka keadaan asli p adalah Salah. Dua kali pembalikan ¬(¬p) mengembalikan kebenaran awal.'",
                    evidenceId = "ev_l2_1"
                ),
                RoomHotspot(
                    id = "l2_h2",
                    title = "Buku Absen Ruangan",
                    relX = 0.72f,
                    relY = 0.62f,
                    iconType = HotspotIconType.BOOK,
                    discoveryText = "Tertulis klaim penjaga malam: 'Semua ruang kelas terkunci rapat.' Namun di catatan kaki tertulis simbol ¬(∀x K(x)).",
                    evidenceId = "ev_l2_2"
                ),
                RoomHotspot(
                    id = "l2_h3",
                    title = "Kotak Kode Ganda",
                    relX = 0.50f,
                    relY = 0.48f,
                    iconType = HotspotIconType.LOCK,
                    discoveryText = "Kotak logam memiliki dua kata hubung bersegel: ¬(p ∨ q) membutuhkan dua syarat negasi sekaligus.",
                    evidenceId = "ev_l2_3"
                )
            ),
            evidenceList = listOf(
                EvidenceItem(
                    id = "ev_l2_1",
                    levelId = 2,
                    title = "Prasasti Cermin",
                    category = "Artefak Sandi",
                    summary = "Aturan pembalikan nilai kebenaran dan negasi ganda.",
                    logicClue = "¬(¬p) ≡ p. Jika p = B maka ¬p = S dan ¬(¬p) = B.",
                    symbolTag = "¬(¬p) ≡ p"
                ),
                EvidenceItem(
                    id = "ev_l2_2",
                    levelId = 2,
                    title = "Catatan Kuantor Absen",
                    category = "Dokumen Saksi",
                    summary = "Menjelaskan cara menegasikan pernyataan berkuantor 'Semua' dan 'Ada'.",
                    logicClue = "Ingkaran 'Semua X adalah Y' adalah 'Ada/Beberapa X yang bukan Y'.",
                    symbolTag = "¬∀ ≡ ∃¬"
                ),
                EvidenceItem(
                    id = "ev_l2_3",
                    levelId = 2,
                    title = "Pelat Kode De Morgan",
                    category = "Kunci Mekanis",
                    summary = "Menunjukkan bahwa menegasikan 'atau' mengubahnya menjadi 'dan'.",
                    logicClue = "¬(p ∨ q) ≡ ¬p ∧ ¬q.",
                    symbolTag = "¬(p ∨ q)"
                )
            ),
            steps = listOf(
                ChallengeStep.MultipleChoice(
                    id = "l2_s1",
                    title = "Tahap 1: Mematahkan Klaim Absensi",
                    gameplayModeLabel = "Deduction Challenge",
                    instruction = "Tentukan negasi yang tepat dari klaim penjaga malam pada Buku Absen Ruangan.",
                    scenarioBox = "Klaim Penjaga (p): 'Semua loker di Ruang Senyap terkunci rapat.'",
                    options = listOf(
                        "Semua loker di Ruang Senyap tidak terkunci rapat.",
                        "Ada loker di Ruang Senyap yang tidak terkunci rapat.",
                        "Tidak ada loker di Ruang Senyap yang terkunci.",
                        "Sebagian loker di Ruang Senyap terkunci rapat."
                    ),
                    correctIndex = 1,
                    indicator = LogicalIndicator.APPLY_RULES,
                    hint = "Lihat Bukti 'Catatan Kuantor Absen': cukup ditemukan minimal satu loker terbuka agar pernyataan 'semua terkunci' menjadi salah.",
                    explanation = "Negasi dari pernyataan berkuantor universal 'Semua A bersifat B' adalah 'Ada (atau terdapat/beberapa) A yang tidak bersifat B'. Jadi jawabannya adalah 'Ada loker di Ruang Senyap yang tidak terkunci rapat.'"
                ),
                ChallengeStep.CategoryMatching(
                    id = "l2_s2",
                    title = "Tahap 2: Nilai Kebenaran Negasi Bertingkat",
                    gameplayModeLabel = "Evidence Matching",
                    instruction = "Diketahui p bernilai Benar (B) dan q bernilai Salah (S). Pasangkan setiap ekspresi negasi berikut dengan nilai kebenarannya!",
                    categories = listOf("Bernilai Benar (B)", "Bernilai Salah (S)"),
                    items = listOf(
                        "¬p",
                        "¬q",
                        "¬(¬p)",
                        "¬(¬q)"
                    ),
                    correctCategoryIndexPerItem = listOf(1, 0, 0, 1),
                    indicator = LogicalIndicator.ANALYZE_INFO,
                    hint = "Gunakan Prasasti Cermin: p = B sehingga ¬p = S dan ¬(¬p) = B. Sebaliknya q = S sehingga ¬q = B dan ¬(¬q) = S.",
                    explanation = "Dengan p = B dan q = S: ¬p = S, ¬q = B, ¬(¬p) = B, dan ¬(¬q) = S."
                ),
                ChallengeStep.MultipleChoice(
                    id = "l2_s3",
                    title = "Tahap 3: Sandi Kotak Kode Ganda",
                    gameplayModeLabel = "Logic Escape Room",
                    instruction = "Terjemahkan negasi proposisi majemuk berikut untuk membuka pintu keluar Ruang Senyap!",
                    scenarioBox = "Diketahui pernyataan majemuk:\n'Pelaku membawa lentera (p) ATAU pelaku meninggalkan jejak sepatu (q).'\nPintu hanya terbuka jika Anda memilih bentuk ¬(p ∨ q) yang sah.",
                    options = listOf(
                        "Pelaku tidak membawa lentera atau tidak meninggalkan jejak sepatu.",
                        "Pelaku membawa lentera dan tidak meninggalkan jejak sepatu.",
                        "Pelaku tidak membawa lentera dan tidak meninggalkan jejak sepatu.",
                        "Jika pelaku tidak membawa lentera, maka pelaku meninggalkan jejak sepatu."
                    ),
                    correctIndex = 2,
                    indicator = LogicalIndicator.DRAW_CONCLUSION,
                    hint = "Periksa Pelat Kode De Morgan: negasi dari (p ∨ q) membalik disjungsi 'atau' menjadi konjungsi 'dan'.",
                    explanation = "Berdasarkan hukum negasi disjungsi ¬(p ∨ q) ≡ ¬p ∧ ¬q, artinya 'Pelaku tidak membawa lentera DAN tidak meninggalkan jejak sepatu.'"
                )
            ),
            rewardTitle = "Pembongkar Sandi Terbalik",
            rewardXp = 140
        ),

        // LEVEL 3: THE SECRET LABORATORY
        LevelDefinition(
            id = 3,
            codeName = "KASUS 03",
            title = "The Secret Laboratory",
            subtitle = "Konjungsi (∧), Disjungsi (∨) & Kombinasi Operator",
            topicTag = "Operasi Konjungsi, Disjungsi, Kombinasi",
            storyIntro = "Lorong bawah tanah mengarah ke Laboratorium Rahasia. Di tengah ruangan berdiri panel kontrol elektronik dengan dua rangkaian sensor: Rangkaian Seri (∧) dan Rangkaian Paralel (∨) yang sedang mengunci lemari sampel kristal.",
            missionGoal = "Analisis log sensor laboratorium, operasikan kombinasi gerbang ∧ dan ∨ multi-tahap, lalu nonaktifkan sistem penguncian.",
            mentorDialog = CharacterDialog(
                characterName = "Dr. Farhan",
                role = "Kepala Laboratorium Komputasi",
                portraitId = "scientist",
                quote = "Sirkuit laboratorium bekerja persis seperti operator ∧ dan ∨. Rangkaian seri (∧) menuntut kedua saklar aktif, sedangkan paralel (∨) tetap menyala meski hanya satu yang aktif.",
                clueSummary = "Perhatikan tanda kurung dan negasi di dalam kombinasi ekspresi sebelum memutuskan saklar mana yang bernilai Benar.",
                formulaTip = "Aturan Cepat: B ∧ S = S, sedangkan B ∨ S = B."
            ),
            hotspots = listOf(
                RoomHotspot(
                    id = "l3_h1",
                    title = "Tabung Reagen Berlabel",
                    relX = 0.20f,
                    relY = 0.56f,
                    iconType = HotspotIconType.LAMP,
                    discoveryText = "Label sensor menunjukkan status saat ini: Sensor Suhu (p) = AKTIF (B), Sensor Tekanan (q) = NONAKTIF (S), Sensor Gerak (r) = AKTIF (B).",
                    evidenceId = "ev_l3_1"
                ),
                RoomHotspot(
                    id = "l3_h2",
                    title = "Terminal Sirkuit Seri-Paralel",
                    relX = 0.54f,
                    relY = 0.42f,
                    iconType = HotspotIconType.TERMINAL,
                    discoveryText = "Di layar terminal berkedip ekspresi kombinasi: (p ∧ r) ∨ q dan ¬p ∧ (q ∨ r).",
                    evidenceId = "ev_l3_2"
                ),
                RoomHotspot(
                    id = "l3_h3",
                    title = "Lemari Sampel Kristal",
                    relX = 0.80f,
                    relY = 0.58f,
                    iconType = HotspotIconType.LOCK,
                    discoveryText = "Catatan teknis: Kata 'tetapi' dalam laporan keamanan diterjemahkan sebagai operator konjungsi (∧).",
                    evidenceId = "ev_l3_3"
                )
            ),
            evidenceList = listOf(
                EvidenceItem(
                    id = "ev_l3_1",
                    levelId = 3,
                    title = "Log Status Sensor Lab",
                    category = "Data Telemetri",
                    summary = "Status awal tiga sensor ruang laboratorium.",
                    logicClue = "p = Benar (B), q = Salah (S), r = Benar (B).",
                    symbolTag = "p=B, q=S, r=B"
                ),
                EvidenceItem(
                    id = "ev_l3_2",
                    levelId = 3,
                    title = "Cetak Biru Sirkuit",
                    category = "Skema Terminal",
                    summary = "Menjelaskan prioritas evaluasi dalam tanda kurung terlebih dahulu.",
                    logicClue = "Hitung ekspresi di dalam kurung lalu gabungkan dengan operator di luar kurung.",
                    symbolTag = "(p ∧ r) ∨ q"
                ),
                EvidenceItem(
                    id = "ev_l3_3",
                    levelId = 3,
                    title = "Glosarium Kata Hubung",
                    category = "Catatan Teknis",
                    summary = "Pemetaan bahasa alami ke simbol konjungsi dan disjungsi.",
                    logicClue = "'dan', 'tetapi', 'meskipun' → ∧  |  'atau' → ∨.",
                    symbolTag = "tetapi ≡ ∧"
                )
            ),
            steps = listOf(
                ChallengeStep.MultipleChoice(
                    id = "l3_s1",
                    title = "Tahap 1: Pemodelan Laporan Lab",
                    gameplayModeLabel = "Investigation Quiz",
                    instruction = "Terjemahkan kalimat laporan dari Lemari Sampel ke dalam notasi logika yang tepat.",
                    scenarioBox = "Misalkan:\np = 'Pintu laboratorium tertutup.'\nq = 'Alarm berbunyi.'\nLaporan: 'Pintu laboratorium tertutup, tetapi alarm tidak berbunyi.'",
                    options = listOf(
                        "p ∨ ¬q",
                        "p ∧ ¬q",
                        "¬p ∧ q",
                        "p → ¬q"
                    ),
                    correctIndex = 1,
                    indicator = LogicalIndicator.IDENTIFY_PROBLEM,
                    hint = "Periksa Glosarium Kata Hubung: kata 'tetapi' menyatakan dua kondisi yang terjadi bersamaan (konjungsi ∧), disertai negasi pada q.",
                    explanation = "Kata 'tetapi' dalam logika proposisional berarti konjungsi (∧), dan 'alarm tidak berbunyi' adalah ¬q, sehingga modelnya p ∧ ¬q."
                ),
                ChallengeStep.CategoryMatching(
                    id = "l3_s2",
                    title = "Tahap 2: Pengujian 4 Sirkuit Kombinasi",
                    gameplayModeLabel = "Evidence Matching",
                    instruction = "Gunakan Log Status Sensor (p = B, q = S, r = B). Tentukan output masing-masing rangkaian sirkuit!",
                    categories = listOf("Output AKTIF (B)", "Output MATI (S)"),
                    items = listOf(
                        "p ∧ q",
                        "q ∨ r",
                        "(p ∧ r) ∧ q",
                        "(p ∧ ¬q) ∨ q"
                    ),
                    correctCategoryIndexPerItem = listOf(1, 0, 1, 0),
                    indicator = LogicalIndicator.APPLY_RULES,
                    hint = "Substitusi p=B, q=S, r=B (sehingga ¬q=B). Hitung dalam kurung lebih dulu!",
                    explanation = "1) B ∧ S = S. 2) S ∨ B = B. 3) (B ∧ B) ∧ S = B ∧ S = S. 4) (B ∧ B) ∨ S = B ∨ S = B."
                ),
                ChallengeStep.MultipleChoice(
                    id = "l3_s3",
                    title = "Tahap 3: Override Kunci Utama Lab",
                    gameplayModeLabel = "Logic Escape Room",
                    instruction = "Agar gerbang keluar terbuka, sistem meminta rangkaian majemuk yang menghasilkan nilai BENAR (B) ketika kondisi berubah menjadi p = S, q = B, r = S.",
                    scenarioBox = "Status Darurat Baru: p = S, q = B, r = S.",
                    options = listOf(
                        "(p ∨ r) ∧ q",
                        "(¬p ∧ q) ∧ r",
                        "(p ∧ q) ∨ (¬r ∧ q)",
                        "¬q ∨ (p ∧ r)"
                    ),
                    correctIndex = 2,
                    indicator = LogicalIndicator.EVALUATE_SOLUTION,
                    hint = "Uji opsi C: (S ∧ B) = S, sedangkan ¬r = B sehingga (B ∧ B) = B. Lalu S ∨ B = ?",
                    explanation = "Pada opsi C: (p ∧ q) = (S ∧ B) = S, dan (¬r ∧ q) = (B ∧ B) = B. Digabungkan dengan disjungsi: S ∨ B = B! Pilihan A, B, dan D semuanya menghasilkan S."
                )
            ),
            rewardTitle = "Teknisi Gerbang Logika",
            rewardXp = 160
        ),

        // LEVEL 4: THE LOCKED BRIDGE
        LevelDefinition(
            id = 4,
            codeName = "KASUS 04",
            title = "The Locked Bridge",
            subtitle = "Implikasi (→) & Biimplikasi (↔)",
            topicTag = "Implikasi, Kontraposisi, Biimplikasi",
            storyIntro = "Menuju menara utama akademi, terdapat jembatan gantung batu yang terputus di tengah jurang kabut. Dua pilar tuas bertuliskan simbol → dan ↔ hanya mau terangkat jika syarat kondisional dipenuhi tanpa pelanggaran aturan.",
            missionGoal = "Pahami aturan janji implikasi dan kesetaraan biimplikasi dari prasasti jembatan, lalu pilih kombinasi tuas yang aman untuk menyeberang.",
            mentorDialog = CharacterDialog(
                characterName = "Kapten Rasyid",
                role = "Pengawal Menara Jembatan",
                portraitId = "guardian",
                quote = "Banyak kadet salah kaprah tentang implikasi 'Jika p maka q'! Mereka mengira jika p salah, aturannya batal. Padahal, suatu janji p → q hanya dilanggar saat syarat p dipenuhi (B) tetapi janji q diingkari (S)!",
                clueSummary = "Implikasi p → q hanya bernilai Salah pada pola (B → S). Sedangkan Biimplikasi p ↔ q benar jika nilai p dan q kembar (sama-sama B atau sama-sama S).",
                formulaTip = "p → q ≡ ¬q → ¬p (Kontraposisi).  |  p ↔ q benar jika (B↔B) atau (S↔S)."
            ),
            hotspots = listOf(
                RoomHotspot(
                    id = "l4_h1",
                    title = "Pilar Implikasi Kiri",
                    relX = 0.23f,
                    relY = 0.50f,
                    iconType = HotspotIconType.SCALE,
                    discoveryText = "Ukiran batu: 'Jika lentera emas menyala (p), maka rantai jembatan turun (q).' Di bawahnya tertulis: Pelanggaran hanya terjadi jika p = B dan q = S.",
                    evidenceId = "ev_l4_1"
                ),
                RoomHotspot(
                    id = "l4_h2",
                    title = "Prasasti Syarat Ganda",
                    relX = 0.77f,
                    relY = 0.48f,
                    iconType = HotspotIconType.ARCHIVE,
                    discoveryText = "Prasasti kanan mencatat mekanisme Biimplikasi (p ↔ q): 'Pintu jembatan sejajar JIKA DAN HANYA JIKA tuas A dan tuas B berada pada posisi nilai kebenaran yang sama.'",
                    evidenceId = "ev_l4_2"
                ),
                RoomHotspot(
                    id = "l4_h3",
                    title = "Plakat Kontraposisi",
                    relX = 0.50f,
                    relY = 0.70f,
                    iconType = HotspotIconType.DOCUMENT,
                    discoveryText = "Catatan tersembunyi menyebutkan bahwa mencari kalimat yang ekuivalen dengan p → q dilakukan dengan membalik dan menegasikan kedua sisi (¬q → ¬p).",
                    evidenceId = "ev_l4_3"
                )
            ),
            evidenceList = listOf(
                EvidenceItem(
                    id = "ev_l4_1",
                    levelId = 4,
                    title = "Aturan Pilar Implikasi",
                    category = "Prasasti Batu",
                    summary = "Menjelaskan satu-satunya kasus di mana p → q bernilai Salah.",
                    logicClue = "B → S = S; selain itu (B→B, S→B, S→S) bernilai B.",
                    symbolTag = "B → S = S"
                ),
                EvidenceItem(
                    id = "ev_l4_2",
                    levelId = 4,
                    title = "Kunci Biimplikasi",
                    category = "Mekanisme Pilar",
                    summary = "Menjelaskan syarat keseimbangan dua sisi jembatan.",
                    logicClue = "p ↔ q bernilai B bila p dan q sama nilainya; bernilai S bila berbeda.",
                    symbolTag = "p ↔ q"
                ),
                EvidenceItem(
                    id = "ev_l4_3",
                    levelId = 4,
                    title = "Sandi Kontraposisi",
                    category = "Catatan Pengawal",
                    summary = "Relasi ekuivalen antara implikasi dan kontraposisinya.",
                    logicClue = "p → q ≡ ¬q → ¬p (jangan tertukar dengan konvers q → p).",
                    symbolTag = "¬q → ¬p"
                )
            ),
            steps = listOf(
                ChallengeStep.CategoryMatching(
                    id = "l4_s1",
                    title = "Tahap 1: Uji 4 Skenario Implikasi & Biimplikasi",
                    gameplayModeLabel = "Evidence Matching",
                    instruction = "Diketahui nilai saat ini: p = Salah (S) dan q = Salah (S). Uji apakah keempat pernyataan berikut Benar atau Salah!",
                    categories = listOf("Bernilai Benar (B)", "Bernilai Salah (S)"),
                    items = listOf(
                        "p → q  (dengan p=S, q=S)",
                        "p ↔ q  (dengan p=S, q=S)",
                        "¬p → q  (dengan p=S, q=S)",
                        "p ↔ ¬q  (dengan p=S, q=S)"
                    ),
                    correctCategoryIndexPerItem = listOf(0, 0, 1, 1),
                    indicator = LogicalIndicator.ANALYZE_INFO,
                    hint = "Karena p=S dan q=S: S→S adalah B; S↔S adalah B (sama nilai!). Untuk ¬p→q menjadi B→S = S; dan S↔B = S.",
                    explanation = "1) S → S = B. 2) S ↔ S = B (keduanya sama). 3) ¬p = B sehingga B → S = S. 4) ¬q = B sehingga S ↔ B = S."
                ),
                ChallengeStep.MultipleChoice(
                    id = "l4_s2",
                    title = "Tahap 2: Menemukan Padanan Sah Plakat",
                    gameplayModeLabel = "Deduction Challenge",
                    instruction = "Pilih kalimat yang memiliki makna logis EKUIVALEN dengan aturan jembatan berikut.",
                    scenarioBox = "Aturan Jembatan: 'Jika kabut menebal (p), maka lentera jembatan menyala (q).'",
                    options = listOf(
                        "Jika lentera jembatan menyala, maka kabut menebal.",
                        "Jika kabut tidak menebal, maka lentera jembatan tidak menyala.",
                        "Jika lentera jembatan tidak menyala, maka kabut tidak menebal.",
                        "Kabut menebal dan lentera jembatan tidak menyala."
                    ),
                    correctIndex = 2,
                    indicator = LogicalIndicator.APPLY_RULES,
                    hint = "Gunakan Plakat Kontraposisi: balik posisi akibat dan sebab lalu negasikan keduanya (¬q → ¬p).",
                    explanation = "Kontraposisi dari p → q adalah ¬q → ¬p: 'Jika lentera jembatan tidak menyala, maka kabut tidak menebal.'"
                ),
                ChallengeStep.MultipleChoice(
                    id = "l4_s3",
                    title = "Tahap 3: Aktivasi Tuas Biimplikasi",
                    gameplayModeLabel = "Logic Escape Room",
                    instruction = "Agar jembatan turun sempurna, ekspresi (p → q) ↔ (¬p ∨ q) atau ekspresi kondisi di bawah harus dievaluasi pada kasus p = B, q = S. Ekspresi manakah yang menghasilkan BENAR (B)?",
                    scenarioBox = "Posisi Tuas Uji: p = B (Tuas Kiri Naik), q = S (Tuas Kanan Turun).",
                    options = listOf(
                        "p → q",
                        "p ↔ q",
                        "(p → q) ↔ (p ∧ ¬q)",
                        "(¬p ∨ q) ↔ (p → q)"
                    ),
                    correctIndex = 3,
                    indicator = LogicalIndicator.EVALUATE_SOLUTION,
                    hint = "Hitung nilai sisi kiri dan sisi kanan pada p=B, q=S! Pada opsi D, ¬p ∨ q = S ∨ S = S, sedangkan p → q = B → S = S. S ↔ S = ?",
                    explanation = "Pada opsi D, sisi kiri (¬p ∨ q) bernilai S dan sisi kanan (p → q) bernilai S. Karena keduanya sama-sama S, biimplikasi S ↔ S bernilai Benar (B)!"
                )
            ),
            rewardTitle = "Penyeberang Jembatan Logika",
            rewardXp = 180
        ),

        // LEVEL 5: THE TRUTH CHAMBER
        LevelDefinition(
            id = 5,
            codeName = "KASUS 05",
            title = "The Truth Chamber",
            subtitle = "Tabel Kebenaran Proposisi Majemuk",
            topicTag = "Tabel Kebenaran, Tautologi, Kontradiksi, Kontingensi",
            storyIntro = "Di seberang jembatan berdiri Ruang Kebenaran berbentuk kubah oktagonal. Di tengahnya terdapat Altar Batu yang memancarkan kisi tabel B/S. Beberapa sel matriks sengaja dikosongkan untuk menguji ketelitian sang detektif.",
            missionGoal = "Kumpulkan bukti urutan prioritas operator dan sifat tautologi, lalu lengkapi kisi tabel kebenaran secara langsung untuk membuka kode angka altar.",
            mentorDialog = CharacterDialog(
                characterName = "Prof. Halimah",
                role = "Pakar Logika Formal",
                portraitId = "archivist",
                quote = "Jangan menebak baris tabel kebenaran secara acak, Detektif. Kerjakan sel demi sel dari kolom terdalam, lalu periksa apakah kolom akhirnya seluruhnya B (Tautologi), seluruhnya S (Kontradiksi), atau campuran (Kontingensi).",
                clueSummary = "Prioritas pengerjaan: (1) Dalam kurung, (2) Negasi ¬, (3) ∧ dan ∨, (4) Implikasi →, (5) Biimplikasi ↔.",
                formulaTip = "Selalu hitung sub-kolom bantu di pikiran atau di Detective Journal Anda sebelum mengisi kolom akhir."
            ),
            hotspots = listOf(
                RoomHotspot(
                    id = "l5_h1",
                    title = "Kisi Batu Prioritas",
                    relX = 0.25f,
                    relY = 0.44f,
                    iconType = HotspotIconType.ARCHIVE,
                    discoveryText = "Pahatan urutan operasi: '¬ didahulukan sebelum ∧/∨; sedangkan ∧/∨ dihitung sebelum →.'",
                    evidenceId = "ev_l5_1"
                ),
                RoomHotspot(
                    id = "l5_h2",
                    title = "Lentera Tiga Kategori",
                    relX = 0.74f,
                    relY = 0.38f,
                    iconType = HotspotIconType.LAMP,
                    discoveryText = "Tiga lentera bertuliskan: Tautologi (semua baris B), Kontradiksi (semua baris S), Kontingensi (campuran B dan S).",
                    evidenceId = "ev_l5_2"
                ),
                RoomHotspot(
                    id = "l5_h3",
                    title = "Altar Matriks Kebenaran",
                    relX = 0.50f,
                    relY = 0.60f,
                    iconType = HotspotIconType.CRYSTAL,
                    discoveryText = "Matriks altar menampilkan 4 baris kombinasi (p, q) untuk diisi nilai B/S pada kolom proposisi majemuk.",
                    evidenceId = "ev_l5_3"
                )
            ),
            evidenceList = listOf(
                EvidenceItem(
                    id = "ev_l5_1",
                    levelId = 5,
                    title = "Hirarki Operator",
                    category = "Panduan Matriks",
                    summary = "Urutan evaluasi simbol pada tabel kebenaran.",
                    logicClue = "Kurung → ¬ → ∧ / ∨ → → → ↔.",
                    symbolTag = "() > ¬ > ∧,∨ > →"
                ),
                EvidenceItem(
                    id = "ev_l5_2",
                    levelId = 5,
                    title = "Klasifikasi Kolom Akhir",
                    category = "Katalog Kebenaran",
                    summary = "Membedakan Tautologi, Kontradiksi, dan Kontingensi.",
                    logicClue = "Semua B = Tautologi; Semua S = Kontradiksi; Campuran = Kontingensi.",
                    symbolTag = "B* / S* / Mix"
                ),
                EvidenceItem(
                    id = "ev_l5_3",
                    levelId = 5,
                    title = "Pola 4 Baris Dasar",
                    category = "Matriks Altar",
                    summary = "Baris standar 2 variabel: (B,B), (B,S), (S,B), (S,S).",
                    logicClue = "Gunakan nilai p dan q tiap baris untuk menghitung kolom target.",
                    symbolTag = "2² = 4 Baris"
                )
            ),
            steps = listOf(
                ChallengeStep.TruthTablePuzzle(
                    id = "l5_s1",
                    title = "Tahap 1: Mengisi Matriks Konjungsi Negasi",
                    gameplayModeLabel = "Interactive Truth Table",
                    instruction = "Ketuk sel pada kolom terakhir untuk mengubah nilai (B / S) bagi ekspresi (p ∧ ¬q) pada keempat baris!",
                    headers = listOf("p", "q", "p ∧ ¬q"),
                    fixedColumnsCount = 2,
                    rows = listOf(
                        listOf("B", "B"),
                        listOf("B", "S"),
                        listOf("S", "B"),
                        listOf("S", "S")
                    ),
                    expectedEditableValues = listOf(
                        listOf("S"),
                        listOf("B"),
                        listOf("S"),
                        listOf("S")
                    ),
                    indicator = LogicalIndicator.APPLY_RULES,
                    hint = "Negasikan q terlebih dahulu: ¬q bernilai B hanya saat q = S (baris 2 dan 4). Lalu gabungkan p ∧ ¬q: hanya baris 2 yang p=B dan ¬q=B!",
                    explanation = "Baris 1: B ∧ S = S. Baris 2: B ∧ B = B. Baris 3: S ∧ S = S. Baris 4: S ∧ B = S. Hasilnya S, B, S, S (Kontingensi)."
                ),
                ChallengeStep.TruthTablePuzzle(
                    id = "l5_s2",
                    title = "Tahap 2: Matriks Implikasi Majemuk",
                    gameplayModeLabel = "Interactive Truth Table",
                    instruction = "Lengkapi dua kolom kosong berikut: (p ∨ q) dan kolom akhir (p ∨ q) → p untuk memvalidasi apakah rumus ini tautologi atau kontingensi!",
                    headers = listOf("p", "q", "p ∨ q", "(p ∨ q) → p"),
                    fixedColumnsCount = 2,
                    rows = listOf(
                        listOf("B", "B"),
                        listOf("B", "S"),
                        listOf("S", "B"),
                        listOf("S", "S")
                    ),
                    expectedEditableValues = listOf(
                        listOf("B", "B"),
                        listOf("B", "B"),
                        listOf("B", "S"),
                        listOf("S", "B")
                    ),
                    indicator = LogicalIndicator.ANALYZE_INFO,
                    hint = "Pada baris 3 (p=S, q=B): p ∨ q = B, sedangkan p = S. Maka (p ∨ q) → p menjadi B → S = S!",
                    explanation = "Kolom p ∨ q bernilai B, B, B, S. Kemudian (p ∨ q) → p: Baris 1 (B→B=B), Baris 2 (B→B=B), Baris 3 (B→S=S), Baris 4 (S→S=B)."
                ),
                ChallengeStep.MultipleChoice(
                    id = "l5_s3",
                    title = "Tahap 3: Penetapan Kode Altar",
                    gameplayModeLabel = "Deduction Challenge",
                    instruction = "Berdasarkan Lentera Tiga Kategori, tentukan jenis proposisi majemuk yang akan membuka segel altar: [(p → q) ∧ p] → q.",
                    scenarioBox = "Anda menguji 4 baris untuk rumus [(p → q) ∧ p] → q:\n• (B,B): (B ∧ B) → B = B\n• (B,S): (S ∧ B) → S = B\n• (S,B): (B ∧ S) → B = B\n• (S,S): (B ∧ S) → S = B",
                    options = listOf(
                        "Kontradiksi, karena terdapat komponen bernilai S.",
                        "Kontingensi, karena bergantung pada nilai p dan q.",
                        "Tautologi, karena seluruh baris kolom akhir bernilai Benar (B).",
                        "Bukan proposisi, karena terlalu banyak tanda kurung."
                    ),
                    correctIndex = 2,
                    indicator = LogicalIndicator.EVALUATE_SOLUTION,
                    hint = "Lihat hasil keempat baris di kotak skenario: semuanya bernilai B!",
                    explanation = "Karena seluruh 4 baris kombinasi menghasilkan nilai akhir Benar (B), maka [(p → q) ∧ p] → q adalah Tautologi (yang juga menjadi dasar hukum Modus Ponens)."
                )
            ),
            rewardTitle = "Arsitek Tabel Kebenaran",
            rewardXp = 200
        ),

        // LEVEL 6: THE FORGOTTEN LIBRARY
        LevelDefinition(
            id = 6,
            codeName = "KASUS 06",
            title = "The Forgotten Library",
            subtitle = "Ekuivalensi Logika & Hukum-Hukum Logika",
            topicTag = "De Morgan, Identitas, Dominasi, Komutatif, Asosiatif",
            storyIntro = "Di balik Altar Batu terdapat Perpustakaan Terlupakan. Tiga pintu rak tinggi berderet di hadapan Anda; hanya satu jalur pintu yang benar-benar ekuivalen dengan manuskrip hukum logika kuno, sementara pintu palsu akan mengunci lorong.",
            missionGoal = "Temukan gulungan Hukum De Morgan, Identitas, dan Dominasi di rak perpustakaan, lalu sederhanakan ekspresi untuk memilih pintu yang sah.",
            mentorDialog = CharacterDialog(
                characterName = "Pustakawan Zahra",
                role = "Kurator Manuskrip Kuno",
                portraitId = "librarian",
                quote = "Perpustakaan ini menyusun bukunya bukan berdasarkan abjad, melainkan berdasarkan ekuivalensi logika (≡). Dua rumus tampak berbeda di permukaan, tetapi sebenarnya identik nilainya!",
                clueSummary = "Hafalkan pasangan kunci: De Morgan membalik ∧↔∨ saat ¬ masuk ke kurung; Identitas mempertahankan p; Dominasi memaksa B atau S.",
                formulaTip = "Identitas: p ∧ B ≡ p, p ∨ S ≡ p  |  Dominasi: p ∨ B ≡ B, p ∧ S ≡ S."
            ),
            hotspots = listOf(
                RoomHotspot(
                    id = "l6_h1",
                    title = "Gulungan De Morgan",
                    relX = 0.22f,
                    relY = 0.35f,
                    iconType = HotspotIconType.BOOK,
                    discoveryText = "Gulungan emas berbunyi: ¬(p ∧ q) ≡ ¬p ∨ ¬q dan ¬(p ∨ q) ≡ ¬p ∧ ¬q.",
                    evidenceId = "ev_l6_1"
                ),
                RoomHotspot(
                    id = "l6_h2",
                    title = "Meja Katalog Identitas & Dominasi",
                    relX = 0.50f,
                    relY = 0.62f,
                    iconType = HotspotIconType.DOCUMENT,
                    discoveryText = "Katalog menulis p ∧ B ≡ p dan p ∨ S ≡ p (Identitas), serta p ∨ B ≡ B dan p ∧ S ≡ S (Dominasi).",
                    evidenceId = "ev_l6_2"
                ),
                RoomHotspot(
                    id = "l6_h3",
                    title = "Rak Komutatif & Asosiatif",
                    relX = 0.78f,
                    relY = 0.42f,
                    iconType = HotspotIconType.ARCHIVE,
                    discoveryText = "Urutan dalam operator sejenis boleh ditukar: p ∧ q ≡ q ∧ p (Komutatif) dan (p ∨ q) ∨ r ≡ p ∨ (q ∨ r) (Asosiatif).",
                    evidenceId = "ev_l6_3"
                )
            ),
            evidenceList = listOf(
                EvidenceItem(
                    id = "ev_l6_1",
                    levelId = 6,
                    title = "Hukum De Morgan",
                    category = "Manuskrip Kuno",
                    summary = "Distribusi negasi pada konjungsi dan disjungsi.",
                    logicClue = "¬(p ∧ q) ≡ ¬p ∨ ¬q  |  ¬(p ∨ q) ≡ ¬p ∧ ¬q.",
                    symbolTag = "De Morgan"
                ),
                EvidenceItem(
                    id = "ev_l6_2",
                    levelId = 6,
                    title = "Identitas vs Dominasi",
                    category = "Katalog Hukum",
                    summary = "Interaksi proposisi p dengan konstanta Benar (B) dan Salah (S).",
                    logicClue = "p ∧ B ≡ p, p ∨ S ≡ p (Identitas) | p ∨ B ≡ B, p ∧ S ≡ S (Dominasi).",
                    symbolTag = "B / S Konstanta"
                ),
                EvidenceItem(
                    id = "ev_l6_3",
                    levelId = 6,
                    title = "Komutatif & Asosiatif",
                    category = "Aturan Penataan",
                    summary = "Kebebasan menukar posisi dan mengelompokkan tanda kurung pada operator sama.",
                    logicClue = "Berlaku untuk sesama ∧ atau sesama ∨ (bukan campuran langsung tanpa distributif).",
                    symbolTag = "Tukar & Kelompok"
                )
            ),
            steps = listOf(
                ChallengeStep.CategoryMatching(
                    id = "l6_s1",
                    title = "Tahap 1: Klasifikasi Hukum Ekuivalensi",
                    gameplayModeLabel = "Evidence Matching",
                    instruction = "Cocokkan empat pasangan ekuivalensi dari rak perpustakaan dengan nama hukum logika yang mendasarinya!",
                    categories = listOf("De Morgan", "Identitas", "Dominasi", "Komutatif / Asosiatif"),
                    items = listOf(
                        "¬(p ∧ ¬q) ≡ ¬p ∨ q",
                        "p ∨ S ≡ p",
                        "p ∧ S ≡ S",
                        "(p ∧ q) ∧ r ≡ p ∧ (q ∧ r)"
                    ),
                    correctCategoryIndexPerItem = listOf(0, 1, 2, 3),
                    indicator = LogicalIndicator.IDENTIFY_PROBLEM,
                    hint = "Perhatikan tanda ¬ masuk ke kurung (De Morgan), S yang hilang pada disjungsi (Identitas), S yang menelan hasil konjungsi (Dominasi), dan pergeseran kurung (Asosiatif).",
                    explanation = "¬(p ∧ ¬q) ≡ ¬p ∨ q memakai De Morgan + Negasi Ganda; p ∨ S ≡ p adalah Identitas; p ∧ S ≡ S adalah Dominasi; pengelompokan ulang sesama ∧ adalah Asosiatif."
                ),
                ChallengeStep.MultipleChoice(
                    id = "l6_s2",
                    title = "Tahap 2: Menyederhanakan Segel Manuskrip",
                    gameplayModeLabel = "Deduction Challenge",
                    instruction = "Terapkan Hukum De Morgan berulang kali untuk menyederhanakan segel pintu berikut!",
                    scenarioBox = "Ekspresi Segel: ¬(¬p ∨ (q ∧ ¬r))",
                    options = listOf(
                        "p ∧ (¬q ∨ r)",
                        "p ∨ (¬q ∧ r)",
                        "¬p ∧ (q ∨ ¬r)",
                        "p ∧ (¬q ∧ r)"
                    ),
                    correctIndex = 0,
                    indicator = LogicalIndicator.APPLY_RULES,
                    hint = "Langkah 1: ¬ masuk ke ∨ menjadi ¬(¬p) ∧ ¬(q ∧ ¬r) = p ∧ ¬(q ∧ ¬r). Langkah 2: terapkan De Morgan lagi pada ¬(q ∧ ¬r)!",
                    explanation = "¬(¬p ∨ (q ∧ ¬r)) ≡ ¬(¬p) ∧ ¬(q ∧ ¬r) ≡ p ∧ (¬q ∨ ¬(¬r)) ≡ p ∧ (¬q ∨ r)."
                ),
                ChallengeStep.MultipleChoice(
                    id = "l6_s3",
                    title = "Tahap 3: Memilih Jalur Pintu Sah",
                    gameplayModeLabel = "Logic Escape Room",
                    instruction = "Tiga pintu perpustakaan bertuliskan ekspresi berikut. Manakah pintu yang ekuivalen dengan konstanta BENAR (B) menurut hukum logika?",
                    scenarioBox = "Pintu 1: (p ∧ S) ∨ (q ∧ S)\nPintu 2: (p ∧ B) ∧ S\nPintu 3: (p ∧ ¬p) ∨ B",
                    options = listOf(
                        "Pintu 1 — menghasilkan p ∨ q",
                        "Pintu 2 — menghasilkan p",
                        "Pintu 3 — menghasilkan B (Dominasi)",
                        "Tidak ada pintu yang menghasilkan B"
                    ),
                    correctIndex = 2,
                    indicator = LogicalIndicator.EVALUATE_SOLUTION,
                    hint = "Pintu 1: (S) ∨ (S) = S. Pintu 2: p ∧ S = S. Bagaimana dengan Pintu 3 yang disjungsinya bertemu B?",
                    explanation = "Pada Pintu 3: p ∧ ¬p ≡ S (Kontradiksi), lalu S ∨ B ≡ B berdasarkan Hukum Dominasi! Sedangkan Pintu 1 dan Pintu 2 bernilai S."
                )
            ),
            rewardTitle = "Cendekiawan Ekuivalensi",
            rewardXp = 220
        ),

        // LEVEL 7: THE DETECTIVE HEADQUARTERS
        LevelDefinition(
            id = 7,
            codeName = "KASUS 07",
            title = "The Detective Headquarters",
            subtitle = "Aturan Inferensi (Modus Ponens, Tollens & Silogisme)",
            topicTag = "Modus Ponens, Modus Tollens, Silogisme Hipotetis",
            storyIntro = "Anda tiba di Markas Besar Detektif Akademi. Papan kasus penuh benang merah menghubungkan tiga kesaksian berantai tentang pencurian The Logic Crystal. Anda harus menurunkan kesimpulan sah tanpa terjebak kesesatan logika!",
            missionGoal = "Kumpulkan bukti kesaksian dan catatan bahaya fallacy, susun rantai deduksi premis-premis, lalu tentukan alibi yang runtuh.",
            mentorDialog = CharacterDialog(
                characterName = "Inspektur Karim",
                role = "Kepala Markas Detektif",
                portraitId = "detective",
                quote = "Di sinilah detektif sejati diuji, Rekan! Jangan pernah menyimpulkan p hanya karena p → q dan q terjadi. Gunakan hanya tiga pola inferensi sah: Modus Ponens, Modus Tollens, dan Silogisme!",
                clueSummary = "MP: p→q, p ∴ q  |  MT: p→q, ¬q ∴ ¬p  |  Silogisme: p→q, q→r ∴ p→r.",
                formulaTip = "Waspada Fallacy: (p→q) ∧ q TIDAK menyimpulkan p!"
            ),
            hotspots = listOf(
                RoomHotspot(
                    id = "l7_h1",
                    title = "Papan Benang Merah",
                    relX = 0.28f,
                    relY = 0.42f,
                    iconType = HotspotIconType.DOCUMENT,
                    discoveryText = "Tiga fakta tertempel di papan: P1 (a → b), P2 (b → c), dan P3 (¬c).",
                    evidenceId = "ev_l7_1"
                ),
                RoomHotspot(
                    id = "l7_h2",
                    title = "Arsip Kesesatan Logika",
                    relX = 0.72f,
                    relY = 0.36f,
                    iconType = HotspotIconType.ARCHIVE,
                    discoveryText = "Folder peringatan merah: 'Dari p → q dan q benar, TIDAK sah menyimpulkan p! Bisa jadi ada sebab lain yang membuat q terjadi.'",
                    evidenceId = "ev_l7_2"
                ),
                RoomHotspot(
                    id = "l7_h3",
                    title = "Meja Kesimpulan Akhir",
                    relX = 0.50f,
                    relY = 0.65f,
                    iconType = HotspotIconType.SCALE,
                    discoveryText = "Alat verifikasi membutuhkan urutan rantai inferensi yang logis sebelum berkas menuju Ruang Puncak dibuka.",
                    evidenceId = "ev_l7_3"
                )
            ),
            evidenceList = listOf(
                EvidenceItem(
                    id = "ev_l7_1",
                    levelId = 7,
                    title = "Rantai Premis Markas",
                    category = "Papan Kasus",
                    summary = "Menyimpan premis berantai: a → b, b → c, dan fakta lapangan ¬c.",
                    logicClue = "Gabungkan a→b dan b→c dengan Silogisme, lalu terapkan Modus Tollens dengan ¬c.",
                    symbolTag = "a→b, b→c, ¬c"
                ),
                EvidenceItem(
                    id = "ev_l7_2",
                    levelId = 7,
                    title = "Memo Anti-Fallacy",
                    category = "Peringatan Prosedur",
                    summary = "Menjelaskan perbedaan argumen valid dan kesesatan affirming the consequent.",
                    logicClue = "MP memakai p (anteseden), MT memakai ¬q (ingkaran konsekuen).",
                    symbolTag = "Valid vs Fallacy"
                ),
                EvidenceItem(
                    id = "ev_l7_3",
                    levelId = 7,
                    title = "Kunci Verifikasi Deduksi",
                    category = "Protokol Markas",
                    summary = "Setiap langkah inferensi harus menyebutkan dasar aturan yang sah.",
                    logicClue = "Urutkan pembuktian dari premis gabungan menuju konklusi akhir.",
                    symbolTag = "∴ Sah"
                )
            ),
            steps = listOf(
                ChallengeStep.CategoryMatching(
                    id = "l7_s1",
                    title = "Tahap 1: Mengidentifikasi Pola Inferensi",
                    gameplayModeLabel = "Evidence Matching",
                    instruction = "Klasifikasikan keempat argumen detektif berikut ke jenis aturan atau kesesatan yang tepat!",
                    categories = listOf("Modus Ponens", "Modus Tollens", "Silogisme", "Tidak Sah (Fallacy)"),
                    items = listOf(
                        "Jika alarm berbunyi (p), satpam lari (q). Alarm berbunyi (p). ∴ Satpam lari (q).",
                        "Jika kunci dipinjam (p), buku tamu terisi (q). Buku tamu tidak terisi (¬q). ∴ Kunci tidak dipinjam (¬p).",
                        "Jika pintu dibuka (p), sensor aktif (q). Jika sensor aktif (q), kamera merekam (r). ∴ Jika pintu dibuka (p), kamera merekam (r).",
                        "Jika hujan (p), halaman basah (q). Halaman basah (q). ∴ Pasti turun hujan (p)."
                    ),
                    correctCategoryIndexPerItem = listOf(0, 1, 2, 3),
                    indicator = LogicalIndicator.IDENTIFY_PROBLEM,
                    hint = "Cocokkan pola premis kedua: apakah menegaskan p (MP), menegasikan q (MT), menyambung rantai (Silogisme), atau keliru menegaskan q (Fallacy)?",
                    explanation = "Argumen 1 adalah Modus Ponens, Argumen 2 adalah Modus Tollens, Argumen 3 adalah Silogisme Hipotetis, dan Argumen 4 adalah kesesatan affirming the consequent (halaman bisa basah karena disiram)."
                ),
                ChallengeStep.ChainOrdering(
                    id = "l7_s2",
                    title = "Tahap 2: Merangkai Bukti Berantai",
                    gameplayModeLabel = "Chain Deduction Builder",
                    instruction = "Susun 3 langkah deduksi berantai secara berurutan untuk membuktikan ¬p dari premis di papan benang merah!",
                    contextPremises = listOf(
                        "Premis 1: Jika Pelaku masuk gudang (p), maka Lantai berdebu terinjak (q).",
                        "Premis 2: Jika Lantai berdebu terinjak (q), maka Sepatu pelaku bernoda kapur (r).",
                        "Premis 3: Sepatu pelaku tidak bernoda kapur (¬r)."
                    ),
                    stepSlots = listOf(
                        "Langkah 1 (Hubungkan P1 & P2):",
                        "Langkah 2 (Cocokkan dengan P3):",
                        "Langkah 3 (Kesimpulan Akhir):"
                    ),
                    candidateCards = listOf(
                        "∴ ¬p (Pelaku tidak masuk gudang) — konklusi akhir",
                        "p → r (Jika pelaku masuk gudang, sepatu bernoda kapur) [Silogisme]",
                        "Terapkan Modus Tollens pada (p → r) dan fakta ¬r"
                    ),
                    expectedOrderIndices = listOf(1, 2, 0),
                    indicator = LogicalIndicator.DRAW_CONCLUSION,
                    hint = "Mulai dengan menggabungkan p→q dan q→r menjadi p→r (Silogisme), lalu pasangkan dengan ¬r lewat Modus Tollens untuk menghasilkan ¬p.",
                    explanation = "Dengan Silogisme Hipotetis: (p → q) ∧ (q → r) menghasilkan p → r. Kemudian digabung dengan ¬r melalui Modus Tollens menghasilkan ∴ ¬p."
                ),
                ChallengeStep.MultipleChoice(
                    id = "l7_s3",
                    title = "Tahap 3: Menetapkan Kesimpulan Kasus Markas",
                    gameplayModeLabel = "Deduction Challenge",
                    instruction = "Tentukan kesimpulan akhir yang PALING SAH dari keseluruhan premis berikut:",
                    scenarioBox = "P1: Jika The Logic Crystal disimpan di brankas utama (p), maka segel emas aktif (q).\nP2: Jika segel emas aktif (q), maka ruang menara tertutup (r).\nP3: Ruang menara tidak tertutup (¬r).\nP4: Pelaku bersembunyi di ruang menara (s) ATAU pelaku lari ke kubah puncak (t).\nP5: Pelaku tidak mungkin berada di ruang menara jika ruang menara tidak tertutup (¬r → ¬s).",
                    options = listOf(
                        "The Logic Crystal berada di brankas utama (p).",
                        "Segel emas aktif (q) dan pelaku di ruang menara (s).",
                        "The Logic Crystal tidak disimpan di brankas utama (¬p) dan pelaku lari ke kubah puncak (t).",
                        "Pelaku lari ke kubah puncak (t), tetapi The Logic Crystal tetap di brankas utama (p)."
                    ),
                    correctIndex = 2,
                    indicator = LogicalIndicator.EVALUATE_SOLUTION,
                    hint = "Urai dua cabang: Dari P1, P2, P3 (¬r) kita peroleh ¬p. Dari P3 (¬r) & P5 kita peroleh ¬s, lalu gabung dengan P4 (s ∨ t)!",
                    explanation = "Dari P1 & P2 diperoleh p → r; bersama ¬r (P3) disimpulkan ¬p (MT). Dari ¬r dan P5 (¬r → ¬s) diperoleh ¬s (MP). Bersama P4 (s ∨ t), Disjunctive Syllogism menghasilkan t. Jadi kesimpulannya ¬p dan t."
                )
            ),
            rewardTitle = "Master Inferensi Deduktif",
            rewardXp = 250
        ),

        // LEVEL 8: THE FINAL MYSTERY (6 STRUCTURED STAGES!)
        LevelDefinition(
            id = 8,
            codeName = "FINAL MYSTERY",
            title = "The Final Mystery: Kubah Kristal",
            subtitle = "Integrasi 6 Tahap Penalaran Logika Matematika",
            topicTag = "Integrasi Lengkap & Penalaran Tertulis",
            storyIntro = "Anda mencapai Kubah Puncak Logic Academy! The Logic Crystal berputar di atas altar pengunci yang dijaga oleh tiga tersangka: Aris, Bima, dan Citra. Untuk memulihkan kristal suci, Anda harus memadukan seluruh ilmu logika melalui 6 tahapan investigasi menyeluruh.",
            missionGoal = "Periksa seluruh bukti TKP Kubah Kristal dan selesaikan ke-6 tahapan investigasi, termasuk menuliskan penjelasan penalaran logis Anda sendiri pada tahap akhir.",
            mentorDialog = CharacterDialog(
                characterName = "Dekan Al-Kindi",
                role = "Pemimpin Tertinggi Logic Academy",
                portraitId = "dean",
                quote = "Inilah ujian puncak sang Detektif Logika. Tidak cukup hanya menebak siapa pelakunya—Anda harus mengidentifikasi fakta, memodelkan proposisi, memvalidasi operator, membuktikan tabel kebenaran, menarik kesimpulan deduktif, dan memaparkan alasan penalaran Anda secara tertulis!",
                clueSummary = "Gunakan catatan dari seluruh saksi di Kubah Kristal dengan teliti. Satu saja kontradiksi akan membongkar kebohongan tersangka.",
                formulaTip = "6 Tahap: (1) Identifikasi Informasi → (2) Proposisi → (3) Operator → (4) Nilai Kebenaran → (5) Kesimpulan → (6) Evaluasi & Alasan Tertulis."
            ),
            hotspots = listOf(
                RoomHotspot(
                    id = "l8_h1",
                    title = "Transkrip Alibi 3 Tersangka",
                    relX = 0.20f,
                    relY = 0.48f,
                    iconType = HotspotIconType.DOCUMENT,
                    discoveryText = "Aris berkata: 'Saya tidak mengambil kristal, dan Bima juga tidak.' Bima berkata: 'Jika Citra masuk kubah, maka saya tidak masuk.' Citra berkata: 'Saya tidak masuk kubah, tetapi segel kubah terbuka.'",
                    evidenceId = "ev_l8_1"
                ),
                RoomHotspot(
                    id = "l8_h2",
                    title = "Sensor Jejak Kubah",
                    relX = 0.78f,
                    relY = 0.45f,
                    iconType = HotspotIconType.TERMINAL,
                    discoveryText = "Data forensik absolut (BENAR): (1) Tepat satu orang dari {Aris, Bima, Citra} yang masuk kubah; (2) Segel kubah terbuka (B); (3) Orang yang masuk kubah adalah pencuri kristal; (4) Pernyataan Aris terbukti SALAH (berbohong), sedangkan Bima & Citra berkata BENAR.",
                    evidenceId = "ev_l8_2"
                ),
                RoomHotspot(
                    id = "l8_h3",
                    title = "Altar Logic Crystal",
                    relX = 0.50f,
                    relY = 0.35f,
                    iconType = HotspotIconType.CRYSTAL,
                    discoveryText = "Altar kristal menuntut bukti 6 langkah lengkap sebelum segel energi Logic Academy kembali bersinar.",
                    evidenceId = "ev_l8_3"
                )
            ),
            evidenceList = listOf(
                EvidenceItem(
                    id = "ev_l8_1",
                    levelId = 8,
                    title = "Alibi Tiga Tersangka",
                    category = "Kesaksian Puncak",
                    summary = "Aris: ¬a ∧ ¬b | Bima: c → ¬b | Citra: ¬c ∧ s (s = segel terbuka).",
                    logicClue = "Tepat satu yang masuk kubah: Aris (a), Bima (b), atau Citra (c).",
                    symbolTag = "a, b, c, s"
                ),
                EvidenceItem(
                    id = "ev_l8_2",
                    levelId = 8,
                    title = "Fakta Forensik Absolut",
                    category = "Log Kubah",
                    summary = "Pernyataan Aris = SALAH, Bima = BENAR, Citra = BENAR, dan tepat satu orang masuk kubah.",
                    logicClue = "Jika ¬(¬a ∧ ¬b) benar, maka oleh De Morgan diperoleh a ∨ b!",
                    symbolTag = "¬(¬a∧¬b) ≡ a∨b"
                ),
                EvidenceItem(
                    id = "ev_l8_3",
                    levelId = 8,
                    title = "Matriks Konsistensi Altar",
                    category = "Segel Kristal",
                    summary = "Menguji 3 kandidat pelaku untuk memastikan seluruh fakta konsisten tanpa kontradiksi.",
                    logicClue = "Cocokkan nilai a, b, c dengan pernyataan Citra (¬c) dan Bima (c → ¬b) serta kebohongan Aris (a ∨ b).",
                    symbolTag = "6 Tahap Kritis"
                )
            ),
            steps = listOf(
                // Tahap 1: Mengidentifikasi informasi
                ChallengeStep.MultipleChoice(
                    id = "l8_s1",
                    title = "Tahap 1/6: Mengidentifikasi Informasi",
                    gameplayModeLabel = "1 · Identifikasi Masalah",
                    instruction = "Dari Transkrip Alibi & Sensor Jejak Kubah, fakta informasi manakah yang merupakan BATASAN KUNCI untuk menentukan pelaku?",
                    scenarioBox = "Kumpulan Catatan Kubah:\n1. Tepat satu di antara Aris, Bima, atau Citra masuk ke kubah.\n2. Warna jubah Aris biru tua.\n3. Aris berbohong (pernyataannya bernilai Salah), sedangkan Bima dan Citra berkata jujur (Benar).\n4. Kubah memiliki 4 jendela kaca.",
                    options = listOf(
                        "Fakta 2 dan 4 karena berkaitan dengan latar tempat kubah.",
                        "Fakta 1 dan 3 karena mengikat siapa yang masuk kubah dan nilai kebenaran tiap saksi.",
                        "Hanya Fakta 2 karena pakaian memengaruhi nilai kebenaran.",
                        "Hanya Fakta 4 karena jumlah jendela menentukan baris tabel."
                    ),
                    correctIndex = 1,
                    indicator = LogicalIndicator.IDENTIFY_PROBLEM,
                    hint = "Pisahkan fakta yang memengaruhi nilai kebenaran proposisi (siapa jujur, siapa berbohong, dan syarat pelaku tunggal) dari detail latar.",
                    explanation = "Fakta 1 (pelaku tunggal dari 3 kandidat) dan Fakta 3 (Aris = S, Bima = B, Citra = B) adalah informasi esensial untuk pemodelan logika."
                ),
                // Tahap 2: Menentukan proposisi
                ChallengeStep.CategoryMatching(
                    id = "l8_s2",
                    title = "Tahap 2/6: Menentukan Proposisi",
                    gameplayModeLabel = "2 · Pemodelan Proposisi",
                    instruction = "Tetapkan simbol proposisi dasar yang tepat: pasangkan setiap kalimat dari TKP dengan variabel proposisi yang sesuai!",
                    categories = listOf("a (Aris masuk kubah)", "b (Bima masuk kubah)", "c (Citra masuk kubah)", "s (Segel terbuka)"),
                    items = listOf(
                        "Aris memasuki Kubah Kristal.",
                        "Bima memasuki Kubah Kristal.",
                        "Citra memasuki Kubah Kristal.",
                        "Segel energi kubah dalam keadaan terbuka."
                    ),
                    correctCategoryIndexPerItem = listOf(0, 1, 2, 3),
                    indicator = LogicalIndicator.ANALYZE_INFO,
                    hint = "Pastikan definisi setiap variabel proposisi positif dan konsisten.",
                    explanation = "Mendefinisikan variabel dasar a, b, c, dan s secara konsisten memungkinkan seluruh pernyataan saksi diterjemahkan menjadi ekspresi simbolik."
                ),
                // Tahap 3: Menentukan operator logika
                ChallengeStep.MultipleChoice(
                    id = "l8_s3",
                    title = "Tahap 3/6: Menentukan Operator Logika",
                    gameplayModeLabel = "3 · Operator & De Morgan",
                    instruction = "Pernyataan Aris berbunyi: 'Saya tidak masuk kubah (¬a) DAN Bima juga tidak (¬b)', yaitu (¬a ∧ ¬b). Karena Aris BERBOHONG, maka negasinya ¬(¬a ∧ ¬b) bernilai BENAR. Bentuk manakah yang ekuivalen dengan kebenaran tersebut?",
                    scenarioBox = "Diketahui pernyataan Aris = ¬a ∧ ¬b bernilai SALAH.\nMaka ¬(¬a ∧ ¬b) bernilai BENAR.",
                    options = listOf(
                        "¬a ∨ ¬b  (Aris tidak masuk atau Bima tidak masuk)",
                        "a ∧ b  (Aris masuk dan Bima masuk)",
                        "a ∨ b  (Aris masuk kubah ATAU Bima masuk kubah)",
                        "a → b  (Jika Aris masuk maka Bima masuk)"
                    ),
                    correctIndex = 2,
                    indicator = LogicalIndicator.APPLY_RULES,
                    hint = "Terapkan Hukum De Morgan pada ¬(¬a ∧ ¬b): negasi masuk ke ¬a menjadi a, ∧ berubah menjadi ∨, dan negasi masuk ke ¬b menjadi b.",
                    explanation = "Menurut Hukum De Morgan dan Negasi Ganda: ¬(¬a ∧ ¬b) ≡ ¬(¬a) ∨ ¬(¬b) ≡ a ∨ b. Jadi pasti Aris atau Bima yang masuk kubah."
                ),
                // Tahap 4: Menganalisis nilai kebenaran
                ChallengeStep.TruthTablePuzzle(
                    id = "l8_s4",
                    title = "Tahap 4/6: Menganalisis Nilai Kebenaran",
                    gameplayModeLabel = "4 · Matriks Uji Kandidat",
                    instruction = "Lengkapi kolom evaluasi saksi untuk 3 skenario kandidat tunggal (baris 1: hanya Aris masuk; baris 2: hanya Bima masuk; baris 3: hanya Citra masuk). Sel manakah yang membuat pernyataan Citra (¬c) dan Bima (c → ¬b) serta syarat jujur/bohong terpenuhi?",
                    headers = listOf("Kandidat (a,b,c)", "Ket. Aris (a∨b)", "Citra (¬c)", "Bima (c→¬b)"),
                    fixedColumnsCount = 1,
                    rows = listOf(
                        listOf("Aris (B,S,S)"),
                        listOf("Bima (S,B,S)"),
                        listOf("Citra (S,S,B)")
                    ),
                    expectedEditableValues = listOf(
                        listOf("B", "B", "B"),
                        listOf("B", "B", "B"),
                        listOf("S", "S", "B")
                    ),
                    indicator = LogicalIndicator.ANALYZE_INFO,
                    hint = "Hitung: (1) a∨b bernilai B jika Aris atau Bima masuk, dan S jika hanya Citra masuk. (2) ¬c bernilai B saat c=S. (3) c→¬b pada (S,S,B) adalah B→B = B!",
                    explanation = "Pada baris Citra: a∨b = S (bertentangan dengan fakta Aris berbohong!) dan ¬c = S (bertentangan dengan Citra jujur!). Jadi Citra pasti bukan pelaku. Baik Aris (B,B,B) maupun Bima (B,B,B) memenuhi syarat awal, sehingga dibutuhkan petunjuk tambahan!"
                ),
                // Tahap 5: Menarik kesimpulan
                ChallengeStep.MultipleChoice(
                    id = "l8_s5",
                    title = "Tahap 5/6: Menarik Kesimpulan Akhir",
                    gameplayModeLabel = "5 · Inferensi Deduktif",
                    instruction = "Data sensor tambahan di Altar Kristal ditemukan: 'Jika Aris masuk kubah (a), maka pintu barat meninggalkan sidik jari (f).' Fakta forensik: 'Pintu barat TIDAK memiliki sidik jari (¬f).' Tarik kesimpulan akhir yang sah!",
                    scenarioBox = "Dari Tahap 4 tersisa dua kandidat yang konsisten: a (Aris) atau b (Bima), sehingga (a ∨ b) = B.\nTambahan Premis Forensik:\n• P_baru1 : a → f\n• P_baru2 : ¬f",
                    options = listOf(
                        "Pelakunya adalah Aris (a) karena ia berbohong.",
                        "Pelakunya adalah Citra (c) karena ia paling dekat dengan segel.",
                        "Pelakunya adalah Bima (b), karena dari a → f dan ¬f diperoleh ¬a (Modus Tollens), lalu dengan a ∨ b disimpulkan b.",
                        "Tidak ada pelaku karena semua premis saling bertentangan."
                    ),
                    correctIndex = 2,
                    indicator = LogicalIndicator.DRAW_CONCLUSION,
                    hint = "Gunakan Modus Tollens pada (a → f) dan ¬f untuk mengeliminasi Aris (¬a). Lalu gabungkan ¬a dengan (a ∨ b)!",
                    explanation = "Melalui Modus Tollens: (a → f) ∧ ¬f ∴ ¬a (Aris tidak masuk kubah). Karena dari kebohongan Aris diketahui (a ∨ b) bernilai Benar, dengan Disjunctive Syllogism (a ∨ b) ∧ ¬a ∴ b. Maka Bima adalah pelaku tunggal yang masuk kubah!"
                ),
                // Tahap 6: Mengevaluasi hasil penyelesaian (Penalaran Tertulis Sendiri!)
                ChallengeStep.OpenReasoning(
                    id = "l8_s6",
                    title = "Tahap 6/6: Mengevaluasi Solusi & Penalaran Tertulis",
                    gameplayModeLabel = "6 · Refleksi & Evaluasi Argumen",
                    instruction = "Tuliskan sendiri alasan dan alur penalaran logika Anda secara runtut untuk mempertanggungjawabkan pemulihan The Logic Crystal!",
                    caseSummary = "Anda telah menyimpulkan bahwa Bima (b) adalah pelaku, Aris (a) tidak bersalah, dan Citra (c) jujur. Segel altar menuntut bukti bahwa Anda benar-benar memahami alasan logisnya, bukan sekadar menebak.",
                    guidingQuestions = listOf(
                        "1. Mengapa kebohongan Aris (¬(¬a ∧ ¬b)) menghasilkan proposisi (a ∨ b)?",
                        "2. Mengapa Citra dapat langsung dieliminasi berdasarkan kejujurannya (¬c)?",
                        "3. Aturan inferensi apa yang menggugurkan Aris dan mengunci kesimpulan pada Bima, serta bagaimana Anda memastikan tidak ada kontradiksi?"
                    ),
                    requiredKeywords = listOf("de morgan", "modus tollens", "bima", "aris", "tidak"),
                    minCharacters = 40,
                    indicator = LogicalIndicator.EVALUATE_SOLUTION,
                    hint = "Tuliskan minimal 2–3 kalimat jelas yang menyebutkan Hukum De Morgan (untuk membalik pernyataan Aris), eliminasi Citra (¬c), serta Modus Tollens (untuk membuktikan ¬a sehingga Bima pelaku).",
                    explanation = "Luar biasa! Penalaran tertulis Anda memadukan Hukum De Morgan, konsistensi tabel kebenaran, Modus Tollens, dan evaluasi bebas kontradiksi untuk memulihkan The Logic Crystal."
                )
            ),
            rewardTitle = "Penjaga Agung The Logic Crystal",
            rewardXp = 500,
            isFinalMystery = true
        )
    )
}

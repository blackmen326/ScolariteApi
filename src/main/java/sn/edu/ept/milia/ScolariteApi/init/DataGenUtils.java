package sn.edu.ept.milia.ScolariteApi.init;

public class DataGenUtils {

    public static final Integer[] JOUR_DU_MOIS = {
            1, 2, 3, 4, 5, 6, 7, 8, 9, 10,
            11, 12, 13, 14, 15, 16, 17, 18, 19, 20,
            21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31
    };

    public static final String[] PRENOMS_H_SN = {
            "Mamadou", "Amadou", "Moussa", "Ibrahima", "Ousmane",
            "Cheikh", "Abdoulaye", "Modou", "Malick", "Serigne",
            "Babacar", "Pape", "Alioune", "Boubacar", "Lamine",
            "Moustapha", "Samba", "Souleymane", "Issa", "Demba",

            "Massamba", "Matar", "El Hadji", "Thierno", "Mansour",
            "Fallou", "Assane", "Abdou", "Mbacké", "Oumar",
            "Birame", "Mouhamadou", "Abdou Aziz", "Abdoul Aziz",
            "Cheikh Tidiane", "Pape Cheikh", "Pape Amadou",
            "Mouhamed", "Mohamed", "Ahmadou",

            "Alassane", "Bara", "Baye", "Boubacar", "Djibril",
            "Elimane", "Fadel", "Habib", "Hamidou", "Khalifa",
            "Maguette", "Makhou", "Mamadou Lamine", "Mansour",
            "Mor", "Mor Ndiaye", "Ndiaga", "Ndiogou", "Ngor",
            "Ousmane Sembène",

            "Pathé", "Pape Ibra", "Pape Malick", "Pape Moussa",
            "Pape Oumar", "Pape Samba", "Saliou", "Samba Laobé",
            "Seydina", "Seydou", "Sidy", "Souleymane", "Talla",
            "Tapha", "Thierno Amadou", "Youssou", "Yoro", "Youssouf",

            "Abdou Karim", "Abdou Rahmane", "Abdou Salam",
            "Abdoul Kader", "Abdoul Wahab", "Abdourahmane",
            "Abdoulaye Bamba", "Alioune Badara", "Amadou Bamba",
            "Cheikh Ahmadou", "El Hadji Malick", "El Hadji Oumar",
            "Ibrahima Sory", "Mamadou Lamine", "Mouhamed Lamine",
            "Pape Abdou", "Pape Birame", "Pape Fallou",
            "Samba Diop", "Seyni"
    };

    public static final String[] PRENOMS_F_SN = {
            "Aissatou", "Fatou", "Aminata", "Mariama", "Awa",
            "Khady", "Adama", "Ndeye", "Sokhna", "Mame",
            "Rokhaya", "Maguette", "Bineta", "Coumba", "Astou",
            "Dieynaba", "Fatoumata", "Mbayang", "Yacine", "Ndèye",
            "Khadija", "Seynabou", "Oumy", "Maty", "Fama",
            "Nafi", "Maimouna", "Hawa", "Dior", "Arame",

            "Mame Diarra", "Penda", "Saly", "Marème", "Ndeye Fatou",
            "Sokhna Aïda", "Daba", "Kiné", "Aïssatou", "Binta",
            "Mariam", "Safietou", "Rama", "Yandé", "Fatim",
            "Sira", "Néné", "Mousso", "Mame Fama", "Ouleye",

            "Aby", "Sophie", "Diarra", "Korka", "Fari",
            "Sokhna Marième", "Mame Astou", "Boury", "Aïda", "Ndeye Khady",
            "Yama", "Fanta", "Nafi", "Aminata", "Mame Sokhna",

            "Mame Awa", "Aminata Fall", "Ndeye Coumba", "Sokhna Bousso",
            "Fatou Binetou", "Mame Khady", "Ndeye Astou", "Sokhna Fatou",
            "Awa Ndiaye", "Mame Diarra", "Khadija", "Mame Seynabou",
            "Aminata Sow", "Ndeye Marième", "Sokhna Rokhaya",
            "Aïssatou", "Mame Fatou", "Ndeye Awa", "Sokhna Aminata",
            "Fatou Kiné", "Mame Bineta", "Ndeye Sokhna", "Awa Diop",
            "Mame Yacine", "Sokhna Astou", "Ndeye Khady", "Fatoumata",
            "Mame Rokhaya", "Awa Fall", "Ndeye Dior",

            "Sokhna Mame", "Mame Fanta", "Ndeye Penda", "Fatou Binta",
            "Awa Mariama"
    };

    public static final String[] NOMS_SN = {
            "Diop", "Ndiaye", "Fall", "Sow", "Diallo",
            "Ba", "Gueye", "Sarr", "Faye", "Sy",
            "Cisse", "Dieng", "Seck", "Mbaye", "Thiam",

            "Toure", "Gningue", "Diouf", "Sene", "Camara",
            "Kane", "Barry", "Samb", "Ndao", "Beye",
            "Ndour", "Balde", "Dione", "Lo", "Wade",

            "Niang", "Gassama", "Sagna", "Badiane", "Mané",
            "Diedhiou", "Coly", "Sonko", "Tendeng", "Badiane",
            "Coundoul", "Bocoum", "Dramé", "Sakho", "Keita",

            "Kebe", "Ly", "Gueye", "Niane", "Dia",
            "Ndoye", "Bâ", "Sall", "Tine", "Bousso",
            "Mbow", "Manga", "Fofana", "Sidibe", "Traore",

            "Kouyate", "Konate", "Sissoko", "Diarra", "Doumbia",
            "Sane", "Badji", "Bodian", "Bassene", "Diandy",
            "Bain", "Badiane", "Basse", "Bodian", "Boye",

            "Mbodj", "Mbengue", "Mendy", "Gomis", "Loum",
            "Khouma", "Sambou", "Ndiaye", "Diakhaté", "Niasse",
            "Sakho", "Sarr", "Ciss", "Gaye", "Diakhate",

            "Kandji", "Ndaw", "Diatta", "Kane", "Sagna",
            "Seydi", "Faty", "Bâ", "Ndao", "Sow"
    };

    public static final String[] NOMS_AFR = {
            // Afrique de l'Ouest
            "Diop", "Ndiaye", "Diallo", "Sow", "Fall",
            "Traore", "Keita", "Camara", "Toure", "Konate",
            "Sarr", "Gueye", "Faye", "Ba", "Cisse",
            "Ouattara", "Kone", "Coulibaly", "Bamba", "Diarra",
            "Mensah", "Boateng", "Owusu", "Osei", "Asante",
            "Agyeman", "Acheampong", "Adjei", "Okafor", "Okonkwo",
            "Adeyemi", "Adebayo", "Olawale", "Balogun", "Ibrahim",

            // Afrique centrale
            "Mokoko", "Mbala", "Ngoma", "Mabiala", "Nzinga",
            "Ilunga", "Kabeya", "Kasongo", "Tshibanda", "Kabila",
            "Lumumba", "Mobutu", "Bokassa", "Nkomo", "Mbuyi",

            // Afrique de l'Est
            "Kenyatta", "Odinga", "Kipchoge", "Mwangi", "Njoroge",
            "Wanjiku", "Kamau", "Muthoni", "Abebe", "Bekele",
            "Tesfaye", "Tadesse", "Haile", "Gebre", "Desta",

            // Afrique australe
            "Zulu", "Dlamini", "Nkosi", "Mthembu", "Mokoena",
            "Mahlangu", "Khumalo", "Ndlovu", "Molefe", "Modise",
            "Mokoena", "Sithole", "Shabalala", "Mabaso", "Mahlase",

            // Afrique du Nord
            "Hassan", "Hussein", "Abdelkader", "Benali", "Bensalem",
            "Benjelloun", "El Amrani", "Bouzid", "Mansouri", "Cherif",
            "Mahmoud", "Farouk", "Naguib", "Haddad", "Khalil"
    };

    public static final String[] PRENOMS_F_AFR = {

            // Afrique de l'Ouest
            "Aminata", "Fatou", "Aissatou", "Mariama", "Awa",
            "Mariam", "Rokhaya", "Seynabou", "Khady", "Coumba",
            "Adama", "Maimouna", "Nafi", "Bineta", "Astou",
            "Mame", "Sokhna", "Yacine", "Penda", "Aminata",
            "Ama", "Akosua", "Abena", "Adwoa", "Efua",

            // Afrique centrale
            "Makaya", "Merveille", "Grâce", "Espérance", "Prudence",
            "Divine", "Grâce-Marie", "Chancelle", "Ornella", "Nadège",
            "Esther", "Solange", "Clarisse", "Grâce-Anne", "Béatrice",

            // Afrique de l'Est
            "Aisha", "Zainab", "Halima", "Fatuma", "Nia",
            "Wanjiku", "Nyambura", "Akinyi", "Atieno", "Njeri",
            "Neema", "Zawadi", "Amina", "Mwanaisha", "Asante",

            // Afrique australe
            "Thandiwe", "Nomsa", "Lerato", "Naledi", "Precious",
            "Ayanda", "Zanele", "Nokuthula", "Thembi", "Busisiwe",
            "Nomvula", "Buhle", "Thandeka", "Lindiwe", "Nosipho",

            // Afrique du Nord
            "Amina", "Yasmine", "Salma", "Nour", "Leila",
            "Mariam", "Samira", "Khadija", "Imane", "Sofia",
            "Nadia", "Amira", "Malika", "Dounia", "Rania",

            // Autres prénoms africains
            "Chiamaka", "Adaeze", "Ngozi", "Chinwe", "Folake",
            "Yetunde", "Temitope", "Bolanle", "Abiola", "Oluwaseun"
    };


    public static final String[] PRENOMS_H_AFR = {

            // Afrique de l'Ouest
            "Mamadou", "Amadou", "Ibrahima", "Ousmane", "Moussa",
            "Cheikh", "Abdoulaye", "Malick", "Babacar", "Samba",
            "Koffi", "Kwame", "Kwaku", "Yaw", "Kojo",
            "Oluwaseun", "Adeyemi", "Chinedu", "Emeka", "Obinna",

            // Afrique centrale
            "Patrick", "Christian", "Junior", "Landry", "Armel",
            "Brice", "Gervais", "Fabrice", "Dieudonné", "Blaise",
            "Alain", "Cédric", "Trésor", "Hervé", "Serge",

            // Afrique de l'Est
            "Abebe", "Bekele", "Tesfaye", "Tadesse", "Haile",
            "Dawit", "Kebede", "Yonas", "Kipchoge", "Mwangi",
            "Kamau", "Juma", "Baraka", "Omari", "Jelani",

            // Afrique australe
            "Thabo", "Sipho", "Bongani", "Themba", "Sibusiso",
            "Mandla", "Nkosi", "Lwazi", "Bhekizizwe", "Mpho",
            "Tumelo", "Kagiso", "Tshepo", "Lerato", "Katlego",

            // Afrique du Nord
            "Ahmed", "Mohamed", "Youssef", "Omar", "Karim",
            "Hassan", "Amine", "Mehdi", "Rachid", "Tarek",
            "Khalil", "Hamza", "Anas", "Bilal", "Sofiane",

            // Autres prénoms africains
            "Chukwudi", "Ikenna", "Oghene", "Babajide", "Adebayo",
            "Olumide", "Olamide", "Kwabena", "Kofi", "Nnamdi"
    };


}

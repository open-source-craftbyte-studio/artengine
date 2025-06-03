package main.kotlin.com.dev.radziu.i18n

val pl = Pl()

class Pl : Lang() {
    init {
        translations["ui"] = mapOf(
            "exit" to "Wyjście",
            "return" to "Powrót",
            "settings" to "Ustawienia",
            "lang" to "Zmień język na Eng",
            "load" to "Wczytaj",
            "start" to "Start",
            "save_1" to "Zapis 1",
            "save_2" to "Zapis 2",
            "save_3" to "Zapis 3",
            "free_sp" to "Wolne SP:",
            "exp" to "EXP:",
            "lvl" to "LVL:",
            "energy_lvl" to "Energia:",
            "learning_lvl" to "Nauka:",
            "programming_lvl" to "Poziom programowania:",
            "graphics_lvl" to "Poziom grafiki:",
            "game_design_lvl" to "Poziom Game Designu:",
            "work_lvl" to "Pracowitość:",
            "energy" to "Energia:",
            "money" to "Hajs:",
            "monster" to "Monsterki:",
            "hunger" to "Głodny:",
            "yes" to "I to jak",
            "no" to "Niee",
        )

        translations["unique"] = mapOf(
            "anastazjaText" to "Cześć!",
            "alexText" to "Cześć!",
            "dorianText" to "Cześć!",
            "frogText" to "Jaki monsterek, wariacie?",
            "working" to "Pracuję",
            "tired" to "Jestem zmęczony, szefie!",
            "brokiee" to "Nie mam wystarczająco kasy!",
            "sleeping" to "Śpię",
            "pressFToReturn" to "Naciśnij F, aby wrócić do miasta",
            "pressFToEnter" to "Naciśnij F, aby wejść",
            "Door1" to "Naciśnij F, aby wejść do biblioteki",
            "Door2" to "Naciśnij F, aby wejść do pracowni graficznej",
            "Door3" to "Naciśnij F, aby wejść do pracowni programistycznej",
            "Door4" to "Naciśnij F, aby wejść do pracowni projektowej",
            "enterBursa" to "Naciśnij F, aby wejść do bursy",
            "enterSchool" to "Naciśnij F, aby wejść do szkoły",
            "enterShop" to "Naciśnij F, aby wejść do sklepu",
            "noMonsters" to "Nie mam już Monsterków, stary!",
            "lvlGain" to "Awansowałeś na poziom ",
            "cardText" to "Naciśnij F, aby podnieść",
            "bookText" to "Naciśnij F, aby podnieść",
            "designBoardText" to "Naciśnij F, aby podnieść",
            "pc_secund" to "Naciśnij F, aby stworzyć shadery",
            "pcp_secund" to "Naciśnij F, aby opracować AI",
            "pcd_secund" to "Naciśnij F, aby stworzyć GDO",
            "pcp_first" to "Naciśnij F, aby debugować kod",
            "pc_first" to "Naciśnij F, aby stworzyć rigging",
            "pcd_first" to "Naciśnij F, aby stworzyć dialogi",
            "pc_req_lvl_7" to "Wymagany poziom 7, aby stworzyć rigging",
            "pcp_req_lvl_7" to "Wymagany poziom 7, aby debugować kod",
            "pcd_req_lvl_7" to "Wymagany poziom 7, aby stworzyć dialogi",
            "pc_req_lvl_13" to "Wymagany poziom 13, aby stworzyć shadery",
            "pcp_req_lvl_13" to "Wymagany poziom 13, aby opracować AI",
            "pcd_req_lvl_13" to "Wymagany poziom 13, aby stworzyć GDO",
            "hoboText" to "Kierowniku...",
            "belferProgrammingText" to "Cześć!",
            "belferGraphicText" to "Cześć!",
            "belferDesignText" to "Cześć!",
            "rectorText" to "Naciśnij F, aby ukończyć grę",
            "learning" to "uczy się",
            "deskText" to "Naciśnij F aby zacząć nauke",
            "teacher_start_exam" to "Naciśnij F aby przystąpić do egzaminu:",
            "teacher_no_exam" to "Nie posiadasz wystarczająco wiedzy:",
            "graphic_design_material" to "Poznane materiały graficzne: ",
            "programming_material" to "Poznane materiały programistyczne: ",
            "design_material" to "Poznane materiały desginerskie: ",
            "esc_to_close" to "( naciśnij ESC by zamknąć )",
            "hungry" to "Jestem zbyt głodny by się uczyć",
            "sleep_brokiee" to "Nie stać mnie na dzisiejsze śniadanie",
            "finish_exam" to "Muszę ukończyć egzamin najpierw",
            "hobo_dev" to "Rozwinąłeś umiejętność",
            "hobo_request" to "Dej na piwo, no weź... tylko",
            "hobo_response" to "Mam tylko kartę, sorry ziomek",
            "buy_monster" to "Naciśnij F by kupić Monster'a",
            "buy_food" to "Naciśnij F by kupić jedzenie",
            "congratulation" to "Gratulacje!",
            "finish" to "( Naciśnij Esc by zakończyć grę )",
            "days_first" to "Udało Ci się skończyć grę w",
            "days_second" to "dni",
            "already_studied" to "Dzisiaj już się uczyłem",
            "lecture" to "Naciśnij F aby posłuchać wykładu",
            "already_lecture" to "Dzisiaj już słuchałem jednego wykładu",
            "tired_lecture" to "Jestem zbyt zmęczony aby wysłuchać wykładu",
            "hungry_lecture" to "Jestem zbyt głodny aby wysłuchać wykładu",
            "work_again" to "Nie mam zamiaru dzisiaj pracować drugi raz",
            "sleep" to "Naciśnij F, aby spać"
        )

        translations["days"] = mapOf(
            "0" to "Pon",
            "1" to "Wt",
            "2" to "Śr",
            "3" to "Czw",
            "4" to "Pt",
            "5" to "Sob",
            "6" to "Niedz",
        )

        translations["mission"] = mapOf(
            "new" to "Nowa misja dodana do dziennika.",
            "done" to "Misja ukończona.",
            "0" to mapOf(
                "title" to "Idź na apel rozpoczynający rok.",
                "desc" to "Idź do szkoły...",
            ),
            "1" to mapOf(
                "title" to "Pomóż Anastazji 1.",
                "desc" to "Anastazja zgubiła swoją kartę graficzną. Jest gdzieś na uczelni. Znajdź ją.",
            ),
            "2" to mapOf(
                "title" to "Pomóż Anastazji 2.",
                "desc" to "Anastazja ma problem z riggowaniem postaci. Osiągnij poziom 7 w grafice i jej pomóż.",
            ),
            "3" to mapOf(
                "title" to "Pomóż Anastazji 3.",
                "desc" to "Anastazja potrzebuje shadera do efektu oświetlenia, ale kompletnie utknęła. Osiągnij poziom 13 w grafice i jej pomóż.",
            ),
            "4" to mapOf(
                "title" to "Pomóż Dorianowi 1.",
                "desc" to "Dorian zamówił książkę o wzorcach projektowych, ale ktoś ją wypożyczył, zanim zdążył ją przeczytać. Znajdź książkę.",
            ),
            "5" to mapOf(
                "title" to "Pomóż Dorianowi 2.",
                "desc" to "Maszyna stanów Doriana nie działa poprawnie. Osiągnij poziom 7 w programowaniu i napraw ją.",
            ),
            "6" to mapOf(
                "title" to "Pomóż Dorianowi 3.",
                "desc" to "Dorian tworzy AI przeciwników, ale jest ono nieprzewidywalne. Osiągnij poziom 13 w programowaniu i je popraw.",
            ),
            "7" to mapOf(
                "title" to "Pomóż Alexowi 1.",
                "desc" to "Alex zgubił swoją tablicę prototypową z notatkami do level designu. Powinna być gdzieś w klasie. Znajdź ją.",
            ),
            "8" to mapOf(
                "title" to "Pomóż Alexowi 2.",
                "desc" to "Alex potrzebuje pomocy w napisaniu epickiego dialogu kończącego misję. Osiągnij poziom 7 w game designie i mu pomóż.",
            ),
            "9" to mapOf(
                "title" to "Pomóż Alexowi 3.",
                "desc" to "Alex musi ukończyć Game Design Overview, ale potrzebuje wsparcia. Osiągnij poziom 13 w game designie i mu pomóż.",
            ),
            "10" to mapOf(
                "title" to "Kup i wypij jednego Monstera w Żabce.",
                "desc" to "Do dna.",
            ),
            "11" to mapOf(
                "title" to "Egzamin z grafiki 1.",
                "desc" to "Zdaj pierwszy egzamin z grafiki.",
            ),
            "12" to mapOf(
                "title" to "Egzamin z programowania 1.",
                "desc" to "Zdaj pierwszy egzamin z programowania.",
            ),
            "13" to mapOf(
                "title" to "Egzamin z game designu 1.",
                "desc" to "Zdaj pierwszy egzamin z game designu.",
            ),
            "14" to mapOf(
                "title" to "Egzamin z grafiki 2.",
                "desc" to "Zdaj drugi egzamin z grafiki.",
            ),
            "15" to mapOf(
                "title" to "Egzamin z programowania 2.",
                "desc" to "Zdaj drugi egzamin z programowania.",
            ),
            "16" to mapOf(
                "title" to "Egzamin z game designu 2.",
                "desc" to "Zdaj drugi egzamin z game designu.",
            ),
            "17" to mapOf(
                "title" to "Egzamin z grafiki 3.",
                "desc" to "Zdaj trzeci egzamin z grafiki.",
            ),
            "18" to mapOf(
                "title" to "Egzamin z programowania 3.",
                "desc" to "Zdaj trzeci egzamin z programowania.",
            ),
            "19" to mapOf(
                "title" to "Egzamin z game designu 3.",
                "desc" to "Zdaj trzeci egzamin z game designu.",
            ),
            "20" to mapOf(
                "title" to "Wróć do rektora by ukończyć rok szkolny.",
                "desc" to "Gdy ukończysz wszystkie egzaminy wróć do rektora by ukoczyć grę.",
            ),
        )

        translations["help"] = mapOf(
            "text" to "Pomoc $fill_and_space" +
                    "Menu pomocy: H $fill_and_space" +
                    "Interakcja: F $fill_and_space" +
                    "Ruch: WASD $fill_and_space" +
                    "Sprint: Shift $fill_and_space" +
                    "Zadania: J $fill_and_space" +
                    "Drzewko umiejętności: O $fill_and_space" +
                    "Kup Monstera: F przy kasie/automacie $fill_and_space" +
                    "Wypij Monstera: I $fill_and_space" +
                    "Zjedz jedzenie: F przy lodówce $fill_and_space" +
                    "Praca: P przy kasie $fill_and_space",
        )

        translations["note"] = mapOf(
            "welcome" to "Witaj w mieście, Nikodem. $fill_and_space" +
                    "Nowy rok akademicki na CDV właśnie się zaczyna. $fill_and_space" +
                    "Otwórz menu pomocy klawiszem H, aby poznać sterowanie. $fill_and_space" +
                    "Plotka głosi, że nocami przy Żabce kręci się żul, który za drobną opłatą pomaga studentom CDV. $fill_and_space" +
                    "Powodzenia!",
            "dormitory_note" to "Jesteś w akademiku. $fill_and_space" +
                    "Możesz tu odpocząć, przespać się i zregenerować siły. $fill_and_space" +
                    "W lodówce znajdziesz jedzenie, a przy biurku możesz się uczyć. $fill_and_space" +
                    "Dbaj o energię i wiedzę – przydadzą się na zajęciach.",
            "school_note" to "Witaj w szkole. $fill_and_space" +
                    "Tutaj możesz uczestniczyć w wykładach, poznawać innych studentów i zdawać egzaminy u wykładowców. $fill_and_space" +
                    "W automatach znajdziesz Monterki. $fill_and_space" +
                    "Szkoła otwarta jest od poniedziałku do piątku w godzinach 8:00–16:00.",
            "shop_note" to "To lokalna Żabka. $fill_and_space" +
                    "Możesz tu pracować i kupować Monterki. $fill_and_space" +
                    "Hot-doga też zamówisz. $fill_and_space" +
                    "Żabka czynna jest codziennie od 6:00 do 22:00. $fill_and_space" +
                    "Po zmroku wokół sklepu pojawia się żul – może zaoferować Ci pomoc za niewielką opłatą."
        )

        translations["dialog"] = mapOf(
            "0" to mapOf(
                "0" to "Wiesz, że mieliśmy zapas Monsterów.",
                "1" to "Wypicie takiego Monstera odnawia trochę twojej energii.",
                "2" to "Muszę spróbować.",
            ),
            "anastazja_1" to mapOf(
                "0" to "Oh! Hej, zaczekaj! Kim jesteś? Chyba się jeszcze nie poznaliśmy!",
                "1" to "Uh, jestem Nikodem. Nowy student.",
                "2" to "Nie wierzę! Nowy? W końcu!",
                "3" to "Zaczynałam się czuć, jakbym była jedyną osobą, która naprawdę dba tu o grafikę!",
                "4" to "Jestem Anastazja, studentka grafiki. Zajmuję się teksturami, animacjami, shaderami—w zasadzie sprawiam, że rzeczy wyglądają ładnie!",
                "5" to "No... kiedy akurat wszystko się nie psuje, co dzieje się dość często.",
                "6" to "Brzmi chaotycznie.",
                "7" to "Oj, nie masz pojęcia. A skoro już mowa o chaosie, to, uh... mam pewien problem.",
                "8" to "Skoro oboje jesteśmy w game devie, może mógłbyś mi pomóc?",
                "9" to "Słucham.",
                "10" to "Dobra, sprawa jest taka—zgubiłam swoją kartę graficzną.",
                "11" to "Znowu.",
                "12" to "I nie mogę nic renderować bez niej! Ostatni raz widziałam ją, gdy pracowałam w laboratorium, ale teraz po prostu... zniknęła.",
                "13" to "Zgubiłaś swoją kartę graficzną? Jak można... nieważne.",
                "14" to "Gdzie powinienem zacząć szukać?",
                "15" to "Myślę, że zostawiłam ją gdzieś w laboratorium.",
                "16" to "Albo w strefie wspólnej?",
                "17" to "Albo... uh... może w moim plecaku? Ugh, to niedobrze. Pomożesz mi ją znaleźć?",
                "18" to "Dobra, poszukam.",
            ),
            "anastazja_2" to mapOf(
                "0" to "Znalazłem. Była pod stertą papierów na twoim biurku.",
                "1" to "CO?!",
                "2" to "O wow. Okej, to w sumie ma sens... jako tako.",
                "3" to "Jesteś moim wybawcą, serio! Byłam o krok od załamania nerwowego.",
                "4" to "Teraz w końcu mogę znów pracować!",
                "5" to "Nie ma problemu!",
                "6" to "....",
                "7" to "Ummm... Nikodem? Kiedykolwiek próbowałeś riggować postać?",
                "8" to "Nie. Ale zakładam, że to skomplikowane?",
                "9" to "Oj, nie masz pojęcia.",
                "10" to "Przysięgam, riggowanie to jak gra w Jengę, ale jeśli coś pójdzie nie tak, cały model zamienia się w koszmar rodem z Lovecrafta.",
                "11" to "Muszę to skończyć, ale mój mózg już się gotuje.",
                "12" to "Jak osiągniesz poziom 7 w grafice, mógłbyś mi pomóc?",
                "13" to "Jasne, dam ci znać, jak będę gotowy.",
            ),
            "anastazja_3" to mapOf(
                "0" to "Dobra, myślę, że mam to.",
                "1" to "Wagi były całkowicie pomieszane, ale je naprawiłem.",
                "2" to "O mój Boże, TAK!",
                "3" to "Ale... ten projekt nadal potrzebuje shadera...",
                "4" to "Shader? Do czego?",
                "5" to "Efektu oświetlenia w scenie.",
                "6" to "Myślałam, że zrobię to sama, ale po dwóch godzinach patrzenia na GLSL mój mózg zamienił się w zupę.",
                "7" to "Jeśli osiągniesz poziom 13 w grafice, proszę, PROSZĘ mi pomóż, zanim kompletnie oszaleję!",
                "8" to "Dobra, zobaczę, co da się zrobić, jak tam dotrę.",
            ),
            "anastazja_4" to mapOf(
                "0" to "Dobra, oto shader. Powinien działać z twoją sceną.",
                "1" to "Nie wierzę—jest IDEALNY!",
                "2" to "Oświetlenie wygląda niesamowicie! Jak ty to w ogóle robisz?!",
                "3" to "Oficjalnie jesteś moim czarodziejem shaderów. Nie ma odwrotu!",
            ),
            "dorian_1" to mapOf(
                "0" to "Oh, hej. Ty jesteś Nikodem, prawda?",
                "1" to "Tak, to ja. A ty?",
                "2" to "Dorian. Student programowania. Grzebię w kodzie, psuję go, naprawiam i tak w kółko.",
                "3" to "Brzmi... fajnie?",
                "4" to "Jest, kiedy wszystko działa. A skoro o tym mowa, potrzebuję twojej pomocy.",
                "5" to "Jaki problem?",
                "6" to "Zamówiłem książkę o wzorcach projektowych, ale zanim zdążyłem ją otworzyć, ktoś ją 'pożyczył'.",
                "7" to "Myślę, że nadal może być w bibliotece albo w strefie wspólnej. Mógłbyś ją znaleźć?",
                "8" to "Dobra, poszukam."
            ),
            "dorian_2" to mapOf(
                "0" to "Masz, znalazłem twoją książkę.",
                "1" to "O, super. W końcu będę mógł ją w spokoju przeczytać.",
                "2" to "Nie ma za co. Co w niej takiego specjalnego?",
                "3" to "To zbiór najlepszych wzorców programistycznych. Wiesz, jak Singleton, Fabryka, Obserwator...",
                "4" to "Oh, tak, coś tam o nich słyszałem.",
                "5" to "Tak, one ratują życie. A skoro mowa o ratowaniu... moja maszyna stanów NIE działa poprawnie.",
                "6" to "Maszyna stanów? Brzmi skomplikowanie?",
                "7" to "Tak. Działa... dopóki nie działa. Jeśli osiągniesz poziom 7 w programowaniu, mógłbyś pomóc mi to debugować?",
                "8" to "Brzmi jak wyzwanie. Wrócę, jak będę gotowy."
            ),
            "dorian_3" to mapOf(
                "0" to "Dobra, przejrzałem twoją maszynę stanów. Znalazłem problem.",
                "1" to "Tak? Co to było?",
                "2" to "Warunek przejścia był zawsze prawdziwy, więc losowo pomijało stany.",
                "3" to "Ugh. Klasyka. Wiedziałem, że coś jest nie tak.",
                "4" to "Powinno już działać poprawnie.",
                "5" to "Sprawdźmy... Tak, teraz jest o wiele lepiej. Dobra robota, Nikodem.",
                "6" to "Mówiłem, że to ogarnę.",
                "7" to "Dobra, skoro idzie ci tak dobrze... Mam jeszcze jedną sprawę.",
                "8" to "O nie. Co tym razem?",
                "9" to "AI. Sztuczna inteligencja przeciwników. Moja pierwsza wersja jest... nieprzewidywalna.",
                "10" to "Nieprzewidywalna jak?",
                "11" to "Czasami po prostu stoi w miejscu. Innym razem pędzi na ciebie jak potwór z horroru.",
                "12" to "Okej, tak, to faktycznie problem.",
                "13" to "Dokładnie. Jeśli osiągniesz poziom 13, mógłbyś pomóc mi sprawić, żeby było naprawdę *inteligentne*?",
                "14" to "Dobra, wrócę, jak tam dotrę."
            ),
            "dorian_4" to mapOf(
                "0" to "Dobra, AI naprawione. Teraz działa według logiki, a nie jakby było opętane.",
                "1" to "Zobaczmy... Whoa, to faktycznie działa.",
                "2" to "Reaguje poprawnie, porusza się tak, jak powinno... Tak, to o wiele lepsze.",
                "3" to "Mówiłem, że to ogarnę.",
                "4" to "Cholera, Nikodem. Naprawdę się na tym znasz.",
                "5" to "Nieźle jak na pierwszorocznego studenta, co?",
                "6" to "Tak, chyba cię tu zatrzymam. Może nawet kiedyś pozwolę ci znowu dotknąć mojego kodu.",
                "7" to "No proszę, jaki zaszczyt.",
                "8" to "Dobra, dobra. Dzięki za pomoc."
            ),
            "alex_1" to mapOf(
                "0" to "Hej, hej! Ty musisz być Nikodem, prawda?",
                "1" to "Tak, to ja. A ty?",
                "2" to "Alex! Student game designu, król notatek na post-itach i nieoficjalny uzależniony od kawy.",
                "3" to "Game design, huh? Czyli ustalasz zasady?",
                "4" to "Dokładnie! Bez mnie to tylko zbiór kodu i assetów dryfujących w chaosie.",
                "5" to "Racja... więc czego potrzebujesz?",
                "6" to "Zgubiłem coś bardzo ważnego—moją tablicę prototypową z notatkami.",
                "7" to "Mówisz o... fizycznej tablicy?",
                "8" to "Tak! Miałem na niej wszystkie szkice level designu, ale teraz jej nie ma. Pewnie gdzieś w klasie.",
                "9" to "Mógłbyś mi pomóc ją znaleźć?",
                "10" to "Dobra, poszukam."
            ),
            "alex_2" to mapOf(
                "0" to "Znalazłem twoją tablicę.",
                "1" to "TAK! Jesteś bohaterem, Nikodem!",
                "2" to "Więc, co takiego jest na tej tablicy?",
                "3" to "Tylko najbardziej genialne koncepcje level designu, jakie kiedykolwiek powstały! A przynajmniej tak sobie wmawiam.",
                "4" to "Jasne...",
                "5" to "Skoro już mowa o geniuszu, mam jeszcze jedną prośbę.",
                "6" to "Oczywiście, że tak.",
                "7" to "Potrzebuję pomocy przy pisaniu dialogu na zakończenie misji. Ale nie byle jakiego dialogu... musi być *epicki!*",
                "8" to "Mogę pomóc, ale czemu akurat ja?",
                "9" to "Bo jesteś studentem! I bo totalnie nie chcę robić tego sam. Ale najpierw musisz mieć poziom 7 w game designie.",
                "10" to "Dobra, wrócę, jak będę gotowy."
            ),
            "alex_3" to mapOf(
                "0" to "Dobra, oto dialog.",
                "1" to "Daj zobaczyć... O! To jest *tak* dobre!",
                "2" to "Mówiłem, że to ogarnę.",
                "3" to "Okej, okej, oficjalnie ufam twoim umiejętnościom pisarskim.",
                "4" to "To niebezpieczna ilość władzy, którą mi dajesz.",
                "5" to "Eh, zaryzykuję. A skoro już mowa o pisaniu...",
                "6" to "No dalej, mów...",
                "7" to "Potrzebuję pomocy przy Game Design Overview. TYM WIELKIM.",
                "8" to "Pełne GDO? To poważna sprawa.",
                "9" to "Tak, i jest tego mnóstwo. Jeśli osiągniesz poziom 13, naprawdę przydałoby mi się twoje wsparcie.",
                "10" to "Dobra, dam ci znać, jak tam dotrę."
            ),
            "alex_4" to mapOf(
                "0" to "Dobra, GDO skończone. To było intensywne.",
                "1" to "Nie mów! Ale spójrz na to! Jest piękne!",
                "2" to "Zdecydowanie za bardzo się tym ekscytujesz.",
                "3" to "No weź, to jest plan naszej gry! Tworzymy historię!",
                "4" to "Skoro tak mówisz...",
                "5" to "Tak, mówię. I przy okazji... dzięki, Nikodem. Serio.",
                "6" to "Nie ma sprawy. To teraz już koniec?",
                "7" to "Na razie! Ale nie przyzwyczajaj się za bardzo, bo mogę cię jeszcze potrzebować.",
                "8" to "Tak, domyśliłem się."
            ),
            "rector_1" to mapOf(
                "0" to "Nikodem, prawda? Witaj na uczelni. No, to pierwszy krok masz już za sobą – przyszedłeś.",
                "1" to "Zobaczysz, że to miejsce wciąga szybciej niż najlepsza gra.",
                "2" to "Może teraz wszystko wydaje się trochę przytłaczające – nowe twarze, nowe zasady, nowe wyzwania.",
                "3" to "Ale powiem ci jedno: ten kierunek to nie tylko egzaminy i zaliczenia.",
                "4" to "To przede wszystkim ludzie, których tu poznasz i projekty, które wspólnie stworzycie.",
                "5" to "Oczywiście, formalności są nieuniknione – żeby przejść dalej, musisz zdać swoje przedmioty.",
                "6" to "Od teorii po praktykę. Ale równie ważne jest to, co zbudujesz poza samymi ocenami.",
                "7" to "Tworzenie gier to nie sprint, to maraton – pełen błędów, poprawek i niespodzianek.",
                "8" to "Za parę lat możesz być ekspertem od kodu, designu czy grafiki.",
                "9" to "Ale jeśli będziesz tym, kto umie współpracować i kogo inni chcą mieć w zespole – ",
                "10" to "wtedy masz prawdziwą przewagę.",
                "11" to "A teraz – czas się rozejrzeć. Hol to nie jest miejsce, gdzie dzieje się prawdziwa magia.",
                "12" to "Sala graficzna, laboratoria – to tam zaczyna się twoja podróż.",
                "13" to "Powodzenia, Nikodem. Będziemy obserwować twoje postępy."
            ),
            "rector_2" to mapOf(
                "0" to "No proszę, proszę… Nikodem. Wyglądasz inaczej niż na początku roku.",
                "1" to "Wiesz, to ciekawe – jak człowiek się zmienia, kiedy przejdzie przez ogień pierwszego roku.",
                "2" to "Pamiętam, jak stałeś tutaj po raz pierwszy. Może trochę zagubiony,",
                "3" to "może zastanawiający się, czy dobrze trafiłeś. A teraz? Teraz już wiesz.",
                "4" to "Wiesz, czym jest prawdziwa nauka. Wiesz, że teoria to jedno, ale praktyka…",
                "5" to "praktyka to zupełnie inna bestia. Widziałem, jak pracowałeś nad projektami,",
                "6" to "jak walczyłeś z bugami, jak – czasem – kląłeś pod nosem, kiedy coś nie działało.",
                "7" to "Ale widziałem też, jak uczyłeś się na błędach, jak stawałeś się częścią tej społeczności.",
                "8" to "Gratulacje, Nikodem. Przeszedłeś kolejny poziom swojego życia.",
                "9" to "Teraz czas na następny."
            ),
        )
    }
}
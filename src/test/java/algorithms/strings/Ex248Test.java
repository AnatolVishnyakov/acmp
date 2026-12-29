package algorithms.strings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.EnumSet;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <b>Входные данные</b></br>
 * Во входном файле INPUT.TXT записана одна строка текста, состоящая не более чем из 200 символов:
 * <ul>
 *     <li>
 *         английских строчных и заглавных букв, пробелов и знаков препинания</br>
 *         (точка, запятая, вопросительный и восклицательный знаки, двоеточие, тире, точка с запятой,</br>
 *         открывающаяся и закрывающаяся скобки, апострофы, кавычки)
 *     </li>
 *     <li>Заглавные буквы могут встречаться только в начале слова.</li>
 *     <li>Нигде подряд не могут стоять два пробела.</li>
 *     <li>В начале и в конце строки не может стоять пробел.</li>
 *     <li>Слова отделяются друг от друга пробелами и/или знаками препинания.</li>
 * </ul>
 *
 * <b>Выходные данные</b></br>
 * В выходной файл OUTPUT.TXT нужно выдать преобразованную строку при ограничениях:
 * <ul>
 *     <li>
 *         начинаться с заглавной буквы должны те и только те слова,
 *         которые начинались с заглавной буквы в исходном тексте;
 *     </li>
 *     <li>не должно встречаться двух пробелов подряд;</li>
 *     <li>
 *         пробелы между словами и знаками препинания должны остаться там и только там,
 *         где они были в исходной строке, в начале и в конце строки пробелов быть не должно.
 *     </li>
 * </ul>
 */
class Ex248Test {

    /**
     * <b>Год 1: Замена буквы "c"</b>
     * <ul>
     *   <li>"ci" и "ce" → "si" и "se"</li>
     *   <li>"ck" → опускается</li>
     *   <li>в остальных случаях → "k"</li>
     * </ul>
     * Все замены производятся строго слева направо.
     * Например: "success" → "suksess", "cck" → "kk".
     */
    @ParameterizedTest
    @CsvSource(
            value = {
                    "ci -> si",
                    "Ci -> Si",
                    "-ci- -> -si-",
                    " ci  ->  si ",
                    "ce -> se",
                    "Ce -> Se",
                    "-ce- -> -se-",
                    " ce  ->  se ",
                    "ck -> k",
                    "Ck -> K",
                    " ck  ->  k ",
                    "c -> k",
                    "C -> K",
                    " c  ->  k ",
                    "cck -> kk",
                    "success -> suksess",
                    "ccci -> kksi",
                    "Ccci -> Kksi",
                    "ccce -> kkse",
                    "Ccce -> Kkse",
                    "cccccc -> kkkkkk",
                    "Cccccc -> Kkkkkk",

                    "ca -> ka",
                    "co -> ko",
                    "cu -> ku",
                    "cat -> kat",
                    "car -> kar",
                    "cup -> kup",

                    "ace -> ase",
                    "ice -> ise",
                    "race -> rase",
                    "peace -> pease",
                    "dance -> danse",

                    "cc -> kk",
                    "Cc -> Kk",
                    "ccc -> kkk",
                    "cci -> ksi",
                    "Cci -> Ksi",
                    "cce -> kse",

                    "ckck -> kk",
                    "ckc -> kk",
                    "cka -> ka",
                    "cke -> ke",
                    "cki -> ki",
                    "ack -> ak",
                    "ick -> ik",
                    "back -> bak",
                    "kick -> kik",
                    "clock -> klok",
                    "Clock -> Klok",

                    "cacao -> kakao",
                    "coca -> koka",
                    "circle -> sirkle",
                    "Circle -> Sirkle",
                    "accept -> aksept",
                    "accuse -> akkuse",
                    "soccer -> sokser",
                    "occur -> okkur",

                    "hello -> hello",
                    "world -> world",
                    "a -> a",

                    "cece -> sese",
                    "Cece -> Sese",
                    "cici -> sisi",
                    "ckce -> kse",
                    "ceck -> sek",
                    "' ' -> ''",
                    "'' -> ''",
            },
            delimiterString = "->"
    )
    void year1(String in, String expectedResult) {
        String actualResult = Ex248.year1(in).get();
        assertEquals(expectedResult, actualResult);
    }

    /**
     * <b>Год 2: Удаление удвоенных букв</b>
     * <ul>
     *   <li>"ee" → "i"</li>
     *   <li>"oo" → "u"</li>
     *   <li>остальные удвоенные → одна буква</li>
     * </ul>
     * Замены выполняются строго слева направо.
     * Например: "ooo" → "uo", "oou" → "u", "iee" → "i".
     */
    @ParameterizedTest
    @CsvSource(
            value = {
// Базовые удвоения ee и oo
                    "ee -> i",
                    "oo -> u",
                    "Ee -> I",
                    "Oo -> U",

                    // Остальные удвоения → одна буква
                    "aa -> a",
                    "bb -> b",
                    "cc -> c",
                    "dd -> d",
                    "ff -> f",
                    "gg -> g",
                    "hh -> h",
                    "ii -> i",
                    "ll -> l",
                    "mm -> m",
                    "nn -> n",
                    "pp -> p",
                    "rr -> r",
                    "ss -> s",
                    "tt -> t",
                    "uu -> u",
                    "vv -> v",
                    "zz -> z",

                    // Заглавные
                    "Aa -> A",
                    "Bb -> B",
                    "Ll -> L",
                    "Ss -> S",

                    // Тройные (слева направо)
                    "ooo -> uo",
                    "eee -> ie",
                    "aaa -> a",
                    "lll -> l",
                    "sss -> s",

                    // Четверные и более
                    "Aaaa -> A",
                    "Oooo -> U",
                    "Eeeee -> Ie",
                    "oooo -> u",
                    "eeee -> i",
                    "aaaaa -> a",
                    "llll -> l",

                    // Цепочки из условия
                    "oou -> u",
                    "iee -> i",
                    "eei -> i",
                    "ooi -> ui",
                    "uoo -> u",

                    // Смешанные удвоения
                    "aabb -> ab",
                    "eeff -> if",
                    "ooll -> ul",
                    "llss -> ls",
                    "sstt -> st",

                    // Слова
                    "hello -> helo",
                    "book -> buk",
                    "look -> luk",
                    "feel -> fil",
                    "good -> gud",
                    "food -> fud",
                    "room -> rum",
                    "tree -> tri",
                    "free -> fri",
                    "green -> grin",
                    "sleep -> slip",
                    "keep -> kip",
                    "need -> nid",
                    "speed -> spid",
                    "football -> futbal",
                    "balloon -> balun",

                    // Без удвоений (не меняется)
                    "abc -> abc",
                    "test -> test",
                    "word -> word",
                    "a -> a",

                    // Несколько пар в слове
                    "beekeeper -> bikiper",
                    "roommate -> rumate",

                    // Пустая строка
                    "' '->' '",
            },
            delimiterString = "->"
    )
    void year2(String in, String expectedResult) {
        StringBuilder sb = new StringBuilder(in);
        EnumSet<Ex248.WordFlag> flags = EnumSet.noneOf(Ex248.WordFlag.class);

        Ex248.WordInProcess wordInProcess = new Ex248.WordInProcess(sb, flags);
        var actualResult = Ex248.year2(wordInProcess).get();

        assertEquals(expectedResult, actualResult);
    }

    /**
     * <b>Год 3: Удаление "e" в конце слова</b><br>
     * Буква "e" опускается в конце слова, если она не единственная буква в слове.
     *
     */
    @ParameterizedTest
    @CsvSource(
            value = {
                    // Базовые случаи — удаление e в конце
                    "ololoshe -> ololosh",
                    "the -> th",
                    "table -> tabl",
                    "name -> nam",
                    "home -> hom",
                    "time -> tim",
                    "made -> mad",
                    "take -> tak",
                    "come -> com",
                    "give -> giv",
                    "live -> liv",

                    // Заглавные в начале
                    "The -> Th",
                    "Table -> Tabl",
                    "Name -> Nam",
                    "Home -> Hom",

                    // e — единственная буква (НЕ удаляется)
                    "e -> e",
                    "E -> E",

                    // Не заканчивается на e (не меняется)
                    "cat -> cat",
                    "dog -> dog",
                    "th -> th",
                    "an -> an",
                    "word -> word",
                    "test -> test",

                    // Несколько слов
                    "e ololo -> e ololo",
                    "the cat -> th cat",
                    "table name -> tabl nam",
                    "give me -> giv m",
                    "home alone -> hom alon",
                    "e e e -> e e e",
                    "the the the -> th th th",

                    // Короткие слова с e
                    "me -> m",
                    "we -> w",
                    "he -> h",
                    "be -> b",
                    "re -> r",
                    "Me -> M",
                    "We -> W",

                    // Пустая строка и пробелы
                    "''->''",
                    "e  -> e",
                    "'  ' -> ''",

                    // Слова без букв (только e в конце после преобразований)
                    "ee -> e",

                    // Двойное e в конце (но это уже после year2, так что маловероятно)
                    "ilee -> ile",

                    // Смешанные случаи
                    "a e i -> a e i",
                    "the a an -> th a an",
                    "cake pie -> cak pi",
            },
            delimiterString = "->"
    )
    void year3(String in, String expectedResult) {
        StringBuilder sb = new StringBuilder(in);
        EnumSet<Ex248.WordFlag> flags = EnumSet.noneOf(Ex248.WordFlag.class);

        Ex248.WordInProcess wordInProcess = new Ex248.WordInProcess(sb, flags);
        var actualResult = Ex248.year3(wordInProcess).get();

        assertEquals(expectedResult, actualResult);
    }

    /**
     * <b>Год 4: Удаление артиклей</b><br>
     * Удаляются артикли "a", "an" и "the", если они являются отдельными словами.
     * Например: "the table" → "tabl", "aaaaa" → "a" (остается, так как изначально не было артиклем).
     */
    @ParameterizedTest
    @CsvSource(
            value = {
                    // Артикль "a"
                    "a -> '' -> false",
                    "A -> '' -> false",
                    "a a a -> '' -> false",
                    "A a a -> '' -> false",
                    "a table -> table -> false",
                    "table a -> table -> false",

                    // Артикль "an"
                    "an -> '' -> false",
                    "An -> '' -> false",
                    "an an an -> '' -> false",
                    "An an an -> '' -> false",
                    "an table -> table -> false",
                    "table an -> table -> false",

                    // Артикль "th" (бывший "the", REMOVED_E = true)
                    "th -> '' -> true",
                    "Th -> '' -> true",
                    "th th th -> '' -> true",
                    "Th th th -> '' -> true",
                    "th table -> table -> true",
                    "table th -> table -> true",

                    // "th" НЕ удаляется, если REMOVED_E = false (это не артикль)
                    "th -> th -> false",
                    "Th -> Th -> false",
                    "th cat -> th cat -> false",

                    // "a" и "an" НЕ удаляются, если REMOVED_E = true (были изменены)
                    "a -> a -> true",
                    "an -> an -> true",
                    "a cat -> a cat -> true",
                    "an cat -> an cat -> true",

                    // Смешанные артикли (одинаковый флаг для всех слов)
                    "a an -> '' -> false",
                    "an a -> '' -> false",
                    "th th -> '' -> true",

                    // Слова, похожие на артикли, но не артикли
                    "ant -> ant -> false",
                    "ant -> ant -> true",
                    "at -> at -> false",
                    "than -> than -> true",
                    "that -> that -> true",
                    "them -> them -> true",

                    // Артикли с апострофами
                    "'a' -> '' -> false",
                    "'A' -> '' -> false",
                    "'an' -> '' -> false",
                    "'th' -> '' -> true",

                    // Пробелы
//                    "'     ' -> '' -> false",
//                    "'  ' -> '' -> false",

                    // Артикль между словами
                    "cat a dog -> cat dog -> false",
                    "cat an dog -> cat dog -> false",
                    "cat th dog -> cat dog -> true",

                    // Несколько слов, только часть — артикли
                    "a big cat -> big cat -> false",
                    "th big cat -> big cat -> true",
                    "big a cat -> big cat -> false",
                    "big cat a -> big cat -> false",

                    // Все слова — артикли
                    "a a a a -> '' -> false",
                    "an an an an -> '' -> false",
                    "th th th th -> '' -> true",

                    // Пустая строка
                    "'' -> '' -> false",
                    "'' -> '' -> true",
            },
            delimiterString = "->"
    )
    void year4(String in, String expectedResult, boolean changed) {
        StringBuilder sb = new StringBuilder(in);
        EnumSet<Ex248.WordFlag> flags = changed
                ? EnumSet.of(Ex248.WordFlag.REMOVED_E)
                : EnumSet.noneOf(Ex248.WordFlag.class);

        Ex248.WordInProcess wordInProcess = new Ex248.WordInProcess(sb, flags);
        var actualResult = Ex248.year4(wordInProcess).get();

        assertEquals(expectedResult, actualResult);
    }

    @Test
    void all() {
        assertEquals("A", Ex248.all("Aaaaaa"));
        assertEquals("kakao and kofi", Ex248.all("cacao and coffee"));
        assertEquals("Sinderela! Wher Is Dres???", Ex248.all("Cinderella! Where Is The Dress???"));
        assertEquals("'' is leter", Ex248.all("'A' is a letter"));
        assertEquals("sukses", Ex248.all("success"));
        assertEquals("", Ex248.all("A the an"));

        assertEquals("!!!Helo!!!--\"word\"", Ex248.all("!!!Hello!!!A-the-\"word\""));
        assertEquals("A then k", Ex248.all("Aaaa then the ckckck"));
        assertEquals("\"\"-", Ex248.all("\"A\"-the an"));
        assertEquals("Papa Keks", Ex248.all("Papa Ckeks"));
        assertEquals("Kakao And Kofi", Ex248.all("Cacao And Coffee"));

        assertEquals("'e'e'", Ex248.all("'e'e'"));
        assertEquals("\"e\"e\"", Ex248.all("\"e\"e\""));
        assertEquals("!e!e!", Ex248.all("!e!e!"));
        assertEquals(".e.e.", Ex248.all(".e.e."));
        assertEquals(",e,e,", Ex248.all(",e,e,"));

        assertEquals("", Ex248.all("the the the"));
        assertEquals("", Ex248.all("a a a"));
        assertEquals("", Ex248.all("an an an"));

        assertEquals("", Ex248.all("   "));
        assertEquals("' '", Ex248.all("'   '"));
        assertEquals("' '", Ex248.all("'  '"));

        assertEquals("ololoshka", Ex248.all(" ololoshka "));

        // Артикль в начале строки — после удаления пробел оказывается в начале
        assertEquals("kat", Ex248.all("a cat"));
        assertEquals("kat", Ex248.all("an cat"));
        assertEquals("kat", Ex248.all("the cat"));

        // Артикль в конце строки — после удаления пробел оказывается в конце
        assertEquals("kat", Ex248.all("cat a"));
        assertEquals("kat", Ex248.all("cat an"));
        assertEquals("kat", Ex248.all("cat the"));

        // Артикль в середине — после удаления образуется двойной пробел
        assertEquals("kat dog", Ex248.all("cat the dog"));
        assertEquals("kat dog", Ex248.all("cat a dog"));
        assertEquals("kat dog", Ex248.all("cat an dog"));

        // Несколько артиклей подряд (разделённые знаками препинания)
        assertEquals(",", Ex248.all("a,the"));
        assertEquals("-", Ex248.all("the-a"));
        assertEquals(".", Ex248.all("an.the"));
        assertEquals("!!", Ex248.all("!the!"));

        // Артикли со знаками препинания — знак препинания как разделитель слов
        assertEquals(",kat", Ex248.all("the,cat"));
        assertEquals("kat,", Ex248.all("cat,a"));
        assertEquals(",kat,", Ex248.all("a,cat,the"));

        // Все слова — артикли (результат пустой)
        assertEquals("", Ex248.all("a"));
        assertEquals("", Ex248.all("a the an"));
        assertEquals(",,", Ex248.all("a,the,an"));

        // Артикль между знаками препинания
        assertEquals("helo,,world", Ex248.all("hello,the,world"));
        assertEquals("helo--world", Ex248.all("hello-a-world"));

        // etc.
        assertEquals("an", Ex248.all("anne"));
        assertEquals("An", Ex248.all("Ann"));

        // === Комплексные преобразования через все 4 года ===

        // Слова, которые НЕ должны удаляться как артикли
        assertEquals("an", Ex248.all("anne"));        // ann→an (changed), не артикль
        assertEquals("An", Ex248.all("Ann"));         // Ann→An (changed), не артикль
        assertEquals("th", Ex248.all("thh"));         // thh→th (changed в year2), не артикль
        assertEquals("Th", Ex248.all("Thh"));         // Thh→Th (changed в year2), не артикль
        assertEquals("a", Ex248.all("aa"));           // aa→a (changed), не артикль
        assertEquals("A", Ex248.all("Aa"));           // Aa→A (changed), не артикль
        assertEquals("a", Ex248.all("aaa"));          // aaa→a (changed), не артикль
        assertEquals("A", Ex248.all("Aaaa"));         // Aaaa→A (changed), не артикль

        // Слова, похожие на артикли после преобразований
        assertEquals("ant", Ex248.all("ant"));        // не меняется
        assertEquals("than", Ex248.all("thane"));     // thane→than (e удалена, но "than" ≠ "th")
        assertEquals("them", Ex248.all("theme"));     // theme→them
        assertEquals("then", Ex248.all("thenne"));    // thenne→then (nn→n, e удалена)

        // === Year1: замена c ===
        assertEquals("kat", Ex248.all("cat"));
        assertEquals("Kat", Ex248.all("Cat"));
        assertEquals("kak", Ex248.all("cake"));      // cake→kake→kak (e удалена)
        assertEquals("kak", Ex248.all("cake"));       // Исправление: cake→kake→kak
        assertEquals("ras", Ex248.all("race"));       // race→rase→ras
        assertEquals("peas", Ex248.all("peace"));     // peace→pease→peas
        assertEquals("peas", Ex248.all("peace"));
        assertEquals("sirkl", Ex248.all("circle"));   // circle→sirkle→sirkl
        assertEquals("aksept", Ex248.all("accept"));  // accept→aksept
        assertEquals("sokser", Ex248.all("soccer"));  // soccer→sokser (cc→ks)
        assertEquals("klok", Ex248.all("clock"));     // clock→klok (c→k, ck→k)

        // === Year2: удвоения ===
        assertEquals("helo", Ex248.all("hello"));     // ll→l
        assertEquals("buk", Ex248.all("book"));       // oo→u
        assertEquals("luk", Ex248.all("look"));       // oo→u
        assertEquals("fil", Ex248.all("feel"));       // ee→i, l
        assertEquals("gud", Ex248.all("good"));       // oo→u
        assertEquals("grin", Ex248.all("green"));     // ee→i, n
        assertEquals("slip", Ex248.all("sleep"));     // ee→i, p
        assertEquals("nid", Ex248.all("need"));       // ee→i
        assertEquals("spid", Ex248.all("speed"));     // ee→i
        assertEquals("tri", Ex248.all("tree"));       // ee→i, e удалена
        assertEquals("fri", Ex248.all("free"));       // ee→i, e удалена

        // === Сложные предложения ===
        assertEquals("Helo world", Ex248.all("Hello world"));
        assertEquals("gud morning", Ex248.all("good morning"));
        assertEquals("si you sun", Ex248.all("see you soon")); // see→si, oo→u
        assertEquals("I fil gud", Ex248.all("I feel good"));
        assertEquals("kip kalm", Ex248.all("keep calm"));     // ee→i, p

        // === Артикли в сложных позициях ===
        assertEquals("big kat", Ex248.all("a big cat"));
        assertEquals("big kat", Ex248.all("the big cat"));
        assertEquals("I hav kat", Ex248.all("I have a cat")); // have→hav
        assertEquals("( kat)", Ex248.all("(the cat)"));
        assertEquals("\" kat\"", Ex248.all("\"a cat\""));
        assertEquals("kat!", Ex248.all("the cat!"));
        assertEquals("kat?", Ex248.all("a cat?"));
        assertEquals("kat;", Ex248.all("an cat;"));

        // === Множественные артикли ===
        assertEquals("", Ex248.all("the"));
        assertEquals("", Ex248.all("The"));
        assertEquals("", Ex248.all("a"));
        assertEquals("", Ex248.all("A"));
        assertEquals("", Ex248.all("an"));
        assertEquals("", Ex248.all("An"));
        assertEquals("", Ex248.all("a an the"));
        assertEquals("", Ex248.all("The A An"));

        // === Знаки препинания ===
        assertEquals("helo, world", Ex248.all("hello, world"));
        assertEquals("helo; world", Ex248.all("hello; world"));
        assertEquals("helo: world", Ex248.all("hello: world"));
        assertEquals("(helo)", Ex248.all("(hello)"));
        assertEquals("\"helo\"", Ex248.all("\"hello\""));
        assertEquals("helo-world", Ex248.all("hello-world"));
        assertEquals("it's", Ex248.all("it's"));
        assertEquals("don't", Ex248.all("don't"));  // d, o, n, ', t
        assertEquals("I'm", Ex248.all("I'm"));

        // === Пробелы в начале/конце удаляются ===
        assertEquals("helo", Ex248.all(" hello"));
        assertEquals("helo", Ex248.all("hello "));
        assertEquals("helo", Ex248.all(" hello "));
        assertEquals("helo world", Ex248.all(" hello world "));

        // === Артикли со знаками препинания (без пробелов) ===
        assertEquals(",", Ex248.all(",the"));
        assertEquals(",", Ex248.all("the,"));
        assertEquals(",", Ex248.all(",a"));
        assertEquals(",", Ex248.all("a,"));
        assertEquals(",,", Ex248.all(",the,"));
        assertEquals("kat,,dog", Ex248.all("cat,the,dog"));
        assertEquals("kat--dog", Ex248.all("cat-a-dog"));
        assertEquals("kat..dog", Ex248.all("cat.an.dog"));

        // === Граничные случаи ===
        assertEquals("", Ex248.all(""));
        assertEquals(".", Ex248.all("."));
        assertEquals(",", Ex248.all(","));
        assertEquals("!", Ex248.all("!"));
        assertEquals("?", Ex248.all("?"));
        assertEquals("...", Ex248.all("..."));
        assertEquals("x", Ex248.all("x"));
        assertEquals("X", Ex248.all("X"));

        // === Пробелы между знаками препинания ===
        assertEquals(". .", Ex248.all(". ."));
        assertEquals(", ,", Ex248.all(", ,"));
        assertEquals("! ?", Ex248.all("! ?"));

        // === Апострофы ===
        assertEquals("'helo'", Ex248.all("'hello'"));
        assertEquals("''", Ex248.all("'a'"));          // 'a' — артикль удаляется
        assertEquals("''", Ex248.all("'the'"));       // 'the' — артикль удаляется

        // === Смешанные сложные случаи ===
        assertEquals("Wher ar you?", Ex248.all("Where are you?"));
        assertEquals("Pleas kom her", Ex248.all("Please come here"));
        assertEquals("I si thri tris", Ex248.all("I see three trees"));

        // === Множественные 'c' ===
        assertEquals("k", Ex248.all("ccc"));
        assertEquals("K", Ex248.all("Ccc"));
        assertEquals("K", Ex248.all("Cccc"));

        // === ckk и варианты ===
        assertEquals("k", Ex248.all("ckk"));
        assertEquals("K", Ex248.all("Ckk"));
        assertEquals("k", Ex248.all("ckckck"));
        assertEquals("K", Ex248.all("Ckckck"));

        // === "th" без изменений (не артикль) ===
        assertEquals("th", Ex248.all("th"));
        assertEquals("Th", Ex248.all("Th"));

        // === Ck + другие буквы ===
        assertEquals("ka", Ex248.all("cka"));
        assertEquals("Ka", Ex248.all("Cka"));
        assertEquals("K kat", Ex248.all("Ck cat"));

        // === Слова, похожие на артикли после year3, но не артикли ===
        assertEquals("a", Ex248.all("ae"));      // ae -> a (REMOVED_E), не артикль
        assertEquals("a", Ex248.all("aae"));     // aae -> ae -> a, не артикль
        assertEquals("thes", Ex248.all("these")); // these -> thes, не "th"
        assertEquals("then", Ex248.all("thene")); // thene -> then, не "th"

        // === Артикли в скобках ===
        assertEquals("()", Ex248.all("(the)"));
        assertEquals("()", Ex248.all("(a)"));
        assertEquals("()", Ex248.all("(an)"));
        assertEquals("( kat)", Ex248.all("(a cat)"));

        // === Апостроф в начале/конце слова ===
        assertEquals("'helo", Ex248.all("'hello"));
        assertEquals("helo'", Ex248.all("hello'"));

        // === c в конце слова ===
        assertEquals("abk", Ex248.all("abc"));
        assertEquals("Abk", Ex248.all("Abc"));
        assertEquals("trak", Ex248.all("track"));

        // === Цепочка преобразований ci/ce ===
        assertEquals("nis", Ex248.all("nice"));    // nice -> nise -> nis
        assertEquals("fas", Ex248.all("face"));    // face -> fase -> fas
        assertEquals("Sity", Ex248.all("City"));   // City -> Sity
    }

    /**
     * Тесты для исправленных багов
     */
    @Test
    void bugfixes() {
        // === Баг 1: year2 падал на пустой строке ===
        // year1("") возвращает пустой StringBuilder, year2 должен обработать это
        assertEquals("", Ex248.all(""));
        assertEquals("", Ex248.year1("").get());

        // === Баг 2: year1 терял флаги (возвращал пустой EnumSet) ===
        // Флаг REMOVED_K должен передаваться, чтобы "Ck" -> "K" (заглавная сохранялась)
        assertEquals("K", Ex248.all("Ck"));
        assertEquals("K", Ex248.all("Cck"));
        assertEquals("K", Ex248.year1("Ck").get());

        // === Баг 3: пробел в конце не удалялся если sb.length() == 1 ===
        // Артикль в конце после слова из одной буквы
        assertEquals("x", Ex248.all("x a"));
        assertEquals("x", Ex248.all("x the"));
        assertEquals("x", Ex248.all("x an"));

        // === Баг 4: пробел в начале не удалялся в некоторых случаях ===
        assertEquals("x", Ex248.all(" x"));
        assertEquals("x", Ex248.all("  x"));  // два пробела (хотя по условию невозможно)
        assertEquals("x", Ex248.all("x "));
        assertEquals("x", Ex248.all("x  "));

        // === Один пробел ===
        assertEquals("", Ex248.all(" "));

        // === Артикль — единственное слово, пробелы вокруг ===
        assertEquals("", Ex248.all(" a "));
        assertEquals("", Ex248.all(" the "));
        assertEquals("", Ex248.all(" an "));

        // === Строка из одного символа (не артикль) ===
        assertEquals("x", Ex248.all("x"));
        assertEquals("X", Ex248.all("X"));
        assertEquals("e", Ex248.all("e"));
        assertEquals("E", Ex248.all("E"));

        // === Пустая строка через year2 напрямую ===
        var emptyWord = new Ex248.WordInProcess(
                new StringBuilder(""),
                EnumSet.noneOf(Ex248.WordFlag.class)
        );
        assertEquals("", Ex248.year2(emptyWord).get());

        // === Флаги корректно передаются через все годы ===
        // "Ckck" -> year1 -> "Kk" (c опускается перед k, заглавная сохраняется)
        assertEquals("k", Ex248.all("ckck"));
        assertEquals("K", Ex248.all("Ckck"));

        // === Комбинация: слово из ck + артикль ===
        assertEquals("k", Ex248.all("ck a"));
        assertEquals("k", Ex248.all("a ck"));
        assertEquals("K", Ex248.all("Ck the"));
        assertEquals("K", Ex248.all("the Ck"));
    }

    /**
     * Тесты на пробелы (WA 10)
     * - пробел в начале
     * - пробел в конце
     * - два и более пробела в середине (после удаления артиклей)
     */
    @Test
    void spacesEdgeCases() {
        // === Пробел в начале строки (должен удаляться) ===
        assertEquals("word", Ex248.all(" word"));
        assertEquals("word", Ex248.all("  word"));      // два пробела
        assertEquals("helo", Ex248.all(" hello"));
        assertEquals("kat", Ex248.all(" cat"));

        // === Пробел в конце строки (должен удаляться) ===
        assertEquals("word", Ex248.all("word "));
        assertEquals("word", Ex248.all("word  "));      // два пробела
        assertEquals("helo", Ex248.all("hello "));
        assertEquals("kat", Ex248.all("cat "));

        // === Пробелы с обеих сторон ===
        assertEquals("word", Ex248.all(" word "));
        assertEquals("word", Ex248.all("  word  "));
        assertEquals("helo world", Ex248.all(" hello world "));

        // === Двойной пробел в середине после удаления артикля ===
        assertEquals("x y", Ex248.all("x a y"));        // "a" удаляется, остаётся один пробел
        assertEquals("x y", Ex248.all("x the y"));      // "the" удаляется
        assertEquals("x y", Ex248.all("x an y"));       // "an" удаляется
        assertEquals("x y", Ex248.all("x a a y"));      // два артикля подряд
        assertEquals("x y", Ex248.all("x a the y"));    // два разных артикля
        assertEquals("x y", Ex248.all("x the a an y")); // три артикля

        // === Множество артиклей — все пробелы должны схлопнуться ===
        assertEquals("first last", Ex248.all("first a a a last"));
        assertEquals("first last", Ex248.all("first the the the last"));
        assertEquals("first last", Ex248.all("first a the an last"));

        // === Артикль в начале — пробел не должен остаться в начале ===
        assertEquals("word", Ex248.all("a word"));
        assertEquals("word", Ex248.all("the word"));
        assertEquals("word", Ex248.all("an word"));
        assertEquals("word", Ex248.all("a the word"));
        assertEquals("word", Ex248.all("a the an word"));

        // === Артикль в конце — пробел не должен остаться в конце ===
        assertEquals("word", Ex248.all("word a"));
        assertEquals("word", Ex248.all("word the"));
        assertEquals("word", Ex248.all("word an"));
        assertEquals("word", Ex248.all("word a the"));
        assertEquals("word", Ex248.all("word a the an"));

        // === Только артикли — результат пустой, без пробелов ===
        assertEquals("", Ex248.all("a"));
        assertEquals("", Ex248.all("the"));
        assertEquals("", Ex248.all("an"));
        assertEquals("", Ex248.all("a the"));
        assertEquals("", Ex248.all("a the an"));
        assertEquals("", Ex248.all("a a a a a"));
        assertEquals("", Ex248.all("the the the"));

        // === Только пробелы ===
        assertEquals("", Ex248.all(" "));
        assertEquals("", Ex248.all("  "));
        assertEquals("", Ex248.all("   "));

        // === Пробел между знаками препинания (должен сохраняться) ===
        assertEquals(". .", Ex248.all(". ."));
        assertEquals(", ,", Ex248.all(", ,"));
        assertEquals("! ?", Ex248.all("! ?"));
        assertEquals(". , !", Ex248.all(". , !"));

        // === Артикль между знаком препинания и словом ===
        assertEquals(", word", Ex248.all(", a word"));
        assertEquals("word ,", Ex248.all("word a ,"));
        assertEquals(", word ,", Ex248.all(", the word ,"));

        // === Сложные комбинации ===
        assertEquals("x, y", Ex248.all("x, a y"));       // запятая + пробел + артикль + пробел
        assertEquals("x, y", Ex248.all("x a, y"));       // артикль удаляется с пробелом перед ним
        // "x, a, y": пробел перед "a" удаляется вместе с артиклем
        // Результат: "x," + "," + " " + "y" = "x,, y"
        assertEquals("x,, y", Ex248.all("x, a, y"));

        // === Результат — один символ ===
        assertEquals("x", Ex248.all(" x "));
        assertEquals("x", Ex248.all("a x a"));
        assertEquals("x", Ex248.all("the x the"));
    }

    /**
     * Тесты из обсуждения на ACMP (WA 10 - пробелы)
     */
    @Test
    void wa10SpaceTests() {
        // Главный контрпример из обсуждения: "A the an" → "" (не пробел!)
        assertEquals("", Ex248.all("A the an"));
        assertEquals("", Ex248.all("a the an"));
        assertEquals("", Ex248.all("The A An"));

        // Артикли в разных позициях
        assertEquals("kat", Ex248.all("a cat"));
        assertEquals("kat", Ex248.all("the cat"));
        assertEquals("kat", Ex248.all("an cat"));
        assertEquals("kat", Ex248.all("cat a"));
        assertEquals("kat", Ex248.all("cat the"));
        assertEquals("kat", Ex248.all("cat an"));

        // Множественные артикли - пробелы должны схлопываться
        assertEquals("x y", Ex248.all("x a y"));
        assertEquals("x y", Ex248.all("x the y"));
        assertEquals("x y", Ex248.all("x an y"));
        assertEquals("x y", Ex248.all("x a the y"));
        assertEquals("x y", Ex248.all("x a the an y"));

        // Артикли со знаками препинания
        assertEquals(",", Ex248.all(",the"));
        assertEquals(",", Ex248.all("the,"));
        assertEquals(",", Ex248.all(",a"));
        assertEquals(",", Ex248.all("a,"));
        assertEquals(",,", Ex248.all(",a,"));
        assertEquals(",,", Ex248.all(",the,"));

        // Без лишних пробелов в результате
        assertEquals("x", Ex248.all("x a"));
        assertEquals("x", Ex248.all("a x"));
        assertEquals("x", Ex248.all("x the"));
        assertEquals("x", Ex248.all("the x"));
    }

    /**
     * Ключевые тесты из обсуждения ACMP
     */
    @Test
    void keyTestsFromDiscussion() {
        // Papa Ckeks → Papa Keks (WA 20 - Ck → K)
        assertEquals("Papa Keks", Ex248.all("Papa Ckeks"));

        // iee и uoo - рекурсивное удаление удвоений
        assertEquals("i", Ex248.all("iee"));     // iee → ii → i
        assertEquals("u", Ex248.all("uoo"));     // uoo → uu → u

        // Eee, Ooo, Oooo - с заглавными
        assertEquals("I", Ex248.all("Eee"));     // Eee → Ie → I
        assertEquals("Uo", Ex248.all("Ooo"));    // Ooo → Uo
        assertEquals("U", Ex248.all("Oooo"));    // Oooo → Uu → U

        // cofe → kof (c→k, e удаляется)
        assertEquals("kof", Ex248.all("cofe"));

        // Цепочки удвоений
        assertEquals("i", Ex248.all("ieee"));    // ieee → ii → i
        assertEquals("uo", Ex248.all("uooo"));   // uooo → uuo → uo
    }

    /**
     * Тесты из комментариев к задаче (WA 7, WA 10, WA 12)
     */
    @Test
    void testsFromComments() {
        // === WA 12: тесты с одиночной 'e' между знаками препинания ===
        // Ответ должен быть таким же как ввод
        assertEquals("'e'e'", Ex248.all("'e'e'"));
        assertEquals("\"e\"e\"", Ex248.all("\"e\"e\""));
        assertEquals("!e!e!", Ex248.all("!e!e!"));
        assertEquals(".e.e.", Ex248.all(".e.e."));
        assertEquals(",e,e,", Ex248.all(",e,e,"));

        // === Тесты из комментариев ===
        assertEquals("I", Ex248.all("Eee"));           // Eee -> Ie -> I
        assertEquals("Uo", Ex248.all("Ooo"));          // Ooo -> Uo
        assertEquals("U", Ex248.all("Oooo"));          // Oooo -> Uu -> U
        assertEquals("Papa Keks", Ex248.all("Papa Ckeks"));  // Ck -> K
        assertEquals("kof", Ex248.all("cofe"));        // c->k, e удаляется
        assertEquals("i", Ex248.all("iee"));           // ee->i, ii->i
        assertEquals("u", Ex248.all("uoo"));           // oo->u, uu->u

        // === WA 10: пробелы после удаления артиклей ===
        assertEquals("", Ex248.all("A the an"));       // пустая строка, НЕ пробел!
        assertEquals("", Ex248.all("a"));
        assertEquals("", Ex248.all("the"));
        assertEquals("", Ex248.all("an"));

        // === Дополнительные тесты из комментариев ===
        assertEquals("i", Ex248.all("ieee"));          // ieee -> ii -> i
        assertEquals("uo", Ex248.all("uooo"));         // uooo -> uuo -> uo
        assertEquals("a", Ex248.all("aaaa"));          // aaaa -> aa -> a
        assertEquals("A", Ex248.all("Aaaa"));          // Aaaa -> Aa -> A
        assertEquals("A", Ex248.all("Aaaaaa"));        // много a

        // === Проверка что 'c' заменяется правильно ===
        assertEquals("sukses", Ex248.all("success"));  // success -> suksess -> sukses
        assertEquals("aksept", Ex248.all("accept"));
        assertEquals("sokser", Ex248.all("soccer"));
        assertEquals("okur", Ex248.all("occur"));

        // === Артикли не удаляются если слово изменилось ===
        assertEquals("a", Ex248.all("aa"));            // aa -> a, но CHANGED, не удаляется
        assertEquals("an", Ex248.all("ann"));          // ann -> an, но CHANGED
        assertEquals("th", Ex248.all("thh"));          // thh -> th, но CHANGED (не REMOVED_E)
        assertEquals("an", Ex248.all("anne"));         // anne -> ane -> an, CHANGED
        assertEquals("An", Ex248.all("Ann"));          // Ann -> An, CHANGED

        // === Проверка заглавных букв с Ck ===
        assertEquals("K", Ex248.all("Ck"));
        assertEquals("K", Ex248.all("Cck"));
        assertEquals("K", Ex248.all("Ckck"));          // Ck->K, ck->k -> Kk -> K (Kk дубликаты)

        // === Граничные случаи ===
        assertEquals("", Ex248.all(""));               // пустая строка
        assertEquals("", Ex248.all(" "));              // один пробел
        assertEquals("", Ex248.all("  "));             // два пробела
    }

    /**
     * Дополнительные тесты для полного покрытия
     */
    @Test
    void additionalCoverage() {
        // Слова с 'c' в разных позициях
        assertEquals("sirkl", Ex248.all("circle"));
        assertEquals("Sirkl", Ex248.all("Circle"));
        assertEquals("aksept", Ex248.all("accept"));
        assertEquals("akses", Ex248.all("access"));
        assertEquals("okur", Ex248.all("occur"));

        // Удвоения в разных позициях
        assertEquals("bif", Ex248.all("beef"));
        assertEquals("rut", Ex248.all("root"));
        assertEquals("flur", Ex248.all("floor"));
        assertEquals("dur", Ex248.all("door"));
        assertEquals("wul", Ex248.all("wool"));

        // Комбинации year1 + year2
        assertEquals("sukses", Ex248.all("success"));
        assertEquals("Sukses", Ex248.all("Success"));
        assertEquals("sokser", Ex248.all("soccer"));

        // Проверка что артикли не удаляются если слово изменено
        assertEquals("a", Ex248.all("aa"));
        assertEquals("A", Ex248.all("Aa"));
        assertEquals("an", Ex248.all("ann"));
        assertEquals("An", Ex248.all("Ann"));
        assertEquals("th", Ex248.all("thh"));
        assertEquals("Th", Ex248.all("Thh"));

        // Сложные предложения
        assertEquals("kakao and kofi", Ex248.all("cacao and coffee"));
        assertEquals("Kakao And Kofi", Ex248.all("Cacao And Coffee"));

        // Примеры из условия
        assertEquals("suksess", Ex248.year1("success").get());
        assertEquals("kk", Ex248.year1("cck").get());
        assertEquals("uo", Ex248.year2(new Ex248.WordInProcess(new StringBuilder("ooo"), java.util.EnumSet.noneOf(Ex248.WordFlag.class))).get());
        assertEquals("u", Ex248.year2(new Ex248.WordInProcess(new StringBuilder("oou"), java.util.EnumSet.noneOf(Ex248.WordFlag.class))).get());
        assertEquals("i", Ex248.year2(new Ex248.WordInProcess(new StringBuilder("iee"), java.util.EnumSet.noneOf(Ex248.WordFlag.class))).get());
    }
}
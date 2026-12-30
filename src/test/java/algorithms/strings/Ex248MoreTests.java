package algorithms.strings;

import java.util.EnumSet;

/**
 * Дополнительные тесты для Ex248, покрывающие непокрытые случаи.
 */
class Ex248MoreTests {
    static int passed = 0, failed = 0;

    static void eq(String expected, String actual) {
        if (!expected.equals(actual)) {
            failed++;
            System.out.println("FAIL: expected=[" + expected + "] actual=[" + actual + "]");
        } else {
            passed++;
        }
    }

    static void eq(String expected, String actual, String name) {
        if (!expected.equals(actual)) {
            failed++;
            System.out.println("FAIL [" + name + "]: expected=[" + expected + "] actual=[" + actual + "]");
        } else {
            passed++;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Year1: c в конце слова ===");
        eq("abk", Ex248.year1("abc").get(), "abc");
        eq("Abk", Ex248.year1("Abc").get(), "Abc");
        eq("trak", Ex248.year1("track").get(), "track");
        eq("Trak", Ex248.year1("Track").get(), "Track");
        eq("bakpak", Ex248.year1("backpack").get(), "backpack");
        eq("nise", Ex248.year1("nice").get(), "nice");
        eq("fase", Ex248.year1("face").get(), "face");
        eq("sity", Ex248.year1("city").get(), "city");

        System.out.println("\n=== Year1: cck и варианты ===");
        eq("Kk", Ex248.year1("Cck").get(), "Cck year1");
        eq("K", Ex248.year1("Ck").get(), "Ck year1");
        eq("kk", Ex248.year1("cck").get(), "cck year1");
        eq("k", Ex248.year1("ck").get(), "ck year1");

        System.out.println("\n=== Year2: все буквы в удвоении ===");
        eq("j", Ex248.year2(w("jj")).get());
        eq("q", Ex248.year2(w("qq")).get());
        eq("x", Ex248.year2(w("xx")).get());
        eq("y", Ex248.year2(w("yy")).get());
        eq("w", Ex248.year2(w("ww")).get());
        eq("bif", Ex248.year2(w("beef")).get());
        eq("rut", Ex248.year2(w("root")).get());
        eq("flur", Ex248.year2(w("floor")).get());
        eq("dur", Ex248.year2(w("door")).get());
        eq("wul", Ex248.year2(w("wool")).get());
        eq("U", Ex248.year2(w("OO")).get());
        eq("I", Ex248.year2(w("EE")).get());

        System.out.println("\n=== Year3: удаление e на конце ===");
        eq("nam", Ex248.year3(w("name")).get());
        eq("smil", Ex248.year3(w("smile")).get());
        eq("danc", Ex248.year3(w("dance")).get());
        eq("e", Ex248.year3(w("e")).get(), "single e");
        eq("", Ex248.year3(w("")).get(), "empty");
        eq("cat", Ex248.year3(w("cat")).get());

        System.out.println("\n=== Year4: артикли ===");
        eq("cat", Ex248.year4(w("a cat")).get());
        eq("cat", Ex248.year4(w("cat a")).get());
        eq("", Ex248.year4(w("a")).get());
        eq("", Ex248.year4(w("an")).get());
        eq("", Ex248.year4(w("th", EnumSet.of(Ex248.WordFlag.REMOVED_E))).get());
        eq("th", Ex248.year4(w("th", EnumSet.noneOf(Ex248.WordFlag.class))).get());
        eq("at", Ex248.year4(w("at")).get());
        eq("ant", Ex248.year4(w("ant")).get());

        System.out.println("\n=== all(): комплексные ===");
        eq("sukses", Ex248.all("success"));
        eq("k", Ex248.all("cck"));
        eq("uo", Ex248.all("ooo"));
        eq("u", Ex248.all("oou"));
        eq("i", Ex248.all("iee"));
        eq("I", Ex248.all("Eee"));
        eq("Uo", Ex248.all("Ooo"));
        eq("U", Ex248.all("Oooo"));
        eq("tabl", Ex248.all("the table"));
        eq("a", Ex248.all("aaaaa"));
        eq("Kat", Ex248.all("Cat"));
        eq("Sity", Ex248.all("City"));
        eq("Sirkl", Ex248.all("Circle"));
        eq("Klok", Ex248.all("Clock"));
        eq("Sokser", Ex248.all("Soccer"));
        eq("Aksept", Ex248.all("Accept"));

        System.out.println("\n=== all(): апострофы и кавычки ===");
        eq("don't", Ex248.all("don't"));
        eq("it's", Ex248.all("it's"));
        eq("'helo'", Ex248.all("'hello'"));
        eq("\"helo\"", Ex248.all("\"hello\""));
        eq("''", Ex248.all("'a'"));
        eq("''", Ex248.all("'the'"));

        System.out.println("\n=== all(): пустые и граничные ===");
        eq("", Ex248.all(""));
        eq("", Ex248.all(" "));
        eq(".", Ex248.all("."));
        eq("...", Ex248.all("..."));
        eq("x", Ex248.all("x"));
        eq("X", Ex248.all("X"));

        System.out.println("\n=== all(): только артикли ===");
        eq("", Ex248.all("a"));
        eq("", Ex248.all("an"));
        eq("", Ex248.all("the"));
        eq("", Ex248.all("a an the"));
        eq("", Ex248.all("the a an"));

        System.out.println("\n=== all(): артикли с пробелами ===");
        eq("kat", Ex248.all("a cat"));
        eq("kat", Ex248.all("cat a"));
        eq("kat dog", Ex248.all("cat a dog"));
        eq("kat dog", Ex248.all("cat an dog"));
        eq("kat dog", Ex248.all("cat the dog"));

        System.out.println("\n=== all(): слова-артикли после изменений ===");
        eq("a", Ex248.all("aa"));
        eq("an", Ex248.all("ann"));
        eq("th", Ex248.all("thh"));
        eq("an", Ex248.all("anne"));
        eq("An", Ex248.all("Ann"));

        System.out.println("\n=== all(): знаки препинания с e ===");
        eq("'e'e'", Ex248.all("'e'e'"));
        eq("\"e\"e\"", Ex248.all("\"e\"e\""));
        eq("!e!e!", Ex248.all("!e!e!"));
        eq(".e.e.", Ex248.all(".e.e."));
        eq(",e,e,", Ex248.all(",e,e,"));

        System.out.println("\n=== all(): пробелы ===");
        eq("word", Ex248.all(" word"));
        eq("word", Ex248.all("word "));
        eq("word", Ex248.all(" word "));
        eq("helo world", Ex248.all(" hello world "));
        eq("x y", Ex248.all("x a y"));
        eq("x y", Ex248.all("x the y"));

        System.out.println("\n=== Pipeline: year1 -> year2 ===");
        eq("k", Ex248.year2(Ex248.year1("ck")).get());
        eq("k", Ex248.year2(Ex248.year1("cck")).get());

        System.out.println("\n=== Результаты ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }

    static Ex248.WordInProcess w(String s) {
        return new Ex248.WordInProcess(new StringBuilder(s), EnumSet.noneOf(Ex248.WordFlag.class));
    }

    static Ex248.WordInProcess w(String s, EnumSet<Ex248.WordFlag> flags) {
        return new Ex248.WordInProcess(new StringBuilder(s), flags);
    }
}

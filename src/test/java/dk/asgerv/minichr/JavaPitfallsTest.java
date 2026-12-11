package dk.asgerv.minichr;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Scanner;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class JavaPitfallsTest {

    @Test
    void stringsMustBeComparedWithEquals() {
        String a = "CHR";
        String b = new String("CHR");

        assertThat(a == b).isFalse();
        assertThat(a.equals(b)).isTrue();
    }

    @Test
    void integerMustBeComparedWithEquals() {
        Integer x = 127, y = 127;
        assertThat(x == y).isTrue();   // samme cachede objekt

        Integer p = 128, q = 128;
        assertThat(p == q).isFalse();  // to forskellige objekter
        assertThat(p.equals(q)).isTrue();
    }

    @Test
    void addOnListOfThrowsException() {
        List<String> stringList = List.of("Cykel", "Bil", "Havenisse");

        assertThatThrownBy(() -> stringList.add("Baenk"))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void readBadFileThrowsException() {
        File myObj = new File("filename.txt");

        assertThatThrownBy(() -> new Scanner(myObj))
                .isInstanceOf(FileNotFoundException.class);
    }

    @Test
    void recordsWithSameValuesAreEqual() {
        record myRecord(String string, Integer integer) { }
        myRecord record1 = new myRecord("hej", 12);
        myRecord record2 = new myRecord("hej", 12);
        myRecord record3 = new myRecord("lol", 15);

        assertThat(record1.equals(record2)).isTrue();
        assertThat(record1 == record2).isFalse();

        assertThat(record1.equals(record3)).isFalse();
    }
}

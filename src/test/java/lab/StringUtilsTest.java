package lab;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

class StringUtilsTest {

    // ── reverse ────────────────────────────────────────────────────────────

    @Test
    @DisplayName("reverse: хоосон мөр → хоосон мөр")
    void reverse_emptyString() {
        assertEquals("", StringUtils.reverse(""));
    }

    @Test
    @DisplayName("reverse: нэг тэмдэгт → өөрөө")
    void reverse_singleChar() {
        assertEquals("A", StringUtils.reverse("A"));
    }

    @Test
    @DisplayName("reverse: ASCII мөр зөв урвуулагдана")
    void reverse_ascii() {
        assertEquals("olleH", StringUtils.reverse("Hello"));
    }

    @Test
    @DisplayName("reverse: null оруулбал null буцаана")
    void reverse_null() {
        assertNull(StringUtils.reverse(null));
    }

    @Test
    @DisplayName("reverse: Кирилл/юникод тэмдэгт зөв урвуулагдана")
    void reverse_unicode() {
        // Монгол үг "сайн" → "нйас"
        assertEquals("нйас", StringUtils.reverse("сайн"));
    }

    @Test
    @DisplayName("reverse: palindrome хувиршгүй")
    void reverse_palindrome() {
        assertEquals("racecar", StringUtils.reverse("racecar"));
    }

    // ── isBlank ────────────────────────────────────────────────────────────

    @Test
    @DisplayName("isBlank: null → true")
    void isBlank_null() {
        assertTrue(StringUtils.isBlank(null));
    }

    @Test
    @DisplayName("isBlank: зөвхөн цагаан зай → true")
    void isBlank_whitespaceOnly() {
        assertTrue(StringUtils.isBlank("   "));
    }

    @Test
    @DisplayName("isBlank: контент агуулсан мөр → false")
    void isBlank_nonEmpty() {
        assertFalse(StringUtils.isBlank("hi"));
    }

    // ── capitalize ─────────────────────────────────────────────────────────

    @Test
    @DisplayName("capitalize: эхний үсгийг том болгоно")
    void capitalize_normal() {
        assertEquals("Hello", StringUtils.capitalize("hello"));
    }

    @Test
    @DisplayName("capitalize: null оруулбал null буцаана")
    void capitalize_null() {
        assertNull(StringUtils.capitalize(null));
    }
}

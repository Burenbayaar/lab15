package lab;

/**
 * String-тэй ажиллах туслах утга.
 *
 * Lab15 — Даалгавар 2: reverse функц нэмэгдсэн.
 */
public final class StringUtils {

    private StringUtils() {
        // util class
    }

    /**
     * Хоосон болон null-ийг шалгах.
     */
    public static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    /**
     * Үгийн эхний үсгийг том болгох (бусад нь хэвээр).
     */
    public static String capitalize(String s) {
        if (isBlank(s)) {
            return s;
        }
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    /**
     * Мөрийг урвуулах (reverse).
     *
     * <p>Unicode code point-уудаар урвуулдаг тул surrogate pair болон
     * emoji зэрэг олон-char тэмдэгтүүдийг зөв боловсруулна.</p>
     *
     * @param s урвуулах мөр (null байж болно)
     * @return урвуулсан мөр; null оруулбал null буцаана
     */
    public static String reverse(String s) {
        if (s == null) {
            return null;
        }
        // StringBuilder.reverse() нь surrogate pair-ийг зөв зохицуулна
        return new StringBuilder(s).reverse().toString();
    }
}

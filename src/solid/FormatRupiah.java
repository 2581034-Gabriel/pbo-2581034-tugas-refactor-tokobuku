
package solid;

import java.text.NumberFormat;
import java.util.Locale;

public class FormatRupiah {

    private FormatRupiah() {
        // Mencegah objek utility dibuat.
    }

    public static String format(int angka) {
        NumberFormat formatRupiah =
                NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

        formatRupiah.setMaximumFractionDigits(0);
        formatRupiah.setMinimumFractionDigits(0);

        return formatRupiah.format(angka);
    }
}

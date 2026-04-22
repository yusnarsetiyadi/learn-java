import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.TimeUnit;

public class first {
    public static void main(String[] args) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date dateMulai = dateFormat.parse("2023-11-30");
        Date dateSelesai = dateFormat.parse("2023-11-28");

        // Menghitung jumlah hari antara dua tanggal
        long totalHari = TimeUnit.DAYS.convert(dateSelesai.getTime()-dateMulai.getTime(), TimeUnit.MILLISECONDS);
        // Output
        System.out.println("Tanggal Awal: " + dateMulai);
        System.out.println("Tanggal Akhir: " + dateSelesai);
        System.out.println("Jumlah Hari Antara Kedua Tanggal: " + Math.abs((int) totalHari) + " hari");
    }
}

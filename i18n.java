import java.util.Locale;
import java.util.Date;
import java.util.TimeZone;
import java.text.DateFormat;

public class i18n {
    public static void main(String[] args) {
        Date date = new Date();
        int dfLong = DateFormat.LONG;
        int dfMedium = DateFormat.MEDIUM;

        DateFormat dfJAPAN = DateFormat.getDateTimeInstance(dfLong, dfMedium, Locale.JAPAN);
        DateFormat dfFRANCE = DateFormat.getDateTimeInstance(dfLong, dfMedium, Locale.FRANCE);

        dfJAPAN.setTimeZone(TimeZone.getTimeZone("Asia/Tokyo"));
        dfFRANCE.setTimeZone(TimeZone.getTimeZone("Europe/Paris"));
        System.out.println(dfJAPAN.format(date));
        System.out.println(dfFRANCE.format(date));
    }
}

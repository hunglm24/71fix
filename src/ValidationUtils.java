import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ValidationUtils {

    public static String validateDate(String date, String format) throws ParseException {
        if (date == null || date.trim().isEmpty()) {
            throw new ParseException("Date cannot be empty", 0);
        }

        SimpleDateFormat sdf = new SimpleDateFormat(format);
        sdf.setLenient(false);

        Date d = sdf.parse(date);
        return sdf.format(d);
    }

    public static void checkNotFutureDate(String dateStr, String format) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat(format);

        Date input = sdf.parse(dateStr);
        Date today = sdf.parse(sdf.format(new Date()));

        if (input.after(today)) {
            throw new Exception("Date cannot be in the future");
        }
    }

    public static void checkRange(double val, double min, double max, String field) throws Exception {
        if (val < min || val > max) {
            throw new Exception(field + " must be between " + min + " and " + max);
        }
    }

    public static void checkHalfHour(double val, String field) throws Exception {
        if ((val * 10) % 5 != 0) {
            throw new Exception(field + " must be x.0 or x.5");
        }
    }

    public static void checkEmpty(String val, String field) throws Exception {
        if (val == null || val.trim().isEmpty()) {
            throw new Exception(field + " cannot be empty");
        }
    }

    public static void checkDifferent(String a, String b) throws Exception {
        if (a.trim().equalsIgnoreCase(b.trim())) {
            throw new Exception("Assignee and Reviewer must be different");
        }
    }
}
import java.util.ArrayList;
import java.util.Collections;

class Date implements Comparable<Date> {
    int day;
    int month;
    int year;

    static String[] MONTHS = {"January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"};

    static String[] WEEK_DAYS = {"Monday", "Tuesday", "Wednesday", "Thursday",
            "Friday", "Saturday", "Sunday"};

    Date() {
        this(1, 1, 2000);
    }

    Date(int day, int month, int year) {
        if (!check(day, month, year)) {
            throw new IllegalArgumentException("Invalid date: " + day + "." + month + "." + year);
        }
        this.day = day;
        this.month = month;
        this.year = year;
    }

    static boolean isLeap(int y) {
        return (y % 4 == 0 && y % 100 != 0) || y % 400 == 0;
    }

    static int daysInMonth(int m, int y) {
        if (m == 2) {
            return isLeap(y) ? 29 : 28;
        }
        if (m == 4 || m == 6 || m == 9 || m == 11) {
            return 30;
        }
        return 31;
    }

    static boolean check(int d, int m, int y) {
        if (y < 1) return false;
        if (m < 1 || m > 12) return false;
        if (d < 1 || d > daysInMonth(m, y)) return false;
        return true;
    }

    boolean isValidDate() {
        return check(day, month, year);
    }

    void updateDate(int d, int m, int y) {
        if (check(d, m, y)) {
            day = d;
            month = m;
            year = y;
        } else {
            System.out.println("Error: cannot update, invalid date " + d + "." + m + "." + y);
        }
    }

    int toDays() {
        int y = year - 1;
        int days = y * 365 + y / 4 - y / 100 + y / 400;
        for (int m = 1; m < month; m++) {
            days += daysInMonth(m, year);
        }
        return days + day;
    }

    String getDayOfWeek() {
        return WEEK_DAYS[(toDays() - 1) % 7];
    }

    int calculateDifference(Date otherDate) {
        return Math.abs(toDays() - otherDate.toDays());
    }

    void printDate() {
        System.out.println(this);
    }

    public String toString() {
        return MONTHS[month - 1] + " " + day + ", " + year;
    }

    public int compareTo(Date other) {
        if (year != other.year) return year - other.year;
        if (month != other.month) return month - other.month;
        return day - other.day;
    }
}

public class task11 {
    public static void main(String[] args) {
        Date d1 = new Date(1, 1, 2023);
        Date d2 = new Date(29, 2, 2024);
        System.out.print("Valid date: ");
        d1.printDate();
        System.out.print("Valid date: ");
        d2.printDate();

        try {
            Date bad = new Date(29, 2, 2023);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            Date bad2 = new Date(31, 4, 2023);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        Date d3 = new Date(10, 5, 2022);
        System.out.print("Before update: ");
        d3.printDate();
        d3.updateDate(15, 8, 2022);
        System.out.print("After update: ");
        d3.printDate();
        d3.updateDate(32, 1, 2022);

        System.out.println(d1 + " is " + d1.getDayOfWeek());
        System.out.println(d2 + " is " + d2.getDayOfWeek());

        System.out.println("Difference between " + d1 + " and " + d2 + ": "
                + d1.calculateDifference(d2) + " days");

        ArrayList<Date> dates = new ArrayList<>();
        dates.add(new Date(15, 7, 2022));
        dates.add(new Date(1, 1, 2023));
        dates.add(new Date(5, 1, 2023));
        dates.add(new Date(29, 2, 2020));
        dates.add(new Date(31, 12, 2021));

        Collections.sort(dates);

        System.out.println("Sorted dates:");
        for (Date d : dates) {
            d.printDate();
        }
    }
}
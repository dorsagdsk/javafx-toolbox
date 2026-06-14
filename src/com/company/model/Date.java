package com.company.model;

import java.util.Calendar;
import java.util.GregorianCalendar;



public class Date{

    private int year = 0;
    private int month = 0;
    private int day = 0;

    public Date(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }


    public Date valueOf(Calendar calendar) {
        int gregorianMonths[] = new int[]{31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int shamsiMonths[] = new int[]{31, 31, 31, 31, 31, 31, 30, 30, 30, 30, 30, 29};
        int counter;
        int gregorianYear = calendar.get(Calendar.YEAR) - 1600;
        int gregorianMonth = calendar.get(Calendar.MONTH) - 1;
        int gregorianDay = calendar.get(Calendar.DAY_OF_MONTH) - 1;
        int gregorianDays = 365 * gregorianYear + ((gregorianYear + 3) / 4)- ((gregorianYear + 99) / 100) +
                (((gregorianYear + 399) / 400));
        for (counter = 0; counter < gregorianMonth; ++counter) {
            gregorianDays += gregorianMonths[counter];
        }
        if (gregorianMonth > 1 && ((gregorianYear % 4 == 0 && gregorianYear % 100 != 0) || (gregorianYear % 400 == 0))) {
            gregorianDays++;
        }
        gregorianDays += gregorianDay;
        int shamsiDays = gregorianDays - 79;
        shamsiDays = shamsiDays % 12053;
        int shamsiYear = 979 + 33 * (shamsiDays / 12053) + 4 *(shamsiDays / 1461);
        shamsiDays %= 1461;
        if (shamsiDays >= 366) {
            shamsiYear += ((shamsiDays - 1) / 365) +396;
            shamsiDays = (shamsiDays - 1) % 365;
        }
        for (counter = 0; counter < 11 && shamsiDays >= shamsiMonths[counter]; ++counter) {
            shamsiDays -= shamsiMonths[counter];
        }
        int shamsiMonth = counter + 1;
        shamsiDays++;

        return new Date(shamsiYear, shamsiMonth, shamsiDays);

    }

    public Date valueOf(Long milis) {
        Calendar calendar = new GregorianCalendar();
        calendar.setTimeInMillis(milis);
        return valueOf(calendar);
    }


    public long getTimeStamp() {
        GregorianCalendar dt = new GregorianCalendar(year, month, day);
        return dt.getTimeInMillis();
    }

    @Override
    public String toString() {
        return this.toDateString() + " " ;
    }

    public String toDateString() {
        return String.format("%d/%d/%d", year, month, day);
    }
}
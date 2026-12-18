package com.dropbox.core.stone;

import i.f30;
import i.t51;
import j$.util.DesugarTimeZone;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class Util {
    public static final t51 JSON = new t51();
    private static final TimeZone UTC = DesugarTimeZone.getTimeZone("UTC");
    private static final String DATE_TIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'Z'";
    private static final int LONG_FORMAT_LENGTH = DATE_TIME_FORMAT.replace("'", "").length();
    private static final String DATE_FORMAT = "yyyy-MM-dd";
    private static final int SHORT_FORMAT_LENGTH = DATE_FORMAT.replace("'", "").length();

    public static String formatTimestamp(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DATE_TIME_FORMAT, Locale.ENGLISH);
        simpleDateFormat.setCalendar(new GregorianCalendar(UTC));
        return simpleDateFormat.format(date);
    }

    public static Date parseTimestamp(String str) {
        SimpleDateFormat simpleDateFormat;
        int length = str.length();
        if (length == LONG_FORMAT_LENGTH) {
            simpleDateFormat = new SimpleDateFormat(DATE_TIME_FORMAT, Locale.ENGLISH);
        } else {
            if (length != SHORT_FORMAT_LENGTH) {
                throw new ParseException(f30.m5288("timestamp has unexpected format: '", str, "'"), 0);
            }
            simpleDateFormat = new SimpleDateFormat(DATE_FORMAT, Locale.ENGLISH);
        }
        simpleDateFormat.setCalendar(new GregorianCalendar(UTC));
        return simpleDateFormat.parse(str);
    }
}

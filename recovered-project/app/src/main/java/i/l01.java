package i;

import i.ab2;
import j$.util.DesugarTimeZone;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class l01 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final TimeZone f8733 = DesugarTimeZone.getTimeZone("UTC");

    /* JADX WARN: Removed duplicated region for block: B:55:0x00ec A[Catch: IllegalArgumentException | IndexOutOfBoundsException -> 0x01d3, TRY_LEAVE, TryCatch #0 {IllegalArgumentException | IndexOutOfBoundsException -> 0x01d3, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0037, B:13:0x003d, B:18:0x0055, B:20:0x0065, B:21:0x0067, B:23:0x0073, B:24:0x0076, B:26:0x007c, B:30:0x0086, B:35:0x0096, B:37:0x009e, B:38:0x00a2, B:40:0x00a8, B:44:0x00b4, B:47:0x00bd, B:50:0x00cc, B:53:0x00e6, B:55:0x00ec, B:59:0x019a, B:59:0x019a, B:64:0x00fd, B:64:0x00fd, B:65:0x0118, B:65:0x0118, B:66:0x0119, B:66:0x0119, B:68:0x0124, B:68:0x0124, B:69:0x0135, B:69:0x0135, B:71:0x0142, B:71:0x0142, B:73:0x014a, B:73:0x014a, B:75:0x0169, B:75:0x0169, B:77:0x0177, B:77:0x0177, B:78:0x0199, B:78:0x0199, B:79:0x01cb, B:79:0x01cb, B:80:0x01d2, B:80:0x01d2, B:81:0x00cf, B:84:0x00b9), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01cb A[Catch: IllegalArgumentException | IndexOutOfBoundsException -> 0x01d3, IllegalArgumentException | IndexOutOfBoundsException -> 0x01d3, TryCatch #0 {IllegalArgumentException | IndexOutOfBoundsException -> 0x01d3, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0037, B:13:0x003d, B:18:0x0055, B:20:0x0065, B:21:0x0067, B:23:0x0073, B:24:0x0076, B:26:0x007c, B:30:0x0086, B:35:0x0096, B:37:0x009e, B:38:0x00a2, B:40:0x00a8, B:44:0x00b4, B:47:0x00bd, B:50:0x00cc, B:53:0x00e6, B:55:0x00ec, B:59:0x019a, B:59:0x019a, B:64:0x00fd, B:64:0x00fd, B:65:0x0118, B:65:0x0118, B:66:0x0119, B:66:0x0119, B:68:0x0124, B:68:0x0124, B:69:0x0135, B:69:0x0135, B:71:0x0142, B:71:0x0142, B:73:0x014a, B:73:0x014a, B:75:0x0169, B:75:0x0169, B:77:0x0177, B:77:0x0177, B:78:0x0199, B:78:0x0199, B:79:0x01cb, B:79:0x01cb, B:80:0x01d2, B:80:0x01d2, B:81:0x00cf, B:84:0x00b9), top: B:2:0x0004 }] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Date m6658(String str, ParsePosition parsePosition) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int length;
        char charAt;
        int length2;
        try {
            int index = parsePosition.getIndex();
            int i9 = index + 4;
            int m6660 = m6660(index, i9, str);
            if (m6659('-', i9, str)) {
                i9 = index + 5;
            }
            int i10 = i9 + 2;
            int m66602 = m6660(i9, i10, str);
            if (m6659('-', i10, str)) {
                i10 = i9 + 3;
            }
            int i11 = i10 + 2;
            int m66603 = m6660(i10, i11, str);
            boolean m6659 = m6659('T', i11, str);
            if (!m6659 && str.length() <= i11) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(m6660, m66602 - 1, m66603);
                gregorianCalendar.setLenient(false);
                parsePosition.setIndex(i11);
                return gregorianCalendar.getTime();
            }
            if (m6659) {
                int i12 = i10 + 5;
                i7 = m6660(i10 + 3, i12, str);
                if (m6659(':', i12, str)) {
                    i12 = i10 + 6;
                }
                int i13 = i12 + 2;
                i3 = m6660(i12, i13, str);
                if (m6659(':', i13, str)) {
                    i13 = i12 + 3;
                }
                if (str.length() <= i13 || (charAt = str.charAt(i13)) == 'Z' || charAt == '+' || charAt == '-') {
                    i11 = i13;
                    i2 = i7;
                } else {
                    i4 = i13 + 2;
                    i6 = m6660(i13, i4, str);
                    if (i6 > 59 && i6 < 63) {
                        i6 = 59;
                    }
                    if (m6659('.', i4, str)) {
                        int i14 = i13 + 3;
                        for (int i15 = i13 + 4; i15 < str.length(); i15++) {
                            char charAt2 = str.charAt(i15);
                            if (charAt2 < '0' || charAt2 > '9') {
                                length2 = i15;
                                break;
                            }
                        }
                        length2 = str.length();
                        int min = Math.min(length2, i13 + 6);
                        i5 = m6660(i14, min, str);
                        int i16 = min - i14;
                        if (i16 == 1) {
                            i5 *= 100;
                        } else if (i16 == 2) {
                            i5 *= 10;
                        }
                        i4 = length2;
                        i8 = i3;
                        if (str.length() <= i4) {
                            throw new IllegalArgumentException("No time zone indicator");
                        }
                        char charAt3 = str.charAt(i4);
                        TimeZone timeZone = f8733;
                        if (charAt3 == 'Z') {
                            length = i4 + 1;
                        } else {
                            if (charAt3 != '+' && charAt3 != '-') {
                                throw new IndexOutOfBoundsException("Invalid time zone indicator '" + charAt3 + "'");
                            }
                            String substring = str.substring(i4);
                            if (substring.length() < 5) {
                                substring = substring + "00";
                            }
                            length = i4 + substring.length();
                            if (!substring.equals("+0000") && !substring.equals("+00:00")) {
                                String str2 = "GMT" + substring;
                                timeZone = DesugarTimeZone.getTimeZone(str2);
                                String id = timeZone.getID();
                                if (!id.equals(str2) && !id.replace(":", "").equals(str2)) {
                                    throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str2 + " given, resolves to " + timeZone.getID());
                                }
                            }
                        }
                        GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
                        gregorianCalendar2.setLenient(false);
                        gregorianCalendar2.set(1, m6660);
                        gregorianCalendar2.set(2, m66602 - 1);
                        gregorianCalendar2.set(5, m66603);
                        gregorianCalendar2.set(11, i7);
                        gregorianCalendar2.set(12, i8);
                        gregorianCalendar2.set(13, i6);
                        gregorianCalendar2.set(14, i5);
                        parsePosition.setIndex(length);
                        return gregorianCalendar2.getTime();
                    }
                    i8 = i3;
                    i5 = 0;
                    if (str.length() <= i4) {
                    }
                }
            } else {
                i2 = 0;
                i3 = 0;
            }
            i4 = i11;
            i5 = 0;
            i6 = 0;
            i7 = i2;
            i8 = i3;
            if (str.length() <= i4) {
            }
        } catch (IllegalArgumentException | IndexOutOfBoundsException e) {
            String str3 = str == null ? null : "\"" + str + '\"';
            String message = e.getMessage();
            if (message == null || message.isEmpty()) {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException(ab2.AnonymousClass0.m("Failed to parse date [", str3, "]: ", message), parsePosition.getIndex());
            parseException.initCause(e);
            throw parseException;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static boolean m6659(char c, int i2, String str) {
        return i2 < str.length() && str.charAt(i2) == c;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static int m6660(int i2, int i3, String str) {
        int i4;
        int i5;
        if (i2 < 0 || i3 > str.length() || i2 > i3) {
            throw new NumberFormatException(str);
        }
        if (i2 < i3) {
            i5 = i2 + 1;
            int digit = Character.digit(str.charAt(i2), 10);
            if (digit < 0) {
                throw new NumberFormatException("Invalid number: ".concat(str.substring(i2, i3)));
            }
            i4 = -digit;
        } else {
            i4 = 0;
            i5 = i2;
        }
        while (i5 < i3) {
            int i6 = i5 + 1;
            int digit2 = Character.digit(str.charAt(i5), 10);
            if (digit2 < 0) {
                throw new NumberFormatException("Invalid number: ".concat(str.substring(i2, i3)));
            }
            i4 = (i4 * 10) - digit2;
            i5 = i6;
        }
        return -i4;
    }
}

package com.dropbox.core.json;

import i.d61;
import i.f30;
import i.f61;
import i.jk;
import i.z51;
import j$.util.DesugarTimeZone;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class JsonDateReader {
    public static final JsonReader<Date> Dropbox = new JsonReader<Date>() { // from class: com.dropbox.core.json.JsonDateReader.1
        @Override // com.dropbox.core.json.JsonReader
        public Date read(f61 f61Var) {
            z51 mo5311 = f61Var.mo5311();
            try {
                Date parseDropboxDate = JsonDateReader.parseDropboxDate(f61Var.mo5316(), f61Var.mo5319(), f61Var.mo5315());
                f61Var.mo5318();
                return parseDropboxDate;
            } catch (d61 e) {
                throw JsonReadException.fromJackson(e);
            } catch (ParseException e2) {
                throw new JsonReadException("bad date: \"" + e2.getMessage() + " at offset " + e2.getErrorOffset(), mo5311);
            }
        }
    };
    public static final TimeZone UTC = DesugarTimeZone.getTimeZone("UTC");
    public static final JsonReader<Date> DropboxV2 = new JsonReader<Date>() { // from class: com.dropbox.core.json.JsonDateReader.2
        @Override // com.dropbox.core.json.JsonReader
        public Date read(f61 f61Var) {
            z51 mo5311 = f61Var.mo5311();
            try {
                Date parseDropbox8601Date = JsonDateReader.parseDropbox8601Date(f61Var.mo5316(), f61Var.mo5319(), f61Var.mo5315());
                f61Var.mo5318();
                return parseDropbox8601Date;
            } catch (d61 e) {
                throw JsonReadException.fromJackson(e);
            } catch (ParseException e2) {
                throw new JsonReadException("bad date: \"" + e2.getMessage() + " at offset " + e2.getErrorOffset(), mo5311);
            }
        }
    };

    public static int getMonthIndex(char c, char c2, char c3) {
        if (c == 'A') {
            if ((c2 == 'p') && (c3 == 'r')) {
                return 3;
            }
            return (c2 == 'u') & (c3 == 'g') ? 7 : -1;
        }
        if (c == 'D') {
            return (c2 == 'e') & (c3 == 'c') ? 11 : -1;
        }
        if (c == 'F') {
            if ((c2 == 'e') & (c3 == 'b')) {
                return 1;
            }
        } else {
            if (c != 'J') {
                if (c == 'S') {
                    return (c2 == 'e') & (c3 == 'p') ? 8 : -1;
                }
                switch (c) {
                    case 'M':
                        if (c2 != 'a') {
                            return -1;
                        }
                        if (c3 == 'r') {
                            return 2;
                        }
                        return c3 == 'y' ? 4 : -1;
                    case 'N':
                        return (c2 == 'o') & (c3 == 'v') ? 10 : -1;
                    case 'O':
                        return (c2 == 'c') & (c3 == 't') ? 9 : -1;
                    default:
                        return -1;
                }
            }
            if (!((c2 == 'a') & (c3 == 'n'))) {
                if (c2 != 'u') {
                    return -1;
                }
                if (c3 == 'n') {
                    return 5;
                }
                return c3 == 'l' ? 6 : -1;
            }
        }
        return 0;
    }

    private static boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }

    public static boolean isValidDayOfWeek(char c, char c2, char c3) {
        if (c == 'F') {
            if (!((c2 == 'r') & (c3 == 'i'))) {
                return false;
            }
        } else if (c == 'M') {
            if (!((c2 == 'o') & (c3 == 'n'))) {
                return false;
            }
        } else if (c == 'W') {
            if (!((c2 == 'e') & (c3 == 'd'))) {
                return false;
            }
        } else if (c == 'S') {
            if (!((c2 == 'u') & (c3 == 'n'))) {
                if (!((c2 == 'a') & (c3 == 't'))) {
                    return false;
                }
            }
        } else {
            if (c != 'T') {
                return false;
            }
            if (!((c2 == 'u') & (c3 == 'e'))) {
                if (!((c2 == 'h') & (c3 == 'u'))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static Date parseDropbox8601Date(char[] cArr, int i2, int i3) {
        if (i3 != 20 && i3 != 24) {
            throw new ParseException(f30.m5276(i3, "expecting date to be 20 or 24 characters, got "), 0);
        }
        String str = new String(cArr, i2, i3);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(i3 == 20 ? "yyyy-MM-dd'T'HH:mm:ss'Z'" : "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        try {
            Date parse = simpleDateFormat.parse(str);
            if (parse != null) {
                return parse;
            }
            throw new ParseException("invalid date".concat(str), 0);
        } catch (IllegalArgumentException unused) {
            throw new ParseException("invalid characters in date".concat(str), 0);
        }
    }

    public static Date parseDropboxDate(char[] cArr, int i2, int i3) {
        if (i3 != 31) {
            throw new ParseException(f30.m5276(i3, "expecting date to be 31 characters, got "), 0);
        }
        if (cArr.length < i2 + 31 || i2 < 0) {
            jk.m6316("range is not within 'b'");
        } else {
            char c = cArr[i2 + 3];
            boolean z = c != ',';
            char c2 = cArr[i2 + 4];
            boolean z2 = z | (c2 != ' ');
            char c3 = cArr[i2 + 7];
            boolean z3 = z2 | (c3 != ' ');
            char c4 = cArr[i2 + 11];
            boolean z4 = z3 | (c4 != ' ');
            char c5 = cArr[i2 + 16];
            boolean z5 = z4 | (c5 != ' ');
            char c6 = cArr[i2 + 19];
            boolean z6 = z5 | (c6 != ':');
            char c7 = cArr[i2 + 22];
            boolean z7 = z6 | (c7 != ':');
            char c8 = cArr[i2 + 25];
            boolean z8 = z7 | (c8 != ' ');
            char c9 = cArr[i2 + 26];
            boolean z9 = z8 | (c9 != '+');
            char c10 = cArr[i2 + 27];
            boolean z10 = z9 | (c10 != '0');
            char c11 = cArr[i2 + 28];
            boolean z11 = z10 | (c11 != '0');
            char c12 = cArr[i2 + 29];
            boolean z12 = z11 | (c12 != '0');
            char c13 = cArr[i2 + 30];
            if (!z12 && !(c13 != '0')) {
                if (!isValidDayOfWeek(cArr[i2], cArr[i2 + 1], cArr[i2 + 2])) {
                    throw new ParseException("invalid day of week", i2);
                }
                int monthIndex = getMonthIndex(cArr[i2 + 8], cArr[i2 + 9], cArr[i2 + 10]);
                if (monthIndex == -1) {
                    throw new ParseException("invalid month", 8);
                }
                char c14 = cArr[i2 + 5];
                char c15 = cArr[i2 + 6];
                if (!isDigit(c14) || !isDigit(c15)) {
                    throw new ParseException("invalid day of month", 5);
                }
                int i4 = ((c14 * '\n') + c15) - 528;
                char c16 = cArr[i2 + 12];
                char c17 = cArr[i2 + 13];
                char c18 = cArr[i2 + 14];
                char c19 = cArr[i2 + 15];
                if (((!isDigit(c16)) | (!isDigit(c17)) | (!isDigit(c18))) || (!isDigit(c19))) {
                    throw new ParseException("invalid year", 12);
                }
                int i5 = (((c18 * '\n') + ((c17 * 'd') + (c16 * 1000))) + c19) - 53328;
                char c20 = cArr[i2 + 17];
                char c21 = cArr[i2 + 18];
                if ((!isDigit(c20)) || (!isDigit(c21))) {
                    throw new ParseException("invalid hour", 17);
                }
                int i6 = ((c20 * '\n') + c21) - 528;
                char c22 = cArr[i2 + 20];
                char c23 = cArr[i2 + 21];
                if ((!isDigit(c22)) || (!isDigit(c23))) {
                    throw new ParseException("invalid minute", 20);
                }
                int i7 = ((c22 * '\n') + c23) - 528;
                char c24 = cArr[i2 + 23];
                char c25 = cArr[i2 + 24];
                if ((!isDigit(c24)) || (!isDigit(c25))) {
                    throw new ParseException("invalid second", 23);
                }
                GregorianCalendar gregorianCalendar = new GregorianCalendar(i5, monthIndex, i4, i6, i7, ((c24 * '\n') + c25) - 528);
                gregorianCalendar.setTimeZone(UTC);
                return gregorianCalendar.getTime();
            }
            if (c != ',') {
                throw new ParseException("expecting ','", 3);
            }
            if (c2 != ' ') {
                throw new ParseException("expecting ' '", 4);
            }
            if (c3 != ' ') {
                throw new ParseException("expecting ' '", 7);
            }
            if (c4 != ' ') {
                throw new ParseException("expecting ' '", 11);
            }
            if (c5 != ' ') {
                throw new ParseException("expecting ' '", 16);
            }
            if (c6 != ':') {
                throw new ParseException("expecting ':'", 19);
            }
            if (c7 != ':') {
                throw new ParseException("expecting ':'", 22);
            }
            if (c8 != ' ') {
                throw new ParseException("expecting ' '", 25);
            }
            if (c9 != '+') {
                throw new ParseException("expecting '+'", 26);
            }
            if (c10 != '0') {
                throw new ParseException("expecting '0'", 27);
            }
            if (c11 != '0') {
                throw new ParseException("expecting '0'", 28);
            }
            if (c12 != '0') {
                throw new ParseException("expecting '0'", 29);
            }
            if (c13 != '0') {
                throw new ParseException("expecting '0'", 30);
            }
            jk.m6315("unreachable");
        }
        return null;
    }
}

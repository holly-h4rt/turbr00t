package com.dropbox.core.json;

import com.dropbox.core.util.LangUtil;
import i.d20;
import i.nw2;
import i.w51;
import i.zw1;
import j$.util.DesugarTimeZone;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class JsonWriter<T> {
    private static final String DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'Z'";
    private static final TimeZone UTC = DesugarTimeZone.getTimeZone("UTC");
    private static final String[] weekdays = {null, "Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
    private static final String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec", null};

    public static String formatDate(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DATE_FORMAT);
        simpleDateFormat.setTimeZone(UTC);
        return simpleDateFormat.format(date);
    }

    private static String zeroPad(String str, int i2) {
        while (str.length() < i2) {
            str = "0".concat(str);
        }
        return str;
    }

    public abstract void write(T t, w51 w51Var);

    public void write(T t, w51 w51Var, int i2) {
        write(t, w51Var);
    }

    public final void writeDate(Date date, w51 w51Var) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(JsonDateReader.UTC);
        gregorianCalendar.setTime(date);
        String num = Integer.toString(gregorianCalendar.get(1));
        String str = months[gregorianCalendar.get(2)];
        String zeroPad = zeroPad(Integer.toString(gregorianCalendar.get(5)), 2);
        String zeroPad2 = zeroPad(Integer.toString(gregorianCalendar.get(11)), 2);
        String zeroPad3 = zeroPad(Integer.toString(gregorianCalendar.get(12)), 2);
        String zeroPad4 = zeroPad(Integer.toString(gregorianCalendar.get(13)), 2);
        String str2 = weekdays[gregorianCalendar.get(7)];
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(", ");
        sb.append(zeroPad);
        sb.append(" ");
        sb.append(str);
        zw1.m10434(sb, " ", num, " ", zeroPad2);
        zw1.m10434(sb, ":", zeroPad3, ":", zeroPad4);
        sb.append(" +0000");
        w51Var.mo5811(sb.toString());
    }

    public final void writeDateIso(Date date, w51 w51Var) {
        w51Var.mo5811(formatDate(date));
    }

    public void writeFields(T t, w51 w51Var) {
    }

    public final void writeToFile(T t, File file) {
        writeToFile((JsonWriter<T>) t, file, true);
    }

    public final void writeToFile(T t, File file, boolean z) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            writeToStream(t, fileOutputStream, z);
        } finally {
            fileOutputStream.close();
        }
    }

    public final void writeToFile(T t, String str) {
        writeToFile((JsonWriter<T>) t, str, true);
    }

    public final void writeToFile(T t, String str, boolean z) {
        writeToFile((JsonWriter<T>) t, new File(str), z);
    }

    public final void writeToStream(T t, OutputStream outputStream) {
        writeToStream(t, outputStream, true);
    }

    public final void writeToStream(T t, OutputStream outputStream, boolean z) {
        nw2 m9230 = JsonReader.jsonFactory.m9230(outputStream);
        if (z && m9230.f15573 == null) {
            m9230.f15573 = new d20();
        }
        try {
            write(t, m9230);
        } finally {
            m9230.flush();
        }
    }

    public final String writeToString(T t) {
        return writeToString(t, true);
    }

    public final String writeToString(T t, boolean z) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            nw2 m9230 = JsonReader.jsonFactory.m9230(byteArrayOutputStream);
            if (z && m9230.f15573 == null) {
                m9230.f15573 = new d20();
            }
            try {
                write(t, m9230);
                m9230.flush();
                return new String(byteArrayOutputStream.toByteArray(), "UTF-8");
            } catch (Throwable th) {
                m9230.flush();
                throw th;
            }
        } catch (IOException e) {
            throw LangUtil.mkAssert("Impossible", e);
        }
    }
}

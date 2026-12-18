package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k10 extends ku2 {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final h10 f8097 = new h10();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ArrayList f8098;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final j10 f8099;

    public k10(j10 j10Var, int i2, int i3) {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        this.f8098 = arrayList;
        Objects.requireNonNull(j10Var);
        this.f8099 = j10Var;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i2, i3, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i2, i3));
        }
        if (y41.f16552 >= 9) {
            if (i2 == 0) {
                str = "EEEE, MMMM d, yyyy";
            } else if (i2 == 1) {
                str = "MMMM d, yyyy";
            } else if (i2 == 2) {
                str = "MMM d, yyyy";
            } else {
                if (i2 != 3) {
                    jk.m6316(f30.m5276(i2, "Unknown DateFormat style: "));
                    throw null;
                }
                str = "M/d/yy";
            }
            StringBuilder sb = new StringBuilder(str);
            sb.append(" ");
            if (i3 == 0 || i3 == 1) {
                str2 = "h:mm:ss a z";
            } else if (i3 == 2) {
                str2 = "h:mm:ss a";
            } else {
                if (i3 != 3) {
                    jk.m6316(f30.m5276(i3, "Unknown DateFormat style: "));
                    throw null;
                }
                str2 = "h:mm a";
            }
            sb.append(str2);
            arrayList.add(new SimpleDateFormat(sb.toString(), locale));
        }
    }

    public final String toString() {
        StringBuilder sb;
        String simpleName;
        DateFormat dateFormat = (DateFormat) this.f8098.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            sb = new StringBuilder("DefaultDateTypeAdapter(");
            simpleName = ((SimpleDateFormat) dateFormat).toPattern();
        } else {
            sb = new StringBuilder("DefaultDateTypeAdapter(");
            simpleName = dateFormat.getClass().getSimpleName();
        }
        sb.append(simpleName);
        sb.append(')');
        return sb.toString();
    }

    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        Date m6658;
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        String nextString = jsonReader.nextString();
        synchronized (this.f8098) {
            Iterator it = this.f8098.iterator();
            while (true) {
                if (!it.hasNext()) {
                    try {
                        m6658 = l01.m6658(nextString, new ParsePosition(0));
                        break;
                    } catch (ParseException e) {
                        StringBuilder m9758 = vs1.m9758("Failed parsing '", nextString, "' as Date; at path ");
                        m9758.append(jsonReader.getPreviousPath());
                        throw new RuntimeException(m9758.toString(), e);
                    }
                }
                DateFormat dateFormat = (DateFormat) it.next();
                TimeZone timeZone = dateFormat.getTimeZone();
                try {
                    m6658 = dateFormat.parse(nextString);
                    dateFormat.setTimeZone(timeZone);
                    break;
                } catch (ParseException unused) {
                    dateFormat.setTimeZone(timeZone);
                } catch (Throwable th) {
                    dateFormat.setTimeZone(timeZone);
                    throw th;
                }
            }
        }
        return this.f8099.mo5970(m6658);
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        String format;
        Date date = (Date) obj;
        if (date == null) {
            jsonWriter.nullValue();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f8098.get(0);
        synchronized (this.f8098) {
            format = dateFormat.format(date);
        }
        jsonWriter.value(format);
    }
}

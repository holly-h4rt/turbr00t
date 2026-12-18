package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vg2 extends ku2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final a f15252 = new a();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final SimpleDateFormat f15253;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public class a implements lu2 {
        @Override // i.lu2
        /* renamed from: ۦۖ۫ */
        public final ku2 mo4791(y92 y92Var, yv2 yv2Var) {
            if (yv2Var.getRawType() == Date.class) {
                return new vg2(0);
            }
            return null;
        }
    }

    private vg2() {
        this.f15253 = new SimpleDateFormat("MMM d, yyyy");
    }

    public /* synthetic */ vg2(int i2) {
        this();
    }

    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        Date date;
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        String nextString = jsonReader.nextString();
        synchronized (this) {
            TimeZone timeZone = this.f15253.getTimeZone();
            try {
                try {
                    date = new Date(this.f15253.parse(nextString).getTime());
                } catch (ParseException e) {
                    throw new RuntimeException("Failed parsing '" + nextString + "' as SQL Date; at path " + jsonReader.getPreviousPath(), e);
                }
            } finally {
                this.f15253.setTimeZone(timeZone);
            }
        }
        return date;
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
        synchronized (this) {
            format = this.f15253.format((java.util.Date) date);
        }
        jsonWriter.value(format);
    }
}

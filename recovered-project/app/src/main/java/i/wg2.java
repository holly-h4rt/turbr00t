package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wg2 extends ku2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final a f15752 = new a();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final SimpleDateFormat f15753;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public class a implements lu2 {
        @Override // i.lu2
        /* renamed from: ۦۖ۫ */
        public final ku2 mo4791(y92 y92Var, yv2 yv2Var) {
            if (yv2Var.getRawType() == Time.class) {
                return new wg2(0);
            }
            return null;
        }
    }

    private wg2() {
        this.f15753 = new SimpleDateFormat("hh:mm:ss a");
    }

    public /* synthetic */ wg2(int i2) {
        this();
    }

    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        Time time;
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        String nextString = jsonReader.nextString();
        synchronized (this) {
            TimeZone timeZone = this.f15753.getTimeZone();
            try {
                try {
                    time = new Time(this.f15753.parse(nextString).getTime());
                } catch (ParseException e) {
                    throw new RuntimeException("Failed parsing '" + nextString + "' as SQL Time; at path " + jsonReader.getPreviousPath(), e);
                }
            } finally {
                this.f15753.setTimeZone(timeZone);
            }
        }
        return time;
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        String format;
        Time time = (Time) obj;
        if (time == null) {
            jsonWriter.nullValue();
            return;
        }
        synchronized (this) {
            format = this.f15753.format((Date) time);
        }
        jsonWriter.value(format);
    }
}

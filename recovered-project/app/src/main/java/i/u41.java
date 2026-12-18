package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import j$.time.Duration;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.LocalTime;
import j$.time.MonthDay;
import j$.time.OffsetDateTime;
import j$.time.OffsetTime;
import j$.time.Period;
import j$.time.Year;
import j$.time.YearMonth;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.ZonedDateTime;
import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class u41 implements qv2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final t41 f14432 = new t41(new String[]{"seconds", "nanos"}, 2);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final t41 f14431 = new t41(new String[]{"seconds", "nanos"}, 3);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final t41 f14433 = new t41(new String[]{"year", "month", "day"}, 4);

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final t41 f14426 = new t41(new String[]{"hour", "minute", "second", "nano"}, 5);

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final t41 f14424 = new t41(new String[]{"month", "day"}, 6);

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final t41 f14425 = new t41(new String[]{"years", "months", "days"}, 7);

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final t41 f14429 = new t41(new String[]{"year"}, 0);

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final t41 f14430 = new t41(new String[]{"year", "month"}, 1);

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final ju2 f14427 = new a().m6635();

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final b f14428 = new b();

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public class a extends ku2 {
        @Override // i.ku2
        /* renamed from: ۦۖۨ */
        public final Object mo3551(JsonReader jsonReader) {
            jsonReader.beginObject();
            String str = null;
            Integer num = null;
            while (jsonReader.peek() != JsonToken.END_OBJECT) {
                String nextName = jsonReader.nextName();
                nextName.getClass();
                if (nextName.equals("totalSeconds")) {
                    num = Integer.valueOf(jsonReader.nextInt());
                } else if (nextName.equals("id")) {
                    str = jsonReader.nextString();
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            if (str != null) {
                return ZoneId.of(str);
            }
            if (num != null) {
                return ZoneOffset.ofTotalSeconds(num.intValue());
            }
            throw new RuntimeException("Missing id or totalSeconds field; at path " + jsonReader.getPreviousPath());
        }

        @Override // i.ku2
        /* renamed from: ۦۖ۬ */
        public final void mo3552(JsonWriter jsonWriter, Object obj) {
            ZoneId zoneId = (ZoneId) obj;
            boolean z = zoneId instanceof ZoneOffset;
            jsonWriter.beginObject();
            if (z) {
                jsonWriter.name("totalSeconds");
                jsonWriter.value(((ZoneOffset) zoneId).getTotalSeconds());
            } else {
                jsonWriter.name("id");
                jsonWriter.value(zoneId.getId());
            }
            jsonWriter.endObject();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public class b implements lu2 {
        @Override // i.lu2
        /* renamed from: ۦۖ۫ */
        public final ku2 mo4791(y92 y92Var, yv2 yv2Var) {
            ku2 v41Var;
            Class rawType = yv2Var.getRawType();
            if (rawType.getName().startsWith("java.time.")) {
                if (rawType == Duration.class) {
                    return u41.f14432;
                }
                if (rawType == Instant.class) {
                    return u41.f14431;
                }
                if (rawType == LocalDate.class) {
                    return u41.f14433;
                }
                if (rawType == LocalTime.class) {
                    return u41.f14426;
                }
                if (rawType == LocalDateTime.class) {
                    return u41.m9444(y92Var);
                }
                if (rawType == MonthDay.class) {
                    return u41.f14424;
                }
                if (rawType == OffsetDateTime.class) {
                    v41Var = new jr(u41.m9444(y92Var), y92Var.m10080(ZoneOffset.class), 1);
                } else if (rawType == OffsetTime.class) {
                    t41 t41Var = u41.f14424;
                    v41Var = new w41(y92Var.m10080(LocalTime.class), y92Var.m10080(ZoneOffset.class), 1);
                } else {
                    if (rawType == Period.class) {
                        return u41.f14425;
                    }
                    if (rawType == Year.class) {
                        return u41.f14429;
                    }
                    if (rawType == YearMonth.class) {
                        return u41.f14430;
                    }
                    if (rawType == ZoneId.class || rawType == ZoneOffset.class) {
                        return u41.f14427;
                    }
                    if (rawType == ZonedDateTime.class) {
                        v41Var = new v41(u41.m9444(y92Var), y92Var.m10080(ZoneOffset.class), y92Var.m10080(ZoneId.class), 0);
                    }
                }
                return v41Var.m6635();
            }
            return null;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static ju2 m9444(y92 y92Var) {
        return new w41(y92Var.m10080(LocalDate.class), y92Var.m10080(LocalTime.class), 0).m6635();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m9445(Serializable serializable, String str, JsonReader jsonReader) {
        if (serializable != null) {
            return;
        }
        StringBuilder m9758 = vs1.m9758("Missing ", str, " field; at path ");
        m9758.append(jsonReader.getPreviousPath());
        throw new RuntimeException(m9758.toString());
    }
}

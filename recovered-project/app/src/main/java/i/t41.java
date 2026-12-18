package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import j$.time.Duration;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.MonthDay;
import j$.time.Period;
import j$.time.Year;
import j$.time.YearMonth;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t41 extends ku2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ int f13808;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final List f13809;

    public t41(String[] strArr, int i2) {
        this.f13808 = i2;
        this.f13809 = Arrays.asList(strArr);
    }

    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        jsonReader.beginObject();
        List list = this.f13809;
        long[] jArr = new long[list.size()];
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            int indexOf = list.indexOf(jsonReader.nextName());
            if (indexOf >= 0) {
                jArr[indexOf] = jsonReader.nextLong();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        switch (this.f13808) {
            case 0:
                return Year.of(Math.toIntExact(jArr[0]));
            case 1:
                return YearMonth.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]));
            case 2:
                return Duration.ofSeconds(jArr[0], jArr[1]);
            case 3:
                return Instant.ofEpochSecond(jArr[0], jArr[1]);
            case 4:
                return LocalDate.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]), Math.toIntExact(jArr[2]));
            case 5:
                return LocalTime.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]), Math.toIntExact(jArr[2]), Math.toIntExact(jArr[3]));
            case 6:
                return MonthDay.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]));
            case 7:
                return Period.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]), Math.toIntExact(jArr[2]));
            default:
                return new GregorianCalendar(rv2.m8922(jArr[0]), rv2.m8922(jArr[1]), rv2.m8922(jArr[2]), rv2.m8922(jArr[3]), rv2.m8922(jArr[4]), rv2.m8922(jArr[5]));
        }
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        long[] jArr;
        if (obj == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.beginObject();
        int i2 = 0;
        switch (this.f13808) {
            case 0:
                jArr = new long[]{((Year) obj).getValue()};
                break;
            case 1:
                YearMonth yearMonth = (YearMonth) obj;
                jArr = new long[]{yearMonth.getYear(), yearMonth.getMonthValue()};
                break;
            case 2:
                jArr = new long[]{((Duration) obj).getSeconds(), r2.getNano()};
                break;
            case 3:
                jArr = new long[]{((Instant) obj).getEpochSecond(), r2.getNano()};
                break;
            case 4:
                LocalDate localDate = (LocalDate) obj;
                jArr = new long[]{localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth()};
                break;
            case 5:
                LocalTime localTime = (LocalTime) obj;
                jArr = new long[]{localTime.getHour(), localTime.getMinute(), localTime.getSecond(), localTime.getNano()};
                break;
            case 6:
                MonthDay monthDay = (MonthDay) obj;
                jArr = new long[]{monthDay.getMonthValue(), monthDay.getDayOfMonth()};
                break;
            case 7:
                Period period = (Period) obj;
                jArr = new long[]{period.getYears(), period.getMonths(), period.getDays()};
                break;
            default:
                Calendar calendar = (Calendar) obj;
                i2 = 0;
                jArr = new long[]{calendar.get(1), calendar.get(2), calendar.get(5), calendar.get(11), calendar.get(12), calendar.get(13)};
                break;
        }
        int i3 = i2;
        while (true) {
            List list = this.f13809;
            if (i3 >= list.size()) {
                jsonWriter.endObject();
                return;
            } else {
                jsonWriter.name((String) list.get(i3));
                jsonWriter.value(jArr[i3]);
                i3++;
            }
        }
    }
}

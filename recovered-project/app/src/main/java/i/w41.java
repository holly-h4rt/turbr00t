package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.LocalTime;
import j$.time.OffsetTime;
import j$.time.ZoneOffset;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w41 extends ku2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ ku2 f15554;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15555;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ ku2 f15556;

    public /* synthetic */ w41(ku2 ku2Var, ku2 ku2Var2, int i2) {
        this.f15555 = i2;
        this.f15554 = ku2Var;
        this.f15556 = ku2Var2;
    }

    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        int i2 = this.f15555;
        ku2 ku2Var = this.f15556;
        ku2 ku2Var2 = this.f15554;
        jsonReader.beginObject();
        LocalDate localDate = null;
        LocalTime localTime = null;
        if (i2 != 0) {
            ZoneOffset zoneOffset = null;
            while (jsonReader.peek() != JsonToken.END_OBJECT) {
                String nextName = jsonReader.nextName();
                nextName.getClass();
                if (nextName.equals("offset")) {
                    zoneOffset = (ZoneOffset) ku2Var.mo3551(jsonReader);
                } else if (nextName.equals("time")) {
                    localTime = (LocalTime) ku2Var2.mo3551(jsonReader);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            u41.m9445(localTime, "time", jsonReader);
            u41.m9445(zoneOffset, "offset", jsonReader);
            return OffsetTime.of(localTime, zoneOffset);
        }
        LocalTime localTime2 = null;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String nextName2 = jsonReader.nextName();
            nextName2.getClass();
            if (nextName2.equals("date")) {
                localDate = (LocalDate) ku2Var2.mo3551(jsonReader);
            } else if (nextName2.equals("time")) {
                localTime2 = (LocalTime) ku2Var.mo3551(jsonReader);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        u41.m9445(localDate, "date", jsonReader);
        u41.m9445(localTime2, "time", jsonReader);
        return LocalDateTime.of(localDate, localTime2);
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        Object localTime;
        int i2 = this.f15555;
        ku2 ku2Var = this.f15556;
        ku2 ku2Var2 = this.f15554;
        if (i2 != 0) {
            OffsetTime offsetTime = (OffsetTime) obj;
            jsonWriter.beginObject();
            jsonWriter.name("time");
            ku2Var2.mo3552(jsonWriter, offsetTime.toLocalTime());
            jsonWriter.name("offset");
            localTime = offsetTime.getOffset();
        } else {
            LocalDateTime localDateTime = (LocalDateTime) obj;
            jsonWriter.beginObject();
            jsonWriter.name("date");
            ku2Var2.mo3552(jsonWriter, localDateTime.l());
            jsonWriter.name("time");
            localTime = localDateTime.toLocalTime();
        }
        ku2Var.mo3552(jsonWriter, localTime);
        jsonWriter.endObject();
    }
}

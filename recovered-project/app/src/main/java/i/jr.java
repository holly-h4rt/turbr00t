package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import j$.time.LocalDateTime;
import j$.time.OffsetDateTime;
import j$.time.ZoneOffset;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jr extends ku2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object f7952;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f7953;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Object f7954;

    public jr(gv2 gv2Var, Class cls) {
        this.f7953 = 2;
        this.f7954 = gv2Var;
        this.f7952 = cls;
    }

    public /* synthetic */ jr(ku2 ku2Var, Object obj, int i2) {
        this.f7953 = i2;
        this.f7952 = ku2Var;
        this.f7954 = obj;
    }

    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        int i2 = this.f7953;
        Object obj = this.f7954;
        Object obj2 = this.f7952;
        LocalDateTime localDateTime = null;
        if (i2 == 0) {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            Collection collection = (Collection) ((ar1) obj).mo3545();
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                collection.add(((v41) obj2).f14984.mo3551(jsonReader));
            }
            jsonReader.endArray();
            return collection;
        }
        if (i2 == 1) {
            jsonReader.beginObject();
            ZoneOffset zoneOffset = null;
            while (jsonReader.peek() != JsonToken.END_OBJECT) {
                String nextName = jsonReader.nextName();
                nextName.getClass();
                if (nextName.equals("offset")) {
                    zoneOffset = (ZoneOffset) ((ku2) obj).mo3551(jsonReader);
                } else if (nextName.equals("dateTime")) {
                    localDateTime = (LocalDateTime) ((ju2) obj2).mo3551(jsonReader);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            u41.m9445(localDateTime, "dateTime", jsonReader);
            u41.m9445(zoneOffset, "offset", jsonReader);
            return OffsetDateTime.of(localDateTime, zoneOffset);
        }
        Class cls = (Class) obj2;
        Object mo3551 = ((gv2) obj).f6350.mo3551(jsonReader);
        if (mo3551 == null || cls.isInstance(mo3551)) {
            return mo3551;
        }
        throw new RuntimeException("Expected a " + cls.getName() + " but was " + mo3551.getClass().getName() + "; at path " + jsonReader.getPreviousPath());
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        int i2 = this.f7953;
        Object obj2 = this.f7952;
        Object obj3 = this.f7954;
        if (i2 != 0) {
            if (i2 != 1) {
                ((gv2) obj3).f6350.mo3552(jsonWriter, obj);
                return;
            }
            OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
            jsonWriter.beginObject();
            jsonWriter.name("dateTime");
            ((ju2) obj2).mo3552(jsonWriter, offsetDateTime.toLocalDateTime());
            jsonWriter.name("offset");
            ((ku2) obj3).mo3552(jsonWriter, offsetDateTime.getOffset());
            jsonWriter.endObject();
            return;
        }
        Collection collection = (Collection) obj;
        if (collection == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.beginArray();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ((v41) obj2).mo3552(jsonWriter, it.next());
        }
        jsonWriter.endArray();
    }
}

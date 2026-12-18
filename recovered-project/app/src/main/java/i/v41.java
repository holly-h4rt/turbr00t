package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import i.ab2;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.ZonedDateTime;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v41 extends ku2 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Object f14981;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object f14982;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f14983;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ku2 f14984;

    public v41(kr krVar, v41 v41Var, v41 v41Var2, ar1 ar1Var) {
        this.f14983 = 1;
        this.f14982 = v41Var;
        this.f14984 = v41Var2;
        this.f14981 = ar1Var;
    }

    public /* synthetic */ v41(Object obj, ku2 ku2Var, Object obj2, int i2) {
        this.f14983 = i2;
        this.f14982 = obj;
        this.f14984 = ku2Var;
        this.f14981 = obj2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:41:0x00c0. Please report as an issue. */
    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        int i2 = this.f14983;
        LocalDateTime localDateTime = null;
        if (i2 != 0) {
            if (i2 != 1) {
                return this.f14984.mo3551(jsonReader);
            }
            JsonToken peek = jsonReader.peek();
            if (peek == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            Map map = (Map) ((ar1) this.f14981).mo3545();
            if (peek != JsonToken.BEGIN_ARRAY) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    k61.INSTANCE.promoteNameToValue(jsonReader);
                    Object mo3551 = ((v41) this.f14982).f14984.mo3551(jsonReader);
                    Object mo35512 = ((v41) this.f14984).f14984.mo3551(jsonReader);
                    if (map.containsKey(mo3551)) {
                        throw new RuntimeException(ab2.AnonymousClass0.m("duplicate key: ", mo3551));
                    }
                    map.put(mo3551, mo35512);
                }
                jsonReader.endObject();
                return map;
            }
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                jsonReader.beginArray();
                Object mo35513 = ((v41) this.f14982).f14984.mo3551(jsonReader);
                Object mo35514 = ((v41) this.f14984).f14984.mo3551(jsonReader);
                if (map.containsKey(mo35513)) {
                    throw new RuntimeException(ab2.AnonymousClass0.m("duplicate key: ", mo35513));
                }
                map.put(mo35513, mo35514);
                jsonReader.endArray();
            }
            jsonReader.endArray();
            return map;
        }
        jsonReader.beginObject();
        ZoneOffset zoneOffset = null;
        ZoneId zoneId = null;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -1019779949:
                    if (nextName.equals("offset")) {
                        c = 0;
                        break;
                    }
                    break;
                case 3744684:
                    if (nextName.equals("zone")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1792749467:
                    if (nextName.equals("dateTime")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    zoneOffset = (ZoneOffset) this.f14984.mo3551(jsonReader);
                    break;
                case 1:
                    zoneId = (ZoneId) ((ku2) this.f14981).mo3551(jsonReader);
                    break;
                case 2:
                    localDateTime = (LocalDateTime) ((ju2) this.f14982).mo3551(jsonReader);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        u41.m9445(localDateTime, "dateTime", jsonReader);
        u41.m9445(zoneOffset, "offset", jsonReader);
        u41.m9445(zoneId, "zone", jsonReader);
        return ZonedDateTime.ofInstant(localDateTime, zoneOffset, zoneId);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0041, code lost:
    
        if ((r1 instanceof i.h42) != false) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.reflect.Type] */
    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        ku2 mo6240;
        int i2 = this.f14983;
        Object obj2 = this.f14982;
        Object obj3 = this.f14981;
        ku2 ku2Var = this.f14984;
        if (i2 == 0) {
            ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
            if (zonedDateTime != null) {
                jsonWriter.beginObject();
                jsonWriter.name("dateTime");
                ((ju2) obj2).mo3552(jsonWriter, zonedDateTime.s());
                jsonWriter.name("offset");
                ku2Var.mo3552(jsonWriter, zonedDateTime.getOffset());
                jsonWriter.name("zone");
                ((ku2) obj3).mo3552(jsonWriter, zonedDateTime.getZone());
                jsonWriter.endObject();
                return;
            }
            jsonWriter.nullValue();
        }
        if (i2 != 1) {
            ?? r2 = (Type) obj3;
            Class<?> cls = (obj == null || !((r2 instanceof Class) || (r2 instanceof TypeVariable))) ? r2 : obj.getClass();
            if (cls != r2) {
                ku2 m10088 = ((y92) obj2).m10088(yv2.get((Type) cls));
                if (m10088 instanceof h42) {
                    ku2 ku2Var2 = ku2Var;
                    while ((ku2Var2 instanceof jd2) && (mo6240 = ((jd2) ku2Var2).mo6240()) != ku2Var2) {
                        ku2Var2 = mo6240;
                    }
                }
                ku2Var = m10088;
            }
            ku2Var.mo3552(jsonWriter, obj);
            return;
        }
        Map map = (Map) obj;
        if (map != null) {
            jsonWriter.beginObject();
            for (Map.Entry entry : map.entrySet()) {
                jsonWriter.name(String.valueOf(entry.getKey()));
                ((v41) ku2Var).mo3552(jsonWriter, entry.getValue());
            }
            jsonWriter.endObject();
            return;
        }
        jsonWriter.nullValue();
    }
}

package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tg0 extends ku2 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final sg0 f14059 = new sg0();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final HashMap f14060;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final HashMap f14061;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final HashMap f14062;

    public tg0(Class cls) {
        try {
            Field[] declaredFields = cls.getDeclaredFields();
            int i2 = 0;
            for (Field field : declaredFields) {
                if (field.isEnumConstant()) {
                    declaredFields[i2] = field;
                    i2++;
                }
            }
            Field[] fieldArr = (Field[]) Arrays.copyOf(declaredFields, i2);
            int ceil = (int) Math.ceil(i2 / 0.75f);
            this.f14061 = new HashMap(ceil);
            this.f14060 = new HashMap(ceil);
            this.f14062 = new HashMap(ceil);
            AccessibleObject.setAccessible(fieldArr, true);
            for (Field field2 : fieldArr) {
                Enum r5 = (Enum) field2.get(null);
                String name = r5.name();
                String str = r5.toString();
                md2 md2Var = (md2) field2.getAnnotation(md2.class);
                if (md2Var != null) {
                    name = md2Var.value();
                    for (String str2 : md2Var.alternate()) {
                        this.f14061.put(str2, r5);
                    }
                }
                this.f14061.put(name, r5);
                this.f14060.put(str, r5);
                this.f14062.put(r5, name);
            }
        } catch (IllegalAccessException e) {
            jk.m6315(e);
            throw null;
        }
    }

    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        String nextString = jsonReader.nextString();
        Enum r0 = (Enum) this.f14061.get(nextString);
        return r0 == null ? (Enum) this.f14060.get(nextString) : r0;
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        Enum r2 = (Enum) obj;
        jsonWriter.value(r2 == null ? null : (String) this.f14062.get(r2));
    }
}

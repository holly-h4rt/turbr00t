package i;

import com.google.gson.stream.JsonReader;
import i.ab2;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k42 extends h42 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final HashMap f8184;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final HashMap f8185;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Constructor f8186;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Object[] f8187;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(Byte.TYPE, (byte) 0);
        hashMap.put(Short.TYPE, (short) 0);
        hashMap.put(Integer.TYPE, 0);
        hashMap.put(Long.TYPE, 0L);
        hashMap.put(Float.TYPE, Float.valueOf(0.0f));
        hashMap.put(Double.TYPE, Double.valueOf(0.0d));
        hashMap.put(Character.TYPE, (char) 0);
        hashMap.put(Boolean.TYPE, Boolean.FALSE);
        f8184 = hashMap;
    }

    public k42(Class cls, j42 j42Var) {
        super(j42Var);
        this.f8185 = new HashMap();
        ji jiVar = e42.f4843;
        Constructor mo3910 = jiVar.mo3910(cls);
        this.f8186 = mo3910;
        e42.m5072(mo3910);
        String[] mo3908 = jiVar.mo3908(cls);
        for (int i2 = 0; i2 < mo3908.length; i2++) {
            this.f8185.put(mo3908[i2], Integer.valueOf(i2));
        }
        Class<?>[] parameterTypes = this.f8186.getParameterTypes();
        int length = parameterTypes.length;
        this.f8187 = new Object[length];
        for (int i3 = 0; i3 < length; i3++) {
            this.f8187[i3] = f8184.get(parameterTypes[i3]);
        }
    }

    @Override // i.h42
    /* renamed from: ۦۖ۠ */
    public final Object mo5716(Object obj) {
        Object[] objArr = (Object[]) obj;
        Constructor constructor = this.f8186;
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException e) {
            ji jiVar = e42.f4843;
            jk.m6320("Unexpected IllegalAccessException occurred (Gson 2.14.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
            return null;
        } catch (IllegalArgumentException | InstantiationException e2) {
            throw new RuntimeException(ab2.AnonymousClass0.m("Failed to invoke constructor '", e42.m5074(constructor), "' with args ", Arrays.toString(objArr)), e2);
        } catch (InvocationTargetException e3) {
            jk.m6320("Failed to invoke constructor '" + e42.m5074(constructor) + "' with args " + Arrays.toString(objArr), e3.getCause());
            return null;
        }
    }

    @Override // i.h42
    /* renamed from: ۦۖۡ */
    public final void mo5717(Object obj, JsonReader jsonReader, g42 g42Var) {
        Object[] objArr = (Object[]) obj;
        String str = g42Var.f5941;
        Integer num = (Integer) this.f8185.get(str);
        if (num == null) {
            throw new IllegalStateException("Could not find the index in the constructor '" + e42.m5074(this.f8186) + "' for field with name '" + str + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
        int intValue = num.intValue();
        Object mo3551 = g42Var.f5935.mo3551(jsonReader);
        if (mo3551 != null || !g42Var.f5937) {
            objArr[intValue] = mo3551;
        } else {
            StringBuilder m9758 = vs1.m9758("null is not allowed as value for record component '", str, "' of primitive type; at path ");
            m9758.append(jsonReader.getPath());
            throw new RuntimeException(m9758.toString());
        }
    }

    @Override // i.h42
    /* renamed from: ۦۖۢ */
    public final Object mo5718() {
        return (Object[]) this.f8187.clone();
    }
}

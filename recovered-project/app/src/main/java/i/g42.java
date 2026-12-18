package i;

import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g42 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ ku2 f5934;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ ku2 f5935;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ Method f5936;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final /* synthetic */ boolean f5937;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final /* synthetic */ boolean f5938;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Field f5939;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f5940;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f5941;

    public g42(String str, Field field, Method method, ku2 ku2Var, ku2 ku2Var2, boolean z, boolean z2) {
        this.f5936 = method;
        this.f5934 = ku2Var;
        this.f5935 = ku2Var2;
        this.f5937 = z;
        this.f5938 = z2;
        this.f5940 = str;
        this.f5939 = field;
        this.f5941 = field.getName();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5479(JsonWriter jsonWriter, Object obj) {
        Object obj2;
        Method method = this.f5936;
        if (method != null) {
            try {
                obj2 = method.invoke(obj, null);
            } catch (InvocationTargetException e) {
                throw new RuntimeException(f30.m5288("Accessor ", e42.m5073(method, false), " threw exception"), e.getCause());
            }
        } else {
            obj2 = this.f5939.get(obj);
        }
        if (obj2 != obj) {
            jsonWriter.name(this.f5940);
            this.f5934.mo3552(jsonWriter, obj2);
        }
    }
}

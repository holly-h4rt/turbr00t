package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ks0 extends jd2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public ku2 f8567 = null;

    @Override // i.jd2
    /* renamed from: ۦۖۢ */
    public final ku2 mo6240() {
        ku2 ku2Var = this.f8567;
        if (ku2Var != null) {
            return ku2Var;
        }
        jk.m6318("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        return null;
    }

    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        ku2 ku2Var = this.f8567;
        if (ku2Var != null) {
            return ku2Var.mo3551(jsonReader);
        }
        jk.m6318("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        return null;
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        ku2 ku2Var = this.f8567;
        if (ku2Var != null) {
            ku2Var.mo3552(jsonWriter, obj);
        } else {
            jk.m6318("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
    }
}

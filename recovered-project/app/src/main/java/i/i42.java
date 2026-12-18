package i;

import com.google.gson.stream.JsonReader;
import java.lang.reflect.Field;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i42 extends h42 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ar1 f7016;

    public i42(ar1 ar1Var, j42 j42Var) {
        super(j42Var);
        this.f7016 = ar1Var;
    }

    @Override // i.h42
    /* renamed from: ۦۖ۠ */
    public final Object mo5716(Object obj) {
        return obj;
    }

    @Override // i.h42
    /* renamed from: ۦۖۡ */
    public final void mo5717(Object obj, JsonReader jsonReader, g42 g42Var) {
        Field field = g42Var.f5939;
        Object mo3551 = g42Var.f5935.mo3551(jsonReader);
        if (mo3551 == null && g42Var.f5937) {
            return;
        }
        if (g42Var.f5938) {
            throw new RuntimeException("Cannot set value of 'static final' ".concat(e42.m5073(field, false)));
        }
        field.set(obj, mo3551);
    }

    @Override // i.h42
    /* renamed from: ۦۖۢ */
    public final Object mo5718() {
        return this.f7016.mo3545();
    }
}

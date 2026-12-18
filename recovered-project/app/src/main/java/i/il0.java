package i;

import android.util.FloatProperty;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class il0 extends jl0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ FloatProperty f7327;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il0(String str, FloatProperty floatProperty) {
        super(str);
        this.f7327 = floatProperty;
    }

    @Override // i.jl0
    public final float getValue(Object obj) {
        return ((Float) this.f7327.get(obj)).floatValue();
    }

    @Override // i.jl0
    public final void setValue(Object obj, float f) {
        this.f7327.setValue(obj, f);
    }
}

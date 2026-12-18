package i;

import android.text.Editable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ff0 extends Editable.Factory {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static volatile ff0 f5582;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Object f5583 = new Object();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static Class f5584;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f5584;
        return cls != null ? new hg2(cls, charSequence) : super.newEditable(charSequence);
    }
}

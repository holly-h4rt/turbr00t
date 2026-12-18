package i;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class mp0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final tp0 f9741;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final rp0 f9742 = new Object();

    /* JADX WARN: Type inference failed for: r0v0, types: [i.rp0, java.lang.Object] */
    static {
        tp0 tp0Var = null;
        try {
            tp0Var = (tp0) yp0.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f9741 = tp0Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final void m7309(int i2, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i2);
        }
    }
}

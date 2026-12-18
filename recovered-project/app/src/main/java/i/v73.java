package i;

import android.os.Build;
import android.view.animation.BaseInterpolator;
import java.util.WeakHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class v73 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final WeakHashMap f15036 = new WeakHashMap(0);

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static v73 m9616(nl0 nl0Var) {
        WeakHashMap weakHashMap = f15036;
        v73 v73Var = (v73) weakHashMap.get(nl0Var);
        if (v73Var == null) {
            int intValue = Integer.valueOf(Build.VERSION.SDK).intValue();
            v73Var = intValue >= 14 ? new e83(nl0Var) : intValue >= 11 ? new d83(nl0Var) : new i83(nl0Var);
            weakHashMap.put(nl0Var, v73Var);
        }
        return v73Var;
    }

    /* renamed from: ۦۖ۠ */
    public abstract v73 mo4784(BaseInterpolator baseInterpolator);

    /* renamed from: ۦۖۡ */
    public abstract v73 mo4785(ei0 ei0Var);

    /* renamed from: ۦۖۢ */
    public abstract v73 mo4786();

    /* renamed from: ۦۖۨ */
    public abstract v73 mo4788(float f);

    /* renamed from: ۦۖ۬ */
    public abstract v73 mo4789(float f);
}

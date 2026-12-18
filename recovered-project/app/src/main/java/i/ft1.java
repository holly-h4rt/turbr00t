package i;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ft1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final HashMap f5771;

    static {
        qb1.m8389("PackageManagerHelper");
        f5771 = new HashMap();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final void m5444(PackageManager packageManager, ComponentName componentName, boolean z, oq0 oq0Var) {
        try {
            if (z != ((Boolean) oq0Var.invoke(packageManager, componentName)).booleanValue()) {
                packageManager.setComponentEnabledSetting(componentName, 2 >>> (z ? 1 : 0), 1);
                qb1 m8390 = qb1.m8390();
                componentName.getClassName();
                m8390.getClass();
            }
        } catch (Exception unused) {
            qb1 m83902 = qb1.m8390();
            componentName.getClassName();
            m83902.getClass();
        }
    }
}

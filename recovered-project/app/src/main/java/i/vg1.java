package i;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class vg1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final ts0 f15251;

    /* JADX WARN: Type inference failed for: r0v2, types: [i.w5, java.lang.Object] */
    static {
        Object obj;
        String str;
        int i2 = kl2.f8456;
        try {
            System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
        }
        try {
            Iterator it = Arrays.asList(new Object()).iterator();
            it.getClass();
            Iterator it2 = ed2.m5121(new cv(new ia(it, 2))).iterator();
            if (it2.hasNext()) {
                Object next = it2.next();
                if (it2.hasNext()) {
                    ((w5) next).getClass();
                    do {
                        ((w5) it2.next()).getClass();
                    } while (it2.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            if (((w5) obj) != null) {
                Looper mainLooper = Looper.getMainLooper();
                if (mainLooper != null) {
                    f15251 = new ts0(us0.m9545(mainLooper), false);
                    return;
                }
                str = "The main looper is not available";
            } else {
                str = "Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'";
            }
            jk.m6318(str);
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}

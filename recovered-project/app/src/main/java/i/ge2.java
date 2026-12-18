package i;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ge2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final al2 f6149;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final Set f6150;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String f6151;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final he2 f6152;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final wz f6153;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Context f6154;

    public ge2(Context context, String str, Set set, wz wzVar, he2 he2Var) {
        str.getClass();
        set.getClass();
        jx1 jx1Var = new jx1(context, str, 1);
        this.f6153 = wzVar;
        this.f6152 = he2Var;
        this.f6154 = context;
        this.f6151 = str;
        this.f6149 = new al2(jx1Var);
        this.f6150 = set == je2.f7776 ? null : lr.m6852(set);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
    
        if (r4.isEmpty() == false) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5539(Object obj, cx cxVar) {
        fe2 fe2Var;
        Object obj2;
        int i2;
        if (cxVar instanceof fe2) {
            fe2Var = (fe2) cxVar;
            int i3 = fe2Var.f5579;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fe2Var.f5579 = i3 - Integer.MIN_VALUE;
                obj2 = fe2Var.f5578;
                i2 = fe2Var.f5579;
                boolean z = true;
                if (i2 != 0) {
                    qk0.m8597(obj2);
                    fe2Var.f5577 = this;
                    fe2Var.f5579 = 1;
                    obj2 = this.f6153.invoke(obj, fe2Var);
                    ux uxVar = ux.f14912;
                    if (obj2 == uxVar) {
                        return uxVar;
                    }
                } else {
                    if (i2 != 1) {
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = fe2Var.f5577;
                    qk0.m8597(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                Set set = this.f6150;
                SharedPreferences sharedPreferences = (SharedPreferences) this.f6149.getValue();
                if (set != null) {
                    if (!set.isEmpty()) {
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            if (sharedPreferences.contains((String) it.next())) {
                                break;
                            }
                        }
                    }
                    z = false;
                    return Boolean.valueOf(z);
                }
                Map<String, ?> all = sharedPreferences.getAll();
                all.getClass();
            }
        }
        fe2Var = new fe2(this, cxVar);
        obj2 = fe2Var.f5578;
        i2 = fe2Var.f5579;
        boolean z2 = true;
        if (i2 != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}

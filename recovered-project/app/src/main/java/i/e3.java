package i;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class e3 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final LinkedHashMap f4817 = new LinkedHashMap();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final LinkedHashMap f4816 = new LinkedHashMap();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final LinkedHashMap f4818 = new LinkedHashMap();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ArrayList f4814 = new ArrayList();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final transient LinkedHashMap f4812 = new LinkedHashMap();

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final LinkedHashMap f4813 = new LinkedHashMap();

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final Bundle f4815 = new Bundle();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m5064(String str) {
        LinkedHashMap linkedHashMap = this.f4816;
        if (((Integer) linkedHashMap.get(str)) == null) {
            Iterator it = ((cv) ed2.m5117(c3.f3539)).iterator();
            while (it.hasNext()) {
                Number number = (Number) it.next();
                Integer valueOf = Integer.valueOf(number.intValue());
                LinkedHashMap linkedHashMap2 = this.f4817;
                if (!linkedHashMap2.containsKey(valueOf)) {
                    int intValue = number.intValue();
                    linkedHashMap2.put(Integer.valueOf(intValue), str);
                    linkedHashMap.put(str, Integer.valueOf(intValue));
                    return;
                }
            }
            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m5065(String str) {
        Integer num;
        str.getClass();
        if (!this.f4814.contains(str) && (num = (Integer) this.f4816.remove(str)) != null) {
            this.f4817.remove(num);
        }
        this.f4812.remove(str);
        LinkedHashMap linkedHashMap = this.f4813;
        if (linkedHashMap.containsKey(str)) {
            Objects.toString(linkedHashMap.get(str));
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.f4815;
        if (bundle.containsKey(str)) {
            Objects.toString((ActivityResult) b23.m3640(bundle, str));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.f4818;
        b3 b3Var = (b3) linkedHashMap2.get(str);
        if (b3Var != null) {
            ArrayList arrayList = b3Var.f2970;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                b3Var.f2971.mo5098((i81) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final d3 m5066(final String str, k81 k81Var, final v2 v2Var, final u2 u2Var) {
        str.getClass();
        v2Var.getClass();
        u2Var.getClass();
        e81 lifecycle = k81Var.getLifecycle();
        n81 n81Var = (n81) lifecycle;
        if (n81Var.f10101.compareTo(d81.f4275) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(k81Var);
            d81 d81Var = n81Var.f10101;
            sb.append(" is attempting to register while current state is ");
            sb.append(d81Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString().toString());
        }
        m5064(str);
        LinkedHashMap linkedHashMap = this.f4818;
        b3 b3Var = (b3) linkedHashMap.get(str);
        if (b3Var == null) {
            b3Var = new b3(lifecycle);
        }
        i81 i81Var = new i81() { // from class: i.z2
            @Override // i.i81
            public final void onStateChanged(k81 k81Var2, c81 c81Var) {
                e3 e3Var = e3.this;
                Bundle bundle = e3Var.f4815;
                LinkedHashMap linkedHashMap2 = e3Var.f4812;
                LinkedHashMap linkedHashMap3 = e3Var.f4813;
                String str2 = str;
                str2.getClass();
                u2 u2Var2 = u2Var;
                u2Var2.getClass();
                v2 v2Var2 = v2Var;
                v2Var2.getClass();
                if (c81.ON_START != c81Var) {
                    if (c81.ON_STOP == c81Var) {
                        linkedHashMap2.remove(str2);
                        return;
                    } else {
                        if (c81.ON_DESTROY == c81Var) {
                            e3Var.m5065(str2);
                            return;
                        }
                        return;
                    }
                }
                linkedHashMap2.put(str2, new a3(v2Var2, u2Var2));
                if (linkedHashMap3.containsKey(str2)) {
                    Object obj = linkedHashMap3.get(str2);
                    linkedHashMap3.remove(str2);
                    u2Var2.mo2314(obj);
                }
                ActivityResult activityResult = (ActivityResult) b23.m3640(bundle, str2);
                if (activityResult != null) {
                    bundle.remove(str2);
                    u2Var2.mo2314(v2Var2.mo9606(activityResult.f581, activityResult.f582));
                }
            }
        };
        b3Var.f2971.mo5099(i81Var);
        b3Var.f2970.add(i81Var);
        linkedHashMap.put(str, b3Var);
        return new d3(this, str, v2Var, 0);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public abstract void mo5067(int i2, v2 v2Var, Object obj);

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m5068(int i2, int i3, Intent intent) {
        String str = (String) this.f4817.get(Integer.valueOf(i2));
        if (str == null) {
            return false;
        }
        a3 a3Var = (a3) this.f4812.get(str);
        if ((a3Var != null ? a3Var.f2498 : null) != null) {
            ArrayList arrayList = this.f4814;
            if (arrayList.contains(str)) {
                a3Var.f2498.mo2314(a3Var.f2497.mo9606(i3, intent));
                arrayList.remove(str);
                return true;
            }
        }
        this.f4813.remove(str);
        this.f4815.putParcelable(str, new ActivityResult(i3, intent));
        return true;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final d3 m5069(String str, v2 v2Var, u2 u2Var) {
        m5064(str);
        this.f4812.put(str, new a3(v2Var, u2Var));
        LinkedHashMap linkedHashMap = this.f4813;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            u2Var.mo2314(obj);
        }
        Bundle bundle = this.f4815;
        ActivityResult activityResult = (ActivityResult) b23.m3640(bundle, str);
        if (activityResult != null) {
            bundle.remove(str);
            u2Var.mo2314(v2Var.mo9606(activityResult.f581, activityResult.f582));
        }
        return new d3(this, str, v2Var, 1);
    }
}

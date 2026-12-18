package androidx.fragment.app;

import i.ac;
import i.ep0;
import i.t63;
import i.y63;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class u extends t63 {

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final ac f1174 = new ac(1);

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean f1175;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final HashMap f1180 = new HashMap();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final HashMap f1181 = new HashMap();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final HashMap f1177 = new HashMap();

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f1176 = false;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f1178 = false;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f1179 = false;

    public u(boolean z) {
        this.f1175 = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u.class == obj.getClass()) {
            u uVar = (u) obj;
            if (this.f1180.equals(uVar.f1180) && this.f1181.equals(uVar.f1181) && this.f1177.equals(uVar.f1177)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f1177.hashCode() + ((this.f1181.hashCode() + (this.f1180.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f1180.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f1181.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f1177.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m2315(Fragment fragment) {
        if (this.f1179) {
            FragmentManager.isLoggingEnabled(2);
            return;
        }
        String str = fragment.mWho;
        HashMap hashMap = this.f1180;
        if (hashMap.containsKey(str)) {
            return;
        }
        hashMap.put(fragment.mWho, fragment);
        if (FragmentManager.isLoggingEnabled(2)) {
            fragment.toString();
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m2316(String str, boolean z) {
        HashMap hashMap = this.f1181;
        u uVar = (u) hashMap.get(str);
        if (uVar != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(uVar.f1181.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    FragmentManager.isLoggingEnabled(3);
                    uVar.m2316(str2, true);
                }
            }
            uVar.mo2317();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.f1177;
        y63 y63Var = (y63) hashMap2.get(str);
        if (y63Var != null) {
            y63Var.m10052();
            hashMap2.remove(str);
        }
    }

    @Override // i.t63
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void mo2317() {
        if (FragmentManager.isLoggingEnabled(3)) {
            toString();
        }
        this.f1176 = true;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m2318(ep0 ep0Var) {
        HashMap hashMap = this.f1180;
        hashMap.clear();
        HashMap hashMap2 = this.f1181;
        hashMap2.clear();
        HashMap hashMap3 = this.f1177;
        hashMap3.clear();
        if (ep0Var != null) {
            Iterator it = ep0Var.f5168.iterator();
            while (it.hasNext()) {
                Fragment fragment = (Fragment) it.next();
                if (fragment != null) {
                    hashMap.put(fragment.mWho, fragment);
                }
            }
            for (Map.Entry entry : ep0Var.f5167.entrySet()) {
                u uVar = new u(this.f1175);
                uVar.m2318((ep0) entry.getValue());
                hashMap2.put((String) entry.getKey(), uVar);
            }
            hashMap3.putAll(ep0Var.f5169);
        }
        this.f1178 = false;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final ep0 m2319() {
        HashMap hashMap = this.f1180;
        boolean isEmpty = hashMap.isEmpty();
        HashMap hashMap2 = this.f1181;
        HashMap hashMap3 = this.f1177;
        if (!isEmpty || !hashMap2.isEmpty() || !hashMap3.isEmpty()) {
            HashMap hashMap4 = new HashMap();
            for (Map.Entry entry : hashMap2.entrySet()) {
                ep0 m2319 = ((u) entry.getValue()).m2319();
                if (m2319 != null) {
                    hashMap4.put((String) entry.getKey(), m2319);
                }
            }
            this.f1178 = true;
            if (!hashMap.isEmpty() || !hashMap4.isEmpty() || !hashMap3.isEmpty()) {
                return new ep0(new ArrayList(hashMap.values()), hashMap4, new HashMap(hashMap3));
            }
        }
        return null;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m2320(Fragment fragment) {
        if (this.f1179) {
            FragmentManager.isLoggingEnabled(2);
        } else {
            if (this.f1180.remove(fragment.mWho) == null || !FragmentManager.isLoggingEnabled(2)) {
                return;
            }
            fragment.toString();
        }
    }
}

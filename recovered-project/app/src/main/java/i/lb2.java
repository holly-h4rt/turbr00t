package i;

import android.os.Bundle;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lb2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public t7 f8906;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final nb2 f8907;

    public lb2(nb2 nb2Var) {
        this.f8907 = nb2Var;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m6740() {
        if (!this.f8907.f10189) {
            jk.m6318("Can not perform this action after onSaveInstanceState");
            return;
        }
        t7 t7Var = this.f8906;
        if (t7Var == null) {
            t7Var = new t7(this);
        }
        this.f8906 = t7Var;
        try {
            z71.class.getDeclaredConstructor(null);
            t7 t7Var2 = this.f8906;
            if (t7Var2 != null) {
                ((LinkedHashSet) t7Var2.f13841).add(z71.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class z71 must have default constructor in order to be automatically recreated", e);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final kb2 m6741() {
        kb2 kb2Var;
        nb2 nb2Var = this.f8907;
        synchronized (nb2Var.f10192) {
            Iterator it = nb2Var.f10187.entrySet().iterator();
            do {
                kb2Var = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                kb2 kb2Var2 = (kb2) entry.getValue();
                if (y21.m9980(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    kb2Var = kb2Var2;
                }
            } while (kb2Var == null);
        }
        return kb2Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Bundle m6742(String str) {
        nb2 nb2Var = this.f8907;
        if (!nb2Var.f10188) {
            jk.m6318("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle = nb2Var.f10186;
        if (bundle == null) {
            return null;
        }
        Bundle m6267 = bundle.containsKey(str) ? ji.m6267(bundle, str) : null;
        bundle.remove(str);
        if (bundle.isEmpty()) {
            nb2Var.f10186 = null;
        }
        return m6267;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m6743(String str, kb2 kb2Var) {
        kb2Var.getClass();
        nb2 nb2Var = this.f8907;
        synchronized (nb2Var.f10192) {
            if (nb2Var.f10187.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            nb2Var.f10187.put(str, kb2Var);
        }
    }
}

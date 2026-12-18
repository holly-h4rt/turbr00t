package i;

import android.os.Bundle;
import i.ab2;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v22 implements i81 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14962;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Object f14963;

    public /* synthetic */ v22(Object obj, int i2) {
        this.f14962 = i2;
        this.f14963 = obj;
    }

    @Override // i.i81
    public final void onStateChanged(k81 k81Var, c81 c81Var) {
        String m5288;
        Constructor declaredConstructor;
        int i2 = this.f14962;
        Object obj = this.f14963;
        if (i2 != 0) {
            if (i2 == 1) {
                tt ttVar = (tt) obj;
                tt.access$ensureViewModelStore(ttVar);
                ttVar.getLifecycle().mo5098(this);
                return;
            }
            if (i2 != 2) {
                if (c81Var != c81.ON_CREATE) {
                    ao1.m3527(c81Var, "Next event must be ON_CREATE, it was ");
                    return;
                } else {
                    k81Var.getLifecycle().mo5098(this);
                    ((hb2) obj).m5792();
                    return;
                }
            }
            br0[] br0VarArr = (br0[]) obj;
            int length = br0VarArr.length;
            if (length > 0) {
                br0 br0Var = br0VarArr[0];
                throw null;
            }
            if (length > 0) {
                br0 br0Var2 = br0VarArr[0];
                throw null;
            }
            return;
        }
        ob2 ob2Var = (ob2) obj;
        if (c81Var != c81.ON_CREATE) {
            jk.m6315("Next event must be ON_CREATE");
            return;
        }
        k81Var.getLifecycle().mo5098(this);
        Bundle m6742 = ob2Var.getSavedStateRegistry().m6742("androidx.savedstate.Restarter");
        if (m6742 != null) {
            ArrayList<String> stringArrayList = m6742.getStringArrayList("classes_to_restore");
            if (stringArrayList == null) {
                jk.m6318("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                return;
            }
            for (String str : stringArrayList) {
                try {
                    Class<? extends U> asSubclass = Class.forName(str, false, v22.class.getClassLoader()).asSubclass(jb2.class);
                    asSubclass.getClass();
                    try {
                        declaredConstructor = asSubclass.getDeclaredConstructor(null);
                        declaredConstructor.setAccessible(true);
                    } catch (NoSuchMethodException e) {
                        throw new IllegalStateException(ab2.AnonymousClass0.m("Class ", asSubclass.getSimpleName(), " must have default constructor in order to be automatically recreated"), e);
                    }
                } catch (ClassNotFoundException e2) {
                    e = e2;
                    m5288 = f30.m5288("Class ", str, " wasn't found");
                }
                try {
                    Object newInstance = declaredConstructor.newInstance(null);
                    newInstance.getClass();
                    if (!(ob2Var instanceof z63)) {
                        ao1.m3527(ob2Var, "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ");
                        return;
                    }
                    y63 viewModelStore = ((z63) ob2Var).getViewModelStore();
                    lb2 savedStateRegistry = ob2Var.getSavedStateRegistry();
                    LinkedHashMap linkedHashMap = viewModelStore.f16612;
                    Iterator it = lr.m6850(linkedHashMap.keySet()).iterator();
                    while (it.hasNext()) {
                        t63 t63Var = (t63) linkedHashMap.get(it.next());
                        if (t63Var != null) {
                            lt2.m6870(t63Var, savedStateRegistry, ob2Var.getLifecycle());
                        }
                    }
                    if (!lr.m6850(linkedHashMap.keySet()).isEmpty()) {
                        savedStateRegistry.m6740();
                    }
                } catch (Exception e3) {
                    e = e3;
                    m5288 = f30.m5292("Failed to instantiate ", str);
                    jk.m6320(m5288, e);
                    return;
                }
            }
        }
    }
}

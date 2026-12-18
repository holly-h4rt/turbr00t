package androidx.fragment.app;

import android.os.Bundle;
import i.jw0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class w {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public u f1187;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList f1189 = new ArrayList();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final HashMap f1188 = new HashMap();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final HashMap f1190 = new HashMap();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final ArrayList m2334() {
        ArrayList arrayList = new ArrayList();
        for (v vVar : this.f1188.values()) {
            arrayList.add(vVar != null ? vVar.f1186 : null);
        }
        return arrayList;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final List m2335() {
        ArrayList arrayList;
        if (this.f1189.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f1189) {
            arrayList = new ArrayList(this.f1189);
        }
        return arrayList;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ArrayList m2336() {
        ArrayList arrayList = new ArrayList();
        for (v vVar : this.f1188.values()) {
            if (vVar != null) {
                arrayList.add(vVar);
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final Bundle m2337(Bundle bundle, String str) {
        HashMap hashMap = this.f1190;
        return (Bundle) (bundle != null ? hashMap.put(str, bundle) : hashMap.remove(str));
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m2338(v vVar) {
        Fragment fragment = vVar.f1186;
        String str = fragment.mWho;
        HashMap hashMap = this.f1188;
        if (hashMap.get(str) == null) {
            hashMap.put(fragment.mWho, vVar);
            if (fragment.mRetainInstanceChangedWhileDetached) {
                boolean z = fragment.mRetainInstance;
                u uVar = this.f1187;
                if (z) {
                    uVar.m2315(fragment);
                } else {
                    uVar.m2320(fragment);
                }
                fragment.mRetainInstanceChangedWhileDetached = false;
            }
            if (FragmentManager.isLoggingEnabled(2)) {
                fragment.toString();
            }
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m2339(v vVar) {
        Fragment fragment = vVar.f1186;
        if (fragment.mRetainInstance) {
            this.f1187.m2320(fragment);
        }
        String str = fragment.mWho;
        HashMap hashMap = this.f1188;
        if (hashMap.get(str) == vVar && ((v) hashMap.put(fragment.mWho, null)) != null && FragmentManager.isLoggingEnabled(2)) {
            fragment.toString();
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Fragment m2340(String str) {
        v vVar = (v) this.f1188.get(str);
        if (vVar != null) {
            return vVar.f1186;
        }
        return null;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2341(Fragment fragment) {
        if (this.f1189.contains(fragment)) {
            jw0.m6364(fragment, "Fragment already added: ");
            return;
        }
        synchronized (this.f1189) {
            this.f1189.add(fragment);
        }
        fragment.mAdded = true;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Fragment m2342(String str) {
        Fragment findFragmentByWho;
        for (v vVar : this.f1188.values()) {
            if (vVar != null && (findFragmentByWho = vVar.f1186.findFragmentByWho(str)) != null) {
                return findFragmentByWho;
            }
        }
        return null;
    }
}

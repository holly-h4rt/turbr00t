package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import i.c81;
import i.e81;
import i.ga;
import i.jy;
import i.lb2;
import i.mb2;
import i.n81;
import i.nb2;
import i.ob2;
import i.on1;
import i.pb2;
import i.qk0;
import i.v63;
import i.w63;
import i.y63;
import i.ym0;
import i.z63;
import i.zs0;
import java.util.LinkedHashMap;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class y implements zs0, ob2, z63 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public n81 f1191 = null;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public mb2 f1192 = null;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Fragment f1193;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final y63 f1194;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public w63 f1195;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ym0 f1196;

    public y(Fragment fragment, y63 y63Var, ym0 ym0Var) {
        this.f1193 = fragment;
        this.f1194 = y63Var;
        this.f1196 = ym0Var;
    }

    @Override // i.zs0
    public final jy getDefaultViewModelCreationExtras() {
        Application application;
        Fragment fragment = this.f1193;
        Context applicationContext = fragment.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        on1 on1Var = new on1(0);
        LinkedHashMap linkedHashMap = on1Var.f8038;
        if (application != null) {
            linkedHashMap.put(v63.f15030, application);
        }
        linkedHashMap.put(qk0.f12351, fragment);
        linkedHashMap.put(qk0.f12352, this);
        if (fragment.getArguments() != null) {
            linkedHashMap.put(qk0.f12347, fragment.getArguments());
        }
        return on1Var;
    }

    @Override // i.zs0
    public final w63 getDefaultViewModelProviderFactory() {
        Application application;
        Fragment fragment = this.f1193;
        w63 defaultViewModelProviderFactory = fragment.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(fragment.mDefaultFactory)) {
            this.f1195 = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        w63 w63Var = this.f1195;
        if (w63Var != null) {
            return w63Var;
        }
        Context applicationContext = fragment.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        pb2 pb2Var = new pb2(application, fragment, fragment.getArguments());
        this.f1195 = pb2Var;
        return pb2Var;
    }

    @Override // i.k81
    public final e81 getLifecycle() {
        m2343();
        return this.f1191;
    }

    @Override // i.ob2
    public final lb2 getSavedStateRegistry() {
        m2343();
        return this.f1192.f9543;
    }

    @Override // i.z63
    public final y63 getViewModelStore() {
        m2343();
        return this.f1194;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2343() {
        if (this.f1191 == null) {
            this.f1191 = new n81(this);
            nb2 nb2Var = new nb2(this, new ga(this, 10));
            this.f1192 = new mb2(nb2Var);
            nb2Var.m7526();
            this.f1196.run();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2344(c81 c81Var) {
        this.f1191.m7516(c81Var);
    }
}

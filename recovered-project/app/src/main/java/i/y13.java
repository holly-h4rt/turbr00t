package i;

import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.activities.UserScriptPermissionActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class y13 implements a20 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final Set f16508;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final List f16509;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String f16510 = UUID.randomUUID().toString();

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final WeakReference f16511;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final Set f16512;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final UserScript f16513;

    public y13(tt ttVar, UserScript userScript) {
        this.f16511 = new WeakReference(ttVar);
        this.f16513 = userScript;
        this.f16512 = Collections.unmodifiableSet(new TreeSet(userScript.getAllowedHosts()));
        this.f16508 = Collections.unmodifiableSet(new TreeSet(userScript.getDeniedHosts()));
        this.f16509 = Collections.unmodifiableList(new ArrayList(userScript.getBlockedHosts()));
    }

    @Override // i.a20
    /* renamed from: ۦۖ۠ */
    public final void mo3316(k81 k81Var) {
        UserScriptPermissionActivity.f18308.remove(this.f16510, this);
        tt ttVar = (tt) this.f16511.get();
        if (ttVar != null) {
            ttVar.getLifecycle().mo5098(this);
        }
    }
}

package i;

import android.content.Context;
import android.net.ConnectivityManager;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class np1 extends ov {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final ConnectivityManager f10337;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final w11 f10338;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final Object f10339;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public volatile boolean f10340;

    public np1(Context context, rr rrVar) {
        super(context, rrVar);
        Object systemService = this.f10895.getSystemService("connectivity");
        systemService.getClass();
        this.f10337 = (ConnectivityManager) systemService;
        this.f10339 = new Object();
        this.f10338 = new w11(this);
    }

    @Override // i.ov
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void mo7563() {
        try {
            qb1 m8390 = qb1.m8390();
            String str = mp1.f9743;
            m8390.getClass();
            this.f10337.unregisterNetworkCallback(this.f10338);
        } catch (IllegalArgumentException | SecurityException e) {
            qb1.m8390().m8393(mp1.f9743, "Received exception while unregistering network callback", e);
        }
    }

    @Override // i.ov
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object mo7564() {
        return mp1.m7310(this.f10337, this.f10340);
    }

    @Override // i.ov
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void mo7565() {
        try {
            qb1 m8390 = qb1.m8390();
            String str = mp1.f9743;
            m8390.getClass();
            ConnectivityManager connectivityManager = this.f10337;
            w11 w11Var = this.f10338;
            connectivityManager.getClass();
            w11Var.getClass();
            connectivityManager.registerDefaultNetworkCallback(w11Var);
        } catch (IllegalArgumentException | SecurityException e) {
            qb1.m8390().m8393(mp1.f9743, "Received exception while registering network callback", e);
        }
    }
}

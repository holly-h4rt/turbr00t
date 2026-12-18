package i;

import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i72 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f7068;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public List f7069;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final List f7070;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final ArrayList f7071;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ed1 f7072;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final x4 f7073;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean f7074;

    public i72(x4 x4Var, ed1 ed1Var, f22 f22Var, boolean z) {
        List m9667;
        ed1Var.getClass();
        this.f7073 = x4Var;
        this.f7072 = ed1Var;
        this.f7074 = z;
        xf0 xf0Var = xf0.f16260;
        this.f7070 = xf0Var;
        this.f7069 = xf0Var;
        this.f7071 = new ArrayList();
        tw0 tw0Var = x4Var.f16060;
        Proxy proxy = x4Var.f16062;
        tw0Var.getClass();
        if (proxy != null) {
            m9667 = qe3.m8502(proxy);
        } else {
            URI m9395 = tw0Var.m9395();
            if (m9395.getHost() == null) {
                m9667 = ve3.m9667(new Proxy[]{Proxy.NO_PROXY});
            } else {
                List<Proxy> select = x4Var.f16063.select(m9395);
                m9667 = (select == null || select.isEmpty()) ? ve3.m9667(new Proxy[]{Proxy.NO_PROXY}) : ve3.m9666(select);
            }
        }
        this.f7070 = m9667;
        this.f7068 = 0;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m6074() {
        return this.f7068 < this.f7070.size() || !this.f7071.isEmpty();
    }
}

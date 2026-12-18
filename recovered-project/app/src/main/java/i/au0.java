package i;

import com.aspsine.multithreaddownload.HostSource;
import com.turbr00t.idm.R;
import idm.internet.download.manager.HostsSourceManagement;
import java.util.Arrays;
import java.util.HashSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class au0 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ boolean f2847;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ HostSource f2848;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ HostsSourceManagement f2849;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f2850;

    public au0(HostsSourceManagement hostsSourceManagement, boolean z, HostSource hostSource, int i2) {
        this.f2849 = hostsSourceManagement;
        this.f2847 = z;
        this.f2848 = hostSource;
        this.f2850 = i2;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        String m9734 = vs1.m9734(mi1Var.f9660);
        int length = m9734.length();
        HostsSourceManagement hostsSourceManagement = this.f2849;
        if (length <= 0) {
            new ei1(hostsSourceManagement).title(hostsSourceManagement.getString(R.string.title_error) + "!").content(hostsSourceManagement.getString(R.string.invalid_url)).positiveText(hostsSourceManagement.getString(R.string.action_ok)).show();
            return;
        }
        HashSet hashSet = new HashSet(Arrays.asList(this.f2847 ? m9734.split("\r?\n") : new String[]{m9734}));
        HostSource hostSource = this.f2848;
        if (hostSource == null || !d43.m4431(m9734, hostSource.getUrl())) {
            new zt0(this, hostsSourceManagement, hashSet, m9734, mi1Var).execute();
        } else {
            mi1Var.dismiss();
        }
    }
}

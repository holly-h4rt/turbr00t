package i;

import android.text.TextUtils;
import com.aspsine.multithreaddownload.HostSource;
import com.turbr00t.idm.R;
import idm.internet.download.manager.HostsWhitelistManagement;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ku0 extends bb1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f8599;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ int f8600;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ HostsWhitelistManagement f8601;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Throwable f8602;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ HostSource f8603;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ String f8604;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ HashSet f8605;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku0(HostsWhitelistManagement hostsWhitelistManagement, mi1 mi1Var, HostSource hostSource, HashSet hashSet, String str, mi1 mi1Var2, int i2) {
        super(mi1Var);
        this.f8601 = hostsWhitelistManagement;
        this.f8603 = hostSource;
        this.f8605 = hashSet;
        this.f8604 = str;
        this.f8599 = mi1Var2;
        this.f8600 = i2;
        this.f8602 = null;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        HostsWhitelistManagement hostsWhitelistManagement = this.f8601;
        AtomicBoolean atomicBoolean = hostsWhitelistManagement.f17838;
        HostSource hostSource = this.f8603;
        try {
            if (hostSource != null) {
                hostSource.setUrl(d43.m4514(this.f8604));
                mz.m7342(hostsWhitelistManagement.getApplicationContext()).m7453(hostSource);
                atomicBoolean.set(true);
                return null;
            }
            Iterator it = this.f8605.iterator();
            boolean z = false;
            while (it.hasNext()) {
                String m4514 = d43.m4514((String) it.next());
                if (!TextUtils.isEmpty(m4514)) {
                    ArrayList arrayList = hostsWhitelistManagement.f17839.f4832;
                    if (!d43.m4749(m4514)) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= arrayList.size()) {
                                new HostSource(-1, m4514, true).setId(mz.m7342(hostsWhitelistManagement.getApplicationContext()).m7352(m4514));
                                atomicBoolean.set(true);
                                break;
                            }
                            if (d43.m4431(((HostSource) arrayList.get(i2)).getUrl(), m4514)) {
                                break;
                            }
                            i2++;
                        }
                    }
                    z = true;
                }
            }
            if (z) {
                return null;
            }
            this.f8602 = new Exception(hostsWhitelistManagement.getString(R.string.please_enter_valid_x, hostsWhitelistManagement.getString(R.string.title_domain)));
            return null;
        } catch (Throwable th) {
            this.f8602 = th;
            return null;
        }
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        Throwable th = this.f8602;
        mi1 mi1Var = this.f8599;
        if (th != null) {
            he0.m5796(mi1Var.f9645, th.getMessage(), 5000).show();
            return;
        }
        HostSource hostSource = this.f8603;
        HostsWhitelistManagement hostsWhitelistManagement = this.f8601;
        if (hostSource == null) {
            new dg(hostsWhitelistManagement).execute();
        } else {
            hostsWhitelistManagement.f17839.notifyItemChanged(this.f8600);
        }
        d43.m4244(hostsWhitelistManagement.getApplicationContext(), hostsWhitelistManagement.getString(R.string.success_action), 1);
        mi1Var.dismiss();
    }
}

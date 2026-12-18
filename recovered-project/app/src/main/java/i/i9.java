package i;

import acr.browser.lightning.activity.HideElementFilterSourceActivity;
import acr.browser.lightning.activity.ObjectCrudActivity;
import acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MenuItem;
import androidx.appcompat.widget.PopupMenu;
import com.aspsine.multithreaddownload.HostSource;
import com.aspsine.multithreaddownload.WebArchive;
import com.aspsine.multithreaddownload.core.ObjectCrudInfo;
import com.aspsine.multithreaddownload.util.AdblockerListSource;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Archive;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.HostsWhitelistManagement;
import idm.internet.download.manager.MainActivity;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class i9 implements PopupMenu.OnMenuItemClickListener, li1, f62, SynchronizationGuard.CriticalSection {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7092;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f7093;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f7094;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f7095;

    public /* synthetic */ i9(ym ymVar, q80 q80Var, int i2, long j) {
        this.f7092 = 2;
        this.f7095 = ymVar;
        this.f7094 = q80Var;
        this.f7093 = i2;
    }

    public /* synthetic */ i9(Object obj, int i2, Object obj2, int i3) {
        this.f7092 = i3;
        this.f7095 = obj;
        this.f7093 = i2;
        this.f7094 = obj2;
    }

    public /* synthetic */ i9(Object obj, Object obj2, int i2, int i3) {
        this.f7092 = i3;
        this.f7095 = obj;
        this.f7094 = obj2;
        this.f7093 = i2;
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        Object lambda$upload$0;
        lambda$upload$0 = ((Uploader) this.f7095).lambda$upload$0((TransportContext) this.f7094, this.f7093);
        return lambda$upload$0;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f7092;
        int i3 = this.f7093;
        Object obj = this.f7094;
        Object obj2 = this.f7095;
        if (i2 != 1) {
            if (i2 == 3) {
                ((HideElementFilterSourceActivity) obj2).lambda$showEditRecordsDialog$14(i3, (Set) obj, mi1Var, m30Var);
                return;
            } else {
                if (i2 != 5) {
                    ((ShortcutMenuStripSettingsActivity.ShortcutAdapter) obj2).lambda$onCreateViewHolder$11((et0) obj, i3, mi1Var, m30Var);
                    return;
                }
                int i4 = MainActivity.f17890;
                mi1Var.dismiss();
                rz0.m9039((MainActivity) obj2, new lx0((String) obj), i3);
                return;
            }
        }
        Activity activity = (Activity) obj2;
        ak0 ak0Var = (ak0) obj;
        if (idm.internet.download.manager.a.m10875(activity)) {
            return;
        }
        String m4649 = d43.m4649(mi1Var.f9660);
        if (idm.internet.download.manager.a.m10879(activity)) {
            return;
        }
        Context applicationContext = activity.getApplicationContext();
        boolean isEmpty = TextUtils.isEmpty(m4649);
        String m4519 = d43.m4519(ak0Var.f2764, "/");
        AdblockerListSource adblockerListSource = new AdblockerListSource(UUID.randomUUID().toString(), i3);
        HashMap hashMap = v4.f14974;
        AdblockerListSource sourceType = adblockerListSource.setSourceType(2);
        if (isEmpty) {
            m4649 = ak0.m3512(m4519);
        }
        AdblockerListSource trusted = sourceType.setName(m4649).setSourceUrl(m4519).setEnabled(true).setTrusted(false);
        trusted.setLocalPath(d43.m4567(applicationContext).m7846(trusted.getUuid()));
        new e60(activity, TextUtils.concat(activity.getString(R.string.downloading), " ", trusted.getName()), applicationContext, trusted, isEmpty, activity).execute();
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean lambda$new$0;
        int i2 = this.f7092;
        Object obj = this.f7094;
        int i3 = this.f7093;
        Object obj2 = this.f7095;
        if (i2 == 0) {
            Archive archive = (Archive) ((j9) obj2).f7636.f8277;
            Archive.m10476(menuItem.getItemId(), i3, (WebArchive) obj, archive);
            return true;
        }
        if (i2 != 4) {
            lambda$new$0 = ((ObjectCrudActivity.ViewHolder) obj2).lambda$new$0(i3, (ObjectCrudInfo) obj, menuItem);
            return lambda$new$0;
        }
        HostSource hostSource = (HostSource) obj;
        HostsWhitelistManagement hostsWhitelistManagement = (HostsWhitelistManagement) ((mu0) obj2).f9836.f4830;
        if (menuItem.getItemId() == R.id.action_edit) {
            int i4 = HostsWhitelistManagement.f17835;
            hostsWhitelistManagement.m10728(i3, hostSource, false);
            return true;
        }
        if (menuItem.getItemId() != R.id.action_delete) {
            return true;
        }
        List singletonList = Collections.singletonList(hostSource);
        int i5 = HostsWhitelistManagement.f17835;
        hostsWhitelistManagement.m10727(singletonList, true);
        return true;
    }

    @Override // i.f62
    public Object run() {
        ym ymVar = (ym) this.f7095;
        q80 q80Var = (q80) this.f7094;
        kr2 kr2Var = DownloadService.f17625;
        ymVar.mo5761(q80Var, this.f7093, 0);
        return Boolean.TRUE;
    }
}

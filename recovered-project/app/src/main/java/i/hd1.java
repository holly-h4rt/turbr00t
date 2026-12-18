package i;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.MyTextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hd1 implements li1, rl0, n11, ul2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6589;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f6590;

    public /* synthetic */ hd1(MainActivity mainActivity, int i2) {
        this.f6589 = i2;
        this.f6590 = mainActivity;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f6589;
        MainActivity mainActivity = this.f6590;
        int i3 = 7;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                (i2 != 2 ? new hs(4, mainActivity, this, mi1Var) : new hs(3, mainActivity, this, mi1Var)).execute();
                return;
            }
            DownloadInfo userAgent = new DownloadInfo(true).setDir(d43.m4505(mainActivity.getApplicationContext(), d43.m4567(mainActivity.getApplicationContext()).m7897(), 7, false)).setUserAgent("");
            userAgent.setWifiOnly(d43.m4561(mainActivity.getApplicationContext(), false).f11001).setUri(d43.m4687(d43.m4649(mi1Var.f9660), true, false)).setRetry(d43.m4561(mainActivity.getApplicationContext(), false).f11024).setMaxRetries(d43.m4561(mainActivity.getApplicationContext(), false).f11026).setProxy(d43.m4561(mainActivity.getApplicationContext(), false).m7973()).setThreadnum(d43.m4561(mainActivity.getApplicationContext(), false).f11066, true).setDefaultLimits(mainActivity.getApplicationContext());
            mainActivity.m10799(userAgent, new AtomicBoolean(true), null, null);
            mi1Var.dismiss();
            return;
        }
        MainActivity mainActivity2 = this.f6590;
        StringBuilder sb = new StringBuilder(d43.m4642(mainActivity2.getApplicationContext(), true));
        mg1 mg1Var = new mg1(mainActivity2, mainActivity2, new ArrayList());
        View inflate = mainActivity2.getLayoutInflater().inflate(R.layout.file_picker_dialog, (ViewGroup) null, false);
        ((ListView) inflate.findViewById(R.id.folder_list)).setAdapter((ListAdapter) mg1Var);
        ((CheckBox) inflate.findViewById(R.id.cbSelectAll)).setOnCheckedChangeListener(new xh1(mg1Var, i3));
        ((ListView) inflate.findViewById(R.id.folder_list)).setOnItemClickListener(new gd1(this, mg1Var, new ei1(mainActivity2).autoDismiss(false).title(mainActivity2.getString(R.string.pick_torrent)).customView(inflate, false).positiveText(mainActivity2.getString(R.string.select)).neutralText(mainActivity2.getString(R.string.file_picker), !d43.m4729()).onPositive(new p7(this, mg1Var, mi1Var, sb)).onNeutral(new fd1(i4, this, mi1Var)).onNegative(new ed1(mi1Var, i4)).negativeText(mainActivity2.getString(R.string.action_cancel)).show(), sb, inflate));
        mg1Var.clear();
        mg1Var.notifyDataSetChanged();
        ((MyTextView) inflate.findViewById(R.id.folderPath)).setText(mainActivity2.getString(R.string.path) + ": " + sb.toString());
        new g60(mainActivity2, sb, false, inflate, mg1Var).execute();
    }

    @Override // i.n11
    public void onDismissed() {
    }

    @Override // i.n11
    /* renamed from: ۦۖ۫ */
    public void mo5343(int i2, HashSet hashSet, ArrayList arrayList, boolean z, boolean z2, String str, boolean z3) {
        new og1(this.f6590, false, i2, hashSet, arrayList, z, z2, str, z3).execute();
    }

    @Override // i.ul2
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public void mo5795() {
        MainActivity mainActivity = this.f6590;
        if (mainActivity.destroyed()) {
            return;
        }
        int i2 = MainActivity.f17890;
        mainActivity.m10783();
    }
}

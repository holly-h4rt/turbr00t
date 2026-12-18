package i;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.rengwuxian.materialedittext.HeaderFooterRecyclerView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Downloader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fc0 implements n11 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final Object f5495;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final Object f5496;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String f5497;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean f5498;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final Object f5499;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f5500;

    public fc0(Activity activity, String str, boolean z, nk1 nk1Var) {
        this.f5500 = false;
        this.f5496 = new ed1(this, 5);
        this.f5499 = activity;
        this.f5497 = str;
        this.f5498 = z;
        this.f5495 = nk1Var;
    }

    public fc0(Downloader downloader, String str, String str2, TreeMap treeMap, boolean z, boolean z2) {
        this.f5496 = downloader;
        this.f5497 = str;
        this.f5499 = str2;
        this.f5495 = treeMap;
        this.f5498 = z;
        this.f5500 = z2;
    }

    @Override // i.n11
    public void onDismissed() {
        ((Downloader) this.f5496).finish();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public void m5340(List list, int i2, long j, boolean z) {
        Activity activity = (Activity) this.f5499;
        final int i3 = 1;
        final int i4 = 0;
        if (list == null || list.size() == 0) {
            d43.m4315(activity, activity.getString(R.string.no_link_found), 1);
            ((nk1) this.f5495).onFinish(false);
            return;
        }
        final jk1 jk1Var = new jk1(activity, list, i2, j, d43.m4716(activity), this.f5500);
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_mega_folder_downloader, (ViewGroup) null);
        HeaderFooterRecyclerView headerFooterRecyclerView = (HeaderFooterRecyclerView) inflate.findViewById(R.id.download_list);
        headerFooterRecyclerView.setLayoutManager(new LinearLayoutManager());
        headerFooterRecyclerView.setItemAnimator(null);
        headerFooterRecyclerView.setAdapter(jk1Var.getAdapter());
        new ei1(activity).autoDismiss(false).disableAnimation(z).cancelable(false).customView(inflate, false).title(this.f5500 ? R.string.google_drive_folder_download : R.string.mega_folder_download).titleRightIcon(d43.m4716(activity) ? R.drawable.ic_action_login_dark : R.drawable.ic_action_login_light, new kk1(this)).positiveText(R.string.action_download).negativeText(R.string.action_cancel).neutralText(R.string.add).onNegative(new kk1(this)).onNeutral(new li1(this) { // from class: i.lk1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ fc0 f9022;

            {
                this.f9022 = this;
            }

            @Override // i.li1
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                Activity activity2;
                ei1 title;
                int i5;
                int i6 = i4;
                jk1 jk1Var2 = jk1Var;
                fc0 fc0Var = this.f9022;
                if (i6 != 0) {
                    activity2 = (Activity) fc0Var.f5499;
                    ArrayList m6325 = jk1Var2.m6325();
                    if (m6325.size() != 0) {
                        if (!jk1Var2.m6326(m6325, true, fc0Var.f5498, (nk1) fc0Var.f5495)) {
                            return;
                        }
                        mi1Var.dismiss();
                        return;
                    }
                    title = new ei1(activity2).title(activity2.getString(R.string.title_error) + "!");
                    i5 = R.string.select_files_to_download;
                    title.content(activity2.getString(i5)).positiveText(activity2.getString(R.string.action_ok)).show();
                }
                activity2 = (Activity) fc0Var.f5499;
                ArrayList m63252 = jk1Var2.m6325();
                if (m63252.size() != 0) {
                    if (!jk1Var2.m6326(m63252, false, fc0Var.f5498, (nk1) fc0Var.f5495)) {
                        return;
                    }
                    mi1Var.dismiss();
                    return;
                }
                title = new ei1(activity2).title(activity2.getString(R.string.title_error) + "!");
                i5 = R.string.select_files;
                title.content(activity2.getString(i5)).positiveText(activity2.getString(R.string.action_ok)).show();
            }
        }).onPositive(new li1(this) { // from class: i.lk1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ fc0 f9022;

            {
                this.f9022 = this;
            }

            @Override // i.li1
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                Activity activity2;
                ei1 title;
                int i5;
                int i6 = i3;
                jk1 jk1Var2 = jk1Var;
                fc0 fc0Var = this.f9022;
                if (i6 != 0) {
                    activity2 = (Activity) fc0Var.f5499;
                    ArrayList m6325 = jk1Var2.m6325();
                    if (m6325.size() != 0) {
                        if (!jk1Var2.m6326(m6325, true, fc0Var.f5498, (nk1) fc0Var.f5495)) {
                            return;
                        }
                        mi1Var.dismiss();
                        return;
                    }
                    title = new ei1(activity2).title(activity2.getString(R.string.title_error) + "!");
                    i5 = R.string.select_files_to_download;
                    title.content(activity2.getString(i5)).positiveText(activity2.getString(R.string.action_ok)).show();
                }
                activity2 = (Activity) fc0Var.f5499;
                ArrayList m63252 = jk1Var2.m6325();
                if (m63252.size() != 0) {
                    if (!jk1Var2.m6326(m63252, false, fc0Var.f5498, (nk1) fc0Var.f5495)) {
                        return;
                    }
                    mi1Var.dismiss();
                    return;
                }
                title = new ei1(activity2).title(activity2.getString(R.string.title_error) + "!");
                i5 = R.string.select_files;
                title.content(activity2.getString(i5)).positiveText(activity2.getString(R.string.action_ok)).show();
            }
        }).showListener(new u4(5, this, jk1Var)).dismissListener(new k60(this, 8)).cancelListener(new gk0(this, 4)).show();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public void m5341(boolean z) {
        this.f5500 = z;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void m5342() {
        new cc1(this, (Activity) this.f5499).setEnableErrorToast(true).execute();
    }

    @Override // i.n11
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void mo5343(int i2, HashSet hashSet, ArrayList arrayList, boolean z, boolean z2, String str, boolean z3) {
        Downloader downloader = (Downloader) this.f5496;
        new lc0(downloader, i2, hashSet, arrayList, z, z2, str, z3, this.f5497, downloader.f17725, (String) this.f5499, (TreeMap) this.f5495, this.f5498, this.f5500).execute();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public List m5344(List list, AtomicLong atomicLong) {
        if (list == null || list.size() <= 0) {
            return list;
        }
        boolean m4716 = d43.m4716((Activity) this.f5499);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ck1 ck1Var = (ck1) it.next();
            ck1Var.f3766 = true;
            atomicLong.addAndGet(ck1Var.m4010(true));
            int m4533 = d43.m4533(ck1Var.f3762, null);
            ck1Var.f3758 = m4533;
            ck1Var.f3764 = rz0.m9005(m4533, m4716, false, false);
        }
        return jk1.m6323(-1, list);
    }
}

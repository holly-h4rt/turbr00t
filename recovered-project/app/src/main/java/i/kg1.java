package i;

import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.widget.ProgressBar;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kg1 extends xg0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public String f8416;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final mi1 f8419;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ArrayList f8420;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final boolean f8421;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final lx0 f8422;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f8423;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final ArrayList f8417 = new ArrayList();

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f8418 = false;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final AtomicBoolean f8425 = new AtomicBoolean(false);

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public long f8426 = 0;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public long f8424 = 0;

    public kg1(MainActivity mainActivity, ArrayList arrayList, lx0 lx0Var, boolean z) {
        this.f8423 = mainActivity;
        this.f8420 = arrayList;
        this.f8422 = lx0Var;
        this.f8421 = z;
        this.f8419 = new ei1(mainActivity).cancelable(false).autoDismiss(false).positiveText(mainActivity.getString(R.string.action_cancel)).title(mainActivity.getString(R.string.scanning) + "!").showProgressInSizeFormat(true).cancelListener(new gk0(this, 3)).onPositive(new jg1(this)).progress(false, 0, true).content(mainActivity.getString(R.string.please_wait) + "...").show();
    }

    @Override // i.xg0
    public final Object doInBackground() {
        AtomicBoolean atomicBoolean;
        boolean z = this.f8421;
        mi1 mi1Var = this.f8419;
        lx0 lx0Var = this.f8422;
        try {
            ArrayList m7708 = ((om2) ((mz) t80.m9252().f13863).f9939).m7708(this.f8420);
            Iterator it = m7708.iterator();
            long j = 0;
            while (true) {
                boolean hasNext = it.hasNext();
                atomicBoolean = this.f8425;
                if (!hasNext) {
                    break;
                }
                DownloadInfo downloadInfo = (DownloadInfo) it.next();
                lx0 lx0Var2 = new lx0(downloadInfo.getDir(), downloadInfo.getName());
                Objects.requireNonNull(atomicBoolean);
                j += lx0Var2.m7030(new rk(atomicBoolean));
            }
            this.f8423.runOnUiThread(new ym0(this, 11));
            mi1Var.m7284((int) (j / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID));
            this.f8426 = 0L;
            p7 p7Var = new p7(atomicBoolean, new jg1(this));
            Iterator it2 = m7708.iterator();
            while (it2.hasNext()) {
                DownloadInfo downloadInfo2 = (DownloadInfo) it2.next();
                if (atomicBoolean.get()) {
                    break;
                }
                lx0 lx0Var3 = new lx0(downloadInfo2.getDir(), downloadInfo2.getName());
                File file = lx0Var3.f9191;
                String m6995 = lx0.m6995(file.getParentFile());
                File file2 = lx0Var.f9191;
                if (m6995.equals(lx0.m6995(file2))) {
                    this.f8426 += lx0Var3.m7030(new rk(atomicBoolean));
                } else {
                    lx0 lx0Var4 = new lx0(file2, downloadInfo2.getName());
                    ArrayList arrayList = new ArrayList();
                    d43.m4422(lx0Var3, arrayList);
                    boolean m8114 = p7Var.m8114(downloadInfo2, lx0Var, z, new hb1(17));
                    if (z) {
                        downloadInfo2.setDir(file2.getAbsolutePath());
                        d43.m4253(arrayList);
                        if (!m8114) {
                            this.f8417.add(file.getAbsolutePath());
                        }
                    }
                    try {
                        ArrayList arrayList2 = new ArrayList();
                        d43.m4422(lx0Var4, arrayList2);
                        if (arrayList2.size() > 0) {
                            bd3.m3775(d43.f4112, arrayList2);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
            this.f8418 = true;
            if (atomicBoolean.get()) {
                return null;
            }
            ProgressBar progressBar = mi1Var.f9656;
            mi1Var.m7279(progressBar == null ? -1 : progressBar.getMax());
            return null;
        } catch (Throwable th) {
            this.f8416 = !d43.m4749(th.getMessage()) ? th.getMessage() : th.toString();
            return null;
        }
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        boolean z = this.f8425.get();
        mi1 mi1Var = this.f8419;
        MainActivity mainActivity = this.f8423;
        if (z) {
            mi1Var.dismiss();
        } else if (d43.m4749(this.f8416)) {
            mi1Var.setCancelable(true);
            mi1Var.setCanceledOnTouchOutside(true);
            ArrayList arrayList = this.f8417;
            mi1Var.m7285(arrayList.isEmpty() ? mainActivity.getString(R.string.completed) : mainActivity.getString(R.string.moved_original_not_removed, TextUtils.join("\n", arrayList)));
            mi1Var.m7278(mainActivity.getString(R.string.close));
        } else {
            mi1Var.dismiss();
            new ei1(mainActivity).title(mainActivity.getString(R.string.title_error) + "!").content(this.f8416).positiveText(mainActivity.getString(R.string.action_ok)).show();
        }
        new ng1(mainActivity, false).execute();
    }
}

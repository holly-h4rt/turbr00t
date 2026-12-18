package i;

import android.os.SystemClock;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import idm.internet.download.manager.IntegerPair;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rg1 extends xg0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f12920;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f12921;

    public rg1(MainActivity mainActivity) {
        this.f12921 = mainActivity;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        MainActivity mainActivity = this.f12921;
        try {
            SystemClock.sleep(100L);
        } catch (Throwable unused) {
        }
        try {
            t80 m9252 = t80.m9252();
            ArrayList m7704 = ((om2) ((mz) m9252.f13863).f9939).m7704(this.f12920);
            mainActivity.f17929.set(true);
            try {
                mainActivity.f17892.clear();
                Iterator it = m7704.iterator();
                while (it.hasNext()) {
                    DownloadInfo downloadInfo = (DownloadInfo) it.next();
                    IntegerPair integerPair = (IntegerPair) mainActivity.f17893.get(Integer.valueOf(downloadInfo.getId()));
                    if (integerPair != null) {
                        downloadInfo.setState(integerPair.f17888).setRetries(integerPair.f17889);
                    }
                    if (!downloadInfo.isDeletingOrDeleted() || integerPair == null) {
                        mainActivity.f17892.put(downloadInfo.getUUID(), downloadInfo);
                    }
                }
            } catch (Exception unused2) {
            }
            m7704.clear();
            return null;
        } catch (Exception unused3) {
            return null;
        }
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        if (this.f12920) {
            MainActivity mainActivity = this.f12921;
            int i2 = MainActivity.f17890;
            mainActivity.m10797(false);
        }
        MainActivity mainActivity2 = this.f12921;
        mainActivity2.f17895.m10971(mainActivity2.f17915, mainActivity2.f17914, mainActivity2.f17907, this.f12921.f17909, false, true);
    }

    @Override // i.xg0
    public final void onPreExecute() {
        MainActivity mainActivity = this.f12921;
        try {
            String m10968 = mainActivity.f17895.m10968(mainActivity.f17894.getCurrentItem());
            if (m10968 != null) {
                this.f12920 = m10968.equals(HomeTabInfo.MISSING_FILES_FRAG_POS);
            } else {
                this.f12920 = true;
            }
        } catch (Exception unused) {
            this.f12920 = true;
        }
        int i2 = MainActivity.f17890;
        mainActivity.m10785();
    }
}

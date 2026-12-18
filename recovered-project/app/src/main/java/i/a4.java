package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.core.AlphanumComparator;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.AdblockWhitelistActivity;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a4 extends xg0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2500 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Object f2501;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Object f2502;

    public a4(ETextView eTextView, DownloadInfo downloadInfo) {
        this.f2501 = eTextView;
        this.f2502 = downloadInfo;
    }

    public a4(AdblockWhitelistActivity adblockWhitelistActivity) {
        this.f2501 = new WeakReference(adblockWhitelistActivity);
        MyAppCompatActivity.setVisibility(adblockWhitelistActivity.f17538, 0);
        MyAppCompatActivity.setVisibility(adblockWhitelistActivity.f17539, 8);
        MyAppCompatActivity.setVisibility(adblockWhitelistActivity.f17540, 8);
    }

    public a4(UserScriptLogActivity userScriptLogActivity, Runnable runnable) {
        this.f2502 = userScriptLogActivity;
        this.f2501 = runnable;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        int i2 = this.f2500;
        Object obj = this.f2501;
        if (i2 == 0) {
            if (((WeakReference) obj).get() == null) {
                return null;
            }
            this.f2502 = (List) t80.m9252().m9257().m7395().values().stream().filter(new y3(0)).collect(Collectors.toList());
            Collections.sort((List) this.f2502, new z3(0, new AlphanumComparator()));
            return null;
        }
        if (i2 != 1) {
            ((Runnable) obj).run();
            return null;
        }
        DownloadInfo downloadInfo = (DownloadInfo) this.f2502;
        try {
            long lastModified = new File(downloadInfo.getDir(), downloadInfo.getName()).lastModified();
            if (lastModified > 0) {
                return d43.m4246(lastModified, true);
            }
        } catch (Exception unused) {
        }
        return "";
    }

    @Override // i.xg0
    public void onError(Throwable th) {
        if (this.f2500 != 2) {
            super.onError(th);
            return;
        }
        UserScriptLogActivity userScriptLogActivity = (UserScriptLogActivity) this.f2502;
        userScriptLogActivity.f18306 = false;
        if (userScriptLogActivity.isFinishing() || userScriptLogActivity.isDestroyed()) {
            return;
        }
        userScriptLogActivity.f18303.setVisibility(8);
        userScriptLogActivity.invalidateOptionsMenu();
        d43.m4243(userScriptLogActivity, th);
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        int i2 = this.f2500;
        Object obj2 = this.f2501;
        if (i2 != 0) {
            if (i2 == 1) {
                ((ETextView) obj2).setTextIfChanged((String) obj);
                return;
            }
            UserScriptLogActivity userScriptLogActivity = (UserScriptLogActivity) this.f2502;
            userScriptLogActivity.f18306 = false;
            if (userScriptLogActivity.isFinishing() || userScriptLogActivity.isDestroyed()) {
                return;
            }
            d43.m4244(userScriptLogActivity, userScriptLogActivity.getString(R.string.success_action), 1);
            userScriptLogActivity.f18288 = 0L;
            userScriptLogActivity.m10990();
            return;
        }
        WeakReference weakReference = (WeakReference) obj2;
        if (weakReference.get() != null) {
            AdblockWhitelistActivity adblockWhitelistActivity = (AdblockWhitelistActivity) weakReference.get();
            List list = (List) this.f2502;
            adblockWhitelistActivity.f17538.setVisibility(8);
            adblockWhitelistActivity.f17540.setVisibility(0);
            e4 e4Var = adblockWhitelistActivity.f17537;
            ArrayList arrayList = e4Var.f4832;
            int size = arrayList.size();
            arrayList.clear();
            ArrayList arrayList2 = (ArrayList) e4Var.f4834;
            arrayList2.clear();
            ((LinkedHashMap) e4Var.f4833).clear();
            if (size > 0) {
                e4Var.notifyItemRangeRemoved(0, size);
            }
            if (list != null && list.size() > 0) {
                arrayList2.addAll(list);
            }
            e4Var.search(((AdblockWhitelistActivity) e4Var.f4830).f17535);
        }
    }

    @Override // i.xg0
    public void onPreExecute() {
        if (this.f2500 != 1) {
            super.onPreExecute();
        } else {
            ((ETextView) this.f2501).setTextIfChanged("...");
        }
    }
}

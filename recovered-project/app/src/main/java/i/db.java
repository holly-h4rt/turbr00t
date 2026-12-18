package i;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.FolderPicker;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class db extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4310 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f4311;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f4312;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f4313;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db(cn0 cn0Var, Activity activity, String str) {
        super(activity, false, -1);
        this.f4312 = cn0Var;
        this.f4313 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db(ib ibVar, Downloader downloader, String str, boolean z) {
        super(downloader);
        this.f4312 = ibVar;
        this.f4313 = str;
        this.f4311 = z;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        int i2 = this.f4310;
        String str = this.f4313;
        if (i2 != 0) {
            this.f4311 = new lx0(str).m7027();
            return null;
        }
        ib ibVar = (ib) this.f4312;
        Downloader downloader = ibVar.f7145;
        lx0 lx0Var = new lx0(str);
        lx0Var.m7027();
        if (!lx0Var.m7005()) {
            mw.m7326("permission denied");
        } else {
            if (!lx0Var.m7014()) {
                throw new FileNotFoundException(downloader.getString(R.string.err_location_not_found));
            }
            DownloadInfo downloadInfo = ibVar.f7146;
            Context context = ibVar.f7144;
            if (!TextUtils.isEmpty(downloadInfo.getName()) && (downloadInfo.fileExists(new zi2(), downloadInfo.getLength()) || d43.m4423(downloadInfo.getFile()))) {
                downloadInfo.setName(d43.m4506(downloadInfo, true));
            }
            if (!t80.m9252().m9257().m7415(downloadInfo, new ArrayList(), false)) {
                jk.m6318(downloader.getString(R.string.some_error_occurred));
            } else if (this.f4311) {
                DownloadService.m10560(context, downloadInfo, false);
            }
        }
        return null;
    }

    @Override // i.kr0, i.xg0
    public void onError(Throwable th) {
        String m4429;
        int i2;
        if (this.f4310 != 0) {
            super.onError(th);
            return;
        }
        ib ibVar = (ib) this.f4312;
        Downloader downloader = ibVar.f7145;
        ibVar.f7156 = false;
        if (ibVar.O) {
            idm.internet.download.manager.a.m10855(ibVar.f7144, ibVar.f7146, true);
        }
        super.onError(th);
        String message = th != null ? th.getMessage() : null;
        if (message != null && message.toLowerCase(Locale.ROOT).contains("permission denied")) {
            i2 = R.string.err_permission_denied;
        } else {
            if (!(th instanceof FileNotFoundException)) {
                m4429 = d43.m4429(message, downloader.getString(R.string.some_error_occurred));
                ibVar.m6087(m4429);
            }
            i2 = R.string.err_location_not_found;
        }
        m4429 = downloader.getString(i2);
        ibVar.m6087(m4429);
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r5) {
        int i2 = this.f4310;
        Object obj = this.f4312;
        super.onPostExecute(r5);
        if (i2 == 0) {
            ib ibVar = (ib) obj;
            Context context = ibVar.f7144;
            ibVar.f7159.set(true);
            if (!this.f4311) {
                idm.internet.download.manager.a.m10855(context, ibVar.f7146, false);
            }
            context.sendBroadcast(new Intent("com.turbr00t.idm:ACTION_DOWNLOAD_ROW_INSERTED").setPackage(context.getPackageName()));
            ibVar.f7151.dismiss();
            return;
        }
        boolean z = this.f4311;
        FolderPicker folderPicker = (FolderPicker) ((cn0) obj).f3791;
        if (!z) {
            d43.m4315(folderPicker.getApplicationContext(), folderPicker.getString(R.string.err_create_folder), 1);
        } else {
            if (folderPicker.isFinishing() || folderPicker.isDestroyed()) {
                return;
            }
            String str = this.f4313;
            folderPicker.f17797 = str;
            folderPicker.m10724(str, false);
        }
    }
}

package i;

import android.app.Activity;
import com.turbr00t.idm.R;
import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class b03 extends jr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f2942;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ String f2943;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ sz2 f2944;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ UserScriptListActivity f2945;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b03(UserScriptListActivity userScriptListActivity, Activity activity, String str, sz2 sz2Var) {
        super(activity);
        this.f2945 = userScriptListActivity;
        this.f2943 = str;
        this.f2944 = sz2Var;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        lx0 lx0Var = new lx0(this.f2943);
        boolean endsWith = lx0Var.f9191.getName().toLowerCase(Locale.ROOT).endsWith(".1dmus");
        UserScriptListActivity userScriptListActivity = this.f2945;
        FileInputStream fileInputStream = null;
        if (endsWith) {
            int i2 = UserScriptListActivity.f18279;
            List<UserScript> readImportRecords = userScriptListActivity.readImportRecords(lx0Var);
            if (!isCancelled()) {
                userScriptListActivity.saveRecords(readImportRecords, true);
            }
            this.f2942 = true;
            return null;
        }
        if (lx0Var.m7021(false) > 10485760) {
            throw new Exception(userScriptListActivity.getString(R.string.file_too_big));
        }
        du2 m6425 = k13.m6389(userScriptListActivity).m6425();
        HashMap hashMap = d43.O;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            fileInputStream = lx0Var.m7012();
            byte[] bArr = new byte[8192];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read < 0) {
                    String byteArrayOutputStream2 = byteArrayOutputStream.toString();
                    d43.m4387(fileInputStream);
                    return p13.m8034(userScriptListActivity, byteArrayOutputStream2, null, this, this.f7957, null, m6425);
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (Throwable th) {
            d43.m4387(fileInputStream);
            throw th;
        }
    }

    @Override // i.jr0
    public final void onSuccess2(Object obj) {
        UserScript userScript = (UserScript) obj;
        boolean z = this.f2942;
        UserScriptListActivity userScriptListActivity = this.f2945;
        if (!z) {
            int i2 = UserScriptListActivity.f18279;
            userScriptListActivity.m10986(-1, userScript);
        } else {
            try {
                this.f2944.dismiss();
            } catch (Throwable unused) {
            }
            userScriptListActivity.refreshData();
            d43.m4244(userScriptListActivity, userScriptListActivity.getString(R.string.import_complete), 1);
        }
    }
}

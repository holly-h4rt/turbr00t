package i;

import android.content.Context;
import com.turbr00t.idm.R;
import idm.internet.download.manager.CustomThemePreviewActivity;
import idm.internet.download.manager.DownloadedTheme;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.net.URL;
import org.jsoup.helper.HttpConnection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bz extends xg0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f3497;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final WeakReference f3498;

    public bz(CustomThemePreviewActivity customThemePreviewActivity, int i2) {
        this.f3498 = new WeakReference(customThemePreviewActivity);
        this.f3497 = i2;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        z42 z42Var = new z42();
        z42Var.f17139 = new URL("https://www.apps2sd.info/theme/id/" + this.f3497);
        z42Var.m10306("Accept-Encoding", "gzip, deflate");
        z42Var.m10306("CONNECT_TIMEOUT", "60000");
        z42Var.m10306("READ_TIMEOUT", "60000");
        y01 parse = bk1.parse(HttpConnection.FORM_URL_ENCODED);
        WeakReference weakReference = this.f3498;
        z42Var.m10309(i52.m6021(parse, "did=".concat(d43.m4517((Context) weakReference.get()))));
        try {
            w52 execute = d43.m4589(d43.m4567((Context) weakReference.get()).m7973()).mo8060(z42Var.m10313()).execute();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(execute.mo8306()));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb.append(readLine);
                sb.append("\n");
            }
            String trim = sb.toString().trim();
            if (execute.mo8313() == 200) {
                DownloadedTheme downloadedTheme = (DownloadedTheme) d43.f4186.m10087(DownloadedTheme.class, trim);
                downloadedTheme.getScreenshot();
                d43.m4387(execute);
                return downloadedTheme;
            }
            throw new RuntimeException(d43.m4429(trim, "Failed : HTTP error code : " + execute.mo8313()));
        } catch (Throwable th) {
            d43.m4387(null);
            throw th;
        }
    }

    @Override // i.xg0
    public final void onCleanup() {
        super.onCleanup();
        this.f3498.clear();
    }

    @Override // i.xg0
    public final void onError(Throwable th) {
        super.onError(th);
        CustomThemePreviewActivity customThemePreviewActivity = (CustomThemePreviewActivity) this.f3498.get();
        if (customThemePreviewActivity != null) {
            d43.m4315(customThemePreviewActivity, th.getMessage(), 1);
            customThemePreviewActivity.finish();
        }
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        DownloadedTheme downloadedTheme = (DownloadedTheme) obj;
        CustomThemePreviewActivity customThemePreviewActivity = (CustomThemePreviewActivity) this.f3498.get();
        if (customThemePreviewActivity == null || isCancelled()) {
            return;
        }
        customThemePreviewActivity.f17614 = downloadedTheme;
        customThemePreviewActivity.f17609.setVisibility(8);
        customThemePreviewActivity.f17612.setText(downloadedTheme.isDark() ? R.string.theme_dark_custom : R.string.theme_light_custom);
        customThemePreviewActivity.f17606.setText(String.valueOf(downloadedTheme.getDownloadCount()));
        customThemePreviewActivity.f17611.setText(downloadedTheme.getDate() > 0 ? rz0.m8985(customThemePreviewActivity, d43.m4493(downloadedTheme.getDate())) : "N/A");
        customThemePreviewActivity.f17607.setText(downloadedTheme.getTitle());
        customThemePreviewActivity.f17608.setText(downloadedTheme.getDescription());
        customThemePreviewActivity.f17617.setText(downloadedTheme.getAuthor());
        customThemePreviewActivity.f17618.setText(downloadedTheme.getUrl());
        customThemePreviewActivity.f17615.setImageBitmap(downloadedTheme.getScreenshot());
        customThemePreviewActivity.f17610.setVisibility(0);
        customThemePreviewActivity.f17613.setVisibility(0);
    }

    @Override // i.xg0
    public final void onPreExecute() {
        super.onPreExecute();
        CustomThemePreviewActivity customThemePreviewActivity = (CustomThemePreviewActivity) this.f3498.get();
        if (customThemePreviewActivity != null) {
            customThemePreviewActivity.f17610.setVisibility(8);
            customThemePreviewActivity.f17613.setVisibility(8);
            customThemePreviewActivity.f17609.setVisibility(0);
        }
    }
}

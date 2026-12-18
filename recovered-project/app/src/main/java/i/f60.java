package i;

import acr.browser.lightning.activity.VideoPlayerOverlay;
import android.app.Activity;
import android.graphics.Bitmap;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f60 extends xg0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ String f5409;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ d53 f5410;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ Activity f5411;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ VideoPlayerOverlay f5412;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ String f5413;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f5414;

    public f60(Activity activity, VideoPlayerOverlay videoPlayerOverlay, String str, String str2, String str3, d53 d53Var) {
        this.f5411 = activity;
        this.f5412 = videoPlayerOverlay;
        this.f5414 = str;
        this.f5413 = str2;
        this.f5409 = str3;
        this.f5410 = d53Var;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        String str;
        VideoPlayerOverlay videoPlayerOverlay = this.f5412;
        Activity activity = this.f5411;
        Bitmap m10860 = idm.internet.download.manager.a.m10860(activity, videoPlayerOverlay);
        try {
            str = idm.internet.download.manager.a.m10856(activity);
        } catch (Throwable unused) {
            str = null;
        }
        return new m60(str, m10860);
    }

    @Override // i.xg0
    public final void onError(Throwable th) {
        Activity activity = this.f5411;
        if (idm.internet.download.manager.a.m10879(activity)) {
            return;
        }
        d43.m4315(activity, d43.m4429(th.getMessage(), activity.getString(R.string.feedback_screenshot_capture_failed)), 1);
        new g60(this.f5411, this.f5414, this.f5413, false, this.f5409, this.f5412, this.f5410).execute();
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        m60 m60Var = (m60) obj;
        Bitmap bitmap = m60Var != null ? m60Var.f9444 : null;
        if (idm.internet.download.manager.a.m10879(this.f5411)) {
            idm.internet.download.manager.a.O(bitmap);
            return;
        }
        String str = m60Var != null ? m60Var.f9443 : null;
        idm.internet.download.manager.a.m10853(this.f5411, this.f5414, this.f5413, false, this.f5409, true, this.f5412, bitmap, str, this.f5410);
    }
}

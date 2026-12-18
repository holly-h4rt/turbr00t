package acr.browser.lightning.activity;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.GrabberActivity;
import acr.browser.lightning.activity.MediaController;
import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.view.LightningView;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.ox0;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class v implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f204;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f205;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f206;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f207;

    public /* synthetic */ v(Object obj, Object obj2, Object obj3, int i2) {
        this.f204 = i2;
        this.f206 = obj;
        this.f205 = obj2;
        this.f207 = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f204;
        Object obj = this.f207;
        Object obj2 = this.f205;
        Object obj3 = this.f206;
        switch (i2) {
            case 0:
                ((BrowserActivity.AnonymousClass63.AnonymousClass1) obj3).lambda$onPostExecute$0((DownloadInfo) obj2, (LightningView) obj);
                return;
            case 1:
                ((BrowserActivity.AnonymousClass64.AnonymousClass1) obj3).lambda$onPostExecute$0((DownloadInfo) obj2, (LightningView) obj);
                return;
            case 2:
                ((GrabberActivity.ProviderRequest) obj3).lambda$run$0((Exception) obj2, (List) obj);
                return;
            case 3:
                ((MediaController) obj3).lambda$enterPipMode$7((MediaController.MediaRequest) obj2, (LightningView) obj);
                return;
            case 4:
                ((MediaController) obj3).lambda$postMediaRequest$1((MediaController.MediaRequest) obj2, (Runnable) obj);
                return;
            case 5:
                ((MediaController) obj3).lambda$dispatchPipActivationTapAndRequest$25((String) obj2, (MediaController.MediaRequest) obj);
                return;
            case 6:
                ((MyAppCompatActivity.PopupMenuFix) obj3).lambda$onCreateView$0((ActionMenuItemView) obj2, (Integer) obj);
                return;
            default:
                ((TranslationBarController) obj3).lambda$onMenuTranslate$0((ox0) obj2, (LightningView) obj);
                return;
        }
    }
}

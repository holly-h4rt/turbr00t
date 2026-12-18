package acr.browser.lightning.activity;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.MediaController;
import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.utils.RemoteFile;
import android.view.ViewGroup;
import android.view.Window;
import java.util.concurrent.CountDownLatch;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f196;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f197;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f198;

    public /* synthetic */ t(int i2, Object obj, Object obj2) {
        this.f196 = i2;
        this.f197 = obj;
        this.f198 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f196;
        Object obj = this.f198;
        Object obj2 = this.f197;
        if (i2 == 0) {
            ((BrowserActivity.AnonymousClass32.AnonymousClass1) obj2).lambda$doInBackground$0((CountDownLatch) obj);
            return;
        }
        if (i2 == 1) {
            ((BrowserActivity.AnonymousClass44.AnonymousClass1) obj2).lambda$applyTransformation$0((Window) obj);
            return;
        }
        if (i2 == 2) {
            ((BrowserActivity.LinkAdapter.ViewHolder.AnonymousClass2) obj2).lambda$onMenuItemClick$1((RemoteFile) obj);
        } else if (i2 != 3) {
            MyAppCompatActivity.PopupMenuFix.m653((MyAppCompatActivity.PopupMenuFix) obj2, (ViewGroup) obj);
        } else {
            ((MediaController) obj2).lambda$forceVideoFullscreenFromShortcut$9((MediaController.MediaRequest) obj);
        }
    }
}

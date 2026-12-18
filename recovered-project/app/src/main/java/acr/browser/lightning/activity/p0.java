package acr.browser.lightning.activity;

import acr.browser.lightning.activity.MediaController;
import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.view.LightningView;
import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import i.l72;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class p0 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f170;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f171;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f172;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f173;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f174;

    public /* synthetic */ p0(MyAppCompatActivity.AnonymousClass1 anonymousClass1, String str, Intent intent, Context context) {
        this.f171 = 1;
        this.f174 = anonymousClass1;
        this.f172 = str;
        this.f173 = intent;
        this.f170 = context;
    }

    public /* synthetic */ p0(TranslationBarController translationBarController, boolean[] zArr, LightningView lightningView, String str) {
        this.f171 = 4;
        this.f174 = translationBarController;
        this.f173 = zArr;
        this.f170 = lightningView;
        this.f172 = str;
    }

    public /* synthetic */ p0(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f171 = i2;
        this.f174 = obj;
        this.f173 = obj2;
        this.f172 = obj3;
        this.f170 = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f171;
        Object obj = this.f172;
        Object obj2 = this.f170;
        Object obj3 = this.f173;
        Object obj4 = this.f174;
        if (i2 == 0) {
            ((MediaController) obj4).lambda$dispatchPipActivationTapAndFullscreenRequest$32((MediaController.MediaRequest) obj3, (String) obj, (String) obj2);
            return;
        }
        if (i2 == 1) {
            ((MyAppCompatActivity.AnonymousClass1) obj4).lambda$onReceive$0((String) obj, (Intent) obj3, (Context) obj2);
            return;
        }
        if (i2 == 2) {
            MyAppCompatActivity.PopupMenuFix.lambda$onCreateView$1((AtomicInteger) obj4, (ActionMenuItemView) obj3, (Runnable) obj, (l72) obj2);
        } else if (i2 != 3) {
            ((TranslationBarController) obj4).lambda$chooseLanguage$10((boolean[]) obj3, (LightningView) obj2, (String) obj);
        } else {
            MyAppCompatActivity.PopupMenuFix.lambda$onCreateView$4((AtomicInteger) obj4, (ViewGroup) obj3, (Runnable) obj, (l72) obj2);
        }
    }
}

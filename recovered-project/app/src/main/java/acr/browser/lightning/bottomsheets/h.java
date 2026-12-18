package acr.browser.lightning.bottomsheets;

import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import android.app.Activity;
import android.widget.TextView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ int f262;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ int f263;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ String f264;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f265;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ PreviewBottomSheet.AnonymousClass6 f266;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Activity f267;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ TextView f268;

    public /* synthetic */ h(PreviewBottomSheet.AnonymousClass6 anonymousClass6, TextView textView, Activity activity, int i2, int i3, String str, int i4) {
        this.f265 = i4;
        this.f266 = anonymousClass6;
        this.f268 = textView;
        this.f267 = activity;
        this.f262 = i2;
        this.f263 = i3;
        this.f264 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f265;
        int i3 = this.f263;
        String str = this.f264;
        PreviewBottomSheet.AnonymousClass6 anonymousClass6 = this.f266;
        TextView textView = this.f268;
        Activity activity = this.f267;
        int i4 = this.f262;
        if (i2 != 0) {
            PreviewBottomSheet.AnonymousClass6.m1269(anonymousClass6, textView, activity, i4, i3, str);
        } else {
            PreviewBottomSheet.AnonymousClass6.m1270(anonymousClass6, textView, activity, i4, i3, str);
        }
    }
}

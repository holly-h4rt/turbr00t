package i;

import acr.browser.lightning.fragment.LightningPreferenceFragment;
import android.widget.ListView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class y81 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ int f16629;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ int f16630;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ int f16631;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16632 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ LightningPreferenceFragment f16633;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ int f16634;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ListView f16635;

    public /* synthetic */ y81(LightningPreferenceFragment lightningPreferenceFragment, int i2, ListView listView, int i3, int i4, int i5) {
        this.f16633 = lightningPreferenceFragment;
        this.f16634 = i2;
        this.f16635 = listView;
        this.f16629 = i3;
        this.f16630 = i4;
        this.f16631 = i5;
    }

    public /* synthetic */ y81(LightningPreferenceFragment lightningPreferenceFragment, ListView listView, int i2, int i3, int i4, int i5) {
        this.f16633 = lightningPreferenceFragment;
        this.f16635 = listView;
        this.f16634 = i2;
        this.f16629 = i3;
        this.f16630 = i4;
        this.f16631 = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f16632;
        int i3 = this.f16630;
        int i4 = this.f16631;
        LightningPreferenceFragment lightningPreferenceFragment = this.f16633;
        int i5 = this.f16634;
        ListView listView = this.f16635;
        int i6 = this.f16629;
        if (i2 != 0) {
            LightningPreferenceFragment.m1607(lightningPreferenceFragment, i5, listView, i6, i3, i4);
        } else {
            LightningPreferenceFragment.m1606(lightningPreferenceFragment, i5, listView, i6, i3, i4);
        }
    }
}

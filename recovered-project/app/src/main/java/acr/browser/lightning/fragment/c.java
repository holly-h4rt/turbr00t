package acr.browser.lightning.fragment;

import acr.browser.lightning.fragment.MediaSettingsFragment;
import android.widget.TextView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class c implements MediaSettingsFragment.SubtitleColorCallback {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ TextView f415;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ MediaSettingsFragment f416;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f417;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ int[] f418;

    public /* synthetic */ c(MediaSettingsFragment mediaSettingsFragment, int[] iArr, TextView textView, int i2) {
        this.f417 = i2;
        this.f416 = mediaSettingsFragment;
        this.f418 = iArr;
        this.f415 = textView;
    }

    @Override // acr.browser.lightning.fragment.MediaSettingsFragment.SubtitleColorCallback
    public final void onColorSelected(int i2) {
        int i3 = this.f417;
        TextView textView = this.f415;
        int[] iArr = this.f418;
        MediaSettingsFragment mediaSettingsFragment = this.f416;
        if (i3 != 0) {
            MediaSettingsFragment.m1619(mediaSettingsFragment, iArr, textView, i2);
        } else {
            MediaSettingsFragment.m1617(mediaSettingsFragment, iArr, textView, i2);
        }
    }
}

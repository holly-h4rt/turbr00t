package i;

import android.app.DialogFragment;
import android.os.Bundle;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class as {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public int f2821;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f2822;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f2823;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f2824;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean f2825;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public String f2826;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f2827;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f2828;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f2829;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f2830;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int[] f2831;

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Fragment, i.bs, android.app.DialogFragment] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final bs m3546() {
        ?? dialogFragment = new DialogFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("id", this.f2822);
        bundle.putString("reset", this.f2826);
        bundle.putInt("dialogType", this.f2829);
        bundle.putInt("color", this.f2824);
        bundle.putIntArray("presets", this.f2831);
        bundle.putBoolean("alpha", this.f2823);
        bundle.putBoolean("allowCustom", this.f2828);
        bundle.putBoolean("allowPresets", this.f2827);
        bundle.putInt("dialogTitle", this.f2830);
        bundle.putBoolean("showColorShades", this.f2825);
        bundle.putInt("colorShape", this.f2821);
        dialogFragment.setArguments(bundle);
        return dialogFragment;
    }
}

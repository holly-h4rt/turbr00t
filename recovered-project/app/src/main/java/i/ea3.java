package i;

import android.os.Build;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ea3 extends m7 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Pattern f4952;

    public ea3() {
        super("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
        this.f4952 = Pattern.compile("\\A\\d+");
    }

    @Override // i.m7
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean mo5105() {
        return super.mo5105();
    }

    @Override // i.m7
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean mo5106() {
        return Build.VERSION.SDK_INT >= 33;
    }
}

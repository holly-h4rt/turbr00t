package i;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q52 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Configuration f12038;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ColorStateList f12039;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f12040;

    public q52(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f12039 = colorStateList;
        this.f12038 = configuration;
        this.f12040 = theme == null ? 0 : theme.hashCode();
    }
}

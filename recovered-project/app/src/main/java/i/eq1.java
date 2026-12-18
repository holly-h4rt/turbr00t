package i;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class eq1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int f5183;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final CharSequence f5184;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean f5185;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final PendingIntent f5186;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public IconCompat f5187;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Bundle f5188;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean f5189;

    public eq1(int i2, CharSequence charSequence, PendingIntent pendingIntent) {
        IconCompat m2245 = i2 != 0 ? IconCompat.m2245(null, "", i2) : null;
        Bundle bundle = new Bundle();
        this.f5185 = true;
        this.f5187 = m2245;
        if (m2245 != null && m2245.m2247() == 2) {
            this.f5183 = m2245.m2248();
        }
        this.f5184 = kq1.m6569(charSequence);
        this.f5186 = pendingIntent;
        this.f5188 = bundle;
        this.f5189 = true;
        this.f5185 = true;
    }
}

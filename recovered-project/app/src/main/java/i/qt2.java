package i;

import android.content.Context;
import android.net.Uri;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qt2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ t80 f12513;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f12514 = 1;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public String f12515;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean f12516;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public String f12517;

    public qt2(t80 t80Var, Context context) {
        this.f12513 = t80Var;
        t80Var.f13864 = context.getApplicationContext() != null ? context.getApplicationContext() : context;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Uri m8697() {
        boolean z = this.f12516;
        t80 t80Var = this.f12513;
        Uri.Builder buildUpon = ((Uri) (z ? t80Var.f13865 : t80Var.f13863)).buildUpon();
        String str = this.f12517;
        if (str != null) {
            buildUpon.appendPath(str);
        }
        String str2 = this.f12515;
        if (str2 != null) {
            buildUpon.appendPath(str2);
        }
        int i2 = this.f12514;
        if (i2 != 1) {
            buildUpon.appendQueryParameter("backup", vs1.m9746(2, i2) ? "true" : "false");
        }
        return buildUpon.build();
    }
}

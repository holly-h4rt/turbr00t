package i;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ne2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public String f10222;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public IconCompat f10223;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public String f10224;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public PersistableBundle f10225;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public String f10226;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public Context f10227;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Intent[] f10228;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ShortcutInfo m7541() {
        ShortcutInfo.Builder intents = new ShortcutInfo.Builder(this.f10227, this.f10226).setShortLabel(this.f10224).setIntents(this.f10228);
        IconCompat iconCompat = this.f10223;
        if (iconCompat != null) {
            intents.setIcon(iconCompat.m2249(this.f10227));
        }
        if (!TextUtils.isEmpty(this.f10222)) {
            intents.setLongLabel(this.f10222);
        }
        intents.setRank(0);
        PersistableBundle persistableBundle = this.f10225;
        if (persistableBundle != null) {
            intents.setExtras(persistableBundle);
        }
        int i2 = Build.VERSION.SDK_INT;
        intents.setLongLived(false);
        if (i2 >= 33) {
            c1.m3883(intents);
        }
        return intents.build();
    }
}

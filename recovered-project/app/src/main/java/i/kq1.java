package i;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kq1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Bundle f8510;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f8513;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f8514;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public mq1 f8516;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public String f8517;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public CharSequence f8519;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public CharSequence f8520;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f8522;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int f8523;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public PendingIntent f8524;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public IconCompat f8525;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Context f8527;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final boolean f8529;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final Notification f8530;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final ArrayList f8532;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public String f8533;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public long f8534;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ArrayList f8526 = new ArrayList();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ArrayList f8528 = new ArrayList();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ArrayList f8521 = new ArrayList();

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public boolean f8515 = true;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f8518 = false;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f8511 = 0;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f8512 = 0;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int f8531 = 0;

    public kq1(Context context, String str) {
        Notification notification = new Notification();
        this.f8530 = notification;
        this.f8527 = context;
        this.f8533 = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f8523 = 0;
        this.f8532 = new ArrayList();
        this.f8529 = true;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static CharSequence m6569(CharSequence charSequence) {
        return (charSequence == null || charSequence.length() <= 5120) ? charSequence : charSequence.subSequence(0, 5120);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m6570(CharSequence charSequence) {
        this.f8519 = m6569(charSequence);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Bundle m6571() {
        Bundle bundle = this.f8510;
        if (bundle != null) {
            return bundle;
        }
        Bundle bundle2 = new Bundle();
        this.f8510 = bundle2;
        return bundle2;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m6572() {
        m6574(8, true);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m6573(mq1 mq1Var) {
        if (this.f8516 != mq1Var) {
            this.f8516 = mq1Var;
            if (mq1Var == null || mq1Var.f9748 == this) {
                return;
            }
            mq1Var.f9748 = this;
            m6573(mq1Var);
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m6574(int i2, boolean z) {
        int i3;
        Notification notification = this.f8530;
        if (z) {
            i3 = i2 | notification.flags;
        } else {
            i3 = (~i2) & notification.flags;
        }
        notification.flags = i3;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m6575(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.f1036 = bitmap;
            iconCompat = iconCompat2;
        }
        this.f8525 = iconCompat;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m6576(eq1 eq1Var) {
        this.f8526.add(eq1Var);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6577(int i2, String str, PendingIntent pendingIntent) {
        this.f8526.add(new eq1(i2, str, pendingIntent));
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Notification m6578() {
        p7 p7Var = new p7(this);
        kq1 kq1Var = (kq1) p7Var.f11548;
        mq1 mq1Var = kq1Var.f8516;
        if (mq1Var != null) {
            mq1Var.mo5889(p7Var);
        }
        Notification build = ((Notification.Builder) p7Var.f11549).build();
        if (mq1Var != null) {
            kq1Var.f8516.getClass();
            Bundle bundle = build.extras;
            if (bundle != null) {
                if (mq1Var.f9746) {
                    bundle.putCharSequence("android.summaryText", mq1Var.f9749);
                }
                CharSequence charSequence = mq1Var.f9747;
                if (charSequence != null) {
                    bundle.putCharSequence("android.title.big", charSequence);
                }
                String mo5888 = mq1Var.mo5888();
                if (mo5888 != null) {
                    bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", mo5888);
                }
            }
        }
        return build;
    }
}

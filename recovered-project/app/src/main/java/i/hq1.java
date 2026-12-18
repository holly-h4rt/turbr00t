package i;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hq1 extends mq1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public IconCompat f6808;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public IconCompat f6809;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f6810;

    @Override // i.mq1
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String mo5888() {
        return "i.hq1";
    }

    @Override // i.mq1
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo5889(p7 p7Var) {
        Bitmap m2244;
        Notification.Builder builder = (Notification.Builder) p7Var.f11549;
        Context context = (Context) p7Var.f11547;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.f9747);
        IconCompat iconCompat = this.f6808;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                gq1.m5688(bigContentTitle, iconCompat.m2249(context));
            } else if (iconCompat.m2247() == 1) {
                IconCompat iconCompat2 = this.f6808;
                int i2 = iconCompat2.f1037;
                if (i2 == -1) {
                    Object obj = iconCompat2.f1036;
                    m2244 = obj instanceof Bitmap ? (Bitmap) obj : null;
                } else if (i2 == 1) {
                    m2244 = (Bitmap) iconCompat2.f1036;
                } else {
                    if (i2 != 5) {
                        jw0.m6364(iconCompat2, "called getBitmap() on ");
                        return;
                    }
                    m2244 = IconCompat.m2244((Bitmap) iconCompat2.f1036, true);
                }
                bigContentTitle = bigContentTitle.bigPicture(m2244);
            }
        }
        if (this.f6810) {
            IconCompat iconCompat3 = this.f6809;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                fq1.m5429(bigContentTitle, iconCompat3.m2249(context));
            }
        }
        if (this.f9746) {
            bigContentTitle.setSummaryText(this.f9749);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            gq1.m5689(bigContentTitle, false);
            gq1.m5687(bigContentTitle, null);
        }
    }
}

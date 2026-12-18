package i;

import android.app.Notification;
import android.graphics.drawable.Icon;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class gq1 {
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m5687(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
        bigPictureStyle.setContentDescription(charSequence);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m5688(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
        bigPictureStyle.bigPicture(icon);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m5689(Notification.BigPictureStyle bigPictureStyle, boolean z) {
        bigPictureStyle.showBigPictureWhenCollapsed(z);
    }
}

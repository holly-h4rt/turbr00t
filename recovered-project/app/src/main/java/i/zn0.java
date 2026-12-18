package i;

import android.app.Notification;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zn0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f17423;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f17424;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Notification f17425;

    public zn0(int i2, Notification notification, int i3) {
        this.f17424 = i2;
        this.f17425 = notification;
        this.f17423 = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zn0.class == obj.getClass()) {
            zn0 zn0Var = (zn0) obj;
            if (this.f17424 == zn0Var.f17424 && this.f17423 == zn0Var.f17423) {
                return this.f17425.equals(zn0Var.f17425);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f17425.hashCode() + (((this.f17424 * 31) + this.f17423) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f17424 + ", mForegroundServiceType=" + this.f17423 + ", mNotification=" + this.f17425 + '}';
    }
}

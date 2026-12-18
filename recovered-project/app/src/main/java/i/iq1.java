package i;

import android.app.Notification;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class iq1 extends mq1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public CharSequence f7400;

    @Override // i.mq1
    /* renamed from: ۦۖۨ */
    public final String mo5888() {
        return "i.iq1";
    }

    @Override // i.mq1
    /* renamed from: ۦۖ۫ */
    public final void mo5889(p7 p7Var) {
        Notification.BigTextStyle bigText = new Notification.BigTextStyle((Notification.Builder) p7Var.f11549).setBigContentTitle(this.f9747).bigText(this.f7400);
        if (this.f9746) {
            bigText.setSummaryText(this.f9749);
        }
    }
}

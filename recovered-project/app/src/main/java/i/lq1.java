package i;

import android.app.Notification;
import android.media.session.MediaSession;
import android.support.v4.media.session.MediaSessionCompat;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lq1 extends mq1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int[] f9093 = null;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public MediaSessionCompat.Token f9094;

    @Override // i.mq1
    /* renamed from: ۦۖ۫ */
    public final void mo5889(p7 p7Var) {
        Notification.Builder builder = (Notification.Builder) p7Var.f11549;
        Notification.MediaStyle mediaStyle = new Notification.MediaStyle();
        int[] iArr = this.f9093;
        if (iArr != null) {
            mediaStyle.setShowActionsInCompactView(iArr);
        }
        MediaSessionCompat.Token token = this.f9094;
        if (token != null) {
            mediaStyle.setMediaSession((MediaSession.Token) token.getToken());
        }
        builder.setStyle(mediaStyle);
    }
}

package i;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cb1 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f3635;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final BroadcastReceiver f3636;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final IntentFilter f3637;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean f3638;

    public cb1(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        this.f3637 = intentFilter;
        this.f3636 = broadcastReceiver;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("Receiver{");
        sb.append(this.f3636);
        sb.append(" filter=");
        sb.append(this.f3637);
        if (this.f3635) {
            sb.append(" DEAD");
        }
        sb.append("}");
        return sb.toString();
    }
}

package i;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import java.lang.ref.WeakReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k5 extends Handler {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public Object f8211;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f8212 = 0;

    public /* synthetic */ k5() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(LocalBroadcastManager localBroadcastManager, Looper looper) {
        super(looper);
        this.f8211 = localBroadcastManager;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f8212 != 0) {
            if (message.what != 1) {
                super.handleMessage(message);
                return;
            } else {
                ((LocalBroadcastManager) this.f8211).executePendingBroadcasts();
                return;
            }
        }
        int i2 = message.what;
        if (i2 == -3 || i2 == -2 || i2 == -1) {
            ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) ((WeakReference) this.f8211).get(), message.what);
        } else if (i2 == 1) {
            ((DialogInterface) message.obj).dismiss();
        }
    }
}

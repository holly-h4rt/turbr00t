package i;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import androidx.room.MultiInstanceInvalidationService;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hn1 extends RemoteCallbackList {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ MultiInstanceInvalidationService f6763;

    public hn1(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f6763 = multiInstanceInvalidationService;
    }

    @Override // android.os.RemoteCallbackList
    public final void onCallbackDied(IInterface iInterface, Object obj) {
        ((e01) iInterface).getClass();
        obj.getClass();
        this.f6763.f1532.remove((Integer) obj);
    }
}

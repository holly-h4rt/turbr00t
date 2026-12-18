package i;

import android.database.ContentObserver;
import android.os.Handler;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class sy extends ContentObserver {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ uy f13666;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy(uy uyVar) {
        super(new Handler());
        this.f13666 = uyVar;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        return true;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.f13666.onContentChanged();
    }
}

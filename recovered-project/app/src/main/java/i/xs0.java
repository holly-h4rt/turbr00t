package i;

import android.database.ContentObserver;
import android.provider.Settings;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xs0 extends ContentObserver {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ ys0 f16375;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs0(ys0 ys0Var) {
        super(null);
        this.f16375 = ys0Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        ys0 ys0Var = this.f16375;
        ys0Var.f16962 = Settings.System.getInt(ys0Var.f16964.getContentResolver(), "haptic_feedback_enabled", 0) == 1;
    }
}

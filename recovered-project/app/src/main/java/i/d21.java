package i;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class d21 extends InputConnectionWrapper {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ z80 f4018;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d21(InputConnection inputConnection, z80 z80Var) {
        super(inputConnection, false);
        this.f4018 = z80Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i2, Bundle bundle) {
        if (this.f4018.m10336(inputContentInfo == null ? null : new mz(new f21(inputContentInfo), 28), i2, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i2, bundle);
    }
}

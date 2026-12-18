package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import i.b21;
import i.bu0;
import i.x6;
import java.util.Collections;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ProfileInstallerInitializer implements b21 {
    @Override // i.b21
    public final List dependencies() {
        return Collections.EMPTY_LIST;
    }

    @Override // i.b21
    /* renamed from: ۦۖ۫ */
    public final Object mo2277(Context context) {
        Choreographer.getInstance().postFrameCallback(new x6(this, context.getApplicationContext()));
        return new bu0(20, (byte) 0);
    }
}

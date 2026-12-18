package i;

import android.os.Message;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class l91 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8882;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Message f8883;

    public /* synthetic */ l91(Message message, int i2) {
        this.f8882 = i2;
        this.f8883 = message;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f8882;
        Message message = this.f8883;
        if (i2 == 0) {
            message.sendToTarget();
        } else if (i2 != 1) {
            message.sendToTarget();
        } else {
            message.sendToTarget();
        }
    }
}

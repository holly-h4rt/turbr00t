package i;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w0 extends ClickableSpan {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f15503;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final f1 f15504;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f15505;

    public w0(int i2, f1 f1Var, int i3) {
        this.f15503 = i2;
        this.f15504 = f1Var;
        this.f15505 = i3;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f15503);
        this.f15504.f5306.performAction(this.f15505, bundle);
    }
}

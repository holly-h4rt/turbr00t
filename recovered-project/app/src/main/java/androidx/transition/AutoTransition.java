package androidx.transition;

import android.content.Context;
import android.util.AttributeSet;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        m2566();
    }

    public AutoTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m2566();
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m2566() {
        m2585(1);
        m2583(new Fade(2));
        m2583(new ChangeBounds());
        m2583(new Fade(1));
    }
}

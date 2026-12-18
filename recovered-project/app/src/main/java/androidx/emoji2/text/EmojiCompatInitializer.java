package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import i.af0;
import i.b21;
import i.bf0;
import i.e81;
import i.k81;
import i.t80;
import i.we0;
import i.yr0;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class EmojiCompatInitializer implements b21 {
    @Override // i.b21
    public final List dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i.on0, i.we0] */
    @Override // i.b21
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object mo2277(Context context) {
        Object obj;
        ?? we0Var = new we0(new yr0(context, 3));
        we0Var.f15736 = 1;
        if (af0.f2696 == null) {
            synchronized (af0.f2697) {
                if (af0.f2696 == null) {
                    af0.f2696 = new af0(we0Var);
                }
            }
        }
        t80 m9253 = t80.m9253(context);
        m9253.getClass();
        synchronized (t80.f13859) {
            obj = ((HashMap) m9253.f13863).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = m9253.m9256(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        e81 lifecycle = ((k81) obj).getLifecycle();
        lifecycle.mo5099(new bf0(this, lifecycle));
        return Boolean.TRUE;
    }
}

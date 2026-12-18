package i;

import android.transition.Transition;
import androidx.fragment.app.Fragment;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class i20 extends androidx.fragment.app.e {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Object f6972;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean f6973;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Object f6974;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i20(androidx.fragment.app.z zVar, sn snVar, boolean z, boolean z2) {
        super(zVar, snVar);
        Fragment fragment = zVar.f1204;
        this.f6974 = zVar.f1203 == 2 ? z ? fragment.getReenterTransition() : fragment.getEnterTransition() : z ? fragment.getReturnTransition() : fragment.getExitTransition();
        this.f6973 = zVar.f1203 == 2 ? z ? fragment.getAllowReturnTransitionOverlap() : fragment.getAllowEnterTransitionOverlap() : true;
        this.f6972 = z2 ? z ? fragment.getSharedElementReturnTransition() : fragment.getSharedElementEnterTransition() : null;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final tp0 m5977(Object obj) {
        if (obj == null) {
            return null;
        }
        tp0 tp0Var = mp0.f9742;
        if ((obj instanceof Transition) || ((tp0Var = mp0.f9741) != null && tp0Var.mo8875(obj))) {
            return tp0Var;
        }
        StringBuilder sb = new StringBuilder("Transition ");
        sb.append(obj);
        Fragment fragment = this.f1153.f1204;
        sb.append(" for fragment ");
        sb.append(fragment);
        sb.append(" is not a valid framework Transition or AndroidX Transition");
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final tp0 m5978() {
        Object obj = this.f6974;
        tp0 m5977 = m5977(obj);
        Object obj2 = this.f6972;
        tp0 m59772 = m5977(obj2);
        if (m5977 == null || m59772 == null || m5977 == m59772) {
            return m5977 == null ? m59772 : m5977;
        }
        throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + this.f1153.f1204 + " returned Transition " + obj + " which uses a different Transition  type than its shared element transition " + obj2).toString());
    }
}

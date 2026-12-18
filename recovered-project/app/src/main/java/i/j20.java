package i;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j20 extends AnimatorListenerAdapter {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ androidx.fragment.app.d f7516;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ androidx.fragment.app.z f7517;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ View f7518;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ androidx.fragment.app.f f7519;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ boolean f7520;

    public j20(androidx.fragment.app.f fVar, View view, boolean z, androidx.fragment.app.z zVar, androidx.fragment.app.d dVar) {
        this.f7519 = fVar;
        this.f7518 = view;
        this.f7520 = z;
        this.f7517 = zVar;
        this.f7516 = dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        ViewGroup viewGroup = this.f7519.f1157;
        View view = this.f7518;
        viewGroup.endViewTransition(view);
        boolean z = this.f7520;
        androidx.fragment.app.z zVar = this.f7517;
        if (z) {
            int i2 = zVar.f1203;
            view.getClass();
            zw1.m10450(i2, view);
        }
        this.f7516.m2297();
        if (FragmentManager.isLoggingEnabled(2)) {
            Objects.toString(zVar);
        }
    }
}

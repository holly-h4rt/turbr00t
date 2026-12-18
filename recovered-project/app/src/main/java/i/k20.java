package i;

import android.view.View;
import android.view.animation.Animation;
import androidx.fragment.app.FragmentManager;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k20 implements Animation.AnimationListener {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ androidx.fragment.app.d f8131;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ androidx.fragment.app.f f8132;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ androidx.fragment.app.z f8133;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ View f8134;

    public k20(androidx.fragment.app.z zVar, androidx.fragment.app.f fVar, View view, androidx.fragment.app.d dVar) {
        this.f8133 = zVar;
        this.f8132 = fVar;
        this.f8134 = view;
        this.f8131 = dVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        animation.getClass();
        androidx.fragment.app.f fVar = this.f8132;
        fVar.f1157.post(new o7(fVar, this.f8134, this.f8131, 19));
        if (FragmentManager.isLoggingEnabled(2)) {
            Objects.toString(this.f8133);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        animation.getClass();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        animation.getClass();
        if (FragmentManager.isLoggingEnabled(2)) {
            Objects.toString(this.f8133);
        }
    }
}

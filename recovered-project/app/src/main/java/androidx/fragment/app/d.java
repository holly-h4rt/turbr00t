package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.turbr00t.idm.R;
import i.b23;
import i.sn;
import i.yy;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class d extends e {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public yy f1149;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f1150;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean f1151;

    public d(z zVar, sn snVar, boolean z) {
        super(zVar, snVar);
        this.f1151 = z;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final yy m2295(Context context) {
        Animation loadAnimation;
        yy yyVar;
        yy yyVar2;
        int i2;
        int i3;
        if (this.f1150) {
            return this.f1149;
        }
        z zVar = this.f1153;
        Fragment fragment = zVar.f1204;
        boolean z = zVar.f1203 == 2;
        int nextTransition = fragment.getNextTransition();
        int popEnterAnim = this.f1151 ? z ? fragment.getPopEnterAnim() : fragment.getPopExitAnim() : z ? fragment.getEnterAnim() : fragment.getExitAnim();
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
            fragment.mContainer.setTag(R.id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
            Animation onCreateAnimation = fragment.onCreateAnimation(nextTransition, z, popEnterAnim);
            if (onCreateAnimation != null) {
                yyVar2 = new yy(onCreateAnimation);
            } else {
                Animator onCreateAnimator = fragment.onCreateAnimator(nextTransition, z, popEnterAnim);
                if (onCreateAnimator != null) {
                    yyVar2 = new yy(onCreateAnimator);
                } else {
                    if (popEnterAnim == 0 && nextTransition != 0) {
                        if (nextTransition == 4097) {
                            i2 = z ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
                        } else if (nextTransition != 8194) {
                            if (nextTransition == 8197) {
                                i3 = z ? android.R.attr.activityCloseEnterAnimation : android.R.attr.activityCloseExitAnimation;
                            } else if (nextTransition == 4099) {
                                i2 = z ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit;
                            } else if (nextTransition != 4100) {
                                i2 = -1;
                            } else {
                                i3 = z ? android.R.attr.activityOpenEnterAnimation : android.R.attr.activityOpenExitAnimation;
                            }
                            i2 = b23.m3654(context, i3);
                        } else {
                            i2 = z ? R.animator.fragment_close_enter : R.animator.fragment_close_exit;
                        }
                        popEnterAnim = i2;
                    }
                    if (popEnterAnim != 0) {
                        boolean equals = "anim".equals(context.getResources().getResourceTypeName(popEnterAnim));
                        try {
                            if (equals) {
                                try {
                                    loadAnimation = AnimationUtils.loadAnimation(context, popEnterAnim);
                                } catch (Resources.NotFoundException e) {
                                    throw e;
                                } catch (RuntimeException unused) {
                                }
                                if (loadAnimation != null) {
                                    yyVar = new yy(loadAnimation);
                                    yyVar2 = yyVar;
                                }
                            }
                            Animator loadAnimator = AnimatorInflater.loadAnimator(context, popEnterAnim);
                            if (loadAnimator != null) {
                                yyVar = new yy(loadAnimator);
                                yyVar2 = yyVar;
                            }
                        } catch (RuntimeException e2) {
                            if (equals) {
                                throw e2;
                            }
                            Animation loadAnimation2 = AnimationUtils.loadAnimation(context, popEnterAnim);
                            if (loadAnimation2 != null) {
                                yyVar2 = new yy(loadAnimation2);
                            }
                        }
                    }
                }
            }
            this.f1149 = yyVar2;
            this.f1150 = true;
            return yyVar2;
        }
        yyVar2 = null;
        this.f1149 = yyVar2;
        this.f1150 = true;
        return yyVar2;
    }
}

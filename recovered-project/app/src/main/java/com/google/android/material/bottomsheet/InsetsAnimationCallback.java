package com.google.android.material.bottomsheet;

import android.view.View;
import com.google.android.material.animation.AnimationUtils;
import i.ac3;
import i.bb3;
import i.cb3;
import i.kb3;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
class InsetsAnimationCallback extends cb3 {
    private int startTranslationY;
    private int startY;
    private final int[] tmpLocation = new int[2];
    private final View view;

    public InsetsAnimationCallback(View view) {
        this.view = view;
    }

    @Override // i.cb3
    public void onEnd(kb3 kb3Var) {
        this.view.setTranslationY(0.0f);
    }

    @Override // i.cb3
    public void onPrepare(kb3 kb3Var) {
        this.view.getLocationOnScreen(this.tmpLocation);
        this.startY = this.tmpLocation[1];
    }

    @Override // i.cb3
    public ac3 onProgress(ac3 ac3Var, List<kb3> list) {
        Iterator<kb3> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if ((it.next().f8329.mo6102() & 8) != 0) {
                this.view.setTranslationY(AnimationUtils.lerp(this.startTranslationY, 0, r0.f8329.mo6105()));
                break;
            }
        }
        return ac3Var;
    }

    @Override // i.cb3
    public bb3 onStart(kb3 kb3Var, bb3 bb3Var) {
        this.view.getLocationOnScreen(this.tmpLocation);
        int i2 = this.startY - this.tmpLocation[1];
        this.startTranslationY = i2;
        this.view.setTranslationY(i2);
        return bb3Var;
    }
}

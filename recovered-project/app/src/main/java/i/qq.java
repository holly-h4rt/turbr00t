package i;

import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.transition.Transition;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class qq extends m93 {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003c  */
    @Override // i.zs2
    /* renamed from: ۦۖ۫ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo3472(ViewGroup viewGroup, Transition transition, ft2 ft2Var, ft2 ft2Var2) {
        int i2;
        Rect epicenter;
        int round;
        int i3;
        long duration;
        Integer num;
        if (ft2Var == null && ft2Var2 == null) {
            return 0L;
        }
        if (ft2Var2 != null) {
            if (((ft2Var == null || (num = (Integer) ft2Var.f5773.get("android:visibilityPropagation:visibility")) == null) ? 8 : num.intValue()) != 0) {
                ft2Var = ft2Var2;
                i2 = 1;
                int m7196 = m93.m7196(ft2Var, 0);
                int m71962 = m93.m7196(ft2Var, 1);
                epicenter = transition.getEpicenter();
                if (epicenter == null) {
                    i3 = epicenter.centerX();
                    round = epicenter.centerY();
                } else {
                    viewGroup.getLocationOnScreen(new int[2]);
                    int round2 = Math.round(viewGroup.getTranslationX() + (viewGroup.getWidth() / 2) + r5[0]);
                    round = Math.round(viewGroup.getTranslationY() + (viewGroup.getHeight() / 2) + r5[1]);
                    i3 = round2;
                }
                float f = i3 - m7196;
                float f2 = round - m71962;
                float width = viewGroup.getWidth() - 0.0f;
                float height = viewGroup.getHeight() - 0.0f;
                float sqrt = ((float) Math.sqrt((f2 * f2) + (f * f))) / ((float) Math.sqrt((height * height) + (width * width)));
                duration = transition.getDuration();
                if (duration < 0) {
                    duration = 300;
                }
                return Math.round((((float) (duration * i2)) / 3.0f) * sqrt);
            }
        }
        i2 = -1;
        int m71963 = m93.m7196(ft2Var, 0);
        int m719622 = m93.m7196(ft2Var, 1);
        epicenter = transition.getEpicenter();
        if (epicenter == null) {
        }
        float f3 = i3 - m71963;
        float f22 = round - m719622;
        float width2 = viewGroup.getWidth() - 0.0f;
        float height2 = viewGroup.getHeight() - 0.0f;
        float sqrt2 = ((float) Math.sqrt((f22 * f22) + (f3 * f3))) / ((float) Math.sqrt((height2 * height2) + (width2 * width2)));
        duration = transition.getDuration();
        if (duration < 0) {
        }
        return Math.round((((float) (duration * i2)) / 3.0f) * sqrt2);
    }
}

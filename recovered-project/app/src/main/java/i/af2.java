package i;

import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.transition.Transition;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class af2 extends m93 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f2707;

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0087, code lost:
    
        if (r20.getLayoutDirection() == 1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0092, code lost:
    
        r15 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0094, code lost:
    
        r15 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0090, code lost:
    
        if (r20.getLayoutDirection() == 1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x006a  */
    @Override // i.zs2
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo3472(ViewGroup viewGroup, Transition transition, ft2 ft2Var, ft2 ft2Var2) {
        int i2;
        int i3;
        int i4;
        int i5;
        long duration;
        Integer num;
        ft2 ft2Var3 = ft2Var;
        if (ft2Var3 == null && ft2Var2 == null) {
            return 0L;
        }
        Rect epicenter = transition.getEpicenter();
        if (ft2Var2 != null) {
            if (((ft2Var3 == null || (num = (Integer) ft2Var3.f5773.get("android:visibilityPropagation:visibility")) == null) ? 8 : num.intValue()) != 0) {
                ft2Var3 = ft2Var2;
                i2 = 1;
                int m7196 = m93.m7196(ft2Var3, 0);
                int m71962 = m93.m7196(ft2Var3, 1);
                int[] iArr = new int[2];
                viewGroup.getLocationOnScreen(iArr);
                int round = Math.round(viewGroup.getTranslationX()) + iArr[0];
                int round2 = Math.round(viewGroup.getTranslationY()) + iArr[1];
                int width = viewGroup.getWidth() + round;
                int height = viewGroup.getHeight() + round2;
                if (epicenter == null) {
                    i3 = epicenter.centerX();
                    i4 = epicenter.centerY();
                } else {
                    i3 = (round + width) / 2;
                    i4 = (round2 + height) / 2;
                }
                i5 = this.f2707;
                if (i5 == 8388611) {
                    if (i5 == 8388613) {
                    }
                }
                float abs = i5 == 3 ? i5 != 5 ? i5 != 48 ? i5 != 80 ? 0 : (m71962 - round2) + Math.abs(i3 - m7196) : Math.abs(i3 - m7196) + (height - m71962) : Math.abs(i4 - m71962) + (m7196 - round) : Math.abs(i4 - m71962) + (width - m7196);
                int i6 = this.f2707;
                float width2 = abs / ((i6 != 3 || i6 == 5 || i6 == 8388611 || i6 == 8388613) ? viewGroup.getWidth() : viewGroup.getHeight());
                duration = transition.getDuration();
                if (duration < 0) {
                    duration = 300;
                }
                return Math.round((((float) (duration * i2)) / 3.0f) * width2);
            }
        }
        i2 = -1;
        int m71963 = m93.m7196(ft2Var3, 0);
        int m719622 = m93.m7196(ft2Var3, 1);
        int[] iArr2 = new int[2];
        viewGroup.getLocationOnScreen(iArr2);
        int round3 = Math.round(viewGroup.getTranslationX()) + iArr2[0];
        int round22 = Math.round(viewGroup.getTranslationY()) + iArr2[1];
        int width3 = viewGroup.getWidth() + round3;
        int height2 = viewGroup.getHeight() + round22;
        if (epicenter == null) {
        }
        i5 = this.f2707;
        if (i5 == 8388611) {
        }
        float abs2 = i5 == 3 ? i5 != 5 ? i5 != 48 ? i5 != 80 ? 0 : (m719622 - round22) + Math.abs(i3 - m71963) : Math.abs(i3 - m71963) + (height2 - m719622) : Math.abs(i4 - m719622) + (m71963 - round3) : Math.abs(i4 - m719622) + (width3 - m71963);
        int i62 = this.f2707;
        float width22 = abs2 / ((i62 != 3 || i62 == 5 || i62 == 8388611 || i62 == 8388613) ? viewGroup.getWidth() : viewGroup.getHeight());
        duration = transition.getDuration();
        if (duration < 0) {
        }
        return Math.round((((float) (duration * i2)) / 3.0f) * width22);
    }
}

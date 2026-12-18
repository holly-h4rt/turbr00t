package i;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qo extends Property {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f12417;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qo(int i2, String str, Class cls) {
        super(cls, str);
        this.f12417 = i2;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f12417) {
            case 0:
            case 1:
                return null;
            case 2:
            case 3:
            case 4:
                return null;
            case 5:
                return null;
            case 6:
            case 7:
                return null;
            case 8:
                return Float.valueOf(z83.f17189.mo5328((View) obj));
            default:
                return ((View) obj).getClipBounds();
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0003. Please report as an issue. */
    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        uo uoVar;
        View view;
        int round;
        int round2;
        int right;
        int bottom;
        bp bpVar;
        switch (this.f12417) {
            case 0:
                uoVar = (uo) obj;
                PointF pointF = (PointF) obj2;
                uoVar.getClass();
                uoVar.f14782 = Math.round(pointF.x);
                int round3 = Math.round(pointF.y);
                uoVar.f14781 = round3;
                int i2 = uoVar.f14778 + 1;
                uoVar.f14778 = i2;
                if (i2 == uoVar.f14780) {
                    z83.m10338(uoVar.f14777, uoVar.f14782, round3, uoVar.f14783, uoVar.f14779);
                    uoVar.f14778 = 0;
                    uoVar.f14780 = 0;
                    return;
                }
                return;
            case 1:
                uoVar = (uo) obj;
                PointF pointF2 = (PointF) obj2;
                uoVar.getClass();
                uoVar.f14783 = Math.round(pointF2.x);
                int round4 = Math.round(pointF2.y);
                uoVar.f14779 = round4;
                int i3 = uoVar.f14780 + 1;
                uoVar.f14780 = i3;
                if (uoVar.f14778 == i3) {
                    z83.m10338(uoVar.f14777, uoVar.f14782, uoVar.f14781, uoVar.f14783, round4);
                    uoVar.f14778 = 0;
                    uoVar.f14780 = 0;
                    return;
                }
                return;
            case 2:
                View view2 = (View) obj;
                PointF pointF3 = (PointF) obj2;
                z83.m10338(view2, view2.getLeft(), view2.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                return;
            case 3:
                view = (View) obj;
                PointF pointF4 = (PointF) obj2;
                round = Math.round(pointF4.x);
                round2 = Math.round(pointF4.y);
                right = view.getRight();
                bottom = view.getBottom();
                z83.m10338(view, round, round2, right, bottom);
                return;
            case 4:
                view = (View) obj;
                PointF pointF5 = (PointF) obj2;
                round = Math.round(pointF5.x);
                round2 = Math.round(pointF5.y);
                right = view.getWidth() + round;
                bottom = view.getHeight() + round2;
                z83.m10338(view, round, round2, right, bottom);
                return;
            case 5:
                ji.m6272((ImageView) obj, (Matrix) obj2);
                return;
            case 6:
                bpVar = (bp) obj;
                float[] fArr = (float[]) obj2;
                System.arraycopy(fArr, 0, bpVar.f3347, 0, fArr.length);
                bpVar.m3811();
                return;
            case 7:
                bpVar = (bp) obj;
                PointF pointF6 = (PointF) obj2;
                bpVar.getClass();
                bpVar.f3344 = pointF6.x;
                bpVar.f3343 = pointF6.y;
                bpVar.m3811();
                return;
            case 8:
                z83.m10337((View) obj, ((Float) obj2).floatValue());
                return;
            default:
                ((View) obj).setClipBounds((Rect) obj2);
                return;
        }
    }
}

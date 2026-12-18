package i;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v92 extends b23 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ y92 f15081;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final Object f15082;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f15083;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final float f15084;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public float f15085;

    public v92(y92 y92Var, float f, float f2) {
        this.f15083 = 1;
        this.f15081 = y92Var;
        this.f15082 = new RectF();
        this.f15085 = f;
        this.f15084 = f2;
    }

    public v92(y92 y92Var, float f, float f2, Path path) {
        this.f15083 = 0;
        this.f15081 = y92Var;
        this.f15085 = f;
        this.f15084 = f2;
        this.f15082 = path;
    }

    @Override // i.b23
    /* renamed from: ۦۖ۟ */
    public final boolean mo3657(j92 j92Var) {
        if (this.f15083 == 0) {
            return true ^ (j92Var instanceof k92);
        }
        if (!(j92Var instanceof k92)) {
            return true;
        }
        k92 k92Var = (k92) j92Var;
        y82 m8140 = j92Var.f16637.m8140(k92Var.f8290);
        if (m8140 == null) {
            y92.m10056("TextPath path reference '%s' not found", k92Var.f8290);
        } else {
            i82 i82Var = (i82) m8140;
            s92 s92Var = new s92(i82Var.f7080);
            Matrix matrix = i82Var.f16617;
            Path path = s92Var.f13404;
            if (matrix != null) {
                path.transform(matrix);
            }
            RectF rectF = new RectF();
            path.computeBounds(rectF, true);
            ((RectF) this.f15082).union(rectF);
        }
        return false;
    }

    @Override // i.b23
    /* renamed from: ۦۗۚ */
    public final void mo3659(String str) {
        String str2;
        int i2 = this.f15083;
        Object obj = this.f15082;
        y92 y92Var = this.f15081;
        if (i2 != 0) {
            if (y92Var.m10109()) {
                Rect rect = new Rect();
                ((w92) y92Var.f16652).f15647.getTextBounds(str, 0, str.length(), rect);
                RectF rectF = new RectF(rect);
                rectF.offset(this.f15085, this.f15084);
                ((RectF) obj).union(rectF);
            }
            this.f15085 = ((w92) y92Var.f16652).f15647.measureText(str) + this.f15085;
            return;
        }
        if (y92Var.m10109()) {
            Path path = new Path();
            str2 = str;
            ((w92) y92Var.f16652).f15647.getTextPath(str2, 0, str.length(), this.f15085, this.f15084, path);
            ((Path) obj).addPath(path);
        } else {
            str2 = str;
        }
        this.f15085 = ((w92) y92Var.f16652).f15647.measureText(str2) + this.f15085;
    }
}

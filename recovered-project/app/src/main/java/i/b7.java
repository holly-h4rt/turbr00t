package i;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class b7 extends Animation {

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static final WeakHashMap f3010;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static final boolean f3011;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public float f3012;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public float f3013;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public float f3014;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final WeakReference f3015;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f3018;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public float f3020;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public float f3023;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public float f3025;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public float f3026;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Camera f3016 = new Camera();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public float f3017 = 1.0f;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public float f3021 = 1.0f;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public float f3019 = 1.0f;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final RectF f3024 = new RectF();

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final RectF f3022 = new RectF();
    public final Matrix O = new Matrix();

    static {
        f3011 = Integer.valueOf(Build.VERSION.SDK).intValue() < 11;
        f3010 = new WeakHashMap();
    }

    public b7(View view) {
        setDuration(0L);
        setFillAfter(true);
        view.setAnimation(this);
        this.f3015 = new WeakReference(view);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static b7 m3677(View view) {
        WeakHashMap weakHashMap = f3010;
        b7 b7Var = (b7) weakHashMap.get(view);
        if (b7Var != null && b7Var == view.getAnimation()) {
            return b7Var;
        }
        b7 b7Var2 = new b7(view);
        weakHashMap.put(view, b7Var2);
        return b7Var2;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        View view = (View) this.f3015.get();
        if (view != null) {
            transformation.setAlpha(this.f3017);
            m3681(view, transformation.getMatrix());
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m3678(float f) {
        if (this.f3020 != f) {
            m3684();
            this.f3020 = f;
            m3682();
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m3679(float f) {
        if (this.f3023 != f) {
            m3684();
            this.f3023 = f;
            m3682();
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m3680(float f) {
        if (this.f3017 != f) {
            this.f3017 = f;
            View view = (View) this.f3015.get();
            if (view != null) {
                view.invalidate();
            }
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m3681(View view, Matrix matrix) {
        float f;
        float f2;
        float width = view.getWidth();
        float height = view.getHeight();
        if (this.f3018) {
            f2 = this.f3012;
            f = this.f3013;
        } else {
            f = height / 2.0f;
            f2 = width / 2.0f;
        }
        float f3 = this.f3014;
        float f4 = this.f3025;
        float f5 = this.f3026;
        if (f3 != 0.0f || f4 != 0.0f || f5 != 0.0f) {
            Camera camera = this.f3016;
            camera.save();
            camera.rotateX(f3);
            camera.rotateY(f4);
            camera.rotateZ(-f5);
            camera.getMatrix(matrix);
            camera.restore();
            matrix.preTranslate(-f2, -f);
            matrix.postTranslate(f2, f);
        }
        float f6 = this.f3021;
        float f7 = this.f3019;
        if (f6 != 1.0f || f7 != 1.0f) {
            matrix.postScale(f6, f7);
            matrix.postTranslate(((f6 * width) - width) * (-(f2 / width)), ((f7 * height) - height) * (-(f / height)));
        }
        matrix.postTranslate(this.f3020, this.f3023);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m3682() {
        View view = (View) this.f3015.get();
        if (view == null || view.getParent() == null) {
            return;
        }
        RectF rectF = this.f3022;
        m3683(view, rectF);
        rectF.union(this.f3024);
        ((View) view.getParent()).invalidate((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3683(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        Matrix matrix = this.O;
        matrix.reset();
        m3681(view, matrix);
        matrix.mapRect(rectF);
        rectF.offset(view.getLeft(), view.getTop());
        float f = rectF.right;
        float f2 = rectF.left;
        if (f < f2) {
            rectF.right = f2;
            rectF.left = f;
        }
        float f3 = rectF.bottom;
        float f4 = rectF.top;
        if (f3 < f4) {
            rectF.top = f3;
            rectF.bottom = f4;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m3684() {
        View view = (View) this.f3015.get();
        if (view != null) {
            m3683(view, this.f3024);
        }
    }
}

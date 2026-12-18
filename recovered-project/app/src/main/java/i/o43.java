package i;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o43 extends p43 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public String f10537;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public float f10538;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public float f10539;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public float f10540;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public float f10541;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final Matrix f10542;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public float f10543;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public float f10544;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ArrayList f10545;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Matrix f10546;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public float f10547;

    public o43() {
        this.f10546 = new Matrix();
        this.f10545 = new ArrayList();
        this.f10547 = 0.0f;
        this.f10540 = 0.0f;
        this.f10538 = 0.0f;
        this.f10539 = 1.0f;
        this.f10543 = 1.0f;
        this.f10544 = 0.0f;
        this.f10541 = 0.0f;
        this.f10542 = new Matrix();
        this.f10537 = null;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [i.q43, i.n43] */
    public o43(o43 o43Var, aa aaVar) {
        q43 q43Var;
        this.f10546 = new Matrix();
        this.f10545 = new ArrayList();
        this.f10547 = 0.0f;
        this.f10540 = 0.0f;
        this.f10538 = 0.0f;
        this.f10539 = 1.0f;
        this.f10543 = 1.0f;
        this.f10544 = 0.0f;
        this.f10541 = 0.0f;
        Matrix matrix = new Matrix();
        this.f10542 = matrix;
        this.f10537 = null;
        this.f10547 = o43Var.f10547;
        this.f10540 = o43Var.f10540;
        this.f10538 = o43Var.f10538;
        this.f10539 = o43Var.f10539;
        this.f10543 = o43Var.f10543;
        this.f10544 = o43Var.f10544;
        this.f10541 = o43Var.f10541;
        String str = o43Var.f10537;
        this.f10537 = str;
        if (str != null) {
            aaVar.put(str, this);
        }
        matrix.set(o43Var.f10542);
        ArrayList arrayList = o43Var.f10545;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = arrayList.get(i2);
            if (obj instanceof o43) {
                this.f10545.add(new o43((o43) obj, aaVar));
            } else {
                if (obj instanceof n43) {
                    n43 n43Var = (n43) obj;
                    ?? q43Var2 = new q43(n43Var);
                    q43Var2.f9997 = 0.0f;
                    q43Var2.f10002 = 1.0f;
                    q43Var2.f10003 = 1.0f;
                    q43Var2.f10000 = 0.0f;
                    q43Var2.f10001 = 1.0f;
                    q43Var2.f9995 = 0.0f;
                    q43Var2.f9996 = Paint.Cap.BUTT;
                    q43Var2.f9993 = Paint.Join.MITER;
                    q43Var2.f9994 = 4.0f;
                    q43Var2.f9999 = n43Var.f9999;
                    q43Var2.f9997 = n43Var.f9997;
                    q43Var2.f10002 = n43Var.f10002;
                    q43Var2.f9998 = n43Var.f9998;
                    q43Var2.f12023 = n43Var.f12023;
                    q43Var2.f10003 = n43Var.f10003;
                    q43Var2.f10000 = n43Var.f10000;
                    q43Var2.f10001 = n43Var.f10001;
                    q43Var2.f9995 = n43Var.f9995;
                    q43Var2.f9996 = n43Var.f9996;
                    q43Var2.f9993 = n43Var.f9993;
                    q43Var2.f9994 = n43Var.f9994;
                    q43Var = q43Var2;
                } else {
                    if (!(obj instanceof m43)) {
                        jk.m6318("Unknown object in the tree!");
                        throw null;
                    }
                    q43Var = new q43((m43) obj);
                }
                this.f10545.add(q43Var);
                Object obj2 = q43Var.f12021;
                if (obj2 != null) {
                    aaVar.put(obj2, q43Var);
                }
            }
        }
    }

    public String getGroupName() {
        return this.f10537;
    }

    public Matrix getLocalMatrix() {
        return this.f10542;
    }

    public float getPivotX() {
        return this.f10540;
    }

    public float getPivotY() {
        return this.f10538;
    }

    public float getRotation() {
        return this.f10547;
    }

    public float getScaleX() {
        return this.f10539;
    }

    public float getScaleY() {
        return this.f10543;
    }

    public float getTranslateX() {
        return this.f10544;
    }

    public float getTranslateY() {
        return this.f10541;
    }

    public void setPivotX(float f) {
        if (f != this.f10540) {
            this.f10540 = f;
            m7625();
        }
    }

    public void setPivotY(float f) {
        if (f != this.f10538) {
            this.f10538 = f;
            m7625();
        }
    }

    public void setRotation(float f) {
        if (f != this.f10547) {
            this.f10547 = f;
            m7625();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f10539) {
            this.f10539 = f;
            m7625();
        }
    }

    public void setScaleY(float f) {
        if (f != this.f10543) {
            this.f10543 = f;
            m7625();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.f10544) {
            this.f10544 = f;
            m7625();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.f10541) {
            this.f10541 = f;
            m7625();
        }
    }

    @Override // i.p43
    /* renamed from: ۦۖۨ */
    public final boolean mo7462(int[] iArr) {
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.f10545;
            if (i2 >= arrayList.size()) {
                return z;
            }
            z |= ((p43) arrayList.get(i2)).mo7462(iArr);
            i2++;
        }
    }

    @Override // i.p43
    /* renamed from: ۦۖ۫ */
    public final boolean mo7463() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f10545;
            if (i2 >= arrayList.size()) {
                return false;
            }
            if (((p43) arrayList.get(i2)).mo7463()) {
                return true;
            }
            i2++;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m7625() {
        Matrix matrix = this.f10542;
        matrix.reset();
        matrix.postTranslate(-this.f10540, -this.f10538);
        matrix.postScale(this.f10539, this.f10543);
        matrix.postRotate(this.f10547, 0.0f, 0.0f);
        matrix.postTranslate(this.f10544 + this.f10540, this.f10541 + this.f10538);
    }
}

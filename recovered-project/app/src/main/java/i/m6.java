package i;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.StateSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class m6 extends Drawable.ConstantState {
    public ColorFilter O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f9408;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f9409;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f9410;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f9411;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f9412;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public Rect f9413;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public boolean f9414;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f9415;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f9416;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f9417;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public SparseArray f9418;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f9419;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean f9420;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public boolean f9421;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public Drawable[] f9422;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f9423;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public Resources f9424;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final p6 f9425;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f9426;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public mg2 f9427;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public boolean f9428;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public boolean f9429;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public ColorStateList f9430;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public PorterDuff.Mode f9431;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public int[][] f9432;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public rb1 f9433;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public boolean f9434;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f9435;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f9436;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public boolean f9437;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean f9438;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public int f9439;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public int f9440;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f9441;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f9442;

    public m6(m6 m6Var, p6 p6Var, Resources resources) {
        mg2 mg2Var;
        this.f9420 = false;
        this.f9414 = false;
        this.f9434 = true;
        this.f9439 = 0;
        this.f9440 = 0;
        this.f9425 = p6Var;
        this.f9424 = resources != null ? resources : m6Var != null ? m6Var.f9424 : null;
        int i2 = m6Var != null ? m6Var.f9426 : 0;
        int i3 = p6.f11512;
        i2 = resources != null ? resources.getDisplayMetrics().densityDpi : i2;
        i2 = i2 == 0 ? 160 : i2;
        this.f9426 = i2;
        if (m6Var != null) {
            this.f9419 = m6Var.f9419;
            this.f9417 = m6Var.f9417;
            this.f9442 = true;
            this.f9436 = true;
            this.f9420 = m6Var.f9420;
            this.f9414 = m6Var.f9414;
            this.f9434 = m6Var.f9434;
            this.f9435 = m6Var.f9435;
            this.f9439 = m6Var.f9439;
            this.f9440 = m6Var.f9440;
            this.f9437 = m6Var.f9437;
            this.O = m6Var.O;
            this.f9438 = m6Var.f9438;
            this.f9430 = m6Var.f9430;
            this.f9431 = m6Var.f9431;
            this.f9428 = m6Var.f9428;
            this.f9429 = m6Var.f9429;
            if (m6Var.f9426 == i2) {
                if (m6Var.f9421) {
                    this.f9413 = m6Var.f9413 != null ? new Rect(m6Var.f9413) : null;
                    this.f9421 = true;
                }
                if (m6Var.f9411) {
                    this.f9412 = m6Var.f9412;
                    this.f9416 = m6Var.f9416;
                    this.f9415 = m6Var.f9415;
                    this.f9408 = m6Var.f9408;
                    this.f9411 = true;
                }
            }
            if (m6Var.f9409) {
                this.f9410 = m6Var.f9410;
                this.f9409 = true;
            }
            if (m6Var.f9441) {
                this.f9441 = true;
            }
            Drawable[] drawableArr = m6Var.f9422;
            this.f9422 = new Drawable[drawableArr.length];
            this.f9423 = m6Var.f9423;
            SparseArray sparseArray = m6Var.f9418;
            this.f9418 = sparseArray != null ? sparseArray.clone() : new SparseArray(this.f9423);
            int i4 = this.f9423;
            for (int i5 = 0; i5 < i4; i5++) {
                Drawable drawable = drawableArr[i5];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f9418.put(i5, constantState);
                    } else {
                        this.f9422[i5] = drawableArr[i5];
                    }
                }
            }
        } else {
            this.f9422 = new Drawable[10];
            this.f9423 = 0;
        }
        if (m6Var != null) {
            this.f9432 = m6Var.f9432;
            this.f9433 = m6Var.f9433;
            mg2Var = m6Var.f9427;
        } else {
            this.f9432 = new int[this.f9422.length];
            this.f9433 = new rb1();
            mg2Var = new mg2();
        }
        this.f9427 = mg2Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        int i2 = this.f9423;
        Drawable[] drawableArr = this.f9422;
        for (int i3 = 0; i3 < i2; i3++) {
            Drawable drawable = drawableArr[i3];
            if (drawable == null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) this.f9418.get(i3);
                if (constantState != null && constantState.canApplyTheme()) {
                    return true;
                }
            } else {
                if (drawable.canApplyTheme()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.f9417 | this.f9419;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new p6(this, null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new p6(this, resources);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int m7167(int i2) {
        ?? r3;
        if (i2 < 0) {
            return 0;
        }
        mg2 mg2Var = this.f9427;
        int i3 = 0;
        int m8492 = qe3.m8492(mg2Var.f9628, i2, mg2Var.f9626);
        if (m8492 >= 0 && (r3 = mg2Var.f9627[m8492]) != lt2.f9147) {
            i3 = r3;
        }
        return i3.intValue();
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int m7168(int[] iArr) {
        int[][] iArr2 = this.f9432;
        int i2 = this.f9423;
        for (int i3 = 0; i3 < i2; i3++) {
            if (StateSet.stateSetMatches(iArr2[i3], iArr)) {
                return i3;
            }
        }
        return -1;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Drawable m7169(int i2) {
        int indexOfKey;
        Drawable drawable = this.f9422[i2];
        if (drawable != null) {
            return drawable;
        }
        SparseArray sparseArray = this.f9418;
        if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i2)) < 0) {
            return null;
        }
        Drawable newDrawable = ((Drawable.ConstantState) this.f9418.valueAt(indexOfKey)).newDrawable(this.f9424);
        newDrawable.setLayoutDirection(this.f9435);
        Drawable mutate = newDrawable.mutate();
        mutate.setCallback(this.f9425);
        this.f9422[i2] = mutate;
        this.f9418.removeAt(indexOfKey);
        if (this.f9418.size() == 0) {
            this.f9418 = null;
        }
        return mutate;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m7170() {
        this.f9411 = true;
        m7172();
        int i2 = this.f9423;
        Drawable[] drawableArr = this.f9422;
        this.f9416 = -1;
        this.f9412 = -1;
        this.f9408 = 0;
        this.f9415 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            Drawable drawable = drawableArr[i3];
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (intrinsicWidth > this.f9412) {
                this.f9412 = intrinsicWidth;
            }
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicHeight > this.f9416) {
                this.f9416 = intrinsicHeight;
            }
            int minimumWidth = drawable.getMinimumWidth();
            if (minimumWidth > this.f9415) {
                this.f9415 = minimumWidth;
            }
            int minimumHeight = drawable.getMinimumHeight();
            if (minimumHeight > this.f9408) {
                this.f9408 = minimumHeight;
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m7171(Drawable drawable) {
        int i2 = this.f9423;
        Drawable[] drawableArr = this.f9422;
        if (i2 >= drawableArr.length) {
            int i3 = i2 + 10;
            Drawable[] drawableArr2 = new Drawable[i3];
            System.arraycopy(drawableArr, 0, drawableArr2, 0, i2);
            this.f9422 = drawableArr2;
            int[][] iArr = new int[i3];
            System.arraycopy(this.f9432, 0, iArr, 0, i2);
            this.f9432 = iArr;
        }
        drawable.mutate();
        drawable.setVisible(false, true);
        drawable.setCallback(this.f9425);
        this.f9422[i2] = drawable;
        this.f9423++;
        this.f9417 = drawable.getChangingConfigurations() | this.f9417;
        this.f9409 = false;
        this.f9441 = false;
        this.f9413 = null;
        this.f9421 = false;
        this.f9411 = false;
        this.f9442 = false;
        return i2;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m7172() {
        SparseArray sparseArray = this.f9418;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                int keyAt = this.f9418.keyAt(i2);
                Drawable.ConstantState constantState = (Drawable.ConstantState) this.f9418.valueAt(i2);
                Drawable[] drawableArr = this.f9422;
                Drawable newDrawable = constantState.newDrawable(this.f9424);
                newDrawable.setLayoutDirection(this.f9435);
                Drawable mutate = newDrawable.mutate();
                mutate.setCallback(this.f9425);
                drawableArr[keyAt] = mutate;
            }
            this.f9418 = null;
        }
    }
}

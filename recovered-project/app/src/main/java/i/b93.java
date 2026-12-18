package i;

import android.graphics.Matrix;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class b93 {
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m3707(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m3708(View view, Matrix matrix) {
        view.setAnimationMatrix(matrix);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m3709(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}

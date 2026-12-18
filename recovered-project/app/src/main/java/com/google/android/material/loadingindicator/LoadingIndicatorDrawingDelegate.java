package com.google.android.material.loadingindicator;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.math.MathUtils;
import com.google.android.material.shape.MaterialShapes;
import i.b23;
import i.da1;
import i.e72;
import i.f43;
import i.fm1;
import i.ji;
import i.py;
import i.qe3;
import i.ut1;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class LoadingIndicatorDrawingDelegate {
    final Path indicatorPath = new Path();
    final Matrix indicatorPathTransform = new Matrix();
    LoadingIndicatorSpec specs;
    private static final e72[] INDETERMINATE_SHAPES = {MaterialShapes.normalize(MaterialShapes.SOFT_BURST, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), MaterialShapes.normalize(MaterialShapes.COOKIE_9, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), MaterialShapes.normalize(MaterialShapes.PENTAGON, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), MaterialShapes.normalize(MaterialShapes.PILL, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), MaterialShapes.normalize(MaterialShapes.SUNNY, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), MaterialShapes.normalize(MaterialShapes.COOKIE_4, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), MaterialShapes.normalize(MaterialShapes.OVAL, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f))};
    private static final fm1[] INDETERMINATE_MORPH_SEQUENCE = new fm1[7];

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class IndicatorState {
        int color;
        float morphFraction;
        float rotationDegree;
    }

    static {
        int i2 = 0;
        while (true) {
            e72[] e72VarArr = INDETERMINATE_SHAPES;
            int length = e72VarArr.length;
            if (i2 >= length) {
                return;
            }
            int i3 = i2 + 1;
            INDETERMINATE_MORPH_SEQUENCE[i2] = new fm1(e72VarArr[i2], e72VarArr[i3 % length]);
            i2 = i3;
        }
    }

    public LoadingIndicatorDrawingDelegate(LoadingIndicatorSpec loadingIndicatorSpec) {
        this.specs = loadingIndicatorSpec;
    }

    public void adjustCanvas(Canvas canvas, Rect rect) {
        canvas.translate(rect.centerX(), rect.centerY());
        if (this.specs.scaleToFit) {
            float min = Math.min(rect.width() / getPreferredWidth(), rect.height() / getPreferredHeight());
            canvas.scale(min, min);
        }
        canvas.clipRect((-getPreferredWidth()) / 2.0f, (-getPreferredHeight()) / 2.0f, getPreferredWidth() / 2.0f, getPreferredHeight() / 2.0f);
        canvas.rotate(-90.0f);
    }

    public void drawContainer(Canvas canvas, Paint paint, int i2, int i3) {
        LoadingIndicatorSpec loadingIndicatorSpec = this.specs;
        float min = Math.min(loadingIndicatorSpec.containerWidth, loadingIndicatorSpec.containerHeight) / 2.0f;
        paint.setColor(MaterialColors.compositeARGBWithAlpha(i2, i3));
        paint.setStyle(Paint.Style.FILL);
        LoadingIndicatorSpec loadingIndicatorSpec2 = this.specs;
        canvas.drawRoundRect(new RectF((-r8) / 2.0f, (-r4) / 2.0f, loadingIndicatorSpec2.containerWidth / 2.0f, loadingIndicatorSpec2.containerHeight / 2.0f), min, min, paint);
    }

    public void drawIndicator(Canvas canvas, Paint paint, IndicatorState indicatorState, int i2) {
        paint.setColor(MaterialColors.compositeARGBWithAlpha(indicatorState.color, i2));
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        canvas.rotate(indicatorState.rotationDegree);
        this.indicatorPath.rewind();
        int floor = (int) Math.floor(indicatorState.morphFraction);
        fm1[] fm1VarArr = INDETERMINATE_MORPH_SEQUENCE;
        int floorMod = MathUtils.floorMod(floor, fm1VarArr.length);
        float f = indicatorState.morphFraction - floor;
        fm1 fm1Var = fm1VarArr[floorMod];
        Path path = this.indicatorPath;
        fm1Var.getClass();
        path.getClass();
        da1 m8490 = qe3.m8490();
        ArrayList arrayList = fm1Var.f5672;
        int size = arrayList.size();
        py pyVar = null;
        py pyVar2 = null;
        int i3 = 0;
        while (i3 < size) {
            float[] fArr = new float[8];
            for (int i4 = 0; i4 < 8; i4++) {
                fArr[i4] = f43.m5306(((py) ((ut1) arrayList.get(i3)).f14851).f11894[i4], ((py) ((ut1) arrayList.get(i3)).f14852).f11894[i4], f);
            }
            py pyVar3 = new py(fArr);
            if (pyVar2 == null) {
                pyVar2 = pyVar3;
            }
            if (pyVar != null) {
                m8490.add(pyVar);
            }
            i3++;
            pyVar = pyVar3;
        }
        if (pyVar != null && pyVar2 != null) {
            float[] fArr2 = pyVar.f11894;
            float f2 = fArr2[0];
            float f3 = fArr2[1];
            float f4 = fArr2[2];
            float f5 = fArr2[3];
            float f6 = fArr2[4];
            float f7 = fArr2[5];
            float[] fArr3 = pyVar2.f11894;
            m8490.add(ji.m6274(f2, f3, f4, f5, f6, f7, fArr3[0], fArr3[1]));
        }
        b23.m3633(path, qe3.m8497(m8490));
        float f8 = this.specs.indicatorSize / 2.0f;
        this.indicatorPathTransform.setScale(f8, f8);
        this.indicatorPath.transform(this.indicatorPathTransform);
        canvas.drawPath(this.indicatorPath, paint);
        canvas.restore();
    }

    public int getPreferredHeight() {
        LoadingIndicatorSpec loadingIndicatorSpec = this.specs;
        return Math.max(loadingIndicatorSpec.containerWidth, loadingIndicatorSpec.indicatorSize);
    }

    public int getPreferredWidth() {
        LoadingIndicatorSpec loadingIndicatorSpec = this.specs;
        return Math.max(loadingIndicatorSpec.containerHeight, loadingIndicatorSpec.indicatorSize);
    }
}

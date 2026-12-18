package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.PathShape;
import i.b23;
import i.da1;
import i.e10;
import i.e72;
import i.f43;
import i.hx;
import i.py;
import i.qe3;
import i.y21;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class MaterialShapes {
    private static final hx CORNER_ROUND_15 = new hx(0.15f, 0.0f);
    private static final hx CORNER_ROUND_20 = new hx(0.2f, 0.0f);
    private static final hx CORNER_ROUND_30 = new hx(0.3f, 0.0f);
    private static final hx CORNER_ROUND_50 = new hx(0.5f, 0.0f);
    private static final hx CORNER_ROUND_100 = new hx(1.0f, 0.0f);
    public static final e72 CIRCLE = normalize(getCircle(), true);
    public static final e72 SQUARE = normalize(getSquare(), true);
    public static final e72 SLANTED_SQUARE = normalize(getSlantedSquare(), true);
    public static final e72 ARCH = normalize(getArch(), true);
    public static final e72 FAN = normalize(getFan(), true);
    public static final e72 ARROW = normalize(getArrow(), true);
    public static final e72 SEMI_CIRCLE = normalize(getSemiCircle(), true);
    public static final e72 OVAL = normalize(getOval(-45.0f), true);
    public static final e72 PILL = normalize(getPill(), true);
    public static final e72 TRIANGLE = normalize(getTriangle(-90.0f), true);
    public static final e72 DIAMOND = normalize(getDiamond(), true);
    public static final e72 CLAM_SHELL = normalize(getClamShell(), true);
    public static final e72 PENTAGON = normalize(getPentagon(), true);
    public static final e72 GEM = normalize(getGem(-90.0f), true);
    public static final e72 SUNNY = normalize(getSunny(), true);
    public static final e72 VERY_SUNNY = normalize(getVerySunny(), true);
    public static final e72 COOKIE_4 = normalize(getCookie4(), true);
    public static final e72 COOKIE_6 = normalize(getCookie6(), true);
    public static final e72 COOKIE_7 = normalize(getCookie7(), true);
    public static final e72 COOKIE_9 = normalize(getCookie9(), true);
    public static final e72 COOKIE_12 = normalize(getCookie12(), true);
    public static final e72 GHOSTISH = normalize(getGhostish(), true);
    public static final e72 CLOVER_4 = normalize(getClover4(), true);
    public static final e72 CLOVER_8 = normalize(getClover8(), true);
    public static final e72 BURST = normalize(getBurst(), true);
    public static final e72 SOFT_BURST = normalize(getSoftBurst(), true);
    public static final e72 BOOM = normalize(getBoom(), true);
    public static final e72 SOFT_BOOM = normalize(getSoftBoom(), true);
    public static final e72 FLOWER = normalize(getFlower(), true);
    public static final e72 PUFFY = normalize(getPuffy(), true);
    public static final e72 PUFFY_DIAMOND = normalize(getPuffyDiamond(), true);
    public static final e72 PIXEL_CIRCLE = normalize(getPixelCircle(), true);
    public static final e72 PIXEL_TRIANGLE = normalize(getPixelTriangle(), true);
    public static final e72 BUN = normalize(getBun(), true);
    public static final e72 HEART = normalize(getHeart(), true);

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class VertexAndRounding {
        private hx rounding;
        private PointF vertex;

        private VertexAndRounding(PointF pointF) {
            this(pointF, hx.f6904);
        }

        private VertexAndRounding(PointF pointF, hx hxVar) {
            this.vertex = pointF;
            this.rounding = hxVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void toCartesian(float f, float f2) {
            PointF pointF = this.vertex;
            float cos = (float) ((Math.cos(pointF.x) * pointF.y) + f);
            PointF pointF2 = this.vertex;
            float sin = (float) ((Math.sin(pointF2.x) * pointF2.y) + f2);
            PointF pointF3 = this.vertex;
            pointF3.x = cos;
            pointF3.y = sin;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void toRadial(float f, float f2) {
            this.vertex.offset(-f, -f2);
            PointF pointF = this.vertex;
            float atan2 = (float) Math.atan2(pointF.y, pointF.x);
            PointF pointF2 = this.vertex;
            float hypot = (float) Math.hypot(pointF2.x, pointF2.y);
            PointF pointF3 = this.vertex;
            pointF3.x = atan2;
            pointF3.y = hypot;
        }
    }

    private MaterialShapes() {
    }

    public static Matrix createRotationMatrix(float f) {
        Matrix matrix = new Matrix();
        matrix.setRotate(f);
        return matrix;
    }

    public static Matrix createScaleMatrix(float f, float f2) {
        Matrix matrix = new Matrix();
        matrix.setScale(f, f2);
        return matrix;
    }

    public static ShapeDrawable createShapeDrawable(e72 e72Var) {
        e72Var.getClass();
        Path path = new Path();
        b23.m3633(path, e72Var.f4901);
        return new ShapeDrawable(new PathShape(path, 1.0f, 1.0f));
    }

    public static Matrix createSkewMatrix(float f, float f2) {
        Matrix matrix = new Matrix();
        matrix.setSkew(f, f2);
        return matrix;
    }

    private static e72 customPolygon(List<VertexAndRounding> list, int i2, float f, float f2, boolean z) {
        ArrayList arrayList = new ArrayList();
        repeatAroundCenter(list, arrayList, i2, f, f2, z);
        return y21.m9988(toVerticesXyArray(arrayList), hx.f6904, toRoundingsList(arrayList), f, f2);
    }

    private static e72 getArch() {
        hx hxVar = hx.f6904;
        hx hxVar2 = CORNER_ROUND_100;
        hx hxVar3 = CORNER_ROUND_20;
        return b23.m3652(y21.m9986(4, 1.0f, hxVar, Arrays.asList(hxVar2, hxVar2, hxVar3, hxVar3)), createRotationMatrix(-135.0f));
    }

    private static e72 getArrow() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.5f, 0.892f), new hx(0.313f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(-0.216f, 1.05f), new hx(0.207f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.499f, -0.16f), new hx(0.215f, 1.0f)));
        arrayList.add(new VertexAndRounding(new PointF(1.225f, 1.06f), new hx(0.211f, 0.0f)));
        return customPolygon(arrayList, 1, 0.5f, 0.5f, false);
    }

    private static e72 getBoom() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.457f, 0.296f), new hx(0.007f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.5f, -0.051f), new hx(0.007f, 0.0f)));
        return customPolygon(arrayList, 15, 0.5f, 0.5f, false);
    }

    private static e72 getBun() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.796f, 0.5f)));
        PointF pointF = new PointF(0.853f, 0.518f);
        hx hxVar = CORNER_ROUND_100;
        arrayList.add(new VertexAndRounding(pointF, hxVar));
        arrayList.add(new VertexAndRounding(new PointF(0.992f, 0.631f), hxVar));
        arrayList.add(new VertexAndRounding(new PointF(0.968f, 1.0f), hxVar));
        return customPolygon(arrayList, 2, 0.5f, 0.5f, true);
    }

    private static e72 getBurst() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.5f, -0.006f), new hx(0.006f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.592f, 0.158f), new hx(0.006f, 0.0f)));
        return customPolygon(arrayList, 12, 0.5f, 0.5f, false);
    }

    private static e72 getCircle() {
        return qe3.m8488(14);
    }

    private static e72 getClamShell() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.171f, 0.841f), new hx(0.159f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(-0.02f, 0.5f), new hx(0.14f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.17f, 0.159f), new hx(0.159f, 0.0f)));
        return customPolygon(arrayList, 2, 0.5f, 0.5f, false);
    }

    private static e72 getClover4() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.5f, 0.074f)));
        arrayList.add(new VertexAndRounding(new PointF(0.725f, -0.099f), new hx(0.476f, 0.0f)));
        return customPolygon(arrayList, 4, 0.5f, 0.5f, true);
    }

    private static e72 getClover8() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.5f, 0.036f)));
        arrayList.add(new VertexAndRounding(new PointF(0.758f, -0.101f), new hx(0.209f, 0.0f)));
        return customPolygon(arrayList, 8, 0.5f, 0.5f, false);
    }

    private static e72 getCookie12() {
        return b23.m3652(qe3.m8541(12, 0.8f, CORNER_ROUND_50), createRotationMatrix(-90.0f));
    }

    private static e72 getCookie4() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(1.237f, 1.236f), new hx(0.258f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.5f, 0.918f), new hx(0.233f, 0.0f)));
        return customPolygon(arrayList, 4, 0.5f, 0.5f, false);
    }

    private static e72 getCookie6() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.723f, 0.884f), new hx(0.394f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.5f, 1.099f), new hx(0.398f, 0.0f)));
        return customPolygon(arrayList, 6, 0.5f, 0.5f, false);
    }

    private static e72 getCookie7() {
        return b23.m3652(qe3.m8541(7, 0.75f, CORNER_ROUND_50), createRotationMatrix(-90.0f));
    }

    private static e72 getCookie9() {
        return b23.m3652(qe3.m8541(9, 0.8f, CORNER_ROUND_50), createRotationMatrix(-90.0f));
    }

    private static e72 getDiamond() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.5f, 1.096f), new hx(0.151f, 0.524f)));
        arrayList.add(new VertexAndRounding(new PointF(0.04f, 0.5f), new hx(0.159f, 0.0f)));
        return customPolygon(arrayList, 2, 0.5f, 0.5f, false);
    }

    private static e72 getFan() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(1.0f, 1.0f), new hx(0.148f, 0.417f)));
        arrayList.add(new VertexAndRounding(new PointF(0.0f, 1.0f), new hx(0.151f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.0f, 0.0f), new hx(0.148f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.978f, 0.02f), new hx(0.803f, 0.0f)));
        return customPolygon(arrayList, 1, 0.5f, 0.5f, false);
    }

    private static e72 getFlower() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.37f, 0.187f)));
        arrayList.add(new VertexAndRounding(new PointF(0.416f, 0.049f), new hx(0.381f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.479f, 0.0f), new hx(0.095f, 0.0f)));
        return customPolygon(arrayList, 8, 0.5f, 0.5f, true);
    }

    private static e72 getGem() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.499f, 1.023f), new hx(0.241f, 0.778f)));
        arrayList.add(new VertexAndRounding(new PointF(-0.005f, 0.792f), new hx(0.208f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.073f, 0.258f), new hx(0.228f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.433f, -0.0f), new hx(0.491f, 0.0f)));
        return customPolygon(arrayList, 1, 0.5f, 0.5f, true);
    }

    private static e72 getGem(float f) {
        return b23.m3652(getGem(), createRotationMatrix(f));
    }

    private static e72 getGhostish() {
        ArrayList arrayList = new ArrayList();
        PointF pointF = new PointF(0.5f, 0.0f);
        hx hxVar = CORNER_ROUND_100;
        arrayList.add(new VertexAndRounding(pointF, hxVar));
        arrayList.add(new VertexAndRounding(new PointF(1.0f, 0.0f), hxVar));
        arrayList.add(new VertexAndRounding(new PointF(1.0f, 1.14f), new hx(0.254f, 0.106f)));
        arrayList.add(new VertexAndRounding(new PointF(0.575f, 0.906f), new hx(0.253f, 0.0f)));
        return customPolygon(arrayList, 1, 0.5f, 0.5f, true);
    }

    private static e72 getHeart() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.5f, 0.268f), new hx(0.016f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.792f, -0.066f), new hx(0.958f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(1.064f, 0.276f), CORNER_ROUND_100));
        arrayList.add(new VertexAndRounding(new PointF(0.501f, 0.946f), new hx(0.129f, 0.0f)));
        return customPolygon(arrayList, 1, 0.5f, 0.5f, true);
    }

    private static e72 getOval() {
        return b23.m3652(qe3.m8488(15), createScaleMatrix(1.0f, 0.64f));
    }

    private static e72 getOval(float f) {
        return b23.m3652(getOval(), createRotationMatrix(f));
    }

    private static e72 getPentagon() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.5f, -0.009f), new hx(0.172f, 0.0f)));
        return customPolygon(arrayList, 5, 0.5f, 0.5f, false);
    }

    private static e72 getPill() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.961f, 0.039f), new hx(0.426f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(1.001f, 0.428f)));
        arrayList.add(new VertexAndRounding(new PointF(1.0f, 0.609f), CORNER_ROUND_100));
        return customPolygon(arrayList, 2, 0.5f, 0.5f, true);
    }

    private static e72 getPixelCircle() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.5f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.704f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.704f, 0.065f)));
        arrayList.add(new VertexAndRounding(new PointF(0.843f, 0.065f)));
        arrayList.add(new VertexAndRounding(new PointF(0.843f, 0.148f)));
        arrayList.add(new VertexAndRounding(new PointF(0.926f, 0.148f)));
        arrayList.add(new VertexAndRounding(new PointF(0.926f, 0.296f)));
        arrayList.add(new VertexAndRounding(new PointF(1.0f, 0.296f)));
        return customPolygon(arrayList, 2, 0.5f, 0.5f, true);
    }

    private static e72 getPixelTriangle() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.11f, 0.5f)));
        arrayList.add(new VertexAndRounding(new PointF(0.113f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.287f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.287f, 0.087f)));
        arrayList.add(new VertexAndRounding(new PointF(0.421f, 0.087f)));
        arrayList.add(new VertexAndRounding(new PointF(0.421f, 0.17f)));
        arrayList.add(new VertexAndRounding(new PointF(0.56f, 0.17f)));
        arrayList.add(new VertexAndRounding(new PointF(0.56f, 0.265f)));
        arrayList.add(new VertexAndRounding(new PointF(0.674f, 0.265f)));
        arrayList.add(new VertexAndRounding(new PointF(0.675f, 0.344f)));
        arrayList.add(new VertexAndRounding(new PointF(0.789f, 0.344f)));
        arrayList.add(new VertexAndRounding(new PointF(0.789f, 0.439f)));
        arrayList.add(new VertexAndRounding(new PointF(0.888f, 0.439f)));
        return customPolygon(arrayList, 1, 0.5f, 0.5f, true);
    }

    private static e72 getPuffy() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.5f, 0.053f)));
        arrayList.add(new VertexAndRounding(new PointF(0.545f, -0.04f), new hx(0.405f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.67f, -0.035f), new hx(0.426f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.717f, 0.066f), new hx(0.574f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.722f, 0.128f)));
        arrayList.add(new VertexAndRounding(new PointF(0.777f, 0.002f), new hx(0.36f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.914f, 0.149f), new hx(0.66f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.926f, 0.289f), new hx(0.66f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.881f, 0.346f)));
        arrayList.add(new VertexAndRounding(new PointF(0.94f, 0.344f), new hx(0.126f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(1.003f, 0.437f), new hx(0.255f, 0.0f)));
        return b23.m3652(customPolygon(arrayList, 2, 0.5f, 0.5f, true), createScaleMatrix(1.0f, 0.742f));
    }

    private static e72 getPuffyDiamond() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.87f, 0.13f), new hx(0.146f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.818f, 0.357f)));
        arrayList.add(new VertexAndRounding(new PointF(1.0f, 0.332f), new hx(0.853f, 0.0f)));
        return customPolygon(arrayList, 4, 0.5f, 0.5f, true);
    }

    private static e72 getSemiCircle() {
        hx hxVar = hx.f6904;
        hx hxVar2 = CORNER_ROUND_20;
        hx hxVar3 = CORNER_ROUND_100;
        return y21.m9988(new float[]{0.8f, 0.5f, -0.8f, 0.5f, -0.8f, -0.5f, 0.8f, -0.5f}, hxVar, Arrays.asList(hxVar2, hxVar2, hxVar3, hxVar3), 0.0f, 0.0f);
    }

    private static e72 getSlantedSquare() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.926f, 0.97f), new hx(0.189f, 0.811f)));
        arrayList.add(new VertexAndRounding(new PointF(-0.021f, 0.967f), new hx(0.187f, 0.057f)));
        return customPolygon(arrayList, 2, 0.5f, 0.5f, false);
    }

    private static e72 getSoftBoom() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.733f, 0.454f)));
        arrayList.add(new VertexAndRounding(new PointF(0.839f, 0.437f), new hx(0.532f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.949f, 0.449f), new hx(0.439f, 1.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.998f, 0.478f), new hx(0.174f, 0.0f)));
        return customPolygon(arrayList, 16, 0.5f, 0.5f, true);
    }

    private static e72 getSoftBurst() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.193f, 0.277f), new hx(0.053f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.176f, 0.055f), new hx(0.053f, 0.0f)));
        return customPolygon(arrayList, 10, 0.5f, 0.5f, false);
    }

    private static e72 getSquare() {
        hx hxVar = CORNER_ROUND_30;
        hxVar.getClass();
        return y21.m9988(new float[]{0.5f, 0.5f, -0.5f, 0.5f, -0.5f, -0.5f, 0.5f, -0.5f}, hxVar, null, 0.0f, 0.0f);
    }

    private static e72 getSunny() {
        return qe3.m8541(8, 0.8f, CORNER_ROUND_15);
    }

    private static e72 getTriangle() {
        hx hxVar = CORNER_ROUND_20;
        hxVar.getClass();
        return y21.m9986(3, 1.0f, hxVar, null);
    }

    private static e72 getTriangle(float f) {
        return b23.m3652(getTriangle(), createRotationMatrix(f));
    }

    private static e72 getVerySunny() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.5f, 1.08f), new hx(0.085f, 0.0f)));
        arrayList.add(new VertexAndRounding(new PointF(0.358f, 0.843f), new hx(0.085f, 0.0f)));
        return customPolygon(arrayList, 8, 0.5f, 0.5f, false);
    }

    public static e72 normalize(e72 e72Var, boolean z) {
        return normalize(e72Var, z, new RectF(0.0f, 0.0f, 1.0f, 1.0f));
    }

    public static e72 normalize(e72 e72Var, boolean z, RectF rectF) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        char c7;
        char c8;
        char c9 = 4;
        float[] fArr = new float[4];
        char c10 = 3;
        char c11 = 2;
        char c12 = 0;
        char c13 = 1;
        if (z) {
            da1 da1Var = e72Var.f4901;
            float f = e72Var.f4904;
            float f2 = e72Var.f4902;
            int mo3951 = da1Var.mo3951();
            float f3 = 0.0f;
            for (int i2 = 0; i2 < mo3951; i2++) {
                py pyVar = (py) da1Var.get(i2);
                float[] fArr2 = pyVar.f11894;
                float f4 = fArr2[0] - f2;
                float f5 = fArr2[1] - f;
                float f6 = f43.f5390;
                float f7 = (f5 * f5) + (f4 * f4);
                long m8287 = pyVar.m8287(0.5f);
                float m5023 = e10.m5023(m8287) - f2;
                float m5017 = e10.m5017(m8287) - f;
                f3 = Math.max(f3, Math.max(f7, (m5017 * m5017) + (m5023 * m5023)));
            }
            float sqrt = (float) Math.sqrt(f3);
            fArr[0] = f2 - sqrt;
            fArr[1] = f - sqrt;
            fArr[2] = f2 + sqrt;
            fArr[3] = f + sqrt;
            c = 3;
            c2 = 2;
            c3 = 0;
            c4 = 1;
        } else {
            e72Var.getClass();
            da1 da1Var2 = e72Var.f4901;
            int mo39512 = da1Var2.mo3951();
            float f8 = Float.MIN_VALUE;
            int i3 = 0;
            float f9 = Float.MAX_VALUE;
            float f10 = Float.MAX_VALUE;
            float f11 = Float.MIN_VALUE;
            while (i3 < mo39512) {
                py pyVar2 = (py) da1Var2.get(i3);
                pyVar2.getClass();
                boolean m8283 = pyVar2.m8283();
                char c14 = c9;
                float[] fArr3 = pyVar2.f11894;
                if (m8283) {
                    fArr[c12] = fArr3[c12];
                    fArr[c13] = fArr3[c13];
                    fArr[c11] = fArr3[c12];
                    fArr[c10] = fArr3[c13];
                    c5 = c10;
                    c6 = c11;
                    c7 = c12;
                    c8 = c13;
                } else {
                    c5 = c10;
                    float min = Math.min(fArr3[c12], pyVar2.m8286());
                    c6 = c11;
                    float min2 = Math.min(fArr3[c13], pyVar2.m8285());
                    c7 = c12;
                    float max = Math.max(fArr3[c12], pyVar2.m8286());
                    float max2 = Math.max(fArr3[c13], pyVar2.m8285());
                    c8 = c13;
                    fArr[c7] = Math.min(min, Math.min(fArr3[c6], fArr3[c14]));
                    fArr[c8] = Math.min(min2, Math.min(fArr3[c5], fArr3[5]));
                    fArr[c6] = Math.max(max, Math.max(fArr3[c6], fArr3[c14]));
                    fArr[c5] = Math.max(max2, Math.max(fArr3[c5], fArr3[5]));
                }
                f9 = Math.min(f9, fArr[c7]);
                f10 = Math.min(f10, fArr[c8]);
                f8 = Math.max(f8, fArr[c6]);
                f11 = Math.max(f11, fArr[c5]);
                i3++;
                c9 = c14;
                c10 = c5;
                c11 = c6;
                c12 = c7;
                c13 = c8;
            }
            c = c10;
            c2 = c11;
            c3 = c12;
            c4 = c13;
            fArr[c3] = f9;
            fArr[c4] = f10;
            fArr[c2] = f8;
            fArr[c] = f11;
        }
        RectF rectF2 = new RectF(fArr[c3], fArr[c4], fArr[c2], fArr[c]);
        float min3 = Math.min(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        Matrix createScaleMatrix = createScaleMatrix(min3, min3);
        createScaleMatrix.preTranslate(-rectF2.centerX(), -rectF2.centerY());
        createScaleMatrix.postTranslate(rectF.centerX(), rectF.centerY());
        return b23.m3652(e72Var, createScaleMatrix);
    }

    private static void repeatAroundCenter(List<VertexAndRounding> list, List<VertexAndRounding> list2, int i2, float f, float f2, boolean z) {
        list2.clear();
        toRadial(list, f, f2);
        float f3 = (float) (6.283185307179586d / i2);
        if (z) {
            int i3 = i2 << 1;
            float f4 = f3 / 2.0f;
            for (int i4 = 0; i4 < i3; i4++) {
                for (int i5 = 0; i5 < list.size(); i5++) {
                    boolean z2 = i4 % 2 != 0;
                    int size = z2 ? (list.size() - 1) - i5 : i5;
                    VertexAndRounding vertexAndRounding = list.get(size);
                    if (size > 0 || !z2) {
                        list2.add(new VertexAndRounding(new PointF((i4 * f4) + (z2 ? (list.get(0).vertex.x * 2.0f) + (f4 - vertexAndRounding.vertex.x) : vertexAndRounding.vertex.x), vertexAndRounding.vertex.y), vertexAndRounding.rounding));
                    }
                }
            }
        } else {
            for (int i6 = 0; i6 < i2; i6++) {
                for (VertexAndRounding vertexAndRounding2 : list) {
                    list2.add(new VertexAndRounding(new PointF((i6 * f3) + vertexAndRounding2.vertex.x, vertexAndRounding2.vertex.y), vertexAndRounding2.rounding));
                }
            }
        }
        toCartesian(list2, f, f2);
    }

    private static void toCartesian(List<VertexAndRounding> list, float f, float f2) {
        Iterator<VertexAndRounding> it = list.iterator();
        while (it.hasNext()) {
            it.next().toCartesian(f, f2);
        }
    }

    private static void toRadial(List<VertexAndRounding> list, float f, float f2) {
        Iterator<VertexAndRounding> it = list.iterator();
        while (it.hasNext()) {
            it.next().toRadial(f, f2);
        }
    }

    private static List<hx> toRoundingsList(List<VertexAndRounding> list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            arrayList.add(list.get(i2).rounding);
        }
        return arrayList;
    }

    private static float[] toVerticesXyArray(List<VertexAndRounding> list) {
        float[] fArr = new float[list.size() << 1];
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = i2 << 1;
            fArr[i3] = list.get(i2).vertex.x;
            fArr[i3 + 1] = list.get(i2).vertex.y;
        }
        return fArr;
    }
}

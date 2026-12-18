package com.anthonycr.progress;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import i.ah;
import i.c02;
import i.d43;
import i.k6;
import java.util.ArrayDeque;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class AnimatedProgressBar extends View {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final LinearInterpolator f1769;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final ah f1770;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final ArrayDeque f1771;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f1772;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f1773;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f1774;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f1775;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final Paint f1776;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final Rect f1777;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, i.ah] */
    public AnimatedProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1772 = 0;
        this.f1773 = true;
        this.f1775 = 0;
        this.f1769 = new LinearInterpolator();
        this.f1770 = new Object();
        this.f1771 = new ArrayDeque();
        this.f1776 = new Paint();
        this.f1777 = new Rect();
        m2633(context, attributeSet);
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, i.ah] */
    public AnimatedProgressBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f1772 = 0;
        this.f1773 = true;
        this.f1775 = 0;
        this.f1769 = new LinearInterpolator();
        this.f1770 = new Object();
        this.f1771 = new ArrayDeque();
        this.f1776 = new Paint();
        this.f1777 = new Rect();
        m2633(context, attributeSet);
    }

    public int getProgress() {
        return this.f1772;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i2 = this.f1774;
        Paint paint = this.f1776;
        paint.setColor(i2);
        paint.setStrokeWidth(10.0f);
        Rect rect = this.f1777;
        rect.right = rect.left + this.f1775;
        canvas.drawRect(rect, paint);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f1772 = bundle.getInt("progressState");
            parcelable = bundle.getParcelable("instanceState");
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("progressState", this.f1772);
        return bundle;
    }

    public void setProgress(int i2) {
        if (i2 > 100) {
            i2 = 100;
        } else if (i2 < 0) {
            i2 = 0;
        }
        float alpha = getAlpha();
        LinearInterpolator linearInterpolator = this.f1769;
        if (alpha < 1.0f) {
            animate().alpha(1.0f).setDuration(200L).setInterpolator(linearInterpolator).start();
        }
        int measuredWidth = getMeasuredWidth();
        Rect rect = this.f1777;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = getBottom() - getTop();
        int i3 = this.f1772;
        if (i2 < i3 && !this.f1773) {
            this.f1775 = 0;
        } else if (i2 == i3 && i2 == 100) {
            animate().alpha(0.0f).setDuration(200L).setInterpolator(linearInterpolator).start();
        }
        this.f1772 = i2;
        int i4 = this.f1775;
        int i5 = ((i2 * measuredWidth) / 100) - i4;
        if (i5 != 0) {
            k6 k6Var = new k6(this, i4, i5, measuredWidth);
            k6Var.setDuration(500L);
            k6Var.setInterpolator(this.f1770);
            ArrayDeque arrayDeque = this.f1771;
            if (arrayDeque.isEmpty()) {
                startAnimation(k6Var);
            } else {
                arrayDeque.add(k6Var);
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2633(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, c02.f3522, 0, 0);
        try {
            Integer m7849 = d43.m4567(context).m7849(null);
            this.f1774 = m7849 != null ? m7849.intValue() : obtainStyledAttributes.getColor(1, -65536);
            this.f1773 = obtainStyledAttributes.getBoolean(0, false);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}

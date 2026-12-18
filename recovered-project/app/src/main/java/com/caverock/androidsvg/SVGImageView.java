package com.caverock.androidsvg;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.drawable.PictureDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import i.d02;
import i.jk;
import i.p92;
import i.z92;
import java.io.FileNotFoundException;
import java.lang.reflect.Method;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class SVGImageView extends ImageView {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static Method f1807;

    public SVGImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        try {
            f1807 = View.class.getMethod("setLayerType", Integer.TYPE, Paint.class);
        } catch (NoSuchMethodException unused) {
        }
        m2667(attributeSet, 0);
    }

    public SVGImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        try {
            f1807 = View.class.getMethod("setLayerType", Integer.TYPE, Paint.class);
        } catch (NoSuchMethodException unused) {
        }
        m2667(attributeSet, i2);
    }

    public void setImageAsset(String str) {
        new z92(this, 0).execute(str);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i2) {
        new z92(this, 1).execute(Integer.valueOf(i2));
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        m2666(uri, true);
    }

    public void setSVG(p92 p92Var) {
        if (p92Var == null) {
            jk.m6316("Null value passed to setSVG()");
        } else {
            m2668();
            setImageDrawable(new PictureDrawable(p92Var.m8136()));
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m2666(Uri uri, boolean z) {
        try {
            new z92(this, 2).execute(getContext().getContentResolver().openInputStream(uri));
            return true;
        } catch (FileNotFoundException unused) {
            if (z) {
                Objects.toString(uri);
            }
            return false;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2667(AttributeSet attributeSet, int i2) {
        if (isInEditMode()) {
            return;
        }
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, d02.f3960, i2, 0);
        try {
            int resourceId = obtainStyledAttributes.getResourceId(0, -1);
            if (resourceId != -1) {
                setImageResource(resourceId);
            } else {
                String string = obtainStyledAttributes.getString(0);
                if (string != null && !m2666(Uri.parse(string), false)) {
                    setImageAsset(string);
                }
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2668() {
        if (f1807 != null) {
            try {
                f1807.invoke(this, Integer.valueOf(View.class.getField("LAYER_TYPE_SOFTWARE").getInt(new View(getContext()))), null);
            } catch (Exception unused) {
            }
        }
    }
}

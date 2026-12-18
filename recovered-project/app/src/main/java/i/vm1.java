package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.Xml;
import com.turbr00t.idm.R;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vm1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final int f15351;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final int f15352;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayList f15353;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f15354;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final ArrayList f15355;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public fs2 f15356;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f15357;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean f15358;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f15359;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public String f15360;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f15361;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final float f15362;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final wm1 f15363;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f15364;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f15365;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean f15366;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f15367;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f15368;

    public vm1(wm1 wm1Var, int i2) {
        this.f15367 = -1;
        this.f15366 = false;
        this.f15368 = -1;
        this.f15361 = -1;
        this.f15359 = 0;
        this.f15360 = null;
        this.f15364 = -1;
        this.f15365 = 400;
        this.f15362 = 0.0f;
        this.f15355 = new ArrayList();
        this.f15356 = null;
        this.f15353 = new ArrayList();
        this.f15354 = 0;
        this.f15358 = false;
        this.f15357 = -1;
        this.f15351 = 0;
        this.f15352 = 0;
        this.f15367 = -1;
        this.f15363 = wm1Var;
        this.f15361 = R.id.view_transition;
        this.f15368 = i2;
        this.f15365 = wm1Var.f15831;
        this.f15351 = wm1Var.f15823;
    }

    public vm1(wm1 wm1Var, Context context, XmlResourceParser xmlResourceParser) {
        int integer;
        androidx.constraintlayout.widget.e eVar;
        int i2;
        this.f15367 = -1;
        this.f15366 = false;
        this.f15368 = -1;
        this.f15361 = -1;
        this.f15359 = 0;
        this.f15360 = null;
        this.f15364 = -1;
        this.f15365 = 400;
        this.f15362 = 0.0f;
        this.f15355 = new ArrayList();
        this.f15356 = null;
        this.f15353 = new ArrayList();
        this.f15354 = 0;
        this.f15358 = false;
        this.f15357 = -1;
        this.f15352 = 0;
        int i3 = wm1Var.f15831;
        SparseArray sparseArray = wm1Var.f15832;
        this.f15365 = i3;
        this.f15351 = wm1Var.f15823;
        this.f15363 = wm1Var;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), m02.f9305);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i4 = 0; i4 < indexCount; i4++) {
            int index = obtainStyledAttributes.getIndex(i4);
            if (index == 2) {
                this.f15368 = obtainStyledAttributes.getResourceId(index, -1);
                String resourceTypeName = context.getResources().getResourceTypeName(this.f15368);
                if ("layout".equals(resourceTypeName)) {
                    eVar = new androidx.constraintlayout.widget.e();
                    eVar.m2221(context, this.f15368);
                    i2 = this.f15368;
                    sparseArray.append(i2, eVar);
                } else {
                    if ("xml".equals(resourceTypeName)) {
                        this.f15368 = wm1Var.m9819(context, this.f15368);
                    }
                }
            } else {
                if (index == 3) {
                    this.f15361 = obtainStyledAttributes.getResourceId(index, this.f15361);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(this.f15361);
                    if ("layout".equals(resourceTypeName2)) {
                        eVar = new androidx.constraintlayout.widget.e();
                        eVar.m2221(context, this.f15361);
                        i2 = this.f15361;
                        sparseArray.append(i2, eVar);
                    } else if ("xml".equals(resourceTypeName2)) {
                        this.f15361 = wm1Var.m9819(context, this.f15361);
                    }
                } else if (index == 6) {
                    int i5 = obtainStyledAttributes.peekValue(index).type;
                    if (i5 == 1) {
                        int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                        this.f15364 = resourceId;
                        if (resourceId == -1) {
                        }
                        integer = -2;
                    } else if (i5 == 3) {
                        String string = obtainStyledAttributes.getString(index);
                        this.f15360 = string;
                        if (string != null) {
                            if (string.indexOf("/") > 0) {
                                this.f15364 = obtainStyledAttributes.getResourceId(index, -1);
                                integer = -2;
                            } else {
                                this.f15359 = -1;
                            }
                        }
                    } else {
                        integer = obtainStyledAttributes.getInteger(index, this.f15359);
                    }
                    this.f15359 = integer;
                } else if (index == 4) {
                    int i6 = obtainStyledAttributes.getInt(index, this.f15365);
                    this.f15365 = i6;
                    if (i6 < 8) {
                        this.f15365 = 8;
                    }
                } else if (index == 8) {
                    this.f15362 = obtainStyledAttributes.getFloat(index, this.f15362);
                } else if (index == 1) {
                    this.f15354 = obtainStyledAttributes.getInteger(index, this.f15354);
                } else if (index == 0) {
                    this.f15367 = obtainStyledAttributes.getResourceId(index, this.f15367);
                } else if (index == 9) {
                    this.f15358 = obtainStyledAttributes.getBoolean(index, this.f15358);
                } else if (index == 7) {
                    this.f15357 = obtainStyledAttributes.getInteger(index, -1);
                } else if (index == 5) {
                    this.f15351 = obtainStyledAttributes.getInteger(index, 0);
                } else if (index == 10) {
                    this.f15352 = obtainStyledAttributes.getInteger(index, 0);
                }
            }
        }
        if (this.f15361 == -1) {
            this.f15366 = true;
        }
        obtainStyledAttributes.recycle();
    }

    public vm1(wm1 wm1Var, vm1 vm1Var) {
        this.f15367 = -1;
        this.f15366 = false;
        this.f15368 = -1;
        this.f15361 = -1;
        this.f15359 = 0;
        this.f15360 = null;
        this.f15364 = -1;
        this.f15365 = 400;
        this.f15362 = 0.0f;
        this.f15355 = new ArrayList();
        this.f15356 = null;
        this.f15353 = new ArrayList();
        this.f15354 = 0;
        this.f15358 = false;
        this.f15357 = -1;
        this.f15351 = 0;
        this.f15352 = 0;
        this.f15363 = wm1Var;
        this.f15365 = wm1Var.f15831;
        if (vm1Var != null) {
            this.f15357 = vm1Var.f15357;
            this.f15359 = vm1Var.f15359;
            this.f15360 = vm1Var.f15360;
            this.f15364 = vm1Var.f15364;
            this.f15365 = vm1Var.f15365;
            this.f15355 = vm1Var.f15355;
            this.f15362 = vm1Var.f15362;
            this.f15351 = vm1Var.f15351;
        }
    }
}

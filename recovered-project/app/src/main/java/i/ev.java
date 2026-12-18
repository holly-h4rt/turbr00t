package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ev {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public float f5215;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public String f5216;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f5217;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f5218;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f5219;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public String f5220;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean f5221 = false;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f5222;

    public ev(ev evVar, Object obj) {
        this.f5220 = evVar.f5220;
        this.f5222 = evVar.f5222;
        m5208(obj);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m5206(View view, HashMap hashMap) {
        Class<?> cls = view.getClass();
        for (String str : hashMap.keySet()) {
            ev evVar = (ev) hashMap.get(str);
            String m5292 = !evVar.f5221 ? f30.m5292("set", str) : str;
            try {
                try {
                    int m9748 = vs1.m9748(evVar.f5222);
                    Class cls2 = Float.TYPE;
                    Class cls3 = Integer.TYPE;
                    switch (m9748) {
                        case 0:
                            cls.getMethod(m5292, cls3).invoke(view, Integer.valueOf(evVar.f5217));
                            break;
                        case 1:
                            cls.getMethod(m5292, cls2).invoke(view, Float.valueOf(evVar.f5215));
                            break;
                        case 2:
                            cls.getMethod(m5292, cls3).invoke(view, Integer.valueOf(evVar.f5219));
                            break;
                        case 3:
                            Method method = cls.getMethod(m5292, Drawable.class);
                            ColorDrawable colorDrawable = new ColorDrawable();
                            colorDrawable.setColor(evVar.f5219);
                            method.invoke(view, colorDrawable);
                            break;
                        case 4:
                            cls.getMethod(m5292, CharSequence.class).invoke(view, evVar.f5216);
                            break;
                        case 5:
                            cls.getMethod(m5292, Boolean.TYPE).invoke(view, Boolean.valueOf(evVar.f5218));
                            break;
                        case 6:
                            cls.getMethod(m5292, cls2).invoke(view, Float.valueOf(evVar.f5215));
                            break;
                        case 7:
                            cls.getMethod(m5292, cls3).invoke(view, Integer.valueOf(evVar.f5217));
                            break;
                    }
                } catch (IllegalAccessException | InvocationTargetException unused) {
                    vs1.m9758(" Custom Attribute \"", str, "\" not found on ").append(cls.getName());
                }
            } catch (NoSuchMethodException unused2) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [i.ev, java.lang.Object] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m5207(Context context, XmlResourceParser xmlResourceParser, HashMap hashMap) {
        int resourceId;
        float dimension;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), m02.f9298);
        int indexCount = obtainStyledAttributes.getIndexCount();
        String str = null;
        int i2 = 0;
        boolean z = false;
        Object obj = null;
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = obtainStyledAttributes.getIndex(i3);
            int i4 = 1;
            if (index == 0) {
                str = obtainStyledAttributes.getString(index);
                if (str != null && str.length() > 0) {
                    str = Character.toUpperCase(str.charAt(0)) + str.substring(1);
                }
            } else if (index == 10) {
                str = obtainStyledAttributes.getString(index);
                z = true;
            } else if (index == 1) {
                obj = Boolean.valueOf(obtainStyledAttributes.getBoolean(index, false));
                i2 = 6;
            } else {
                int i5 = 3;
                if (index != 3) {
                    i5 = 4;
                    if (index != 2) {
                        if (index == 7) {
                            dimension = TypedValue.applyDimension(1, obtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics());
                        } else if (index == 4) {
                            dimension = obtainStyledAttributes.getDimension(index, 0.0f);
                        } else {
                            i5 = 5;
                            if (index == 5) {
                                obj = Float.valueOf(obtainStyledAttributes.getFloat(index, Float.NaN));
                                i2 = 2;
                            } else {
                                if (index == 6) {
                                    resourceId = obtainStyledAttributes.getInteger(index, -1);
                                } else if (index == 9) {
                                    obj = obtainStyledAttributes.getString(index);
                                    i2 = i5;
                                } else {
                                    i4 = 8;
                                    if (index == 8) {
                                        resourceId = obtainStyledAttributes.getResourceId(index, -1);
                                        if (resourceId == -1) {
                                            resourceId = obtainStyledAttributes.getInt(index, -1);
                                        }
                                    }
                                }
                                i2 = i4;
                                obj = Integer.valueOf(resourceId);
                            }
                        }
                        obj = Float.valueOf(dimension);
                        i2 = 7;
                    }
                }
                obj = Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                i2 = i5;
            }
        }
        if (str != null && obj != null) {
            ?? obj2 = new Object();
            obj2.f5220 = str;
            obj2.f5222 = i2;
            obj2.f5221 = z;
            obj2.m5208(obj);
            hashMap.put(str, obj2);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m5208(Object obj) {
        switch (vs1.m9748(this.f5222)) {
            case 0:
            case 7:
                this.f5217 = ((Integer) obj).intValue();
                return;
            case 1:
            case 6:
                this.f5215 = ((Float) obj).floatValue();
                return;
            case 2:
            case 3:
                this.f5219 = ((Integer) obj).intValue();
                return;
            case 4:
                this.f5216 = (String) obj;
                return;
            case 5:
                this.f5218 = ((Boolean) obj).booleanValue();
                return;
            default:
                return;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5209(float[] fArr) {
        switch (vs1.m9748(this.f5222)) {
            case 0:
                fArr[0] = this.f5217;
                return;
            case 1:
                fArr[0] = this.f5215;
                return;
            case 2:
            case 3:
                int i2 = (this.f5219 >> 24) & 255;
                float pow = (float) Math.pow(((r9 >> 16) & 255) / 255.0f, 2.2d);
                float pow2 = (float) Math.pow(((r9 >> 8) & 255) / 255.0f, 2.2d);
                float pow3 = (float) Math.pow((r9 & 255) / 255.0f, 2.2d);
                fArr[0] = pow;
                fArr[1] = pow2;
                fArr[2] = pow3;
                fArr[3] = i2 / 255.0f;
                return;
            case 4:
                jw0.m6363("Color does not have a single color to interpolate");
                return;
            case 5:
                fArr[0] = this.f5218 ? 1.0f : 0.0f;
                return;
            case 6:
                fArr[0] = this.f5215;
                return;
            default:
                return;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float m5210() {
        String str;
        switch (vs1.m9748(this.f5222)) {
            case 0:
                return this.f5217;
            case 1:
            case 6:
                return this.f5215;
            case 2:
            case 3:
                str = "Color does not have a single color to interpolate";
                break;
            case 4:
                str = "Cannot interpolate String";
                break;
            case 5:
                return this.f5218 ? 1.0f : 0.0f;
            default:
                return Float.NaN;
        }
        jw0.m6363(str);
        return 0.0f;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int m5211() {
        int m9748 = vs1.m9748(this.f5222);
        return (m9748 == 2 || m9748 == 3) ? 4 : 1;
    }
}

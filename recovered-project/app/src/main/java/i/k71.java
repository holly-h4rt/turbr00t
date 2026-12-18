package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k71 extends w61 {

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public float f8248;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public float f8242 = 0.1f;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f8243 = -1;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f8246 = -1;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f8247 = -1;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public RectF f8244 = new RectF();

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public RectF f8245 = new RectF();

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public HashMap f8238 = new HashMap();

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public String f8239 = null;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f8236 = -1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public String f8237 = null;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public String f8241 = null;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f8240 = -1;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f8233 = -1;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public View f8234 = null;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f8235 = true;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f8251 = true;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f8252 = true;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public float f8250 = Float.NaN;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public boolean f8249 = false;

    public k71() {
        this.f15582 = new HashMap();
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static void m6479(RectF rectF, View view, boolean z) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z) {
            view.getMatrix().mapRect(rectF);
        }
    }

    @Override // i.w61
    /* renamed from: ۦۖ۠ */
    public final void mo3353(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m02.f9291);
        SparseIntArray sparseIntArray = j71.f7630;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            SparseIntArray sparseIntArray2 = j71.f7630;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f8237 = obtainStyledAttributes.getString(index);
                    break;
                case 2:
                    this.f8241 = obtainStyledAttributes.getString(index);
                    break;
                case 3:
                default:
                    sparseIntArray2.get(index);
                    break;
                case 4:
                    this.f8239 = obtainStyledAttributes.getString(index);
                    break;
                case 5:
                    this.f8242 = obtainStyledAttributes.getFloat(index, this.f8242);
                    break;
                case 6:
                    this.f8240 = obtainStyledAttributes.getResourceId(index, this.f8240);
                    break;
                case 7:
                    if (MotionLayout.f704) {
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f15583);
                        this.f15583 = resourceId;
                        if (resourceId != -1) {
                            break;
                        }
                        this.f15585 = obtainStyledAttributes.getString(index);
                        break;
                    } else {
                        if (obtainStyledAttributes.peekValue(index).type != 3) {
                            this.f15583 = obtainStyledAttributes.getResourceId(index, this.f15583);
                            break;
                        }
                        this.f15585 = obtainStyledAttributes.getString(index);
                    }
                case 8:
                    int integer = obtainStyledAttributes.getInteger(index, this.f15584);
                    this.f15584 = integer;
                    this.f8250 = (integer + 0.5f) / 100.0f;
                    break;
                case 9:
                    this.f8233 = obtainStyledAttributes.getResourceId(index, this.f8233);
                    break;
                case 10:
                    this.f8249 = obtainStyledAttributes.getBoolean(index, this.f8249);
                    break;
                case 11:
                    this.f8236 = obtainStyledAttributes.getResourceId(index, this.f8236);
                    break;
                case 12:
                    this.f8247 = obtainStyledAttributes.getResourceId(index, this.f8247);
                    break;
                case 13:
                    this.f8243 = obtainStyledAttributes.getResourceId(index, this.f8243);
                    break;
                case 14:
                    this.f8246 = obtainStyledAttributes.getResourceId(index, this.f8246);
                    break;
            }
        }
    }

    @Override // i.w61
    /* renamed from: ۦۖۢ */
    public final void mo3354(HashSet hashSet) {
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m6480(View view, String str) {
        Method method;
        if (str != null) {
            if (!str.startsWith(".")) {
                if (this.f8238.containsKey(str)) {
                    method = (Method) this.f8238.get(str);
                    if (method == null) {
                        return;
                    }
                } else {
                    method = null;
                }
                if (method == null) {
                    try {
                        method = view.getClass().getMethod(str, null);
                        this.f8238.put(str, method);
                    } catch (NoSuchMethodException unused) {
                        this.f8238.put(str, null);
                        view.getClass();
                        qe3.m8515(view);
                        return;
                    }
                }
                try {
                    method.invoke(view, null);
                    return;
                } catch (Exception unused2) {
                    view.getClass();
                    qe3.m8515(view);
                    return;
                }
            }
            boolean z = str.length() == 1;
            if (!z) {
                str = str.substring(1).toLowerCase(Locale.ROOT);
            }
            for (String str2 : this.f15582.keySet()) {
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                if (z || lowerCase.matches(str)) {
                    ev evVar = (ev) this.f15582.get(str2);
                    if (evVar != null) {
                        Class<?> cls = view.getClass();
                        String str3 = evVar.f5220;
                        String m5292 = !evVar.f5221 ? f30.m5292("set", str3) : str3;
                        try {
                            try {
                                int m9748 = vs1.m9748(evVar.f5222);
                                Class cls2 = Integer.TYPE;
                                Class cls3 = Float.TYPE;
                                switch (m9748) {
                                    case 0:
                                    case 7:
                                        cls.getMethod(m5292, cls2).invoke(view, Integer.valueOf(evVar.f5217));
                                        break;
                                    case 1:
                                        cls.getMethod(m5292, cls3).invoke(view, Float.valueOf(evVar.f5215));
                                        break;
                                    case 2:
                                        cls.getMethod(m5292, cls2).invoke(view, Integer.valueOf(evVar.f5219));
                                        break;
                                    case 3:
                                        Method method2 = cls.getMethod(m5292, Drawable.class);
                                        ColorDrawable colorDrawable = new ColorDrawable();
                                        colorDrawable.setColor(evVar.f5219);
                                        method2.invoke(view, colorDrawable);
                                        break;
                                    case 4:
                                        cls.getMethod(m5292, CharSequence.class).invoke(view, evVar.f5216);
                                        break;
                                    case 5:
                                        cls.getMethod(m5292, Boolean.TYPE).invoke(view, Boolean.valueOf(evVar.f5218));
                                        break;
                                    case 6:
                                        cls.getMethod(m5292, cls3).invoke(view, Float.valueOf(evVar.f5215));
                                        break;
                                }
                            } catch (IllegalAccessException | InvocationTargetException unused3) {
                                vs1.m9758(" Custom Attribute \"", str3, "\" not found on ").append(cls.getName());
                            }
                        } catch (NoSuchMethodException unused4) {
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x00c6, code lost:
    
        if (java.lang.Math.abs(r10 - r7) > r9.f8242) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0096  */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m6481(float f, View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        CopyOnWriteArrayList copyOnWriteArrayList;
        boolean z6 = true;
        boolean z7 = false;
        if (this.f8233 != -1) {
            View view2 = this.f8234;
            if (view2 == null) {
                view2 = ((ViewGroup) view.getParent()).findViewById(this.f8233);
                this.f8234 = view2;
            }
            m6479(this.f8244, view2, this.f8249);
            m6479(this.f8245, view, this.f8249);
            boolean intersect = this.f8244.intersect(this.f8245);
            boolean z8 = this.f8235;
            if (intersect) {
                if (z8) {
                    this.f8235 = false;
                    z = true;
                } else {
                    z = false;
                }
                if (this.f8252) {
                    this.f8252 = false;
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.f8251 = true;
                this.f8248 = f;
                if (!z7 || z || z5) {
                    MotionLayout motionLayout = (MotionLayout) view.getParent();
                    rm1 rm1Var = motionLayout.f715;
                    copyOnWriteArrayList = motionLayout.f738;
                    if (copyOnWriteArrayList != null) {
                        Iterator it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            ((rm1) it.next()).getClass();
                        }
                    }
                }
                View findViewById = this.f8236 != -1 ? view : ((MotionLayout) view.getParent()).findViewById(this.f8236);
                if (z7) {
                    String str = this.f8237;
                    if (str != null) {
                        m6480(findViewById, str);
                    }
                    if (this.f8243 != -1) {
                        ((MotionLayout) view.getParent()).m2173(this.f8243, findViewById);
                    }
                }
                if (z5) {
                    String str2 = this.f8241;
                    if (str2 != null) {
                        m6480(findViewById, str2);
                    }
                    if (this.f8246 != -1) {
                        ((MotionLayout) view.getParent()).m2173(this.f8246, findViewById);
                    }
                }
                if (z) {
                    return;
                }
                String str3 = this.f8239;
                if (str3 != null) {
                    m6480(findViewById, str3);
                }
                if (this.f8247 != -1) {
                    ((MotionLayout) view.getParent()).m2173(this.f8247, findViewById);
                    return;
                }
                return;
            }
            if (z8) {
                z = false;
            } else {
                this.f8235 = true;
                z = true;
            }
            if (this.f8251) {
                this.f8251 = false;
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            boolean z9 = this.f8235;
            float f2 = this.f8250;
            if (z9) {
                if ((this.f8248 - f2) * (f - f2) < 0.0f) {
                    this.f8235 = false;
                    z = true;
                    z2 = this.f8251;
                    float f3 = this.f8250;
                    if (!z2) {
                        float f4 = f - f3;
                        if ((this.f8248 - f3) * f4 < 0.0f && f4 < 0.0f) {
                            this.f8251 = false;
                            z3 = true;
                            z4 = this.f8252;
                            float f5 = this.f8250;
                            if (z4) {
                                float f6 = f - f5;
                                if ((this.f8248 - f5) * f6 < 0.0f && f6 > 0.0f) {
                                    this.f8252 = false;
                                    z7 = z3;
                                    z5 = z6;
                                    this.f8248 = f;
                                    if (!z7) {
                                    }
                                    MotionLayout motionLayout2 = (MotionLayout) view.getParent();
                                    rm1 rm1Var2 = motionLayout2.f715;
                                    copyOnWriteArrayList = motionLayout2.f738;
                                    if (copyOnWriteArrayList != null) {
                                    }
                                    if (this.f8236 != -1) {
                                    }
                                    if (z7) {
                                    }
                                    if (z5) {
                                    }
                                    if (z) {
                                    }
                                }
                            }
                            z6 = false;
                            z7 = z3;
                            z5 = z6;
                            this.f8248 = f;
                            if (!z7) {
                            }
                            MotionLayout motionLayout22 = (MotionLayout) view.getParent();
                            rm1 rm1Var22 = motionLayout22.f715;
                            copyOnWriteArrayList = motionLayout22.f738;
                            if (copyOnWriteArrayList != null) {
                            }
                            if (this.f8236 != -1) {
                            }
                            if (z7) {
                            }
                            if (z5) {
                            }
                            if (z) {
                            }
                        }
                    } else if (Math.abs(f - f3) > this.f8242) {
                        this.f8251 = true;
                    }
                    z3 = false;
                    z4 = this.f8252;
                    float f52 = this.f8250;
                    if (z4) {
                    }
                    z6 = false;
                    z7 = z3;
                    z5 = z6;
                    this.f8248 = f;
                    if (!z7) {
                    }
                    MotionLayout motionLayout222 = (MotionLayout) view.getParent();
                    rm1 rm1Var222 = motionLayout222.f715;
                    copyOnWriteArrayList = motionLayout222.f738;
                    if (copyOnWriteArrayList != null) {
                    }
                    if (this.f8236 != -1) {
                    }
                    if (z7) {
                    }
                    if (z5) {
                    }
                    if (z) {
                    }
                }
            } else if (Math.abs(f - f2) > this.f8242) {
                this.f8235 = true;
            }
            z = false;
            z2 = this.f8251;
            float f32 = this.f8250;
            if (!z2) {
            }
            z3 = false;
            z4 = this.f8252;
            float f522 = this.f8250;
            if (z4) {
            }
            z6 = false;
            z7 = z3;
            z5 = z6;
            this.f8248 = f;
            if (!z7) {
            }
            MotionLayout motionLayout2222 = (MotionLayout) view.getParent();
            rm1 rm1Var2222 = motionLayout2222.f715;
            copyOnWriteArrayList = motionLayout2222.f738;
            if (copyOnWriteArrayList != null) {
            }
            if (this.f8236 != -1) {
            }
            if (z7) {
            }
            if (z5) {
            }
            if (z) {
            }
        }
        this.f8252 = true;
        z6 = false;
        z7 = z3;
        z5 = z6;
        this.f8248 = f;
        if (!z7) {
        }
        MotionLayout motionLayout22222 = (MotionLayout) view.getParent();
        rm1 rm1Var22222 = motionLayout22222.f715;
        copyOnWriteArrayList = motionLayout22222.f738;
        if (copyOnWriteArrayList != null) {
        }
        if (this.f8236 != -1) {
        }
        if (z7) {
        }
        if (z5) {
        }
        if (z) {
        }
    }

    @Override // i.w61
    /* renamed from: ۦۖۨ, reason: merged with bridge method [inline-methods] */
    public final w61 clone() {
        k71 k71Var = new k71();
        super.m9776(this);
        k71Var.f8239 = this.f8239;
        k71Var.f8236 = this.f8236;
        k71Var.f8237 = this.f8237;
        k71Var.f8241 = this.f8241;
        k71Var.f8240 = this.f8240;
        k71Var.f8233 = this.f8233;
        k71Var.f8234 = this.f8234;
        k71Var.f8242 = this.f8242;
        k71Var.f8235 = this.f8235;
        k71Var.f8251 = this.f8251;
        k71Var.f8252 = this.f8252;
        k71Var.f8250 = this.f8250;
        k71Var.f8248 = this.f8248;
        k71Var.f8249 = this.f8249;
        k71Var.f8244 = this.f8244;
        k71Var.f8245 = this.f8245;
        k71Var.f8238 = this.f8238;
        return k71Var;
    }

    @Override // i.w61
    /* renamed from: ۦۖ۫ */
    public final void mo3357(HashMap hashMap) {
        throw null;
    }
}

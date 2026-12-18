package i;

import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yq1 extends k43 {

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static final HashMap f16923;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public Object f16924;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public zy1 f16925;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public String f16926;

    static {
        HashMap hashMap = new HashMap();
        f16923 = hashMap;
        hashMap.put("alpha", qe3.f12280);
        hashMap.put("pivotX", qe3.f12278);
        hashMap.put("pivotY", qe3.f12279);
        hashMap.put("translationX", qe3.f12283);
        hashMap.put("translationY", qe3.f12284);
        hashMap.put("rotation", qe3.f12281);
        hashMap.put("rotationX", qe3.f12282);
        hashMap.put("rotationY", qe3.f12274);
        hashMap.put("scaleX", qe3.f12275);
        hashMap.put("scaleY", qe3.f12272);
        hashMap.put("scrollX", qe3.f12273);
        hashMap.put("scrollY", qe3.f12277);
        hashMap.put("x", qe3.f12276);
        hashMap.put("y", qe3.f12269);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i.yq1, i.k43] */
    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static yq1 m10174(Object obj, jz1... jz1VarArr) {
        ?? k43Var = new k43();
        k43Var.f16924 = obj;
        k43Var.m6468(jz1VarArr);
        return k43Var;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i.yq1, i.k43] */
    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static yq1 m10175(Object obj, String str, float... fArr) {
        ?? k43Var = new k43();
        k43Var.f16924 = obj;
        k43Var.m10177(str);
        k43Var.mo6466(fArr);
        return k43Var;
    }

    @Override // i.k43
    /* renamed from: clone */
    public final Object mo3349() {
        return (yq1) super.clone();
    }

    @Override // i.k43
    public final String toString() {
        String str = "ObjectAnimator@" + Integer.toHexString(hashCode()) + ", target " + this.f16924;
        if (this.O != null) {
            for (int i2 = 0; i2 < this.O.length; i2++) {
                StringBuilder m5294 = f30.m5294(str, "\n    ");
                m5294.append(this.O[i2].toString());
                str = m5294.toString();
            }
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [i.jz1, i.hz1] */
    @Override // i.k43
    /* renamed from: ۥۡ۬ۗ */
    public final void mo6466(float... fArr) {
        jz1[] jz1VarArr = this.O;
        if (jz1VarArr != null && jz1VarArr.length != 0) {
            super.mo6466(fArr);
            return;
        }
        zy1 zy1Var = this.f16925;
        if (zy1Var == null) {
            String str = this.f16926;
            HashMap hashMap = jz1.O;
            jz1 jz1Var = new jz1(str);
            jz1Var.mo5960(fArr);
            m6468(jz1Var);
            return;
        }
        HashMap hashMap2 = jz1.O;
        ?? jz1Var2 = new jz1(zy1Var);
        jz1Var2.mo5960(fArr);
        if (zy1Var instanceof ax1) {
            jz1Var2.f6938 = (ax1) jz1Var2.f8062;
        }
        m6468(jz1Var2);
    }

    @Override // i.k43
    /* renamed from: ۦۖۙ */
    public final void mo6470() {
        if (this.f8202) {
            return;
        }
        if (this.f16925 == null && b7.f3011 && (this.f16924 instanceof View)) {
            String str = this.f16926;
            HashMap hashMap = f16923;
            if (hashMap.containsKey(str)) {
                zy1 zy1Var = (zy1) hashMap.get(this.f16926);
                jz1[] jz1VarArr = this.O;
                if (jz1VarArr != null) {
                    jz1 jz1Var = jz1VarArr[0];
                    String str2 = jz1Var.f8061;
                    jz1Var.f8062 = zy1Var;
                    this.f8206.remove(str2);
                    this.f8206.put(this.f16926, jz1Var);
                }
                if (this.f16925 != null) {
                    this.f16926 = zy1Var.f17519;
                }
                this.f16925 = zy1Var;
                this.f8202 = false;
            }
        }
        int length = this.O.length;
        for (int i2 = 0; i2 < length; i2++) {
            jz1 jz1Var2 = this.O[i2];
            Object obj = this.f16924;
            zy1 zy1Var2 = jz1Var2.f8062;
            if (zy1Var2 != null) {
                try {
                    zy1Var2.mo3560(obj);
                    Iterator it = ((ArrayList) jz1Var2.f8059.f9456).iterator();
                    while (it.hasNext()) {
                        l71 l71Var = (l71) it.next();
                        if (!l71Var.f8853) {
                            Object mo3560 = jz1Var2.f8062.mo3560(obj);
                            if (mo3560.getClass() == Float.class) {
                                l71Var.f8852 = ((Float) mo3560).floatValue();
                                l71Var.f8853 = true;
                            }
                        }
                    }
                } catch (ClassCastException unused) {
                    String str3 = jz1Var2.f8062.f17519;
                    Objects.toString(obj);
                    jz1Var2.f8062 = null;
                }
            }
            Class<?> cls = obj.getClass();
            if (jz1Var2.f8064 == null) {
                jz1Var2.mo5961(cls);
            }
            Iterator it2 = ((ArrayList) jz1Var2.f8059.f9456).iterator();
            while (it2.hasNext()) {
                l71 l71Var2 = (l71) it2.next();
                if (!l71Var2.f8853) {
                    Method method = jz1Var2.f8063;
                    if (method == null) {
                        method = jz1Var2.m6385(cls, jz1.f8055, "get", null);
                        jz1Var2.f8063 = method;
                    }
                    try {
                        Object invoke = method.invoke(obj, null);
                        if (invoke != null && invoke.getClass() == Float.class) {
                            l71Var2.f8852 = ((Float) invoke).floatValue();
                            l71Var2.f8853 = true;
                        }
                    } catch (IllegalAccessException | InvocationTargetException e) {
                        e.toString();
                    }
                }
            }
        }
        super.mo6470();
    }

    @Override // i.k43
    /* renamed from: ۦۖۛ */
    public final k43 clone() {
        return (yq1) super.clone();
    }

    @Override // i.k43
    /* renamed from: ۦۖۜ */
    public final k43 mo3345(long j) {
        super.mo3345(j);
        return this;
    }

    @Override // i.k43
    /* renamed from: ۦۖۥ */
    public final void mo6476(float f) {
        super.mo6476(f);
        int length = this.O.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.O[i2].mo5959(this.f16924);
        }
    }

    @Override // i.k43, i.a7
    /* renamed from: ۦۖۦ */
    public final a7 mo3345(long j) {
        super.mo3345(j);
        return this;
    }

    @Override // i.k43, i.a7
    /* renamed from: ۦۖۧ */
    public final void mo3346() {
        m6477(false);
    }

    @Override // i.k43, i.a7
    /* renamed from: ۦۖ۬ */
    public final a7 clone() {
        return (yq1) super.clone();
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final void m10176(long j) {
        super.mo3345(j);
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final void m10177(String str) {
        jz1[] jz1VarArr = this.O;
        if (jz1VarArr != null) {
            jz1 jz1Var = jz1VarArr[0];
            String str2 = jz1Var.f8061;
            jz1Var.f8061 = str;
            this.f8206.remove(str2);
            this.f8206.put(str, jz1Var);
        }
        this.f16926 = str;
        this.f8202 = false;
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final void m10178(View view) {
        Object obj = this.f16924;
        if (obj != view) {
            this.f16924 = view;
            if (obj == null || obj.getClass() != view.getClass()) {
                this.f8202 = false;
            }
        }
    }
}

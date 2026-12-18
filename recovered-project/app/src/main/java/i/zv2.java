package i;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import androidx.collection.LruCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class zv2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final LruCache f17498;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final bd3 f17499;

    static {
        Trace.beginSection(ji.m6280("TypefaceCompat static init"));
        f17499 = new bd3();
        f17498 = new LruCache(16);
        Trace.endSection();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static String m10431(Resources resources, int i2, String str, int i3, int i4) {
        return resources.getResourcePackageName(i2) + '-' + str + '-' + i3 + '-' + i2 + '-' + i4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
    
        if (r3.equals(r5) == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface m10432(Context context, tn0 tn0Var, Resources resources, int i2, String str, int i3, int i4, s52 s52Var, boolean z) {
        Typeface typeface;
        ArrayList arrayList;
        Typeface typeface2 = null;
        int i5 = -3;
        if (tn0Var instanceof wn0) {
            wn0 wn0Var = (wn0) tn0Var;
            String str2 = wn0Var.f15845;
            boolean z2 = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (str2 != null && !str2.isEmpty()) {
                typeface = Typeface.create(str2, 0);
                Typeface create = Typeface.create(Typeface.DEFAULT, 0);
                if (typeface != null) {
                }
            }
            typeface = null;
            if (typeface != null) {
                if (s52Var != null) {
                    s52Var.callbackSuccessAsync(typeface, null);
                }
                return typeface;
            }
            int i6 = 1;
            Object[] objArr4 = !z ? s52Var != null : wn0Var.f15846 != 0;
            int i7 = z ? wn0Var.f15849 : -1;
            Handler handler = s52.getHandler(null);
            ed1 ed1Var = new ed1(28, z2);
            ed1Var.f4996 = s52Var;
            mn0 mn0Var = wn0Var.f15847;
            mn0 mn0Var2 = wn0Var.f15848;
            if (mn0Var != null) {
                Object[] objArr5 = {mn0Var2, mn0Var};
                arrayList = new ArrayList(2);
                for (int i8 = 0; i8 < 2; i8++) {
                    Object obj = objArr5[i8];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
            } else {
                arrayList = new ArrayList(1);
                Object obj2 = new Object[]{mn0Var2}[0];
                Objects.requireNonNull(obj2);
                arrayList.add(obj2);
            }
            List unmodifiableList = Collections.unmodifiableList(arrayList);
            mh mhVar = new mh(handler);
            yy yyVar = new yy(ed1Var, mhVar, objArr3 == true ? 1 : 0);
            int i9 = 4;
            if (objArr4 != true) {
                String m9183 = sn0.m9183(i4, unmodifiableList);
                Typeface typeface3 = (Typeface) sn0.f13549.get(m9183);
                if (typeface3 != null) {
                    mhVar.execute(new xq0(i9, ed1Var, typeface3));
                    typeface2 = typeface3;
                } else {
                    qn0 qn0Var = new qn0(yyVar, objArr == true ? 1 : 0);
                    synchronized (sn0.f13550) {
                        df2 df2Var = sn0.f13547;
                        ArrayList arrayList2 = (ArrayList) df2Var.get(m9183);
                        if (arrayList2 != null) {
                            arrayList2.add(qn0Var);
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(qn0Var);
                            df2Var.put(m9183, arrayList3);
                            pn0 pn0Var = new pn0(m9183, context, unmodifiableList, i4, 1);
                            ThreadPoolExecutor threadPoolExecutor = sn0.f13548;
                            qn0 qn0Var2 = new qn0(m9183, i6);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            db0 db0Var = new db0();
                            db0Var.f4315 = pn0Var;
                            db0Var.f4317 = qn0Var2;
                            db0Var.f4316 = handler2;
                            threadPoolExecutor.execute(db0Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    jk.m6316("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                mn0 mn0Var3 = (mn0) unmodifiableList.get(0);
                df2 df2Var2 = sn0.f13547;
                ArrayList arrayList4 = new ArrayList(1);
                Object obj3 = new Object[]{mn0Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList4.add(obj3);
                String m91832 = sn0.m9183(i4, Collections.unmodifiableList(arrayList4));
                Typeface typeface4 = (Typeface) sn0.f13549.get(m91832);
                if (typeface4 != null) {
                    mhVar.execute(new xq0(i9, ed1Var, typeface4));
                    typeface2 = typeface4;
                } else if (i7 == -1) {
                    Object[] objArr6 = {mn0Var3};
                    ArrayList arrayList5 = new ArrayList(1);
                    Object obj4 = objArr6[0];
                    Objects.requireNonNull(obj4);
                    arrayList5.add(obj4);
                    rn0 m9182 = sn0.m9182(m91832, context, Collections.unmodifiableList(arrayList5), i4);
                    yyVar.m10261(m9182);
                    typeface2 = m9182.f12971;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    rn0 rn0Var = (rn0) sn0.f13548.submit(new pn0(m91832, context, mn0Var3, i4, 0)).get(i7, TimeUnit.MILLISECONDS);
                                    yyVar.m10261(rn0Var);
                                    typeface2 = rn0Var.f12971;
                                } catch (TimeoutException unused) {
                                    throw new InterruptedException("timeout");
                                }
                            } catch (InterruptedException e) {
                                throw e;
                            }
                        } catch (ExecutionException e2) {
                            throw new RuntimeException(e2);
                        }
                    } catch (InterruptedException unused2) {
                        ((mh) yyVar.f17018).execute(new jn(i5, objArr2 == true ? 1 : 0, (ed1) yyVar.f17017));
                    }
                }
            }
        } else {
            Typeface mo3556 = f17499.mo3556(context, (un0) tn0Var, resources, i4);
            if (s52Var != null) {
                if (mo3556 != null) {
                    s52Var.callbackSuccessAsync(mo3556, null);
                } else {
                    s52Var.callbackFailAsync(-3, null);
                }
            }
            typeface2 = mo3556;
        }
        if (typeface2 != null) {
            f17498.put(m10431(resources, i2, str, i3, i4), typeface2);
        }
        return typeface2;
    }
}

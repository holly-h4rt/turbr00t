package i;

import android.view.View;
import com.dropbox.core.json.JsonReadException;
import i.ab2;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.TreeMap;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class mw implements ar1, xw0, li1, ki1, hi1 {

    /* renamed from: ۦۖۘ */
    public final /* synthetic */ int f9861;

    public /* synthetic */ mw(int i2) {
        this.f9861 = i2;
    }

    /* renamed from: ۦۖ۠ */
    public static /* synthetic */ void m7325(Object obj, String str, Object obj2) {
        throw new IllegalStateException(str + obj + obj2);
    }

    /* renamed from: ۦۖۡ */
    public static /* synthetic */ void m7326(String str) {
        throw new Exception(str);
    }

    /* renamed from: ۦۖۤ */
    public static /* synthetic */ void m7327(Object obj, String str) {
        throw new AssertionError(ab2.AnonymousClass0.m(str, obj));
    }

    /* renamed from: ۦۖۥ */
    public static /* synthetic */ void m7328(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    /* renamed from: ۦۖۦ */
    public static /* synthetic */ void m7329(String str, z51 z51Var) {
        throw new JsonReadException(str, z51Var);
    }

    /* renamed from: ۦۖۧ */
    public static /* synthetic */ void m7330(String str, Object obj, Object obj2, Object obj3) {
        throw new KotlinReflectionInternalError(str + obj + obj2 + obj3 + ')');
    }

    /* renamed from: ۦۖۨ */
    public static /* synthetic */ void m7331(Object obj, String str) {
        throw new KotlinReflectionInternalError(ab2.AnonymousClass0.m(str, obj));
    }

    /* renamed from: ۦۖ۫ */
    public static /* synthetic */ void m7332() {
        throw new ClassCastException();
    }

    @Override // i.xw0
    public boolean isCancelled() {
        ir0 ir0Var = fy.f5802;
        return false;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        if (this.f9861 != 7) {
            mi1Var.dismiss();
        } else {
            mi1Var.dismiss();
        }
    }

    @Override // i.hi1
    public void onInput(mi1 mi1Var, CharSequence charSequence) {
        Set set = idm.internet.download.manager.a.f18045;
    }

    @Override // i.ar1
    /* renamed from: ۦۖۢ */
    public Object mo3545() {
        return this.f9861 != 0 ? new TreeMap() : new LinkedHashMap();
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        if (this.f9861 != 17) {
            Set set = idm.internet.download.manager.a.f18045;
            return true;
        }
        Set set2 = idm.internet.download.manager.a.f18045;
        return false;
    }
}

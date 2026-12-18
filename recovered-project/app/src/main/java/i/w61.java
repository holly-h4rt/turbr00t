package i;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class w61 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public HashMap f15582;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f15584 = -1;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f15583 = -1;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public String f15585 = null;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static float m9775(Number number) {
        return number instanceof Float ? ((Float) number).floatValue() : Float.parseFloat(number.toString());
    }

    /* renamed from: ۦۖ۠ */
    public abstract void mo3353(Context context, AttributeSet attributeSet);

    /* renamed from: ۦۖۡ */
    public void mo6072(HashMap hashMap) {
    }

    /* renamed from: ۦۖۢ */
    public abstract void mo3354(HashSet hashSet);

    /* renamed from: ۦۖۨ */
    public abstract w61 mo3356();

    /* renamed from: ۦۖ۫ */
    public abstract void mo3357(HashMap hashMap);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public w61 m9776(w61 w61Var) {
        this.f15584 = w61Var.f15584;
        this.f15583 = w61Var.f15583;
        this.f15585 = w61Var.f15585;
        this.f15582 = w61Var.f15582;
        return this;
    }
}

package i;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hb3 extends WindowInsetsAnimation$Callback {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final HashMap f6564;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public List f6565;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final cb3 f6566;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public ArrayList f6567;

    public hb3(cb3 cb3Var) {
        super(cb3Var.getDispatchMode());
        this.f6564 = new HashMap();
        this.f6566 = cb3Var;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.f6566.onEnd(m5793(windowInsetsAnimation));
        this.f6564.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.f6566.onPrepare(m5793(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f6567;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f6567 = arrayList2;
            this.f6565 = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) list.get(size);
            kb3 m5793 = m5793(windowInsetsAnimation);
            m5793.f8329.mo6101(windowInsetsAnimation.getFraction());
            this.f6567.add(m5793);
        }
        return this.f6566.onProgress(ac3.m3442(null, windowInsets), this.f6565).m3445();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        bb3 onStart = this.f6566.onStart(m5793(windowInsetsAnimation), new bb3(bounds));
        onStart.getClass();
        gb3.m5521();
        return gb3.m5520(onStart.f3119.m6190(), onStart.f3118.m6190());
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final kb3 m5793(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.f6564;
        kb3 kb3Var = (kb3) hashMap.get(windowInsetsAnimation);
        if (kb3Var == null) {
            kb3Var = new kb3(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                kb3Var.f8329 = new ib3(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, kb3Var);
        }
        return kb3Var;
    }
}

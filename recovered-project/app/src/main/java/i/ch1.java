package i;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ch1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f3719;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f3720;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Object f3721;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f3722;

    public ch1() {
        if (fc2.f5521 == null) {
            fc2.f5521 = new fc2(14);
        }
    }

    public boolean hasNext() {
        return this.f3719 < ((dh1) this.f3721).f4458;
    }

    public void remove() {
        dh1 dh1Var = (dh1) this.f3721;
        m3970();
        if (this.f3720 == -1) {
            jk.m6318("Call next() before removing element from the iterator.");
            return;
        }
        dh1Var.m4845();
        dh1Var.m4835(this.f3720);
        this.f3720 = -1;
        this.f3722 = dh1Var.f4468;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public void m3966() {
        while (true) {
            int i2 = this.f3719;
            dh1 dh1Var = (dh1) this.f3721;
            if (i2 >= dh1Var.f4458 || dh1Var.f4463[i2] >= 0) {
                return;
            } else {
                this.f3719 = i2 + 1;
            }
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public void m3967(View view, Object obj) {
        Object tag;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = this.f3720;
        if (i2 >= i3) {
            mo3968(view, obj);
            return;
        }
        if (i2 >= i3) {
            tag = mo3972(view);
        } else {
            tag = view.getTag(this.f3719);
            if (!((Class) this.f3721).isInstance(tag)) {
                tag = null;
            }
        }
        if (mo3969(tag, obj)) {
            View.AccessibilityDelegate m6033 = i63.m6033(view);
            y0 y0Var = m6033 != null ? m6033 instanceof x0 ? ((x0) m6033).f15965 : new y0(m6033) : null;
            if (y0Var == null) {
                y0Var = new y0();
            }
            i63.m6030(view, y0Var);
            view.setTag(this.f3719, obj);
            i63.m6034(this.f3722, view);
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public abstract void mo3968(View view, Object obj);

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public abstract boolean mo3969(Object obj, Object obj2);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void m3970() {
        if (((dh1) this.f3721).f4468 != this.f3722) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int m3971(int i2) {
        if (i2 < this.f3722) {
            return ((ByteBuffer) this.f3721).getShort(this.f3720 + i2);
        }
        return 0;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public abstract Object mo3972(View view);
}

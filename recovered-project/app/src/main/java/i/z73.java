package i;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z73 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f17175;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public f83 f17177;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Interpolator f17180;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public long f17178 = -1;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final y73 f17176 = new y73(this);

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList f17179 = new ArrayList();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m10333() {
        if (this.f17175) {
            return;
        }
        Iterator it = this.f17179.iterator();
        while (it.hasNext()) {
            x73 x73Var = (x73) it.next();
            long j = this.f17178;
            if (j >= 0) {
                x73Var.m9902(j);
            }
            Interpolator interpolator = this.f17180;
            if (interpolator != null) {
                x73Var.m9897(interpolator);
            }
            if (this.f17177 != null) {
                x73Var.m9895(this.f17176);
            }
            x73Var.m9896();
        }
        this.f17175 = true;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10334() {
        if (this.f17175) {
            Iterator it = this.f17179.iterator();
            while (it.hasNext()) {
                ((x73) it.next()).m9900();
            }
            this.f17175 = false;
        }
    }
}

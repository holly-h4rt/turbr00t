package i;

import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ax1 extends zy1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ int f2892;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ax1(String str, int i2) {
        super(str);
        this.f2892 = i2;
    }

    @Override // i.zy1
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void mo3559(Object obj, Object obj2) {
        m3561(obj, ((Float) obj2).floatValue());
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0004. Please report as an issue. */
    @Override // i.zy1
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object mo3560(Object obj) {
        float f;
        float left;
        float f2;
        float f3;
        View view = (View) obj;
        switch (this.f2892) {
            case 0:
                f = b7.m3677(view).f3019;
                return Float.valueOf(f);
            case 1:
                b7 m3677 = b7.m3677(view);
                View view2 = (View) m3677.f3015.get();
                if (view2 != null) {
                    left = view2.getLeft();
                    f2 = m3677.f3020;
                    f3 = left + f2;
                    return Float.valueOf(f3);
                }
                f3 = 0.0f;
                return Float.valueOf(f3);
            case 2:
                b7 m36772 = b7.m3677(view);
                View view3 = (View) m36772.f3015.get();
                if (view3 != null) {
                    left = view3.getTop();
                    f2 = m36772.f3023;
                    f3 = left + f2;
                    return Float.valueOf(f3);
                }
                f3 = 0.0f;
                return Float.valueOf(f3);
            case 3:
                f = b7.m3677(view).f3017;
                return Float.valueOf(f);
            case 4:
                f = b7.m3677(view).f3012;
                return Float.valueOf(f);
            case 5:
                f = b7.m3677(view).f3013;
                return Float.valueOf(f);
            case 6:
                f = b7.m3677(view).f3020;
                return Float.valueOf(f);
            case 7:
                f = b7.m3677(view).f3023;
                return Float.valueOf(f);
            case 8:
                f = b7.m3677(view).f3026;
                return Float.valueOf(f);
            case 9:
                f = b7.m3677(view).f3014;
                return Float.valueOf(f);
            case 10:
                f = b7.m3677(view).f3025;
                return Float.valueOf(f);
            default:
                f = b7.m3677(view).f3021;
                return Float.valueOf(f);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0005. Please report as an issue. */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m3561(Object obj, float f) {
        b7 m3677;
        b7 m36772;
        b7 m36773;
        View view = (View) obj;
        switch (this.f2892) {
            case 0:
                m3677 = b7.m3677(view);
                if (m3677.f3019 != f) {
                    m3677.m3684();
                    m3677.f3019 = f;
                    m3677.m3682();
                    return;
                }
                return;
            case 1:
                m36772 = b7.m3677(view);
                if (((View) m36772.f3015.get()) != null) {
                    f -= r2.getLeft();
                    m36772.m3678(f);
                    return;
                }
                return;
            case 2:
                m36773 = b7.m3677(view);
                if (((View) m36773.f3015.get()) != null) {
                    f -= r2.getTop();
                    m36773.m3679(f);
                    return;
                }
                return;
            case 3:
                b7.m3677(view).m3680(f);
                return;
            case 4:
                m3677 = b7.m3677(view);
                if (m3677.f3018 && m3677.f3012 == f) {
                    return;
                }
                m3677.m3684();
                m3677.f3018 = true;
                m3677.f3012 = f;
                m3677.m3682();
                return;
            case 5:
                m3677 = b7.m3677(view);
                if (m3677.f3018 && m3677.f3013 == f) {
                    return;
                }
                m3677.m3684();
                m3677.f3018 = true;
                m3677.f3013 = f;
                m3677.m3682();
                return;
            case 6:
                m36772 = b7.m3677(view);
                m36772.m3678(f);
                return;
            case 7:
                m36773 = b7.m3677(view);
                m36773.m3679(f);
                return;
            case 8:
                m3677 = b7.m3677(view);
                if (m3677.f3026 != f) {
                    m3677.m3684();
                    m3677.f3026 = f;
                    m3677.m3682();
                    return;
                }
                return;
            case 9:
                m3677 = b7.m3677(view);
                if (m3677.f3014 != f) {
                    m3677.m3684();
                    m3677.f3014 = f;
                    m3677.m3682();
                    return;
                }
                return;
            case 10:
                m3677 = b7.m3677(view);
                if (m3677.f3025 != f) {
                    m3677.m3684();
                    m3677.f3025 = f;
                    m3677.m3682();
                    return;
                }
                return;
            default:
                m3677 = b7.m3677(view);
                if (m3677.f3021 != f) {
                    m3677.m3684();
                    m3677.f3021 = f;
                    m3677.m3682();
                    return;
                }
                return;
        }
    }
}

package i;

import android.text.TextUtils;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v53 extends ch1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ int f15022;

    public v53(int i2, Class cls, int i3, int i4, int i5) {
        this.f15022 = i5;
        this.f3719 = i2;
        this.f3721 = cls;
        this.f3722 = i3;
        this.f3720 = i4;
    }

    @Override // i.ch1
    /* renamed from: ۦۖۢ */
    public final void mo3968(View view, Object obj) {
        int i2 = this.f15022;
        if (i2 == 0) {
            d63.m4760(view, ((Boolean) obj).booleanValue());
            return;
        }
        if (i2 == 1) {
            d63.m4759(view, (CharSequence) obj);
        } else if (i2 != 2) {
            d63.m4761(view, ((Boolean) obj).booleanValue());
        } else {
            f63.m5320(view, (CharSequence) obj);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
    
        if ((r4 != null && r4.booleanValue()) == (r5 != null && r5.booleanValue())) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004c, code lost:
    
        if ((r4 != null && r4.booleanValue()) == (r5 != null && r5.booleanValue())) goto L33;
     */
    @Override // i.ch1
    /* renamed from: ۦۖۦ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo3969(Object obj, Object obj2) {
        int i2 = this.f15022;
        boolean z = false;
        if (i2 == 0) {
            Boolean bool = (Boolean) obj;
            Boolean bool2 = (Boolean) obj2;
        } else {
            if (i2 == 1 || i2 == 2) {
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            }
            Boolean bool3 = (Boolean) obj;
            Boolean bool4 = (Boolean) obj2;
        }
        return !z;
    }

    @Override // i.ch1
    /* renamed from: ۦۖ۬ */
    public final Object mo3972(View view) {
        boolean m4764;
        int i2 = this.f15022;
        if (i2 == 0) {
            m4764 = d63.m4764(view);
        } else {
            if (i2 == 1) {
                return d63.m4763(view);
            }
            if (i2 == 2) {
                return f63.m5321(view);
            }
            m4764 = d63.m4762(view);
        }
        return Boolean.valueOf(m4764);
    }
}

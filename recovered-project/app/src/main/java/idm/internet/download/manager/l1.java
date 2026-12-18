package idm.internet.download.manager;

import android.widget.TextView;
import i.c12;
import i.d43;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l1 implements c12 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ TextView f18211;

    public l1(TextView textView) {
        this.f18211 = textView;
    }

    @Override // i.c12
    /* renamed from: ۦۖۢ */
    public final void mo3894() {
        TextView textView = this.f18211;
        textView.setText("");
        textView.setTag(-1);
    }

    @Override // i.c12
    /* renamed from: ۦۖ۫ */
    public final void mo3895(int i2, int i3) {
        int i4 = (i2 * 60) + i3;
        String m4261 = d43.m4261(i4);
        TextView textView = this.f18211;
        textView.setText(m4261);
        textView.setTag(Integer.valueOf(i4));
    }
}

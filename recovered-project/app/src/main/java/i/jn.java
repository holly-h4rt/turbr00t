package i;

import androidx.recyclerview.widget.RecyclerView;
import com.jaredrummler.android.colorpicker.ColorPanelView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jn implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7923;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f7924;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Object f7925;

    public /* synthetic */ jn(int i2, int i3, Object obj) {
        this.f7923 = i3;
        this.f7925 = obj;
        this.f7924 = i2;
    }

    public jn(int i2, t73 t73Var) {
        this.f7923 = 2;
        this.f7924 = i2;
        this.f7925 = t73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f7923;
        int i3 = this.f7924;
        Object obj = this.f7925;
        if (i2 != 0) {
            if (i2 != 1) {
                ((RecyclerView) obj).smoothScrollToPosition(i3);
                return;
            } else {
                ((ColorPanelView) obj).setColor(i3);
                return;
            }
        }
        s52 s52Var = (s52) ((ed1) obj).f4996;
        if (s52Var != null) {
            s52Var.onFontRetrievalFailed(i3);
        }
    }
}

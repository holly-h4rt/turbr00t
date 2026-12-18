package i;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class vo0 implements i81 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ String f15383;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ hp0 f15384;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ FragmentManager f15385;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ e81 f15386;

    public vo0(FragmentManager fragmentManager, String str, hp0 hp0Var, e81 e81Var) {
        this.f15385 = fragmentManager;
        this.f15383 = str;
        this.f15384 = hp0Var;
        this.f15386 = e81Var;
    }

    @Override // i.i81
    public final void onStateChanged(k81 k81Var, c81 c81Var) {
        Map map;
        Map map2;
        c81 c81Var2 = c81.ON_START;
        FragmentManager fragmentManager = this.f15385;
        String str = this.f15383;
        if (c81Var == c81Var2) {
            map2 = fragmentManager.mResults;
            Bundle bundle = (Bundle) map2.get(str);
            if (bundle != null) {
                ((ap0) this.f15384).m3542(bundle, str);
                fragmentManager.clearFragmentResult(str);
            }
        }
        if (c81Var == c81.ON_DESTROY) {
            this.f15386.mo5098(this);
            map = fragmentManager.mResultListeners;
            map.remove(str);
        }
    }
}

package i;

import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class po0 extends mo0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final FragmentActivity f11766;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final FragmentActivity f11767;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final dp0 f11768;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Handler f11769;

    /* JADX WARN: Type inference failed for: r1v0, types: [i.dp0, androidx.fragment.app.FragmentManager] */
    public po0(FragmentActivity fragmentActivity) {
        Handler handler = new Handler();
        this.f11768 = new FragmentManager();
        this.f11766 = fragmentActivity;
        this.f11767 = fragmentActivity;
        this.f11769 = handler;
    }
}

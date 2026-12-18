package i;

import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bf0 implements a20 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ e81 f3243;

    public bf0(EmojiCompatInitializer emojiCompatInitializer, e81 e81Var) {
        this.f3243 = e81Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.lang.Runnable] */
    @Override // i.a20
    /* renamed from: ۦۖۢ */
    public final void mo3317(k81 k81Var) {
        bu.m3831(Looper.getMainLooper()).postDelayed(new Object(), 500L);
        this.f3243.mo5098(this);
    }
}

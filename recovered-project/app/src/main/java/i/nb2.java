package i;

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nb2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f10185;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public Bundle f10186;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f10188;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ga f10190;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ob2 f10191;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final fc2 f10192 = new fc2(1);

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final LinkedHashMap f10187 = new LinkedHashMap();

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f10189 = true;

    public nb2(ob2 ob2Var, ga gaVar) {
        this.f10191 = ob2Var;
        this.f10190 = gaVar;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m7526() {
        String str;
        ob2 ob2Var = this.f10191;
        if (((n81) ob2Var.getLifecycle()).f10101 != d81.f4274) {
            str = "Restarter must be created only during owner's initialization stage";
        } else {
            if (!this.f10185) {
                this.f10190.invoke();
                ob2Var.getLifecycle().mo5099(new ft(this, 2));
                this.f10185 = true;
                return;
            }
            str = "SavedStateRegistry was already attached.";
        }
        jk.m6318(str);
    }
}

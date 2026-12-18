package i;

import idm.internet.download.manager.userscript.UserScriptLog;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class g03 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5868;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ k13 f5869;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ UserScriptLog f5870;

    public /* synthetic */ g03(k13 k13Var, UserScriptLog userScriptLog, int i2) {
        this.f5868 = i2;
        this.f5869 = k13Var;
        this.f5870 = userScriptLog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f5868;
        UserScriptLog userScriptLog = this.f5870;
        k13 k13Var = this.f5869;
        if (i2 != 0) {
            int i3 = UserScriptLogActivity.f18282;
            k13Var.getWritableDatabase().delete("userscript_logs", "id=?", new String[]{String.valueOf(userScriptLog.getId())});
        } else {
            int i4 = UserScriptLogActivity.f18282;
            k13Var.getWritableDatabase().delete("userscript_logs", "id=?", new String[]{String.valueOf(userScriptLog.getId())});
        }
    }
}

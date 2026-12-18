package i;

import acr.browser.lightning.database.HistoryDatabase;
import acr.browser.lightning.view.ElementHitPoint;
import acr.browser.lightning.view.JSInterface;
import android.content.Context;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class he implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f6595;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f6596;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f6597;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6598 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ String f6599;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f6600;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f6601;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ Object f6602;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f6603;

    public /* synthetic */ he(JSInterface jSInterface, String str, boolean z, ElementHitPoint elementHitPoint, String str2, String str3, String str4, String str5) {
        this.f6600 = jSInterface;
        this.f6599 = str;
        this.f6601 = z;
        this.f6595 = elementHitPoint;
        this.f6596 = str2;
        this.f6597 = str3;
        this.f6602 = str4;
        this.f6603 = str5;
    }

    public /* synthetic */ he(lx0 lx0Var, mi1 mi1Var, mi1 mi1Var2, BackupRestoreActivity backupRestoreActivity, Runnable runnable, String str, List list, boolean z) {
        this.f6600 = backupRestoreActivity;
        this.f6595 = lx0Var;
        this.f6596 = list;
        this.f6599 = str;
        this.f6597 = mi1Var;
        this.f6602 = mi1Var2;
        this.f6601 = z;
        this.f6603 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        we weVar;
        int i2 = this.f6598;
        Object obj = this.f6603;
        Object obj2 = this.f6602;
        Object obj3 = this.f6597;
        Object obj4 = this.f6596;
        Object obj5 = this.f6595;
        Object obj6 = this.f6600;
        if (i2 != 0) {
            ((JSInterface) obj6).lambda$recordAnchorOrImageHit$10(this.f6599, this.f6601, (ElementHitPoint) obj5, (String) obj4, (String) obj3, (String) obj2, (String) obj);
            return;
        }
        BackupRestoreActivity backupRestoreActivity = (BackupRestoreActivity) obj6;
        lx0 lx0Var = (lx0) obj5;
        List list = (List) obj4;
        yy yyVar = backupRestoreActivity.f18126;
        String str = this.f6599;
        we weVar2 = new we(lx0Var, (mi1) obj3, (mi1) obj2, backupRestoreActivity, (Runnable) obj, str, list, this.f6601);
        yyVar.getClass();
        try {
            weVar = weVar2;
            try {
                weVar.m3506(sd.m9147((Context) yyVar.f17017, (HistoryDatabase) yyVar.f17018, lx0Var, list, weVar2, str));
            } catch (Throwable th) {
                th = th;
                weVar.m3504(th.getMessage());
            }
        } catch (Throwable th2) {
            th = th2;
            weVar = weVar2;
        }
    }
}

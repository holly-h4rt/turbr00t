package i;

import acr.browser.lightning.activity.PasswordManagerActivity;
import acr.browser.lightning.database.passwords.PasswordDatabase;
import acr.browser.lightning.database.passwords.PasswordEntry;
import com.dropbox.core.util.IOUtil;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class oc0 implements IOUtil.ProgressListener, nz0, li1, SynchronizationGuard.CriticalSection {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10651;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ long f10652;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f10653;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f10654;

    public /* synthetic */ oc0(long j, String str, PasswordEntry passwordEntry) {
        this.f10651 = 2;
        this.f10652 = j;
        this.f10654 = str;
        this.f10653 = passwordEntry;
    }

    public /* synthetic */ oc0(PasswordManagerActivity passwordManagerActivity, long j, String str) {
        this.f10651 = 3;
        this.f10654 = passwordManagerActivity;
        this.f10652 = j;
        this.f10653 = str;
    }

    public /* synthetic */ oc0(Object obj, Object obj2, long j, int i2) {
        this.f10651 = i2;
        this.f10654 = obj;
        this.f10653 = obj2;
        this.f10652 = j;
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        Object lambda$logAndUpdateState$8;
        lambda$logAndUpdateState$8 = ((Uploader) this.f10654).lambda$logAndUpdateState$8((TransportContext) this.f10653, this.f10652);
        return lambda$logAndUpdateState$8;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f10651;
        Object obj = this.f10653;
        Object obj2 = this.f10654;
        if (i2 != 3) {
            ((PasswordManagerActivity) obj2).lambda$confirmDeletePasswords$37((ArrayList) obj, this.f10652, mi1Var, m30Var);
        } else {
            ((PasswordManagerActivity) obj2).lambda$showPasswordDetailsDialog$52(this.f10652, (String) obj, mi1Var, m30Var);
        }
    }

    @Override // com.dropbox.core.util.IOUtil.ProgressListener
    public void onProgress(long j) {
        ue ueVar = (ue) this.f10654;
        je jeVar = (je) this.f10653;
        ueVar.m3507();
        jeVar.m6244(j, this.f10652);
        ueVar.m3507();
    }

    @Override // i.nz0
    /* renamed from: ۦۖ۠ */
    public Object mo6371(PasswordDatabase passwordDatabase) {
        return Long.valueOf(passwordDatabase.promoteGeneratedPasswordRecovery(this.f10652, (String) this.f10654, (PasswordEntry) this.f10653));
    }
}

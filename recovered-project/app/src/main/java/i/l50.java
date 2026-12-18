package i;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.view.View;
import android.view.autofill.AutofillManager;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import i.ab2;
import idm.internet.download.manager.DomainPartLimitActivity;
import idm.internet.download.manager.IDMSettingsActivity;
import java.io.FileNotFoundException;
import java.util.Collections;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class l50 implements ki1, li1, hi1, ge0, ra0, tr1, xw0, j62, Continuation, LibraryVersionComponent.VersionExtractor {

    /* renamed from: ۦۖۘ */
    public final /* synthetic */ int f8806;

    public /* synthetic */ l50(int i2) {
        this.f8806 = i2;
    }

    /* renamed from: ۦۖ۠ */
    public static /* bridge */ /* synthetic */ Class m6671() {
        return AutofillManager.class;
    }

    /* renamed from: ۦۖۡ */
    public static /* synthetic */ void m6672(int i2, Object obj, Object obj2, Object obj3, String str) {
        throw new IllegalStateException(str + obj + obj2 + i2 + obj3);
    }

    /* renamed from: ۦۖۤ */
    public static /* synthetic */ void m6673(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    /* renamed from: ۦۖۥ */
    public static /* synthetic */ void m6674(Object obj, String str) {
        throw new FileNotFoundException(ab2.AnonymousClass0.m(str, obj));
    }

    /* renamed from: ۦۖۦ */
    public static /* synthetic */ void m6675(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    /* renamed from: ۦۖۧ */
    public static /* synthetic */ void m6676(Object obj, String str, Object obj2) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    /* renamed from: ۦۖ۫ */
    public static /* bridge */ /* synthetic */ AutofillManager m6677(Object obj) {
        return (AutofillManager) obj;
    }

    @Override // com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor
    public String extract(Object obj) {
        String lambda$getComponents$0;
        lambda$getComponents$0 = FirebaseCommonRegistrar.lambda$getComponents$0((Context) obj);
        return lambda$getComponents$0;
    }

    @Override // i.xw0
    public boolean isCancelled() {
        if (this.f8806 == 21) {
            return Thread.currentThread().isInterrupted();
        }
        String[] strArr = mg0.f9606;
        return false;
    }

    @Override // i.tr1
    public ac3 onApplyWindowInsets(View view, ac3 ac3Var) {
        int i2 = DrawerLayout.LOCK_MODE_LOCKED_CLOSED;
        DrawerLayout drawerLayout = (DrawerLayout) view;
        xb3 xb3Var = ac3Var.f2670;
        drawerLayout.setChildInsets(ac3Var, xb3Var.mo8812().f7523 > 0);
        return xb3Var.mo9125();
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f8806;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            if (i2 == 4) {
                mi1Var.dismiss();
                int i3 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                return;
            }
            int i4 = DomainPartLimitActivity.f17619;
        }
        mi1Var.dismiss();
    }

    @Override // i.hi1
    public void onInput(mi1 mi1Var, CharSequence charSequence) {
    }

    @Override // i.ge0
    /* renamed from: run */
    public void mo7149run() {
        int i2 = DomainPartLimitActivity.f17619;
        SQLiteDatabase writableDatabase = ((cz) ((om2) t80.m9252().m9257().f9939).f10826).getWritableDatabase();
        writableDatabase.delete("domain_part_limit", null, null);
        d43.m4513(true);
        try {
            writableDatabase.execSQL("delete from sqlite_sequence where name='domain_part_limit'");
        } catch (Exception unused) {
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        Integer lambda$startMessagingService$1;
        Integer lambda$bindToMessagingService$3;
        if (this.f8806 != 26) {
            lambda$bindToMessagingService$3 = FcmBroadcastProcessor.lambda$bindToMessagingService$3(task);
            return lambda$bindToMessagingService$3;
        }
        lambda$startMessagingService$1 = FcmBroadcastProcessor.lambda$startMessagingService$1(task);
        return lambda$startMessagingService$1;
    }

    @Override // i.ra0
    /* renamed from: ۦۖۢ */
    public fq mo6678(fq fqVar) {
        return new fq(mz.m7343(), Collections.EMPTY_LIST);
    }

    @Override // i.j62
    /* renamed from: ۦۖۨ */
    public boolean mo4981(b01 b01Var) {
        cp1 cp1Var = (cp1) b01Var;
        return cp1Var.m4038() && (cp1Var.f3823 & (-2147418125)) == 1 && cp1Var.O();
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        return true;
    }
}

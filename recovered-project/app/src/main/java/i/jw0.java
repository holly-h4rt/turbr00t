package i;

import acr.browser.lightning.database.passwords.PasswordDatabase;
import acr.browser.lightning.database.passwords.PasswordManagerStorageException;
import acr.browser.lightning.view.IDMDownloadListener;
import acr.browser.lightning.view.JSInterface;
import acr.browser.lightning.view.LightningWebClient;
import android.view.View;
import i.ab2;
import idm.internet.download.manager.IDMSettingsActivity;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class jw0 implements ki1, hi1, ji1, li1, nz0, ii1, eu {

    /* renamed from: ۦۖۘ */
    public final /* synthetic */ int f8027;

    public /* synthetic */ jw0(int i2) {
        this.f8027 = i2;
    }

    /* renamed from: ۥۡ۬ۗ */
    public static /* synthetic */ void m6356(String str, Object obj, Object obj2, Object obj3) {
        throw new KotlinReflectionInternalError(str + obj + obj2 + obj3);
    }

    /* renamed from: ۦۖۖ */
    public static /* synthetic */ void m6357(Object obj, String str) {
        throw new IllegalStateException(ab2.AnonymousClass0.m(str, obj));
    }

    /* renamed from: ۦۖۗ */
    public static /* synthetic */ void m6358(String str) {
        throw new UnsupportedOperationException(str);
    }

    /* renamed from: ۦۖۘ */
    public static /* synthetic */ void m6359(Throwable th) {
        throw new RuntimeException(th);
    }

    /* renamed from: ۦۖۙ */
    public static /* synthetic */ void m6360() {
        throw new NoSuchElementException();
    }

    /* renamed from: ۦۖۚ */
    public static /* synthetic */ void m6361(String str, Object obj, Object obj2, Object obj3) {
        throw new KotlinReflectionInternalError(str + obj + obj2 + obj3 + ')');
    }

    /* renamed from: ۦۖۛ */
    public static /* synthetic */ void m6362(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        sb.append(')');
        throw new KotlinReflectionInternalError(sb.toString());
    }

    /* renamed from: ۦۖۜ */
    public static /* synthetic */ void m6363(String str) {
        throw new RuntimeException(str);
    }

    /* renamed from: ۦۖ۟ */
    public static /* synthetic */ void m6364(Object obj, String str) {
        throw new IllegalStateException(ab2.AnonymousClass0.m(str, obj));
    }

    /* renamed from: ۦۖۡ */
    public static /* synthetic */ void m6365() {
        throw new RuntimeException();
    }

    /* renamed from: ۦۖۤ */
    public static /* synthetic */ void m6366(Object obj, String str, Object obj2) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    /* renamed from: ۦۖۥ */
    public static /* synthetic */ void m6367(String str) {
        throw new PasswordManagerStorageException(str);
    }

    /* renamed from: ۦۖۦ */
    public static /* synthetic */ void m6368(int i2, String str) {
        throw new IOException(str + i2);
    }

    /* renamed from: ۦۖۧ */
    public static /* synthetic */ void m6369(Object obj, String str) {
        throw new IllegalArgumentException((str + obj + '\"').toString());
    }

    /* renamed from: ۦۗ۫ */
    public static /* synthetic */ void m6370(Object obj, String str) {
        throw new KotlinReflectionInternalError(ab2.AnonymousClass0.m(str, obj));
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        if (this.f8027 == 8) {
            int i2 = IDMSettingsActivity.TorrentPreferenceFragment.f17864;
        }
        mi1Var.dismiss();
    }

    @Override // i.hi1
    public void onInput(mi1 mi1Var, CharSequence charSequence) {
        int i2 = this.f8027;
        if (i2 == 4) {
            int i3 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
        } else if (i2 != 7) {
            LinkedHashMap linkedHashMap = rz0.O;
        } else {
            int i4 = IDMSettingsActivity.TorrentPreferenceFragment.f17864;
        }
    }

    @Override // i.nz0
    /* renamed from: ۦۖ۠ */
    public Object mo6371(PasswordDatabase passwordDatabase) {
        return Integer.valueOf(passwordDatabase.deleteAllPasswords());
    }

    @Override // i.ji1
    /* renamed from: ۦۖۢ */
    public boolean mo2111(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        boolean lambda$onReceivedSslError$11;
        boolean lambda$onRenderProcessGone$33;
        int i2 = this.f8027;
        if (i2 == 5) {
            int i3 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
            return false;
        }
        if (i2 == 6) {
            int i4 = IDMSettingsActivity.OverlayPreferenceFragment.f17860;
            return false;
        }
        if (i2 != 27) {
            lambda$onRenderProcessGone$33 = LightningWebClient.lambda$onRenderProcessGone$33(mi1Var, numArr, charSequenceArr);
            return lambda$onRenderProcessGone$33;
        }
        lambda$onReceivedSslError$11 = LightningWebClient.lambda$onReceivedSslError$11(mi1Var, numArr, charSequenceArr);
        return lambda$onReceivedSslError$11;
    }

    @Override // i.eu
    /* renamed from: ۦۖۨ */
    public void mo3540(Object obj) {
        JSInterface.lambda$destroy$0((WeakReference) obj);
    }

    @Override // i.ii1
    /* renamed from: ۦۖ۬ */
    public void mo5475(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        boolean lambda$onDownloadStartResolved$5;
        if (this.f8027 != 3) {
            return false;
        }
        lambda$onDownloadStartResolved$5 = IDMDownloadListener.lambda$onDownloadStartResolved$5(mi1Var, view, i2, charSequence);
        return lambda$onDownloadStartResolved$5;
    }
}

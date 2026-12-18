package i;

import acr.browser.lightning.app.IDMContextWrapper;
import android.content.Context;
import android.text.TextUtils;
import com.dropbox.core.DbxRequestConfig;
import com.dropbox.core.InvalidAccessTokenException;
import com.dropbox.core.oauth.DbxCredential;
import com.dropbox.core.v2.DbxClientV2;
import com.dropbox.core.v2.files.UploadUploader;
import com.turbr00t.idm.R;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class fd0 implements cr {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static fd0 f5524;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final Object f5525 = new Object();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Context f5526;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public DbxClientV2 f5527;

    public fd0(Context context) {
        this.f5526 = context.getApplicationContext();
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static fd0 m5354(Context context) {
        fd0 fd0Var;
        synchronized (f5525) {
            fd0Var = f5524;
            if (fd0Var == null) {
                fd0Var = new fd0(context);
                f5524 = fd0Var;
            }
        }
        return fd0Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m5355(UploadUploader uploadUploader, td tdVar) {
        if (tdVar.f13971.isCancelled()) {
            uploadUploader.abort();
            throw new CancellationException("Upload cancelled");
        }
    }

    @Override // i.cr
    /* renamed from: ۦۖۘ */
    public final void mo4052(ArrayList arrayList, aj0 aj0Var) {
        try {
            m5359(aj0Var, new m1(this, arrayList, aj0Var, 19));
            aj0Var.m3506(null);
        } catch (CancellationException unused) {
            aj0Var.m3503();
        } catch (Exception e) {
            aj0Var.m3504(e.getMessage());
        }
    }

    @Override // i.cr
    /* renamed from: ۦۖۙ */
    public final String mo4053() {
        return m5356(R.string.dropbox, new Object[0]);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final String m5356(int i2, Object... objArr) {
        return IDMContextWrapper.wrapWithAppLanguage(this.f5526).getString(i2, objArr);
    }

    @Override // i.cr
    /* renamed from: ۦۖۛ */
    public final int mo4054() {
        return 2;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final DbxClientV2 m5357() {
        DbxClientV2 m5358 = m5358();
        if (m5358 != null) {
            return m5358;
        }
        throw new Exception(m5356(R.string.backup_provider_not_authenticated_sign_in, mo4053()));
    }

    @Override // i.cr
    /* renamed from: ۦۖ۠ */
    public final void mo4055(aj0 aj0Var) {
        try {
            aj0Var.m3506((mj0) m5359(aj0Var, new s4(24, this, aj0Var)));
        } catch (CancellationException unused) {
            aj0Var.m3503();
        } catch (Exception e) {
            aj0Var.m3504(e.getMessage());
        }
    }

    @Override // i.cr
    /* renamed from: ۦۖۡ */
    public final void mo4056(aj0 aj0Var) {
        try {
            mo4055(new dd0((ki2) m5359(aj0Var, new s4(25, this, (te) aj0Var)), (te) aj0Var, 0));
        } catch (CancellationException unused) {
            aj0Var.m3503();
        } catch (Exception e) {
            aj0Var.m3504(e.getMessage());
        }
    }

    @Override // i.cr
    /* renamed from: ۦۖۢ */
    public final boolean mo4057() {
        return (m5358() == null || TextUtils.isEmpty(d43.m4567(this.f5526).f11174)) ? false : true;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final DbxClientV2 m5358() {
        DbxClientV2 dbxClientV2 = this.f5527;
        if (dbxClientV2 != null) {
            return dbxClientV2;
        }
        String str = d43.m4567(this.f5526).f11174;
        if (!TextUtils.isEmpty(str)) {
            try {
                DbxClientV2 dbxClientV22 = new DbxClientV2(DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), DbxCredential.Reader.readFully(str));
                this.f5527 = dbxClientV22;
                return dbxClientV22;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // i.cr
    /* renamed from: ۦۖۦ */
    public final void mo4058(String str, lx0 lx0Var, long j, je jeVar, ue ueVar) {
        ue ueVar2;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                ueVar2 = ueVar;
            } finally {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    d43.m4387((OutputStream) it.next());
                }
            }
        } catch (CancellationException unused) {
            ueVar2 = ueVar;
        } catch (Exception e) {
            e = e;
            ueVar2 = ueVar;
        }
        try {
            m5359(ueVar2, new bd0(this, arrayList, ueVar2, lx0Var, str, jeVar, j));
            ueVar2.m3506(null);
        } catch (CancellationException unused2) {
            ueVar2.m3503();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                d43.m4387((OutputStream) it2.next());
            }
        } catch (Exception e2) {
            e = e2;
            ueVar2.m3504(e.getMessage());
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                d43.m4387((OutputStream) it3.next());
            }
        }
    }

    @Override // i.cr
    /* renamed from: ۦۖۧ */
    public final void mo4059(String str, lx0 lx0Var, long j, je jeVar, td tdVar) {
        td tdVar2;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                tdVar2 = tdVar;
            } finally {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    d43.m4387((InputStream) it.next());
                }
            }
        } catch (CancellationException unused) {
            tdVar2 = tdVar;
        } catch (Exception e) {
            e = e;
            tdVar2 = tdVar;
        }
        try {
            tdVar2.m3506((String) m5359(tdVar2, new bd0(this, str, arrayList, tdVar2, lx0Var, j, jeVar)));
        } catch (CancellationException unused2) {
            tdVar2.m3503();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                d43.m4387((InputStream) it2.next());
            }
        } catch (Exception e2) {
            e = e2;
            tdVar2.m3504(e.getMessage());
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                d43.m4387((InputStream) it3.next());
            }
        }
    }

    @Override // i.cr
    /* renamed from: ۦۖۨ */
    public final void mo4060() {
        try {
            DbxClientV2 m5358 = m5358();
            if (m5358 != null) {
                m5358.auth().tokenRevoke();
            }
        } catch (Exception unused) {
        }
        this.f5527 = null;
        d43.m4567(this.f5526).m7970(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5359(aj0 aj0Var, ed0 ed0Var) {
        boolean z;
        String str;
        aj0Var.m3507();
        try {
            return ed0Var.execute();
        } catch (InvalidAccessTokenException unused) {
            aj0Var.m3507();
            Context context = this.f5526;
            try {
                str = d43.m4567(context).f11174;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused2) {
            }
            if (!TextUtils.isEmpty(str)) {
                DbxCredential readFully = DbxCredential.Reader.readFully(str);
                if (readFully.getRefreshToken() != null) {
                    DbxRequestConfig build = DbxRequestConfig.newBuilder("1DM-Backup/1.0").build();
                    aj0Var.m3507();
                    readFully.refresh(build);
                    d43.m4567(context).m7970(readFully.toString());
                    this.f5527 = new DbxClientV2(build, readFully);
                    z = true;
                    aj0Var.m3507();
                    if (!z) {
                        return ed0Var.execute();
                    }
                    this.mo4060();
                    throw new Exception(this.m5356(R.string.backup_authentication_expired_sign_in_again, new Object[0]));
                }
            }
            z = false;
            aj0Var.m3507();
            if (!z) {
            }
        }
    }
}

package i;

import acr.browser.lightning.app.IDMContextWrapper;
import android.text.TextUtils;
import com.turbr00t.idm.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class db1 implements cr {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final Object f4318 = new Object();

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static db1 f4319;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String f4320;

    public db1(String str) {
        this.f4320 = str;
    }

    @Override // i.cr
    /* renamed from: ۦۖۘ */
    public final void mo4052(ArrayList arrayList, aj0 aj0Var) {
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (aj0Var.isCancelled()) {
                    break;
                }
                lx0 lx0Var = new lx0(str);
                if (!lx0Var.m7000()) {
                    aj0Var.m3504(IDMContextWrapper.wrapWithAppLanguage(d43.f4112).getString(R.string.backup_delete_failed, lx0Var.f9191.getName()));
                    break;
                }
            }
            aj0Var.m3506(null);
        } catch (Exception e) {
            aj0Var.m3504(e.getMessage());
        }
    }

    @Override // i.cr
    /* renamed from: ۦۖۙ */
    public final String mo4053() {
        return IDMContextWrapper.wrapWithAppLanguage(d43.f4112).getString(R.string.local_storage);
    }

    @Override // i.cr
    /* renamed from: ۦۖۛ */
    public final int mo4054() {
        return 0;
    }

    @Override // i.cr
    /* renamed from: ۦۖ۠ */
    public final void mo4055(aj0 aj0Var) {
        try {
            aj0Var.m3507();
            lx0 lx0Var = new lx0(this.f4320);
            ArrayList arrayList = new ArrayList();
            if (lx0Var.m7014()) {
                aj0Var.m3507();
                ArrayList m7029 = lx0Var.m7029();
                aj0Var.m3507();
                if (m7029 != null) {
                    Iterator it = m7029.iterator();
                    while (it.hasNext()) {
                        lx0 lx0Var2 = (lx0) it.next();
                        aj0Var.m3507();
                        File file = lx0Var2.f9191;
                        if (rz0.m9021(file.getName())) {
                            long m7021 = lx0Var2.m7021(false);
                            aj0Var.m3507();
                            long m7020 = lx0Var2.m7020();
                            aj0Var.m3507();
                            arrayList.add(new mc(file.getName(), file.getAbsolutePath(), m7021, "application/vnd.1dm.backup", m7020));
                        }
                    }
                }
            }
            aj0Var.m3506(new mj0(arrayList, null));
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
            aj0Var.m3507();
            lx0 lx0Var = new lx0(this.f4320);
            boolean m7014 = lx0Var.m7014();
            aj0Var.m3507();
            if (!m7014) {
                lx0Var.m7027();
            }
            aj0Var.m3507();
            String str = this.f4320;
            uh2 uh2Var = new uh2(str, str, true);
            aj0Var.m3507();
            ArrayList m7029 = lx0Var.m7029();
            aj0Var.m3507();
            int i2 = 0;
            long j = 0;
            if (m7029 != null) {
                Iterator it = m7029.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    lx0 lx0Var2 = (lx0) it.next();
                    aj0Var.m3507();
                    if (rz0.m9021(lx0Var2.f9191.getName())) {
                        j += lx0Var2.m7021(false);
                        aj0Var.m3507();
                        i3++;
                    }
                }
                i2 = i3;
            }
            aj0Var.m3506(new ki2(j, uh2Var.f14707, i2));
        } catch (CancellationException unused) {
            aj0Var.m3503();
        } catch (Exception e) {
            aj0Var.m3504(e.getMessage());
        }
    }

    @Override // i.cr
    /* renamed from: ۦۖۢ */
    public final boolean mo4057() {
        return !TextUtils.isEmpty(this.f4320) && new lx0(this.f4320).m7005();
    }

    @Override // i.cr
    /* renamed from: ۦۖۦ */
    public final void mo4058(String str, lx0 lx0Var, long j, je jeVar, ue ueVar) {
        ueVar.m3506(null);
    }

    @Override // i.cr
    /* renamed from: ۦۖۧ */
    public final void mo4059(String str, lx0 lx0Var, long j, je jeVar, td tdVar) {
        tdVar.m3506(lx0Var.f9191.getAbsolutePath());
    }

    @Override // i.cr
    /* renamed from: ۦۖۨ */
    public final void mo4060() {
        synchronized (f4318) {
            f4319 = null;
        }
    }
}

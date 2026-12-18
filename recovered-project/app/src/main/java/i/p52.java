package i;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class p52 extends wj0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final zu1 f11500;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ClassLoader f11501;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final al2 f11502;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final wj0 f11503;

    static {
        String str = zu1.f17489;
        f11500 = bu0.m3837("/");
    }

    public p52(ClassLoader classLoader) {
        s61 s61Var = wj0.f15796;
        s61Var.getClass();
        this.f11501 = classLoader;
        this.f11503 = s61Var;
        this.f11502 = new al2(new ga(this, 8));
    }

    @Override // i.wj0
    /* renamed from: ۦۖۛ */
    public final void mo7182(zu1 zu1Var) {
        zu1Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // i.wj0
    /* renamed from: ۦۖ۟ */
    public final void mo7183(zu1 zu1Var) {
        zu1Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // i.wj0
    /* renamed from: ۦۖ۠ */
    public final void mo7184(zu1 zu1Var, zu1 zu1Var2) {
        zu1Var.getClass();
        zu1Var2.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // i.wj0
    /* renamed from: ۦۖۢ */
    public final nf2 mo7185(zu1 zu1Var) {
        zu1Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // i.wj0
    /* renamed from: ۦۗۖ */
    public final r61 mo7186(zu1 zu1Var) {
        if (bu0.m3841(zu1Var)) {
            zu1 zu1Var2 = f11500;
            zu1Var2.getClass();
            String m9928 = c.m3878(zu1Var2, zu1Var, true).m10430(zu1Var2).f17490.m9928();
            Iterator it = ((List) this.f11502.getValue()).iterator();
            while (it.hasNext()) {
                ut1 ut1Var = (ut1) it.next();
                try {
                    return ((wj0) ut1Var.f14851).mo7186(((zu1) ut1Var.f14852).m10427(m9928));
                } catch (FileNotFoundException unused) {
                }
            }
        }
        l50.m6674(zu1Var, "file not found: ");
        return null;
    }

    @Override // i.wj0
    /* renamed from: ۦۗۢ */
    public final List mo7187(zu1 zu1Var) {
        zu1 zu1Var2 = f11500;
        zu1Var2.getClass();
        String m9928 = c.m3878(zu1Var2, zu1Var, true).m10430(zu1Var2).f17490.m9928();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        for (ut1 ut1Var : (List) this.f11502.getValue()) {
            wj0 wj0Var = (wj0) ut1Var.f14851;
            zu1 zu1Var3 = (zu1) ut1Var.f14852;
            try {
                List mo7187 = wj0Var.mo7187(zu1Var3.m10427(m9928));
                ArrayList arrayList = new ArrayList();
                for (Object obj : mo7187) {
                    if (bu0.m3841((zu1) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(nr.m7566(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    zu1 zu1Var4 = (zu1) it.next();
                    zu1Var4.getClass();
                    String replace = cj2.m4000(zu1Var4.f17490.m9928(), zu1Var3.f17490.m9928()).replace('\\', '/');
                    replace.getClass();
                    arrayList2.add(zu1Var2.m10427(replace));
                }
                lr.m6826(arrayList2, linkedHashSet);
                z = true;
            } catch (IOException unused) {
            }
        }
        if (z) {
            return lr.m6836(linkedHashSet);
        }
        l50.m6674(zu1Var, "file not found: ");
        return null;
    }

    @Override // i.wj0
    /* renamed from: ۦۗۦ */
    public final c30 mo7188(zu1 zu1Var) {
        zu1Var.getClass();
        if (bu0.m3841(zu1Var)) {
            zu1 zu1Var2 = f11500;
            zu1Var2.getClass();
            String m9928 = c.m3878(zu1Var2, zu1Var, true).m10430(zu1Var2).f17490.m9928();
            for (ut1 ut1Var : (List) this.f11502.getValue()) {
                c30 mo7188 = ((wj0) ut1Var.f14851).mo7188(((zu1) ut1Var.f14852).m10427(m9928));
                if (mo7188 != null) {
                    return mo7188;
                }
            }
        }
        return null;
    }

    @Override // i.wj0
    /* renamed from: ۦۘۧ */
    public final fg2 mo7189(zu1 zu1Var) {
        zu1Var.getClass();
        if (bu0.m3841(zu1Var)) {
            zu1 zu1Var2 = f11500;
            zu1Var2.getClass();
            URL resource = this.f11501.getResource(c.m3878(zu1Var2, zu1Var, false).m10430(zu1Var2).f17490.m9928());
            if (resource != null) {
                URLConnection openConnection = resource.openConnection();
                if (openConnection instanceof JarURLConnection) {
                    ((JarURLConnection) openConnection).setUseCaches(false);
                }
                InputStream inputStream = openConnection.getInputStream();
                inputStream.getClass();
                return lt2.m6904(inputStream);
            }
        }
        l50.m6674(zu1Var, "file not found: ");
        return null;
    }

    @Override // i.wj0
    /* renamed from: ۦۘ۬ */
    public final nf2 mo7190(zu1 zu1Var) {
        zu1Var.getClass();
        throw new IOException(this + " is read-only");
    }
}

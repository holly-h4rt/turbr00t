package i;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vj0 implements yq {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final co1 f15270;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final AtomicBoolean f15271;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final mf2 f15272;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final File f15273;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final rj0 f15274;

    public vj0(File file, mf2 mf2Var, rj0 rj0Var) {
        mf2Var.getClass();
        this.f15273 = file;
        this.f15272 = mf2Var;
        this.f15274 = rj0Var;
        this.f15271 = new AtomicBoolean(false);
        this.f15270 = new co1();
    }

    @Override // i.yq
    public final void close() {
        this.f15271.set(true);
        this.f15274.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c6 A[Catch: IOException -> 0x0109, all -> 0x0117, TRY_ENTER, TryCatch #0 {IOException -> 0x0109, blocks: (B:18:0x00c6, B:20:0x00cc, B:22:0x00d4, B:23:0x00f4, B:27:0x00fb, B:37:0x0105, B:34:0x0108), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00fb A[Catch: IOException -> 0x0109, all -> 0x0117, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x0109, blocks: (B:18:0x00c6, B:20:0x00cc, B:22:0x00d4, B:23:0x00f4, B:27:0x00fb, B:37:0x0105, B:34:0x0108), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int, i.zn1] */
    /* JADX WARN: Type inference failed for: r5v3, types: [i.yj0, java.lang.Object, i.pj0] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m9702(k00 k00Var, cx cxVar) {
        uj0 uj0Var;
        ?? r2;
        File file;
        String str;
        zn1 zn1Var;
        oq0 oq0Var;
        ?? pj0Var;
        Throwable th;
        yj0 yj0Var;
        vj0 vj0Var;
        File file2;
        try {
            try {
                if (cxVar instanceof uj0) {
                    uj0Var = (uj0) cxVar;
                    int i2 = uj0Var.f14723;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        uj0Var.f14723 = i2 - Integer.MIN_VALUE;
                        Object obj = uj0Var.f14721;
                        r2 = uj0Var.f14723;
                        ux uxVar = ux.f14912;
                        if (r2 != 0) {
                            qk0.m8597(obj);
                            if (this.f15271.get()) {
                                str = "StorageConnection has already been disposed.";
                                jk.m6318(str);
                                return null;
                            }
                            File file3 = this.f15273;
                            File parentFile = file3.getCanonicalFile().getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                                if (!parentFile.isDirectory()) {
                                    c53.m3922(file3, "Unable to create parent directories of ");
                                    return null;
                                }
                            }
                            uj0Var.f14724 = this;
                            uj0Var.f14725 = k00Var;
                            co1 co1Var = this.f15270;
                            uj0Var.f14727 = co1Var;
                            uj0Var.f14723 = 1;
                            if (co1Var.mo4019(uj0Var) == uxVar) {
                                return uxVar;
                            }
                            zn1Var = co1Var;
                            oq0Var = k00Var;
                            file = new File(this.f15273.getAbsolutePath() + ".tmp");
                            pj0Var = new pj0(file);
                            uj0Var.f14724 = this;
                            uj0Var.f14725 = zn1Var;
                            uj0Var.f14727 = file;
                            uj0Var.f14726 = pj0Var;
                            uj0Var.f14723 = 2;
                            if (oq0Var.invoke(pj0Var, uj0Var) != uxVar) {
                            }
                        } else {
                            if (r2 != 1) {
                                if (r2 != 2) {
                                    str = "call to 'resume' before 'invoke' with coroutine";
                                    jk.m6318(str);
                                    return null;
                                }
                                yj0Var = uj0Var.f14726;
                                file2 = (File) uj0Var.f14727;
                                zn1Var = (zn1) uj0Var.f14725;
                                vj0Var = uj0Var.f14724;
                                try {
                                    qk0.m8597(obj);
                                    try {
                                        yj0Var.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (!file2.exists() || pe2.m8194(file2, vj0Var.f15273)) {
                                        zn1Var.mo4021(null);
                                        return zw2.f17509;
                                    }
                                    throw new IOException("Unable to rename " + file2 + " to " + vj0Var.f15273 + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        yj0Var.close();
                                    } catch (Throwable th4) {
                                        uv2.m9561(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            zn1 zn1Var2 = (zn1) uj0Var.f14727;
                            oq0 oq0Var2 = (oq0) uj0Var.f14725;
                            vj0 vj0Var2 = uj0Var.f14724;
                            qk0.m8597(obj);
                            zn1Var = zn1Var2;
                            this = vj0Var2;
                            oq0Var = oq0Var2;
                            file = new File(this.f15273.getAbsolutePath() + ".tmp");
                            try {
                                pj0Var = new pj0(file);
                                try {
                                    uj0Var.f14724 = this;
                                    uj0Var.f14725 = zn1Var;
                                    uj0Var.f14727 = file;
                                    uj0Var.f14726 = pj0Var;
                                    uj0Var.f14723 = 2;
                                    if (oq0Var.invoke(pj0Var, uj0Var) != uxVar) {
                                        return uxVar;
                                    }
                                    vj0Var = this;
                                    file2 = file;
                                    yj0Var = pj0Var;
                                    yj0Var.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    yj0Var = pj0Var;
                                    yj0Var.close();
                                    throw th;
                                }
                            } catch (IOException e) {
                                e = e;
                                if (file.exists()) {
                                    file.delete();
                                }
                                throw e;
                            }
                        }
                    }
                }
                if (r2 != 0) {
                }
            } catch (IOException e2) {
                e = e2;
                file = k00Var;
            }
        } catch (Throwable th6) {
            r2.mo4021(null);
            throw th6;
        }
        uj0Var = new uj0(this, cxVar);
        Object obj2 = uj0Var.f14721;
        r2 = uj0Var.f14723;
        ux uxVar2 = ux.f14912;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [i.xz] */
    /* JADX WARN: Type inference failed for: r8v6, types: [boolean] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m9703(xz xzVar, cx cxVar) {
        tj0 tj0Var;
        Object obj;
        int i2;
        vj0 vj0Var;
        ?? r6;
        String str;
        Throwable th;
        pj0 pj0Var;
        Object obj2;
        try {
            if (cxVar instanceof tj0) {
                tj0Var = (tj0) cxVar;
                int i3 = tj0Var.f14127;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    tj0Var.f14127 = i3 - Integer.MIN_VALUE;
                    obj = tj0Var.f14130;
                    i2 = tj0Var.f14127;
                    if (i2 == 0) {
                        if (i2 != 1) {
                            str = "call to 'resume' before 'invoke' with coroutine";
                            jk.m6318(str);
                            return null;
                        }
                        r6 = tj0Var.f14131;
                        pj0Var = tj0Var.f14129;
                        vj0Var = tj0Var.f14128;
                        try {
                            qk0.m8597(obj);
                            obj2 = obj;
                            try {
                                pj0Var.close();
                                th = null;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                            if (th != null) {
                                if (r6 != false) {
                                    vj0Var.f15270.mo4021(null);
                                }
                                return obj2;
                            }
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                th = th3;
                                if (r6 != false) {
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            obj = r6;
                            this = vj0Var;
                            th = th4;
                            try {
                                pj0Var.close();
                                throw th;
                            } catch (Throwable th5) {
                                uv2.m9561(th, th5);
                                throw th;
                            }
                        }
                    }
                    qk0.m8597(obj);
                    if (this.f15271.get()) {
                        str = "StorageConnection has already been disposed.";
                        jk.m6318(str);
                        return null;
                    }
                    ?? m4020 = this.f15270.m4020();
                    pj0 pj0Var2 = new pj0(this.f15273);
                    try {
                        Boolean valueOf = Boolean.valueOf((boolean) m4020);
                        tj0Var.f14128 = this;
                        tj0Var.f14129 = pj0Var2;
                        tj0Var.f14131 = m4020;
                        tj0Var.f14127 = 1;
                        Object invoke = xzVar.invoke(pj0Var2, valueOf, tj0Var);
                        ux uxVar = ux.f14912;
                        if (invoke == uxVar) {
                            return uxVar;
                        }
                        vj0Var = this;
                        r6 = m4020 == true ? 1 : 0;
                        obj2 = invoke;
                        pj0Var = pj0Var2;
                        pj0Var.close();
                        th = null;
                        if (th != null) {
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        pj0Var = pj0Var2;
                        obj = m4020;
                        pj0Var.close();
                        throw th;
                    }
                }
            }
            if (i2 == 0) {
            }
        } catch (Throwable th7) {
            th = th7;
            vj0Var = this;
            r6 = obj;
            if (r6 != false) {
                vj0Var.f15270.mo4021(null);
            }
            throw th;
        }
        tj0Var = new tj0(this, cxVar);
        obj = tj0Var.f14130;
        i2 = tj0Var.f14127;
    }
}

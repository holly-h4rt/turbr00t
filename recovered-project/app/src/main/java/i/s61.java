package i;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class s61 extends wj0 {
    public String toString() {
        return "JvmSystemFileSystem";
    }

    @Override // i.wj0
    /* renamed from: ۦۖۛ */
    public final void mo7182(zu1 zu1Var) {
        zu1Var.getClass();
        if (zu1Var.toFile().mkdir()) {
            return;
        }
        c30 mo7188 = mo7188(zu1Var);
        if (mo7188 == null || !mo7188.f3548) {
            c53.m3922(zu1Var, "failed to create directory: ");
        }
    }

    @Override // i.wj0
    /* renamed from: ۦۖ۟ */
    public final void mo7183(zu1 zu1Var) {
        zu1Var.getClass();
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = zu1Var.toFile();
        if (file.delete() || !file.exists()) {
            return;
        }
        c53.m3922(zu1Var, "failed to delete ");
    }

    @Override // i.wj0
    /* renamed from: ۦۖ۠ */
    public void mo7184(zu1 zu1Var, zu1 zu1Var2) {
        zu1Var.getClass();
        zu1Var2.getClass();
        if (zu1Var.toFile().renameTo(zu1Var2.toFile())) {
            return;
        }
        throw new IOException("failed to move " + zu1Var + " to " + zu1Var2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, i.dn2] */
    @Override // i.wj0
    /* renamed from: ۦۖۢ */
    public final nf2 mo7185(zu1 zu1Var) {
        zu1Var.getClass();
        return new ys1(new FileOutputStream(zu1Var.toFile(), true), new Object());
    }

    @Override // i.wj0
    /* renamed from: ۦۗۖ */
    public final r61 mo7186(zu1 zu1Var) {
        return new r61(new RandomAccessFile(zu1Var.toFile(), "r"));
    }

    @Override // i.wj0
    /* renamed from: ۦۗۢ */
    public final List mo7187(zu1 zu1Var) {
        File file = zu1Var.toFile();
        String[] list = file.list();
        if (list == null) {
            if (file.exists()) {
                c53.m3922(zu1Var, "failed to list ");
                return null;
            }
            l50.m6674(zu1Var, "no such file: ");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            str.getClass();
            arrayList.add(zu1Var.m10427(str));
        }
        pr.m8237(arrayList);
        return arrayList;
    }

    @Override // i.wj0
    /* renamed from: ۦۗۦ */
    public c30 mo7188(zu1 zu1Var) {
        zu1Var.getClass();
        File file = zu1Var.toFile();
        boolean isFile = file.isFile();
        boolean isDirectory = file.isDirectory();
        long lastModified = file.lastModified();
        long length = file.length();
        if (!isFile && !isDirectory && lastModified == 0 && length == 0 && !file.exists()) {
            return null;
        }
        return new c30(isFile, isDirectory, null, Long.valueOf(length), null, Long.valueOf(lastModified), null);
    }

    @Override // i.wj0
    /* renamed from: ۦۘۧ */
    public final fg2 mo7189(zu1 zu1Var) {
        zu1Var.getClass();
        return new i21(new FileInputStream(zu1Var.toFile()), dn2.f4547);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, i.dn2] */
    @Override // i.wj0
    /* renamed from: ۦۘ۬ */
    public final nf2 mo7190(zu1 zu1Var) {
        zu1Var.getClass();
        return new ys1(new FileOutputStream(zu1Var.toFile(), false), new Object());
    }
}

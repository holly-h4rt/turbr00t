package i;

import java.io.File;
import java.io.FileDescriptor;
import java.security.MessageDigest;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class h52 {
    public static final g52 Companion = new Object();
    public static final h52 EMPTY;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.g52, java.lang.Object] */
    static {
        xl xlVar = xl.f16322;
        xlVar.getClass();
        EMPTY = new d52(null, xlVar);
    }

    public static final h52 create(ak1 ak1Var, xl xlVar) {
        Companion.getClass();
        xlVar.getClass();
        return new d52(ak1Var, xlVar);
    }

    public static final h52 create(ak1 ak1Var, File file) {
        Companion.getClass();
        file.getClass();
        return new b52(ak1Var, file);
    }

    public static final h52 create(ak1 ak1Var, String str) {
        Companion.getClass();
        str.getClass();
        return g52.m5480(str, ak1Var);
    }

    public static final h52 create(ak1 ak1Var, byte[] bArr) {
        Companion.getClass();
        bArr.getClass();
        return g52.m5481(ak1Var, bArr, 0, bArr.length);
    }

    public static final h52 create(ak1 ak1Var, byte[] bArr, int i2) {
        Companion.getClass();
        bArr.getClass();
        return g52.m5481(ak1Var, bArr, i2, bArr.length);
    }

    public static final h52 create(ak1 ak1Var, byte[] bArr, int i2, int i3) {
        Companion.getClass();
        bArr.getClass();
        return g52.m5481(ak1Var, bArr, i2, i3);
    }

    public static final h52 create(xl xlVar, ak1 ak1Var) {
        Companion.getClass();
        xlVar.getClass();
        return new d52(ak1Var, xlVar);
    }

    public static final h52 create(zu1 zu1Var, wj0 wj0Var, ak1 ak1Var) {
        Companion.getClass();
        zu1Var.getClass();
        wj0Var.getClass();
        return new c52(zu1Var, wj0Var, ak1Var);
    }

    public static final h52 create(File file, ak1 ak1Var) {
        Companion.getClass();
        file.getClass();
        return new b52(ak1Var, file);
    }

    public static final h52 create(FileDescriptor fileDescriptor, ak1 ak1Var) {
        Companion.getClass();
        fileDescriptor.getClass();
        return new e52(fileDescriptor, ak1Var);
    }

    public static final h52 create(String str, ak1 ak1Var) {
        Companion.getClass();
        return g52.m5480(str, ak1Var);
    }

    public static final h52 create(byte[] bArr) {
        Companion.getClass();
        bArr.getClass();
        return g52.m5482(null, bArr, 0, 7);
    }

    public static final h52 create(byte[] bArr, ak1 ak1Var) {
        Companion.getClass();
        bArr.getClass();
        return g52.m5482(ak1Var, bArr, 0, 6);
    }

    public static final h52 create(byte[] bArr, ak1 ak1Var, int i2) {
        Companion.getClass();
        bArr.getClass();
        return g52.m5482(ak1Var, bArr, i2, 4);
    }

    public static final h52 create(byte[] bArr, ak1 ak1Var, int i2, int i3) {
        Companion.getClass();
        return g52.m5481(ak1Var, bArr, i2, i3);
    }

    public long contentLength() {
        return -1L;
    }

    public abstract ak1 contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return this instanceof e52;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i.xh, java.lang.Object] */
    public final xl sha256() {
        at0 at0Var = new at0(new Object());
        a22 a22Var = new a22(at0Var);
        try {
            writeTo(a22Var);
            a22Var.close();
            MessageDigest messageDigest = at0Var.f2843;
            messageDigest.getClass();
            byte[] digest = messageDigest.digest();
            digest.getClass();
            return new xl(digest);
        } finally {
        }
    }

    public abstract void writeTo(jl jlVar);
}

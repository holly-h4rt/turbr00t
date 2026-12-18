package i;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ty1 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final long f14294;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f14295;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f14296;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final long f14297;

    public ty1(int i2, int i3, long j, long j2) {
        this.f14296 = i2;
        this.f14295 = i3;
        this.f14297 = j;
        this.f14294 = j2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static ty1 m9409(File file) {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            ty1 ty1Var = new ty1(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return ty1Var;
        } finally {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof ty1)) {
            ty1 ty1Var = (ty1) obj;
            if (this.f14295 == ty1Var.f14295 && this.f14297 == ty1Var.f14297 && this.f14296 == ty1Var.f14296 && this.f14294 == ty1Var.f14294) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f14295), Long.valueOf(this.f14297), Integer.valueOf(this.f14296), Long.valueOf(this.f14294));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9410(File file) {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f14296);
            dataOutputStream.writeInt(this.f14295);
            dataOutputStream.writeLong(this.f14297);
            dataOutputStream.writeLong(this.f14294);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}

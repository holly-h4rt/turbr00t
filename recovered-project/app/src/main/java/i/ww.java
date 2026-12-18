package i;

import java.io.File;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.URI;
import java.net.URL;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ww implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final ww f15919 = new ww(null, false);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final transient Object f15920;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean f15921;

    public ww(Object obj, boolean z) {
        this.f15921 = z;
        this.f15920 = obj;
    }

    private void readObject(ObjectInputStream objectInputStream) {
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m9842(int i2, int[] iArr) {
        int i3 = iArr[0];
        if (i3 < 0) {
            i3 = 0;
        } else if (i3 >= i2) {
            i3 = i2;
        }
        iArr[0] = i3;
        int i4 = iArr[1];
        int i5 = i2 - i3;
        if (i4 < 0 || i4 > i5) {
            iArr[1] = i5;
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && (obj instanceof ww)) {
                Object obj2 = ((ww) obj).f15920;
                Object obj3 = this.f15920;
                if (obj3 == null) {
                    if (obj2 == null) {
                    }
                } else if (obj2 != null) {
                    if ((obj3 instanceof File) || (obj3 instanceof URL) || (obj3 instanceof URI)) {
                        return obj3.equals(obj2);
                    }
                    if (obj3 == obj2) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f15920);
    }

    public Object readResolve() {
        return f15919;
    }
}

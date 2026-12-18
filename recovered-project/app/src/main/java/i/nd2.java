package i;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nd2 implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final m61 f10209 = m61.f9445;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String f10210;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public byte[] f10211;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public transient String f10212;

    public nd2(String str) {
        if (str != null) {
            this.f10210 = str;
        } else {
            jk.m6318("Null String illegal for SerializedString");
            throw null;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) {
        this.f10212 = objectInputStream.readUTF();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeUTF(this.f10210);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != nd2.class) {
            return false;
        }
        return this.f10210.equals(((nd2) obj).f10210);
    }

    public final int hashCode() {
        return this.f10210.hashCode();
    }

    public Object readResolve() {
        return new nd2(this.f10212);
    }

    public final String toString() {
        return this.f10210;
    }
}

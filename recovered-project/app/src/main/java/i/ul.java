package i;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ul extends wl {
    private static final long serialVersionUID = 1;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final int f14742;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final int f14743;

    public ul(byte[] bArr, int i2, int i3) {
        super(bArr);
        yl.m10148(i2, i2 + i3, bArr.length);
        this.f14742 = i2;
        this.f14743 = i3;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
    }

    @Override // i.wl, i.yl
    public final int size() {
        return this.f14743;
    }

    public Object writeReplace() {
        byte[] bArr;
        int size = size();
        if (size == 0) {
            bArr = w21.f15530;
        } else {
            byte[] bArr2 = new byte[size];
            mo9496(size, bArr2);
            bArr = bArr2;
        }
        return new wl(bArr);
    }

    @Override // i.wl, i.yl
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final byte mo9494(int i2) {
        return this.f15808[this.f14742 + i2];
    }

    @Override // i.wl
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int mo9495() {
        return this.f14742;
    }

    @Override // i.wl, i.yl
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void mo9496(int i2, byte[] bArr) {
        System.arraycopy(this.f15808, this.f14742, bArr, 0, i2);
    }

    @Override // i.wl, i.yl
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final byte mo9497(int i2) {
        int i3 = this.f14743;
        if (((i3 - (i2 + 1)) | i2) >= 0) {
            return this.f15808[this.f14742 + i2];
        }
        if (i2 < 0) {
            throw new ArrayIndexOutOfBoundsException(f30.m5276(i2, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(vs1.m9735(i2, i3, "Index > length: ", ", "));
    }
}

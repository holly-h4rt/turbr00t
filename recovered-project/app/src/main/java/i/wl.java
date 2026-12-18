package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class wl extends vl {
    private static final long serialVersionUID = 1;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final byte[] f15808;

    public wl(byte[] bArr) {
        this.f16825 = 0;
        bArr.getClass();
        this.f15808 = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof yl) && size() == ((yl) obj).size()) {
                if (size() != 0) {
                    if (!(obj instanceof wl)) {
                        return obj.equals(this);
                    }
                    wl wlVar = (wl) obj;
                    int i2 = this.f16825;
                    int i3 = wlVar.f16825;
                    if (i2 == 0 || i3 == 0 || i2 == i3) {
                        int size = size();
                        if (size > wlVar.size()) {
                            throw new IllegalArgumentException("Length too large: " + size + size());
                        }
                        if (size > wlVar.size()) {
                            StringBuilder m10439 = zw1.m10439(size, "Ran off end of other: 0, ", ", ");
                            m10439.append(wlVar.size());
                            throw new IllegalArgumentException(m10439.toString());
                        }
                        byte[] bArr = wlVar.f15808;
                        int mo9495 = mo9495() + size;
                        int mo94952 = mo9495();
                        int mo94953 = wlVar.mo9495();
                        while (mo94952 < mo9495) {
                            if (this.f15808[mo94952] == bArr[mo94953]) {
                                mo94952++;
                                mo94953++;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // i.yl
    public int size() {
        return this.f15808.length;
    }

    @Override // i.yl
    /* renamed from: ۦۖ۠ */
    public byte mo9494(int i2) {
        return this.f15808[i2];
    }

    /* renamed from: ۦۖۡ */
    public int mo9495() {
        return 0;
    }

    @Override // i.yl
    /* renamed from: ۦۖۢ */
    public void mo9496(int i2, byte[] bArr) {
        System.arraycopy(this.f15808, 0, bArr, 0, i2);
    }

    @Override // i.yl
    /* renamed from: ۦۖ۫ */
    public byte mo9497(int i2) {
        return this.f15808[i2];
    }
}

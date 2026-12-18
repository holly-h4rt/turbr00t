package i;

import android.os.Parcel;
import android.util.SparseIntArray;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z43 extends y43 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public int f17141;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Parcel f17142;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int f17143;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final SparseIntArray f17144;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f17145;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int f17146;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final int f17147;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final String f17148;

    /* JADX WARN: Type inference failed for: r5v0, types: [i.df2, i.aa] */
    /* JADX WARN: Type inference failed for: r6v0, types: [i.df2, i.aa] */
    /* JADX WARN: Type inference failed for: r7v0, types: [i.df2, i.aa] */
    public z43(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new df2(0), new df2(0), new df2(0));
    }

    public z43(Parcel parcel, int i2, int i3, String str, aa aaVar, aa aaVar2, aa aaVar3) {
        super(aaVar, aaVar2, aaVar3);
        this.f17144 = new SparseIntArray();
        this.f17145 = -1;
        this.f17141 = -1;
        this.f17142 = parcel;
        this.f17143 = i2;
        this.f17147 = i3;
        this.f17146 = i2;
        this.f17148 = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0033, code lost:
    
        return false;
     */
    @Override // i.y43
    /* renamed from: ۦۖ۠ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo10035(int i2) {
        while (true) {
            int i3 = this.f17146;
            int i4 = this.f17141;
            if (i3 >= this.f17147) {
                if (i4 == i2) {
                    break;
                }
            } else {
                if (i4 == i2) {
                    break;
                }
                if (String.valueOf(i4).compareTo(String.valueOf(i2)) > 0) {
                    break;
                }
                int i5 = this.f17146;
                Parcel parcel = this.f17142;
                parcel.setDataPosition(i5);
                int readInt = parcel.readInt();
                this.f17141 = parcel.readInt();
                this.f17146 += readInt;
            }
        }
        return true;
    }

    @Override // i.y43
    /* renamed from: ۦۖۤ */
    public final void mo10038(int i2) {
        int i3 = this.f17145;
        SparseIntArray sparseIntArray = this.f17144;
        Parcel parcel = this.f17142;
        if (i3 >= 0) {
            int i4 = sparseIntArray.get(i3);
            int dataPosition = parcel.dataPosition();
            parcel.setDataPosition(i4);
            parcel.writeInt(dataPosition - i4);
            parcel.setDataPosition(dataPosition);
        }
        this.f17145 = i2;
        sparseIntArray.put(i2, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i2);
    }

    @Override // i.y43
    /* renamed from: ۦۖ۫ */
    public final z43 mo10043() {
        Parcel parcel = this.f17142;
        int dataPosition = parcel.dataPosition();
        int i2 = this.f17146;
        if (i2 == this.f17143) {
            i2 = this.f17147;
        }
        return new z43(parcel, dataPosition, i2, vs1.m9757(new StringBuilder(), this.f17148, "  "), this.f16559, this.f16558, this.f16560);
    }
}

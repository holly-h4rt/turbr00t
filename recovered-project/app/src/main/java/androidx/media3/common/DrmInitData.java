package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import i.q23;
import i.t2;
import i.vs1;
import i.zl;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.UUID;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new t2(6);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final SchemeData[] f1213;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f1214;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final String f1215;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new Object();

        /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
        public final byte[] f1216;

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public int f1217;

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public final UUID f1218;

        /* renamed from: ۦۖۜ, reason: contains not printable characters */
        public final String f1219;

        /* renamed from: ۦۖ۟, reason: contains not printable characters */
        public final String f1220;

        public SchemeData(Parcel parcel) {
            this.f1218 = new UUID(parcel.readLong(), parcel.readLong());
            this.f1220 = parcel.readString();
            String readString = parcel.readString();
            int i2 = q23.f11970;
            this.f1219 = readString;
            this.f1216 = parcel.createByteArray();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj != this) {
                SchemeData schemeData = (SchemeData) obj;
                if (!Objects.equals(this.f1220, schemeData.f1220) || !Objects.equals(this.f1219, schemeData.f1219) || !Objects.equals(this.f1218, schemeData.f1218) || !Arrays.equals(this.f1216, schemeData.f1216)) {
                    return false;
                }
            }
            return true;
        }

        public final int hashCode() {
            int i2 = this.f1217;
            if (i2 != 0) {
                return i2;
            }
            int hashCode = this.f1218.hashCode() * 31;
            String str = this.f1220;
            int m9747 = vs1.m9747((hashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f1219) + Arrays.hashCode(this.f1216);
            this.f1217 = m9747;
            return m9747;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            UUID uuid = this.f1218;
            parcel.writeLong(uuid.getMostSignificantBits());
            parcel.writeLong(uuid.getLeastSignificantBits());
            parcel.writeString(this.f1220);
            parcel.writeString(this.f1219);
            parcel.writeByteArray(this.f1216);
        }
    }

    public DrmInitData(Parcel parcel) {
        this.f1215 = parcel.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR);
        int i2 = q23.f11970;
        this.f1213 = schemeDataArr;
        int length = schemeDataArr.length;
    }

    @Override // java.util.Comparator
    public final int compare(SchemeData schemeData, SchemeData schemeData2) {
        SchemeData schemeData3 = schemeData;
        SchemeData schemeData4 = schemeData2;
        UUID uuid = zl.f17388;
        return uuid.equals(schemeData3.f1218) ? uuid.equals(schemeData4.f1218) ? 0 : 1 : schemeData3.f1218.compareTo(schemeData4.f1218);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && DrmInitData.class == obj.getClass()) {
            DrmInitData drmInitData = (DrmInitData) obj;
            if (Objects.equals(this.f1215, drmInitData.f1215) && Arrays.equals(this.f1213, drmInitData.f1213)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.f1214;
        if (i2 != 0) {
            return i2;
        }
        String str = this.f1215;
        int hashCode = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f1213);
        this.f1214 = hashCode;
        return hashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f1215);
        parcel.writeTypedArray(this.f1213, 0);
    }
}

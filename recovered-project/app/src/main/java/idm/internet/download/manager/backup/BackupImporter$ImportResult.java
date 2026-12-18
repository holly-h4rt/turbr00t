package idm.internet.download.manager.backup;

import android.os.Parcel;
import android.os.Parcelable;
import i.t2;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class BackupImporter$ImportResult implements Parcelable {
    public static final Parcelable.Creator<BackupImporter$ImportResult> CREATOR = new t2(2);

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f18085;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f18086;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f18087;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f18088 = false;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public String f18089;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f18090;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f18091;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f18092;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f18093;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f18094;

    public BackupImporter$ImportResult(String str) {
        this.f18089 = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeByte(this.f18088 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f18089);
        parcel.writeByte(this.f18091 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18090 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18085 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18086 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18087 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18093 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18092 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18094 ? (byte) 1 : (byte) 0);
    }
}

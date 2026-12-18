package i;

import android.os.IBinder;
import android.os.Parcel;
import com.aspsine.multithreaddownload.DownloadInfo;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zz0 implements a01 {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public IBinder f17528;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f17528;
    }

    @Override // i.a01
    /* renamed from: ۦۖۚ */
    public final boolean mo3308() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("i.a01");
            this.f17528.transact(7, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // i.a01
    /* renamed from: ۦۖ۠ */
    public final ArrayList mo3309() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("i.a01");
            this.f17528.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.createTypedArrayList(DownloadInfo.CREATOR);
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // i.a01
    /* renamed from: ۦۖۡ */
    public final void mo3310(ArrayList arrayList) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("i.a01");
            obtain.writeStringList(arrayList);
            this.f17528.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // i.a01
    /* renamed from: ۦۖۢ */
    public final DownloadInfo mo3311(String str) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("i.a01");
            obtain.writeString(str);
            this.f17528.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(obtain2) : null;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // i.a01
    /* renamed from: ۦۖۧ */
    public final boolean mo3312(String str) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("i.a01");
            obtain.writeString(str);
            this.f17528.transact(4, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // i.a01
    /* renamed from: ۦۖ۫ */
    public final DownloadInfo mo3313(String str) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("i.a01");
            obtain.writeString(str);
            this.f17528.transact(6, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0 ? DownloadInfo.CREATOR.createFromParcel(obtain2) : null;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // i.a01
    /* renamed from: ۦۖ۬ */
    public final boolean mo3314(String str, String str2, boolean z) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("i.a01");
            obtain.writeString(str);
            obtain.writeString(str2);
            obtain.writeInt(z ? 1 : 0);
            this.f17528.transact(5, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}

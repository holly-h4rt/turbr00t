package i;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ResultReceiver;
import com.aspsine.multithreaddownload.CustomDNSInfo;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class s01 implements t01 {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public IBinder f13258;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f13258;
    }

    @Override // i.t01
    public final boolean isRunning() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("i.t01");
            this.f13258.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // i.t01
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void mo9091(ResultReceiver resultReceiver) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("i.t01");
            if (resultReceiver != null) {
                obtain.writeInt(1);
                resultReceiver.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            this.f13258.transact(2, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // i.t01
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void mo9092(CustomDNSInfo customDNSInfo, ResultReceiver resultReceiver) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("i.t01");
            if (customDNSInfo != null) {
                obtain.writeInt(1);
                customDNSInfo.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            if (resultReceiver != null) {
                obtain.writeInt(1);
                resultReceiver.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            this.f13258.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}

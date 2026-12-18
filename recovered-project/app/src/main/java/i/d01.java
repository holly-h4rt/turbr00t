package i;

import android.os.IBinder;
import android.os.Parcel;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class d01 implements e01 {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public IBinder f3959;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3959;
    }

    @Override // i.e01
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void mo4158(String[] strArr) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(e01.f4768);
            obtain.writeStringArray(strArr);
            this.f3959.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}

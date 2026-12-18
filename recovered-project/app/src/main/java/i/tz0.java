package i;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.util.LruCache;
import com.aspsine.multithreaddownload.CustomDNSInfo;
import idm.internet.download.manager.IDMVpnService;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tz0 extends Binder implements t01 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final /* synthetic */ int f14314 = 0;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ IDMVpnService f14315;

    public tz0(IDMVpnService iDMVpnService) {
        this.f14315 = iDMVpnService;
        attachInterface(this, "i.t01");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // i.t01
    public final boolean isRunning() {
        return this.f14315.f17867.get();
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        if (i2 >= 1 && i2 <= 16777215) {
            parcel.enforceInterface("i.t01");
        }
        if (i2 == 1598968902) {
            parcel2.writeString("i.t01");
            return true;
        }
        if (i2 == 1) {
            boolean isRunning = isRunning();
            parcel2.writeNoException();
            parcel2.writeInt(isRunning ? 1 : 0);
            return true;
        }
        if (i2 == 2) {
            mo9091((ResultReceiver) (parcel.readInt() != 0 ? ResultReceiver.CREATOR.createFromParcel(parcel) : null));
        } else {
            if (i2 != 3) {
                return super.onTransact(i2, parcel, parcel2, i3);
            }
            mo9092(parcel.readInt() != 0 ? CustomDNSInfo.CREATOR.createFromParcel(parcel) : null, (ResultReceiver) (parcel.readInt() != 0 ? ResultReceiver.CREATOR.createFromParcel(parcel) : null));
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // i.t01
    /* renamed from: ۦۖۥ */
    public final void mo9091(ResultReceiver resultReceiver) {
        LruCache lruCache = IDMVpnService.f17865;
        this.f14315.O("com.turbr00t.idm.action.VPN_DISCONNECT", null, resultReceiver);
    }

    @Override // i.t01
    /* renamed from: ۦۖۦ */
    public final void mo9092(CustomDNSInfo customDNSInfo, ResultReceiver resultReceiver) {
        LruCache lruCache = IDMVpnService.f17865;
        this.f14315.O("com.turbr00t.idm.action.VPN_RESTART", customDNSInfo, resultReceiver);
    }
}

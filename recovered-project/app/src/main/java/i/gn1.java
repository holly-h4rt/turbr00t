package i;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.room.MultiInstanceInvalidationService;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gn1 extends Binder implements f01 {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ MultiInstanceInvalidationService f6258;

    public gn1(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f6258 = multiInstanceInvalidationService;
        attachInterface(this, f01.f5296);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, i.d01] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, i.d01] */
    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        String str = f01.f5296;
        if (i2 >= 1 && i2 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i2 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        e01 e01Var = null;
        e01 e01Var2 = null;
        if (i2 == 1) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(e01.f4768);
                if (queryLocalInterface == null || !(queryLocalInterface instanceof e01)) {
                    ?? obj = new Object();
                    obj.f3959 = readStrongBinder;
                    e01Var = obj;
                } else {
                    e01Var = (e01) queryLocalInterface;
                }
            }
            String readString = parcel.readString();
            e01Var.getClass();
            int i4 = 0;
            if (readString != null) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = this.f6258;
                synchronized (multiInstanceInvalidationService.f1534) {
                    int i5 = multiInstanceInvalidationService.f1531 + 1;
                    multiInstanceInvalidationService.f1531 = i5;
                    if (multiInstanceInvalidationService.f1534.register(e01Var, Integer.valueOf(i5))) {
                        multiInstanceInvalidationService.f1532.put(Integer.valueOf(i5), readString);
                        i4 = i5;
                    } else {
                        multiInstanceInvalidationService.f1531--;
                    }
                }
            }
            parcel2.writeNoException();
            parcel2.writeInt(i4);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                mo5224(parcel.createStringArray(), parcel.readInt());
                return true;
            }
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface(e01.f4768);
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof e01)) {
                    ?? obj2 = new Object();
                    obj2.f3959 = readStrongBinder2;
                    e01Var2 = obj2;
                } else {
                    e01Var2 = (e01) queryLocalInterface2;
                }
            }
            int readInt = parcel.readInt();
            e01Var2.getClass();
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.f6258;
            synchronized (multiInstanceInvalidationService2.f1534) {
                multiInstanceInvalidationService2.f1534.unregister(e01Var2);
            }
            parcel2.writeNoException();
        }
        return true;
    }

    @Override // i.f01
    /* renamed from: ۦۖۤ */
    public final void mo5224(String[] strArr, int i2) {
        hn1 hn1Var;
        strArr.getClass();
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f6258;
        synchronized (multiInstanceInvalidationService.f1534) {
            String str = (String) multiInstanceInvalidationService.f1532.get(Integer.valueOf(i2));
            if (str != null) {
                int beginBroadcast = multiInstanceInvalidationService.f1534.beginBroadcast();
                int i3 = 0;
                while (true) {
                    hn1Var = multiInstanceInvalidationService.f1534;
                    if (i3 >= beginBroadcast) {
                        break;
                    }
                    try {
                        Object broadcastCookie = hn1Var.getBroadcastCookie(i3);
                        broadcastCookie.getClass();
                        Integer num = (Integer) broadcastCookie;
                        int intValue = num.intValue();
                        String str2 = (String) multiInstanceInvalidationService.f1532.get(num);
                        if (i2 != intValue && str.equals(str2)) {
                            try {
                                ((e01) multiInstanceInvalidationService.f1534.getBroadcastItem(i3)).mo4158(strArr);
                            } catch (RemoteException unused) {
                            }
                        }
                        i3++;
                    } catch (Throwable th) {
                        multiInstanceInvalidationService.f1534.finishBroadcast();
                        throw th;
                    }
                }
                hn1Var.finishBroadcast();
            }
        }
    }
}

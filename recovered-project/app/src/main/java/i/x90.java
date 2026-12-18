package i;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.DownloadService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class x90 extends Binder implements a01 {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ DownloadService f16145;

    public x90(DownloadService downloadService) {
        this.f16145 = downloadService;
        attachInterface(this, "i.a01");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [i.a01, i.zz0, java.lang.Object] */
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static a01 m9903(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("i.a01");
        if (queryLocalInterface != null && (queryLocalInterface instanceof a01)) {
            return (a01) queryLocalInterface;
        }
        ?? obj = new Object();
        obj.f17528 = iBinder;
        return obj;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        DownloadInfo mo3311;
        int i4;
        if (i2 >= 1 && i2 <= 16777215) {
            parcel.enforceInterface("i.a01");
        }
        if (i2 == 1598968902) {
            parcel2.writeString("i.a01");
            return true;
        }
        switch (i2) {
            case 1:
                mo3311 = mo3311(parcel.readString());
                parcel2.writeNoException();
                qe3.m8538(parcel2, mo3311);
                return true;
            case 2:
                ArrayList mo3309 = mo3309();
                parcel2.writeNoException();
                int size = mo3309.size();
                parcel2.writeInt(size);
                for (int i5 = 0; i5 < size; i5++) {
                    qe3.m8538(parcel2, (Parcelable) mo3309.get(i5));
                }
                return true;
            case 3:
                mo3310(parcel.createStringArrayList());
                parcel2.writeNoException();
                return true;
            case 4:
                i4 = mo3312(parcel.readString());
                break;
            case 5:
                i4 = mo3314(parcel.readString(), parcel.readString(), parcel.readInt() != 0);
                break;
            case 6:
                mo3311 = mo3313(parcel.readString());
                parcel2.writeNoException();
                qe3.m8538(parcel2, mo3311);
                return true;
            case 7:
                i4 = mo3308();
                break;
            default:
                return super.onTransact(i2, parcel, parcel2, i3);
        }
        parcel2.writeNoException();
        parcel2.writeInt(i4);
        return true;
    }

    @Override // i.a01
    /* renamed from: ۦۖۚ */
    public final boolean mo3308() {
        DownloadService downloadService = this.f16145;
        return downloadService.f17641.size() > 0 || downloadService.f17643.m10272() > 0;
    }

    @Override // i.a01
    /* renamed from: ۦۖ۠ */
    public final ArrayList mo3309() {
        ArrayList arrayList = new ArrayList();
        try {
            for (ym ymVar : this.f16145.f17641.values()) {
                try {
                    if (ymVar.mo5748() != null) {
                        arrayList.add(ymVar.mo5748().clone(true));
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
        return arrayList;
    }

    @Override // i.a01
    /* renamed from: ۦۖۡ */
    public final void mo3310(ArrayList arrayList) {
        DownloadService downloadService = this.f16145;
        yy yyVar = downloadService.f17643;
        try {
            kr2 kr2Var = DownloadService.f17625;
            downloadService.m10608(arrayList);
            kr2 kr2Var2 = downloadService.f17650;
            if (arrayList == null) {
                if (kr2Var2 != null) {
                    kr2Var2.m6609(null);
                }
                yyVar.m10254();
            } else {
                if (kr2Var2 != null) {
                    DownloadService.O(downloadService, kr2Var2, arrayList);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    yyVar.m10255((String) it.next());
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // i.a01
    /* renamed from: ۦۖۢ */
    public final DownloadInfo mo3311(String str) {
        DownloadService downloadService = this.f16145;
        ConcurrentHashMap concurrentHashMap = downloadService.f17641;
        try {
            return concurrentHashMap.containsKey(str) ? ((ym) concurrentHashMap.get(str)).mo5748() : (DownloadInfo) downloadService.f17643.m10248(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // i.a01
    /* renamed from: ۦۖۧ */
    public final boolean mo3312(String str) {
        try {
            DownloadInfo mo3311 = mo3311(str);
            if (mo3311 != null) {
                if (mo3311.isInProgressTorrent()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // i.a01
    /* renamed from: ۦۖ۫ */
    public final DownloadInfo mo3313(String str) {
        DownloadInfo mo3311 = mo3311(str);
        if (mo3311 == null) {
            return null;
        }
        DownloadInfo clone = mo3311.clone(true);
        clone.getTorrent().setTrackers(mo3311.getTorrent().getTrackers());
        clone.getTorrent().setPeers(mo3311.getTorrent().getPeers());
        return clone;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0054, code lost:
    
        r1 = false;
     */
    @Override // i.a01
    /* renamed from: ۦۖ۬ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo3314(String str, String str2, boolean z) {
        boolean z2;
        DownloadInfo mo3311;
        try {
            mo3311 = mo3311(str);
        } catch (Throwable unused) {
            z2 = false;
        }
        if (mo3311 != null) {
            if (z) {
                DownloadInfo clone = mo3311.clone(true);
                clone.getTorrent().setTrackers(mo3311.getTorrent().getTrackers());
                clone.getTorrent().setPeers(mo3311.getTorrent().getPeers());
                z2 = new lx0(str2).m7041(d43.f4186.m10100(clone).getBytes());
            } else {
                z2 = new lx0(str2).m7041(d43.f4186.m10100(mo3311).getBytes());
            }
            return z2;
        }
        z2 = false;
        return z2;
    }
}

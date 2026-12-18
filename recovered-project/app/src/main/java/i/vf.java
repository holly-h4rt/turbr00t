package i;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Parcel;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.HostSource;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.WebArchive;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.core.MenuStripInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.aspsine.multithreaddownload.util.AdblockerListSource;
import com.aspsine.multithreaddownload.util.Credential;
import com.aspsine.multithreaddownload.util.DomainPartLimit;
import com.aspsine.multithreaddownload.util.WebsiteLimit;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.zip.ZipInputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vf implements Closeable {
    public long O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public DataOutputStream f15214;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f15215;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f15216;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final zf f15217;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final we f15218;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public lx0 f15219;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final File f15220;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public boolean f15221;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public boolean f15222;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f15223;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public long f15224;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final String f15225 = ".idm_restore_" + UUID.randomUUID() + "_";

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final HashSet f15226 = new HashSet();

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f15227;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f15228;

    public vf(Context context, zf zfVar, we weVar) {
        this.f15218 = weVar;
        this.f15217 = zfVar;
        this.f15220 = context.getCacheDir();
    }

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public static void m9673(tf tfVar) {
        if (tfVar.f14053) {
            d43.m4479(true);
        }
        if (tfVar.f14052) {
            d43.m4513(true);
        }
        if (tfVar.f14054) {
            d43.m4685(true);
        }
        if (tfVar.f14051) {
            d43.m4239(true);
        }
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public static AdblockerListSource m9674(Parcel parcel) {
        AdblockerListSource adblockerListSource = new AdblockerListSource(parcel.readString(), 0);
        adblockerListSource.setEnabled(parcel.readInt() != 0);
        adblockerListSource.setName(parcel.readString());
        adblockerListSource.setSourceType(parcel.readInt());
        adblockerListSource.setSourceUrl(parcel.readString());
        adblockerListSource.setSourceSize(parcel.readLong());
        adblockerListSource.setSourceLastModified(parcel.readLong());
        adblockerListSource.setLocalPath(parcel.readString());
        adblockerListSource.setLocalSize(parcel.readLong());
        adblockerListSource.setLocalLastUpdated(parcel.readLong());
        adblockerListSource.setTotalFilterCount(parcel.readInt());
        adblockerListSource.setLastStatusText(parcel.readString());
        adblockerListSource.setOrderId(parcel.readInt());
        adblockerListSource.setTrusted(parcel.readInt() != 0);
        return adblockerListSource;
    }

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public static ArrayList m9675(Parcel parcel) {
        int readInt = parcel.readInt();
        if (readInt < 0) {
            vk0.m9708("Invalid menu-strip record");
            return null;
        }
        ArrayList arrayList = new ArrayList(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            MenuStripInfo menuStripInfo = new MenuStripInfo();
            menuStripInfo.setActionId(parcel.readInt());
            menuStripInfo.setLabel(parcel.readString());
            menuStripInfo.setData(parcel.readString());
            boolean z = true;
            menuStripInfo.setData2(parcel.readInt() != 0);
            if (parcel.readInt() == 0) {
                z = false;
            }
            menuStripInfo.setApplyIconColor(z);
            arrayList.add(menuStripInfo);
        }
        return arrayList;
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public static void m9676(Object obj) {
        if (obj instanceof Map) {
            ((Map) obj).clear();
        } else if (obj instanceof Set) {
            ((Set) obj).clear();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
    
        if (r0.m7000() == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
    
        r2.f15219.m7014();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x002e, code lost:
    
        if (r0.m7000() == false) goto L23;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        IOException iOException;
        try {
            this.f15215 = true;
            DataOutputStream dataOutputStream = this.f15214;
            iOException = null;
            if (dataOutputStream != null) {
                this.f15214 = null;
                dataOutputStream.close();
            }
        } catch (IOException e) {
            iOException = e;
        }
        try {
            try {
                m9694();
                lx0 lx0Var = this.f15219;
                if (lx0Var != null) {
                }
            } catch (IOException e2) {
                if (iOException == null) {
                    iOException = e2;
                } else {
                    iOException.addSuppressed(e2);
                }
                lx0 lx0Var2 = this.f15219;
                if (lx0Var2 != null) {
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (Throwable th) {
            lx0 lx0Var3 = this.f15219;
            if (lx0Var3 != null && !lx0Var3.m7000()) {
                this.f15219.m7014();
            }
            throw th;
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m9677(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            m9686();
            m9689(17, new pf(entry, 0));
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m9678(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Credential credential = (Credential) it.next();
                m9686();
                m9689(5, new of(credential));
            }
        }
        this.f15228 = true;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m9679(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                DomainPartLimit domainPartLimit = (DomainPartLimit) it.next();
                m9686();
                m9689(9, new qf(domainPartLimit));
            }
        }
        this.f15223 = true;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m9680(String str, Map map) {
        m9689(20, new mf(str, 0));
        for (Map.Entry entry : map.entrySet()) {
            m9686();
            m9689(21, new pf(entry, 1));
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m9681(List list) {
        m9689(15, null);
        HashMap hashMap = new HashMap(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AdblockerListSource adblockerListSource = (AdblockerListSource) it.next();
            if (!hashMap.containsKey(adblockerListSource.getSourceUrl())) {
                hashMap.put(adblockerListSource.getSourceUrl(), adblockerListSource);
            }
        }
        for (AdblockerListSource adblockerListSource2 : hashMap.values()) {
            m9686();
            m9689(16, new bi1(adblockerListSource2, 8));
        }
        hashMap.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [i.tf, java.lang.Object] */
    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final tf m9682(Context context) {
        m9686();
        this.f15215 = true;
        DataOutputStream dataOutputStream = this.f15214;
        if (dataOutputStream != null) {
            this.f15214 = null;
            dataOutputStream.close();
        }
        if (this.f15216) {
            jk.m6318("Backup database plan was already applied");
            return null;
        }
        this.f15216 = true;
        ?? obj = new Object();
        obj.f14053 = this.f15228;
        obj.f14052 = this.f15223;
        obj.f14054 = this.f15221;
        obj.f14051 = this.f15222;
        if (this.f15219 != null) {
            mz m7342 = this.f15227 ? mz.m7342(context) : null;
            synchronized ((m7342 != null ? m7342 : this)) {
                m9687(m7342, obj);
            }
        }
        m9673(obj);
        return obj;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final void m9683(List list) {
        m9689(13, null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HostSource hostSource = (HostSource) it.next();
            m9686();
            m9689(14, new bi1(hostSource, 11));
        }
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final void m9684(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            WebsiteSettingsInfo websiteSettingsInfo = (WebsiteSettingsInfo) it.next();
            m9686();
            m9689(19, new bi1(websiteSettingsInfo, 9));
            this.f15222 = true;
        }
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final void m9685(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                WebsiteLimit websiteLimit = (WebsiteLimit) it.next();
                m9686();
                m9689(11, new sf(websiteLimit));
            }
        }
        this.f15221 = true;
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final void m9686() {
        if (this.f15218.isCancelled()) {
            throw new Exception();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:192:0x02b1, code lost:
    
        if (r41.m7432(r31) == false) goto L131;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:82:0x008c. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x04c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[Catch: all -> 0x04d1, SYNTHETIC, TRY_LEAVE, TryCatch #19 {all -> 0x04d1, blocks: (B:72:0x04d0, B:71:0x04cd, B:67:0x04c8), top: B:66:0x04c8, inners: #17 }] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7, types: [int] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v14, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.io.DataInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v13, types: [android.os.Parcel] */
    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9687(mz mzVar, tf tfVar) {
        int i2;
        HashSet hashSet;
        qm qmVar;
        ?? r13;
        Object obj;
        HashSet hashSet2;
        HashSet hashSet3;
        FileInputStream fileInputStream;
        int i3;
        Throwable th;
        qm qmVar2;
        Object obj2;
        HashSet hashSet4;
        HashSet hashSet5;
        qm qmVar3;
        HashSet hashSet6;
        HashSet hashSet7;
        qm qmVar4;
        String str;
        Parcel parcel;
        HashSet hashSet8;
        HashSet hashSet9;
        long j;
        Object obj3;
        qm qmVar5;
        HashSet hashSet10;
        HashSet hashSet11;
        HashSet hashSet12;
        String readString;
        int readInt;
        boolean z;
        HashMap hashMap;
        Object obj4;
        long j2;
        HashSet hashSet13;
        HashMap hashMap2;
        Object obj5;
        vf vfVar = this;
        SQLiteDatabase m7396 = mzVar != null ? mzVar.m7396() : null;
        HashSet hashSet14 = new HashSet();
        ?? r12 = 1;
        long m7021 = vfVar.f15219.m7021(true);
        try {
            FileInputStream m7012 = vfVar.f15219.m7012();
            try {
                ?? dataInputStream = new DataInputStream(new BufferedInputStream(m7012));
                try {
                    i3 = dataInputStream.readInt();
                    try {
                        if (i3 != 1229213010 || dataInputStream.readInt() != 1) {
                            throw new IOException("Invalid backup database plan");
                        }
                        long j3 = m7021 - 8;
                        long j4 = 0;
                        if (j3 < 0) {
                            throw new IOException("Truncated backup database plan");
                        }
                        if (vfVar.f15227) {
                            m7396.beginTransaction();
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        long j5 = j3;
                        ?? r2 = 0;
                        String str2 = null;
                        hashSet = null;
                        HashMap hashMap3 = null;
                        hashSet4 = null;
                        qm qmVar6 = null;
                        hashSet2 = null;
                        while (j5 > j4) {
                            try {
                                try {
                                    vfVar.m9686();
                                    if (j5 < 8) {
                                        throw new IOException("Truncated backup database record header");
                                    }
                                    ?? readInt2 = dataInputStream.readInt();
                                    int readInt3 = dataInputStream.readInt();
                                    long j6 = j5 - 8;
                                    if (readInt3 >= 0) {
                                        long j7 = readInt3;
                                        if (j7 <= j6) {
                                            r13 = new byte[readInt3];
                                            dataInputStream.readFully(r13);
                                            j5 = j6 - j7;
                                            ?? obtain = Parcel.obtain();
                                            if (readInt3 > 0) {
                                                try {
                                                    obtain.unmarshall(r13, 0, readInt3);
                                                    obtain.setDataPosition(0);
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    fileInputStream = m7012;
                                                    obj3 = r2;
                                                    parcel = obtain;
                                                    hashSet8 = hashSet;
                                                    r13 = hashMap3;
                                                    hashSet9 = hashSet4;
                                                    qmVar5 = qmVar6;
                                                    qm qmVar7 = qmVar5;
                                                    Object obj6 = obj3;
                                                    try {
                                                        parcel.recycle();
                                                        throw th;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        obj2 = obj6;
                                                        qmVar4 = qmVar7;
                                                        hashSet7 = hashSet9;
                                                        hashSet6 = hashSet8;
                                                        th = th;
                                                        hashSet4 = hashSet7;
                                                        hashSet = hashSet6;
                                                        qmVar2 = qmVar4;
                                                        try {
                                                            try {
                                                                dataInputStream.close();
                                                                throw th;
                                                            } catch (Throwable th4) {
                                                                th.addSuppressed(th4);
                                                                throw th;
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            obj = obj2;
                                                            hashSet5 = hashSet4;
                                                            qmVar3 = qmVar2;
                                                            hashSet3 = hashSet5;
                                                            qmVar = qmVar3;
                                                            Throwable th6 = th;
                                                            if (fileInputStream != null) {
                                                                throw th6;
                                                            }
                                                            try {
                                                                try {
                                                                    fileInputStream.close();
                                                                    throw th6;
                                                                } catch (Throwable th7) {
                                                                    th6.addSuppressed(th7);
                                                                    throw th6;
                                                                }
                                                            } catch (Throwable th8) {
                                                                th = th8;
                                                                if (qmVar != null) {
                                                                }
                                                                m9676(hashSet2);
                                                                m9676(hashSet3);
                                                                m9676(hashSet);
                                                                m9676(r13);
                                                                m9676(obj);
                                                                hashSet14.clear();
                                                                if (i2 != 0) {
                                                                }
                                                                throw th;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            switch (readInt2) {
                                                case 1:
                                                    str = str2;
                                                    parcel = obtain;
                                                    hashSet8 = hashSet;
                                                    r13 = hashMap3;
                                                    fileInputStream = m7012;
                                                    hashSet9 = hashSet4;
                                                    j = 0;
                                                    obj3 = r2;
                                                    qmVar5 = qmVar6;
                                                    if (qmVar5 == null) {
                                                        try {
                                                            qmVar5 = new qm(false, (xw0) vfVar.f15218);
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                            break;
                                                        }
                                                    }
                                                    HashSet m7377 = hashSet2 == null ? mzVar.m7377() : hashSet2;
                                                    try {
                                                        DownloadInfo createFromParcel = DownloadInfo.CREATOR.createFromParcel(parcel);
                                                        ArrayList createTypedArrayList = parcel.createTypedArrayList(ThreadInfo.CREATOR);
                                                        try {
                                                            if (!m7377.contains(createFromParcel.getUUID().toUpperCase(Locale.ROOT))) {
                                                                ((ArrayList) qmVar5.f12393).add(createFromParcel);
                                                                if (createTypedArrayList != null) {
                                                                    ((ArrayList) qmVar5.f12391).addAll(createTypedArrayList);
                                                                }
                                                                qmVar5.m8645(false);
                                                            }
                                                            if (createTypedArrayList != null) {
                                                                createTypedArrayList.clear();
                                                            }
                                                            qmVar6 = qmVar5;
                                                            hashSet2 = m7377;
                                                            hashSet11 = hashSet9;
                                                            hashSet10 = hashSet8;
                                                            hashSet4 = hashSet11;
                                                            hashSet12 = hashSet10;
                                                            hashSet = hashSet12;
                                                            hashMap2 = r13;
                                                            obj5 = obj3;
                                                            str2 = str;
                                                            hashSet13 = hashSet12;
                                                            try {
                                                                parcel.recycle();
                                                                m9686();
                                                                vfVar = this;
                                                                j4 = j;
                                                                m7012 = fileInputStream;
                                                                r2 = obj5;
                                                                hashMap3 = hashMap2;
                                                                r12 = hashSet13;
                                                            } catch (Throwable th10) {
                                                                th = th10;
                                                                obj2 = obj5;
                                                                r13 = hashMap2;
                                                                qmVar2 = qmVar6;
                                                                dataInputStream.close();
                                                                throw th;
                                                            }
                                                        } catch (Throwable th11) {
                                                            if (createTypedArrayList != null) {
                                                                createTypedArrayList.clear();
                                                            }
                                                            throw th11;
                                                        }
                                                    } catch (Throwable th12) {
                                                        th = th12;
                                                        hashSet2 = m7377;
                                                        break;
                                                    }
                                                case 2:
                                                    str = str2;
                                                    parcel = obtain;
                                                    hashSet10 = hashSet;
                                                    r13 = hashMap3;
                                                    fileInputStream = m7012;
                                                    hashSet11 = hashSet4;
                                                    j = 0;
                                                    obj3 = r2;
                                                    mzVar.m7445(m9675(parcel));
                                                    hashSet4 = hashSet11;
                                                    hashSet12 = hashSet10;
                                                    hashSet = hashSet12;
                                                    hashMap2 = r13;
                                                    obj5 = obj3;
                                                    str2 = str;
                                                    hashSet13 = hashSet12;
                                                    parcel.recycle();
                                                    m9686();
                                                    vfVar = this;
                                                    j4 = j;
                                                    m7012 = fileInputStream;
                                                    r2 = obj5;
                                                    hashMap3 = hashMap2;
                                                    r12 = hashSet13;
                                                case 3:
                                                    str = str2;
                                                    parcel = obtain;
                                                    hashSet10 = hashSet;
                                                    r13 = hashMap3;
                                                    fileInputStream = m7012;
                                                    hashSet11 = hashSet4;
                                                    j = 0;
                                                    obj3 = r2;
                                                    mzVar.m7368();
                                                    hashSet4 = hashSet11;
                                                    hashSet12 = hashSet10;
                                                    hashSet = hashSet12;
                                                    hashMap2 = r13;
                                                    obj5 = obj3;
                                                    str2 = str;
                                                    hashSet13 = hashSet12;
                                                    parcel.recycle();
                                                    m9686();
                                                    vfVar = this;
                                                    j4 = j;
                                                    m7012 = fileInputStream;
                                                    r2 = obj5;
                                                    hashMap3 = hashMap2;
                                                    r12 = hashSet13;
                                                case 4:
                                                    str = str2;
                                                    parcel = obtain;
                                                    hashSet10 = hashSet;
                                                    r13 = hashMap3;
                                                    fileInputStream = m7012;
                                                    hashSet11 = hashSet4;
                                                    j = 0;
                                                    obj3 = r2;
                                                    mzVar.m7347(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, 0);
                                                    hashSet4 = hashSet11;
                                                    hashSet12 = hashSet10;
                                                    hashSet = hashSet12;
                                                    hashMap2 = r13;
                                                    obj5 = obj3;
                                                    str2 = str;
                                                    hashSet13 = hashSet12;
                                                    parcel.recycle();
                                                    m9686();
                                                    vfVar = this;
                                                    j4 = j;
                                                    m7012 = fileInputStream;
                                                    r2 = obj5;
                                                    hashMap3 = hashMap2;
                                                    r12 = hashSet13;
                                                case 5:
                                                    str = str2;
                                                    parcel = obtain;
                                                    hashSet10 = hashSet;
                                                    r13 = hashMap3;
                                                    fileInputStream = m7012;
                                                    hashSet11 = hashSet4;
                                                    j = 0;
                                                    obj3 = r2;
                                                    ((om2) mzVar.f9939).m7715(0L, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, false, false);
                                                    hashSet4 = hashSet11;
                                                    hashSet12 = hashSet10;
                                                    hashSet = hashSet12;
                                                    hashMap2 = r13;
                                                    obj5 = obj3;
                                                    str2 = str;
                                                    hashSet13 = hashSet12;
                                                    parcel.recycle();
                                                    m9686();
                                                    vfVar = this;
                                                    j4 = j;
                                                    m7012 = fileInputStream;
                                                    r2 = obj5;
                                                    hashMap3 = hashMap2;
                                                    r12 = hashSet13;
                                                case 6:
                                                    str = str2;
                                                    parcel = obtain;
                                                    hashSet10 = hashSet;
                                                    r13 = hashMap3;
                                                    fileInputStream = m7012;
                                                    hashSet11 = hashSet4;
                                                    j = 0;
                                                    obj3 = r2;
                                                    tfVar.f14053 = true;
                                                    hashSet4 = hashSet11;
                                                    hashSet12 = hashSet10;
                                                    hashSet = hashSet12;
                                                    hashMap2 = r13;
                                                    obj5 = obj3;
                                                    str2 = str;
                                                    hashSet13 = hashSet12;
                                                    parcel.recycle();
                                                    m9686();
                                                    vfVar = this;
                                                    j4 = j;
                                                    m7012 = fileInputStream;
                                                    r2 = obj5;
                                                    hashMap3 = hashMap2;
                                                    r12 = hashSet13;
                                                case 7:
                                                    str = str2;
                                                    parcel = obtain;
                                                    hashSet12 = hashSet;
                                                    r13 = hashMap3;
                                                    fileInputStream = m7012;
                                                    j = 0;
                                                    obj3 = r2;
                                                    hashSet4 = mzVar.m7403();
                                                    hashSet = hashSet12;
                                                    hashMap2 = r13;
                                                    obj5 = obj3;
                                                    str2 = str;
                                                    hashSet13 = hashSet12;
                                                    parcel.recycle();
                                                    m9686();
                                                    vfVar = this;
                                                    j4 = j;
                                                    m7012 = fileInputStream;
                                                    r2 = obj5;
                                                    hashMap3 = hashMap2;
                                                    r12 = hashSet13;
                                                case 8:
                                                    str = str2;
                                                    parcel = obtain;
                                                    hashSet8 = hashSet;
                                                    r13 = hashMap3;
                                                    fileInputStream = m7012;
                                                    hashSet9 = hashSet4;
                                                    j = 0;
                                                    obj3 = r2;
                                                    if (hashSet9 == null) {
                                                        throw new IOException("Saved-page record without group");
                                                    }
                                                    try {
                                                        WebArchive webArchive = new WebArchive(parcel.readString(), 0, parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                                                        String readString2 = parcel.readString();
                                                        String readString3 = parcel.readString();
                                                        if (!hashSet9.contains(webArchive.getUrl())) {
                                                            hashSet11 = hashSet9;
                                                            hashSet10 = hashSet8;
                                                            break;
                                                        }
                                                        hashSet14.add(readString2);
                                                        hashSet14.add(readString3);
                                                        hashSet11 = hashSet9;
                                                        hashSet10 = hashSet8;
                                                        hashSet4 = hashSet11;
                                                        hashSet12 = hashSet10;
                                                        hashSet = hashSet12;
                                                        hashMap2 = r13;
                                                        obj5 = obj3;
                                                        str2 = str;
                                                        hashSet13 = hashSet12;
                                                        parcel.recycle();
                                                        m9686();
                                                        vfVar = this;
                                                        j4 = j;
                                                        m7012 = fileInputStream;
                                                        r2 = obj5;
                                                        hashMap3 = hashMap2;
                                                        r12 = hashSet13;
                                                    } catch (Throwable th13) {
                                                        th = th13;
                                                    }
                                                    th = th13;
                                                    qmVar5 = qmVar6;
                                                    qm qmVar72 = qmVar5;
                                                    Object obj62 = obj3;
                                                    parcel.recycle();
                                                    throw th;
                                                case 9:
                                                    fileInputStream = m7012;
                                                    try {
                                                        readString = obtain.readString();
                                                        parcel = obtain;
                                                        try {
                                                            readInt = parcel.readInt();
                                                            if (parcel.readInt() != 0) {
                                                                hashSet8 = hashSet;
                                                                z = true;
                                                            } else {
                                                                hashSet8 = hashSet;
                                                                z = false;
                                                            }
                                                            r13 = hashMap3;
                                                            obj3 = r2;
                                                            str = str2;
                                                            j = 0;
                                                        } catch (Throwable th14) {
                                                            th = th14;
                                                            obj3 = r2;
                                                            hashSet8 = hashSet;
                                                            r13 = hashMap3;
                                                            hashSet9 = hashSet4;
                                                            qmVar5 = qmVar6;
                                                            qm qmVar722 = qmVar5;
                                                            Object obj622 = obj3;
                                                            parcel.recycle();
                                                            throw th;
                                                        }
                                                    } catch (Throwable th15) {
                                                        th = th15;
                                                        obj3 = r2;
                                                        parcel = obtain;
                                                    }
                                                    try {
                                                        mzVar.m7438(0L, readString, readInt, z, false);
                                                        hashSet11 = hashSet4;
                                                        hashSet10 = hashSet8;
                                                        hashSet4 = hashSet11;
                                                        hashSet12 = hashSet10;
                                                        hashSet = hashSet12;
                                                        hashMap2 = r13;
                                                        obj5 = obj3;
                                                        str2 = str;
                                                        hashSet13 = hashSet12;
                                                        parcel.recycle();
                                                        m9686();
                                                        vfVar = this;
                                                        j4 = j;
                                                        m7012 = fileInputStream;
                                                        r2 = obj5;
                                                        hashMap3 = hashMap2;
                                                        r12 = hashSet13;
                                                    } catch (Throwable th16) {
                                                        th = th16;
                                                        hashSet9 = hashSet4;
                                                        qmVar5 = qmVar6;
                                                        qm qmVar7222 = qmVar5;
                                                        Object obj6222 = obj3;
                                                        parcel.recycle();
                                                        throw th;
                                                    }
                                                case 10:
                                                    fileInputStream = m7012;
                                                    tfVar.f14052 = true;
                                                    obj3 = r2;
                                                    str = str2;
                                                    parcel = obtain;
                                                    hashSet12 = hashSet;
                                                    r13 = hashMap3;
                                                    j = 0;
                                                    hashSet = hashSet12;
                                                    hashMap2 = r13;
                                                    obj5 = obj3;
                                                    str2 = str;
                                                    hashSet13 = hashSet12;
                                                    parcel.recycle();
                                                    m9686();
                                                    vfVar = this;
                                                    j4 = j;
                                                    m7012 = fileInputStream;
                                                    r2 = obj5;
                                                    hashMap3 = hashMap2;
                                                    r12 = hashSet13;
                                                case 11:
                                                    fileInputStream = m7012;
                                                    mzVar.m7433(new WebsiteLimit(0L, obtain.readString(), obtain.readInt(), obtain.readInt() != 0, obtain.readInt() != 0), false);
                                                    obj3 = r2;
                                                    str = str2;
                                                    parcel = obtain;
                                                    hashSet12 = hashSet;
                                                    r13 = hashMap3;
                                                    j = 0;
                                                    hashSet = hashSet12;
                                                    hashMap2 = r13;
                                                    obj5 = obj3;
                                                    str2 = str;
                                                    hashSet13 = hashSet12;
                                                    parcel.recycle();
                                                    m9686();
                                                    vfVar = this;
                                                    j4 = j;
                                                    m7012 = fileInputStream;
                                                    r2 = obj5;
                                                    hashMap3 = hashMap2;
                                                    r12 = hashSet13;
                                                case 12:
                                                    fileInputStream = m7012;
                                                    tfVar.f14054 = true;
                                                    obj3 = r2;
                                                    str = str2;
                                                    parcel = obtain;
                                                    hashSet12 = hashSet;
                                                    r13 = hashMap3;
                                                    j = 0;
                                                    hashSet = hashSet12;
                                                    hashMap2 = r13;
                                                    obj5 = obj3;
                                                    str2 = str;
                                                    hashSet13 = hashSet12;
                                                    parcel.recycle();
                                                    m9686();
                                                    vfVar = this;
                                                    j4 = j;
                                                    m7012 = fileInputStream;
                                                    r2 = obj5;
                                                    hashMap3 = hashMap2;
                                                    r12 = hashSet13;
                                                case 13:
                                                    fileInputStream = m7012;
                                                    hashSet = mzVar.m7406();
                                                    obj4 = r2;
                                                    hashMap = hashMap3;
                                                    parcel = obtain;
                                                    j = 0;
                                                    obj5 = obj4;
                                                    hashMap2 = hashMap;
                                                    hashSet13 = readInt2;
                                                    parcel.recycle();
                                                    m9686();
                                                    vfVar = this;
                                                    j4 = j;
                                                    m7012 = fileInputStream;
                                                    r2 = obj5;
                                                    hashMap3 = hashMap2;
                                                    r12 = hashSet13;
                                                case 14:
                                                    fileInputStream = m7012;
                                                    if (hashSet == null) {
                                                        throw new IOException("Host-whitelist record without group");
                                                    }
                                                    HostSource hostSource = new HostSource(0, obtain.readString(), obtain.readInt() != 0);
                                                    if (hashSet.contains(hostSource.getUrl())) {
                                                        mzVar.m7453(hostSource);
                                                    } else {
                                                        ((cz) ((om2) mzVar.f9939).f10826).getWritableDatabase().execSQL("insert into host_whitelist(host, selected) values(?, ?)", new Object[]{hostSource.getUrl(), Integer.valueOf(hostSource.isSelection() ? 1 : 0)});
                                                    }
                                                    obj3 = r2;
                                                    str = str2;
                                                    parcel = obtain;
                                                    hashSet12 = hashSet;
                                                    r13 = hashMap3;
                                                    j = 0;
                                                    hashSet = hashSet12;
                                                    hashMap2 = r13;
                                                    obj5 = obj3;
                                                    str2 = str;
                                                    hashSet13 = hashSet12;
                                                    parcel.recycle();
                                                    m9686();
                                                    vfVar = this;
                                                    j4 = j;
                                                    m7012 = fileInputStream;
                                                    r2 = obj5;
                                                    hashMap3 = hashMap2;
                                                    r12 = hashSet13;
                                                case 15:
                                                    fileInputStream = m7012;
                                                    obj4 = r2;
                                                    hashMap = mzVar.m7366();
                                                    parcel = obtain;
                                                    j = 0;
                                                    obj5 = obj4;
                                                    hashMap2 = hashMap;
                                                    hashSet13 = readInt2;
                                                    parcel.recycle();
                                                    m9686();
                                                    vfVar = this;
                                                    j4 = j;
                                                    m7012 = fileInputStream;
                                                    r2 = obj5;
                                                    hashMap3 = hashMap2;
                                                    r12 = hashSet13;
                                                case 16:
                                                    fileInputStream = m7012;
                                                    if (hashMap3 == null) {
                                                        throw new IOException("Adblock-source record without group");
                                                    }
                                                    AdblockerListSource m9674 = m9674(obtain);
                                                    String str3 = (String) hashMap3.get(m9674.getSourceUrl());
                                                    if (TextUtils.isEmpty(str3)) {
                                                        if (TextUtils.isEmpty(m9674.getUuid())) {
                                                            str3 = UUID.randomUUID().toString();
                                                        }
                                                        if (m9674.isEnabled() && d43.m4423(m9674.getLocalPath(true))) {
                                                            tfVar.f14050 = true;
                                                        }
                                                        mzVar.m7354(m9674);
                                                        obj3 = r2;
                                                        str = str2;
                                                        parcel = obtain;
                                                        hashSet12 = hashSet;
                                                        r13 = hashMap3;
                                                        j = 0;
                                                        hashSet = hashSet12;
                                                        hashMap2 = r13;
                                                        obj5 = obj3;
                                                        str2 = str;
                                                        hashSet13 = hashSet12;
                                                        parcel.recycle();
                                                        m9686();
                                                        vfVar = this;
                                                        j4 = j;
                                                        m7012 = fileInputStream;
                                                        r2 = obj5;
                                                        hashMap3 = hashMap2;
                                                        r12 = hashSet13;
                                                    }
                                                    m9674.setUuidAndLocalPath(str3);
                                                    if (m9674.isEnabled()) {
                                                        tfVar.f14050 = true;
                                                    }
                                                    mzVar.m7354(m9674);
                                                    obj3 = r2;
                                                    str = str2;
                                                    parcel = obtain;
                                                    hashSet12 = hashSet;
                                                    r13 = hashMap3;
                                                    j = 0;
                                                    hashSet = hashSet12;
                                                    hashMap2 = r13;
                                                    obj5 = obj3;
                                                    str2 = str;
                                                    hashSet13 = hashSet12;
                                                    parcel.recycle();
                                                    m9686();
                                                    vfVar = this;
                                                    j4 = j;
                                                    m7012 = fileInputStream;
                                                    r2 = obj5;
                                                    hashMap3 = hashMap2;
                                                    r12 = hashSet13;
                                                case 17:
                                                    fileInputStream = m7012;
                                                    String readString4 = obtain.readString();
                                                    if (obtain.readInt() == 1) {
                                                        mzVar.m7349(readString4);
                                                    } else {
                                                        mzVar.m7374(readString4);
                                                    }
                                                    obj3 = r2;
                                                    str = str2;
                                                    parcel = obtain;
                                                    hashSet12 = hashSet;
                                                    r13 = hashMap3;
                                                    j = 0;
                                                    hashSet = hashSet12;
                                                    hashMap2 = r13;
                                                    obj5 = obj3;
                                                    str2 = str;
                                                    hashSet13 = hashSet12;
                                                    parcel.recycle();
                                                    m9686();
                                                    vfVar = this;
                                                    j4 = j;
                                                    m7012 = fileInputStream;
                                                    r2 = obj5;
                                                    hashMap3 = hashMap2;
                                                    r12 = hashSet13;
                                                case 18:
                                                    fileInputStream = m7012;
                                                    j2 = 0;
                                                    mzVar.m7356(obtain.readString());
                                                    str = str2;
                                                    parcel = obtain;
                                                    hashSet12 = hashSet;
                                                    j = j2;
                                                    obj3 = r2;
                                                    r13 = hashMap3;
                                                    hashSet = hashSet12;
                                                    hashMap2 = r13;
                                                    obj5 = obj3;
                                                    str2 = str;
                                                    hashSet13 = hashSet12;
                                                    parcel.recycle();
                                                    m9686();
                                                    vfVar = this;
                                                    j4 = j;
                                                    m7012 = fileInputStream;
                                                    r2 = obj5;
                                                    hashMap3 = hashMap2;
                                                    r12 = hashSet13;
                                                case 19:
                                                    fileInputStream = m7012;
                                                    WebsiteSettingsInfo createFromParcel2 = WebsiteSettingsInfo.CREATOR.createFromParcel(obtain);
                                                    j2 = 0;
                                                    createFromParcel2.setId(0L);
                                                    ((om2) mzVar.f9939).m7739(null, createFromParcel2);
                                                    str = str2;
                                                    parcel = obtain;
                                                    hashSet12 = hashSet;
                                                    j = j2;
                                                    obj3 = r2;
                                                    r13 = hashMap3;
                                                    hashSet = hashSet12;
                                                    hashMap2 = r13;
                                                    obj5 = obj3;
                                                    str2 = str;
                                                    hashSet13 = hashSet12;
                                                    parcel.recycle();
                                                    m9686();
                                                    vfVar = this;
                                                    j4 = j;
                                                    m7012 = fileInputStream;
                                                    r2 = obj5;
                                                    hashMap3 = hashMap2;
                                                    r12 = hashSet13;
                                                case 20:
                                                    try {
                                                        fileInputStream = m7012;
                                                        Object m7360 = mzVar.m7360();
                                                        str2 = obtain.readString();
                                                        obj4 = m7360;
                                                        hashMap = hashMap3;
                                                        parcel = obtain;
                                                        j = 0;
                                                        obj5 = obj4;
                                                        hashMap2 = hashMap;
                                                        hashSet13 = readInt2;
                                                        parcel.recycle();
                                                        m9686();
                                                        vfVar = this;
                                                        j4 = j;
                                                        m7012 = fileInputStream;
                                                        r2 = obj5;
                                                        hashMap3 = hashMap2;
                                                        r12 = hashSet13;
                                                    } catch (Throwable th17) {
                                                        th = th17;
                                                        obj3 = r2;
                                                        parcel = obtain;
                                                        hashSet8 = hashSet;
                                                        r13 = hashMap3;
                                                        hashSet9 = hashSet4;
                                                        qmVar5 = qmVar6;
                                                        qm qmVar72222 = qmVar5;
                                                        Object obj62222 = obj3;
                                                        parcel.recycle();
                                                        throw th;
                                                    }
                                                case 21:
                                                    if (r2 == 0) {
                                                        throw new IOException("App-mapping record without group");
                                                    }
                                                    String readString5 = obtain.readString();
                                                    String readString6 = obtain.readString();
                                                    if (!r2.contains(readString5)) {
                                                        fileInputStream = m7012;
                                                        try {
                                                            mzVar.m7442(new zx2(0L, readString5, readString6), str2);
                                                        } catch (Throwable unused) {
                                                        }
                                                        obj3 = r2;
                                                        str = str2;
                                                        parcel = obtain;
                                                        hashSet12 = hashSet;
                                                        r13 = hashMap3;
                                                        j = 0;
                                                        hashSet = hashSet12;
                                                        hashMap2 = r13;
                                                        obj5 = obj3;
                                                        str2 = str;
                                                        hashSet13 = hashSet12;
                                                        parcel.recycle();
                                                        m9686();
                                                        vfVar = this;
                                                        j4 = j;
                                                        m7012 = fileInputStream;
                                                        r2 = obj5;
                                                        hashMap3 = hashMap2;
                                                        r12 = hashSet13;
                                                    }
                                                    fileInputStream = m7012;
                                                    obj3 = r2;
                                                    str = str2;
                                                    parcel = obtain;
                                                    hashSet12 = hashSet;
                                                    r13 = hashMap3;
                                                    j = 0;
                                                    hashSet = hashSet12;
                                                    hashMap2 = r13;
                                                    obj5 = obj3;
                                                    str2 = str;
                                                    hashSet13 = hashSet12;
                                                    parcel.recycle();
                                                    m9686();
                                                    vfVar = this;
                                                    j4 = j;
                                                    m7012 = fileInputStream;
                                                    r2 = obj5;
                                                    hashMap3 = hashMap2;
                                                    r12 = hashSet13;
                                                case 22:
                                                    String readString7 = obtain.readString();
                                                    String readString8 = obtain.readString();
                                                    String readString9 = obtain.readString();
                                                    if (hashSet14.contains(readString7)) {
                                                        vfVar.m9693(readString8);
                                                    } else {
                                                        vfVar.m9692(readString8, readString9);
                                                    }
                                                    fileInputStream = m7012;
                                                    obj3 = r2;
                                                    str = str2;
                                                    parcel = obtain;
                                                    hashSet12 = hashSet;
                                                    r13 = hashMap3;
                                                    j = 0;
                                                    hashSet = hashSet12;
                                                    hashMap2 = r13;
                                                    obj5 = obj3;
                                                    str2 = str;
                                                    hashSet13 = hashSet12;
                                                    parcel.recycle();
                                                    m9686();
                                                    vfVar = this;
                                                    j4 = j;
                                                    m7012 = fileInputStream;
                                                    r2 = obj5;
                                                    hashMap3 = hashMap2;
                                                    r12 = hashSet13;
                                                default:
                                                    throw new IOException("Unknown backup database operation " + readInt2);
                                            }
                                        }
                                    }
                                    throw new IOException("Invalid backup database record length");
                                } catch (Throwable th18) {
                                    th = th18;
                                    r12 = hashSet;
                                    r13 = hashMap3;
                                    fileInputStream = m7012;
                                    hashMap3 = hashSet4;
                                    m7012 = r2;
                                    r2 = qmVar6;
                                    obj2 = m7012;
                                    qmVar4 = r2;
                                    hashSet7 = hashMap3;
                                    hashSet6 = r12;
                                    th = th;
                                    hashSet4 = hashSet7;
                                    hashSet = hashSet6;
                                    qmVar2 = qmVar4;
                                    dataInputStream.close();
                                    throw th;
                                }
                            } catch (Throwable th19) {
                                th = th19;
                            }
                        }
                        HashSet hashSet15 = hashSet;
                        r13 = hashMap3;
                        fileInputStream = m7012;
                        HashSet hashSet16 = hashSet4;
                        obj = r2;
                        qm qmVar8 = qmVar6;
                        if (qmVar8 != null) {
                            qmVar8.m8645(true);
                        }
                        m9686();
                        dataInputStream.close();
                        if (i2 != 0) {
                            m7396.setTransactionSuccessful();
                        }
                        try {
                            dataInputStream.close();
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th20) {
                                    th = th20;
                                    qmVar = qmVar8;
                                    hashSet3 = hashSet16;
                                    hashSet = hashSet15;
                                    if (qmVar != null) {
                                        qmVar.m8650();
                                    }
                                    m9676(hashSet2);
                                    m9676(hashSet3);
                                    m9676(hashSet);
                                    m9676(r13);
                                    m9676(obj);
                                    hashSet14.clear();
                                    if (i2 != 0) {
                                        m7396.endTransaction();
                                    }
                                    throw th;
                                }
                            }
                            if (qmVar8 != null) {
                                qmVar8.m8650();
                            }
                            m9676(hashSet2);
                            m9676(hashSet16);
                            m9676(hashSet15);
                            m9676(r13);
                            m9676(obj);
                            hashSet14.clear();
                            if (i2 != 0) {
                                m7396.endTransaction();
                            }
                        } catch (Throwable th21) {
                            th = th21;
                            hashSet5 = hashSet16;
                            hashSet = hashSet15;
                            qmVar3 = qmVar8;
                            hashSet3 = hashSet5;
                            qmVar = qmVar3;
                            Throwable th62 = th;
                            if (fileInputStream != null) {
                            }
                        }
                    } catch (Throwable th22) {
                        th = th22;
                        th = th;
                        i2 = i3;
                        qmVar2 = null;
                        hashSet = null;
                        obj2 = null;
                        r13 = null;
                        hashSet4 = null;
                        hashSet2 = null;
                        dataInputStream.close();
                        throw th;
                    }
                } catch (Throwable th23) {
                    th = th23;
                    fileInputStream = m7012;
                    i3 = 0;
                }
            } catch (Throwable th24) {
                th = th24;
                fileInputStream = m7012;
                i2 = 0;
                hashSet = null;
                qmVar = null;
                r13 = null;
                obj = null;
                hashSet2 = null;
                hashSet3 = null;
            }
        } catch (Throwable th25) {
            th = th25;
            i2 = 0;
            hashSet = null;
            qmVar = null;
            r13 = null;
            obj = null;
            hashSet2 = null;
            hashSet3 = null;
        }
    }

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public final void m9688(List list) {
        m9689(2, new nf(list, 0));
    }

    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    public final void m9689(int i2, uf ufVar) {
        File file;
        lx0 lx0Var;
        DataOutputStream dataOutputStream;
        m9686();
        if (this.f15215) {
            jk.m6318("Backup database plan is sealed");
            return;
        }
        if (i2 != 22 && i2 != 7 && i2 != 13 && i2 != 15 && i2 != 20 && i2 != 6 && i2 != 10 && i2 != 12) {
            this.f15227 = true;
        }
        File file2 = this.f15220;
        if (this.f15219 == null) {
            DataOutputStream dataOutputStream2 = null;
            try {
                file = File.createTempFile("idm_restore_db_", ".tmp", file2);
                try {
                    xf m10360 = this.f15217.m10360(file2);
                    lx0Var = m10360.m9917(file.getName());
                    try {
                        dataOutputStream = new DataOutputStream(new BufferedOutputStream(m10360.m9916(lx0Var)));
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Exception e2) {
                    e = e2;
                    lx0Var = null;
                }
            } catch (Exception e3) {
                e = e3;
                file = null;
                lx0Var = null;
            }
            try {
                dataOutputStream.writeInt(1229213010);
                dataOutputStream.writeInt(1);
                this.f15219 = lx0Var;
                this.f15214 = dataOutputStream;
            } catch (Exception e4) {
                e = e4;
                dataOutputStream2 = dataOutputStream;
                d43.m4387(dataOutputStream2);
                if (lx0Var != null) {
                    lx0Var.m7000();
                } else if (file != null) {
                    file.delete();
                }
                throw e;
            }
        }
        Parcel obtain = Parcel.obtain();
        if (ufVar != null) {
            try {
                ufVar.mo3793(obtain);
            } finally {
                obtain.recycle();
            }
        }
        byte[] marshall = obtain.marshall();
        this.f15214.writeInt(i2);
        this.f15214.writeInt(marshall.length);
        this.f15214.write(marshall);
    }

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public final void m9690(List list) {
        m9689(3, null);
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            StringPair stringPair = (StringPair) it.next();
            m9686();
            String key = stringPair.getKey();
            if (key == null || key.length() < 5 || !key.regionMatches(true, 0, "data:", 0, 5)) {
                i2++;
                m9689(4, new rf(i2, stringPair));
            }
        }
    }

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public final void m9691(zf zfVar, File file, String str, String str2, ZipInputStream zipInputStream, byte[] bArr) {
        wf wfVar;
        m9686();
        xf m10360 = zfVar.m10360(file);
        lx0 m9917 = m10360.m9917(str2);
        StringBuilder sb = new StringBuilder();
        sb.append(this.f15225);
        long j = this.f15224;
        this.f15224 = j + 1;
        sb.append(j);
        sb.append(".bin");
        lx0 m99172 = m10360.m9917(sb.toString());
        File file2 = m99172.f9191;
        this.f15226.add(file);
        this.O++;
        try {
            wfVar = m10360.m9916(m99172);
            while (true) {
                try {
                    int read = zipInputStream.read(bArr);
                    if (read < 0) {
                        wfVar.flush();
                        wfVar.close();
                        HashMap hashMap = d43.O;
                        try {
                            m9689(22, new m1(str, m99172, m9917, 5));
                            return;
                        } catch (Exception e) {
                            m9693(file2.getAbsolutePath());
                            throw e;
                        }
                    }
                    m9686();
                    wfVar.write(bArr, 0, read);
                } catch (Throwable th) {
                    th = th;
                    d43.m4387(wfVar);
                    m9693(file2.getAbsolutePath());
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            wfVar = null;
        }
    }

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public final void m9692(String str, String str2) {
        Closeable closeable;
        FileInputStream m7012;
        lx0 lx0Var = new lx0(str);
        if (!lx0Var.m7037(str2)) {
            File file = new File(str2);
            xf m10360 = this.f15217.m10360(file.getParentFile());
            lx0 m9917 = m10360.m9917(file.getName());
            FileInputStream fileInputStream = null;
            try {
                m7012 = lx0Var.m7012();
            } catch (Throwable th) {
                th = th;
                closeable = null;
            }
            try {
                if (m7012 == null) {
                    throw new IOException("Unable to open staged saved-page file");
                }
                wf m9916 = m10360.m9916(m9917);
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = m7012.read(bArr);
                    if (read < 0) {
                        break;
                    }
                    m9686();
                    m9916.write(bArr, 0, read);
                }
                m9916.flush();
                m9916.close();
                d43.m4387(m7012);
                if (!lx0Var.m7000() && lx0Var.m7014()) {
                    return;
                }
            } catch (Throwable th2) {
                th = th2;
                closeable = null;
                fileInputStream = m7012;
                d43.m4387(fileInputStream);
                d43.m4387(closeable);
                throw th;
            }
        }
        this.O--;
    }

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public final void m9693(String str) {
        lx0 lx0Var = new lx0(str);
        if (lx0Var.m7000() || !lx0Var.m7014()) {
            this.O--;
        }
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public final void m9694() {
        if (this.O > 0) {
            Iterator it = this.f15226.iterator();
            while (it.hasNext()) {
                ArrayList m7033 = new lx0((File) it.next()).m7033(new bi1(this, 10));
                if (m7033 != null) {
                    Iterator it2 = m7033.iterator();
                    while (it2.hasNext()) {
                        m9693(((lx0) it2.next()).f9191.getAbsolutePath());
                    }
                }
            }
        }
    }
}

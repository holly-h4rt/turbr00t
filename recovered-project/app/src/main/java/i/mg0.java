package i;

import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.utils.IBadFilter;
import acr.browser.lightning.view.Barcode;
import android.content.Context;
import android.os.Process;
import com.aspsine.multithreaddownload.core.Pair;
import com.aspsine.multithreaddownload.util.AdblockerListSource;
import com.aspsine.multithreaddownload.util.AdblockerSettingsInfo;
import com.turbr00t.idm.R;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.ZipInputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mg0 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public gg0 f9611;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final IBadFilter f9613;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public p7 f9614;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public p7 f9615;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public p7 f9616;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public p7 f9617;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public fy f9618;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public p7 f9619;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public p7 f9620;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final String[] f9608 = {"ab_parsed_hide_exceptions.tmp", "ab_parsed_exceptions.tmp", "ab_parsed_importants.tmp", "ab_parsed_redirects.tmp", "ab_parsed_filters.tmp", "ab_parsed_urlskips.tmp", "ab_parsed_cosmetics.tmp"};

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final String[] f9606 = {"abnfp.bin", "abnhp.bin", "abcfp.bin"};

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final ReentrantLock f9607 = new ReentrantLock();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final AtomicBoolean f9622 = new AtomicBoolean(false);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final AtomicBoolean f9621 = new AtomicBoolean(false);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final HashSet f9623 = new HashSet();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f9609 = false;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public gg0 f9610 = new gg0();

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public int f9612 = 20;

    public mg0(AdBlock.Delegate delegate) {
        this.f9613 = delegate;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static String[][] m7221(Context context, ArrayList arrayList) {
        mz m7342 = mz.m7342(context);
        String str = d43.f4098;
        AdblockerListSource m7363 = m7342.m7363(str);
        ArrayList arrayList2 = new ArrayList(arrayList.size() + 2);
        arrayList2.add(new String[]{AdblockerListSource.MANUAL_FILTER_SOURCE_UUID, context.getString(R.string.manual_filters)});
        arrayList2.add(new String[]{str, m7363 != null ? m7363.getName() : null});
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AdblockerListSource adblockerListSource = (AdblockerListSource) it.next();
            if (!adblockerListSource.isOneDMSource()) {
                arrayList2.add(new String[]{adblockerListSource.getUuid(), adblockerListSource.getName()});
            }
        }
        HashMap hashMap = new HashMap();
        Iterator it2 = arrayList2.iterator();
        while (true) {
            int i2 = 1;
            if (!it2.hasNext()) {
                break;
            }
            String[] strArr = (String[]) it2.next();
            Integer num = (Integer) hashMap.get(strArr[1]);
            String str2 = strArr[1];
            if (num != null) {
                i2 = 1 + num.intValue();
            }
            hashMap.put(str2, Integer.valueOf(i2));
        }
        HashMap hashMap2 = new HashMap();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            String[] strArr2 = (String[]) it3.next();
            String str3 = strArr2[1];
            if (str3 != null && ((Integer) hashMap.get(str3)).intValue() >= 2) {
                Integer num2 = (Integer) hashMap2.get(strArr2[1]);
                Integer valueOf = Integer.valueOf(num2 == null ? 1 : num2.intValue() + 1);
                hashMap2.put(strArr2[1], valueOf);
                strArr2[1] = strArr2[1] + " (" + valueOf + ")";
            }
        }
        return (String[][]) arrayList2.toArray(new String[0]);
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static int m7222(cp1 cp1Var) {
        int i2 = cp1Var.f3823;
        fp1 fp1Var = cp1Var.f3812;
        if (fp1Var != null && fp1Var.f5702 != null) {
            return 5;
        }
        if (cp1Var.m4048()) {
            return 0;
        }
        if (cp1Var.m4038()) {
            if (!cp1Var.m4038() || !e.m4993(i2, 536870912)) {
                return 1;
            }
        } else {
            if (e.m4993(i2, 1048576)) {
                return 2;
            }
            if (!cp1Var.m4049()) {
                return 4;
            }
        }
        return 3;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static cp1 m7223(List list) {
        Iterator it = list.iterator();
        cp1 cp1Var = null;
        while (it.hasNext()) {
            cp1 cp1Var2 = (cp1) it.next();
            if (!cp1Var2.m4038() && !e.m4993(cp1Var2.f3823, 536870912)) {
                cp1Var = m7233(cp1Var, cp1Var2);
            }
        }
        return cp1Var;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static int m7224(cy cyVar) {
        if (cyVar.m4141()) {
            return cyVar.m4142() ? 4 : 3;
        }
        if (e.m4993(cyVar.f3924, 64)) {
            return 2;
        }
        l80 l80Var = cyVar.f3925;
        return l80Var == null ? true : l80Var.m6718() ^ true ? 0 : 1;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static void m7225(RandomAccessFile randomAccessFile, File file, int[] iArr, int i2, int i3, xw0 xw0Var) {
        DataInputStream dataInputStream;
        long j = i3 << 3;
        long length = file.length();
        if (length != j) {
            throw new IOException("Unexpected selected bucket pair length. expected=" + j + ", actual=" + length);
        }
        try {
            dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(file), 8192));
            for (int i4 = 0; i4 < i3; i4++) {
                try {
                    if (xw0Var.isCancelled()) {
                        break;
                    }
                    int readInt = dataInputStream.readInt();
                    int readInt2 = dataInputStream.readInt();
                    int i5 = readInt & i2;
                    int i6 = iArr[i5];
                    m7243(randomAccessFile, i6, readInt);
                    m7243(randomAccessFile, i6 + 1, readInt2);
                    iArr[i5] = i6 + 2;
                } catch (Throwable th) {
                    th = th;
                    d43.m4387(dataInputStream);
                    throw th;
                }
            }
            d43.m4387(dataInputStream);
        } catch (Throwable th2) {
            th = th2;
            dataInputStream = null;
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m7226(File file, File file2) {
        boolean z;
        String str;
        File file3 = new File(file2.getParentFile(), file2.getName() + ".bak");
        m7231(file3);
        if (file.renameTo(file2)) {
            return;
        }
        if (!file2.exists()) {
            z = false;
        } else {
            if (!file2.renameTo(file3)) {
                str = "Unable to move existing serialized file ";
                hb1.m5790(file2.getName(), str);
            }
            z = true;
        }
        if (file.renameTo(file2)) {
            m7231(file3);
        } else {
            str = (z && file3.exists() && !file3.renameTo(file2)) ? "Unable to restore serialized backup " : "Unable to publish serialized file ";
            hb1.m5790(file2.getName(), str);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i.yy, java.lang.Object] */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static yy m7227(List list, boolean z) {
        ?? obj = new Object();
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            boolean z2 = false;
            HashSet hashSet = null;
            while (it.hasNext()) {
                cp1 cp1Var = (cp1) it.next();
                if (cp1Var.m4038()) {
                    String str = cp1Var.f3818;
                    if (str == null || str.isEmpty()) {
                        z2 = true;
                    } else {
                        if (hashSet == null) {
                            hashSet = new HashSet(2);
                        }
                        hashSet.add(str);
                    }
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                cp1 cp1Var2 = (cp1) it2.next();
                if (!cp1Var2.m4038()) {
                    if (z && !e.m4993(cp1Var2.f3823, 536870912)) {
                        obj.f17017 = m7233((cp1) obj.f17017, cp1Var2);
                    }
                    if (!z2 && (hashSet == null || !hashSet.contains(cp1Var2.f3818))) {
                        obj.f17018 = m7233((cp1) obj.f17018, cp1Var2);
                    }
                }
            }
        }
        return obj;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m7228(FileLock fileLock, RandomAccessFile randomAccessFile) {
        if (fileLock != null) {
            try {
                fileLock.release();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static void m7229(File file) {
        if (file.exists()) {
            file.delete();
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0131 A[Catch: all -> 0x0183, TryCatch #0 {all -> 0x0183, blocks: (B:117:0x0118, B:121:0x0121, B:123:0x0131, B:125:0x013c, B:126:0x0146, B:127:0x014a, B:132:0x0153, B:144:0x0140), top: B:116:0x0118 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x013c A[Catch: all -> 0x0183, TryCatch #0 {all -> 0x0183, blocks: (B:117:0x0118, B:121:0x0121, B:123:0x0131, B:125:0x013c, B:126:0x0146, B:127:0x014a, B:132:0x0153, B:144:0x0140), top: B:116:0x0118 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x018a A[EDGE_INSN: B:136:0x018a->B:137:0x018a BREAK  A[LOOP:1: B:127:0x014a->B:135:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x018f A[Catch: all -> 0x029c, TRY_ENTER, TryCatch #13 {all -> 0x029c, blocks: (B:6:0x0036, B:26:0x00a4, B:27:0x00c2, B:161:0x0100, B:141:0x0196, B:139:0x018f, B:140:0x0192, B:157:0x01a2, B:158:0x01a5, B:159:0x01a8, B:174:0x00b4, B:176:0x00b9, B:177:0x00bc, B:115:0x0115, B:137:0x018a, B:152:0x019b, B:153:0x019e), top: B:5:0x0036, inners: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0140 A[Catch: all -> 0x0183, TryCatch #0 {all -> 0x0183, blocks: (B:117:0x0118, B:121:0x0121, B:123:0x0131, B:125:0x013c, B:126:0x0146, B:127:0x014a, B:132:0x0153, B:144:0x0140), top: B:116:0x0118 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01ad A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01c0 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01d0 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01e0 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01f0 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0200 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0210 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x026a A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x027d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0223 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01bb A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.io.RandomAccessFile, i.h12] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m7230(Context context, mg0 mg0Var, boolean z) {
        int i2;
        long j;
        boolean z2;
        RandomAccessFile randomAccessFile;
        gb gbVar;
        gg0 gg0Var;
        gg0 gg0Var2;
        ?? r6;
        int read;
        int i3;
        byte[] bArr;
        int m5712;
        gb gbVar2;
        gb gbVar3;
        AtomicBoolean atomicBoolean = mg0Var.f9622;
        IBadFilter iBadFilter = mg0Var.f9613;
        int i4 = 0;
        atomicBoolean.set(false);
        AtomicBoolean atomicBoolean2 = mg0Var.f9621;
        atomicBoolean2.set(false);
        Context context2 = d43.f4112;
        if (context != null) {
            context2 = context;
        }
        File filesDir = context2.getFilesDir();
        File file = new File(filesDir, "abnfp.bin");
        File file2 = new File(filesDir, "abnhp.bin");
        File file3 = new File(filesDir, "abcfp.bin");
        l50 l50Var = new l50(24);
        try {
            RandomAccessFile randomAccessFile2 = null;
            if (file.length() > 0) {
                try {
                    RandomAccessFile randomAccessFile3 = new RandomAccessFile(file, "r");
                    j = 0;
                    try {
                        byte[] bArr2 = new byte[(int) randomAccessFile3.length()];
                        randomAccessFile3.readFully(bArr2);
                        d43.m4387(randomAccessFile3);
                        gbVar3 = new gb(bArr2);
                        try {
                            mg0Var.f9612 = gbVar3.m5509();
                            mg0Var.f9609 = gbVar3.m5514() == 1;
                            mg0Var.f9616 = p7.m8075(gbVar3, iBadFilter);
                            mg0Var.f9614 = p7.m8075(gbVar3, iBadFilter);
                            mg0Var.f9615 = p7.m8075(gbVar3, iBadFilter);
                            mg0Var.f9619 = p7.m8075(gbVar3, iBadFilter);
                            mg0Var.f9620 = p7.m8075(gbVar3, iBadFilter);
                            if (mg0Var.f9612 == 20 && gbVar3.f6061 < ((ql) gbVar3.f6062).f12365) {
                                mg0Var.f9617 = p7.m8075(gbVar3, iBadFilter);
                            }
                            gbVar3.m5515();
                            z2 = true;
                        } catch (Throwable th) {
                            th = th;
                            d43.m4387(randomAccessFile2);
                            if (gbVar3 != null) {
                                gbVar3.m5515();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        gbVar3 = null;
                        randomAccessFile2 = randomAccessFile3;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    gbVar3 = null;
                }
            } else {
                j = 0;
                z2 = false;
            }
            if (file2.length() > j) {
                try {
                    randomAccessFile = new RandomAccessFile(file2, "r");
                    try {
                        byte[] bArr3 = new byte[(int) randomAccessFile.length()];
                        randomAccessFile.readFully(bArr3);
                        gb gbVar4 = new gb(bArr3);
                        try {
                            gbVar4.m5509();
                            int m5510 = gbVar4.m5510();
                            gg0Var2 = new gg0(m5510);
                            for (int i5 = 0; i5 < m5510; i5++) {
                                try {
                                    gg0Var2.m5554(gbVar4.m5509());
                                } catch (Throwable th4) {
                                    th = th4;
                                    gg0Var = gg0Var2;
                                    gbVar = gbVar4;
                                    r6 = 0;
                                    try {
                                        m7238(th);
                                        try {
                                        } catch (Throwable th5) {
                                            th = th5;
                                        }
                                        try {
                                            r6 = new RandomAccessFile(file2, "r");
                                            byte[] bArr4 = new byte[4];
                                            r6.m5712(bArr4);
                                            e.m4989(bArr4);
                                            read = r6.read();
                                            i3 = -1;
                                            if (((byte) read) == -1) {
                                            }
                                            if (gg0Var == null) {
                                            }
                                            bArr = new byte[8192];
                                            while (true) {
                                                m5712 = r6.m5712(bArr);
                                                if (m5712 != i3) {
                                                }
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            r6 = 0;
                                            try {
                                                m7238(th);
                                                th.printStackTrace();
                                                if (gbVar != null) {
                                                }
                                                d43.m4387(r6);
                                                gg0Var2 = gg0Var;
                                                mg0Var.f9611 = gg0Var2;
                                                z2 = true;
                                                if (file3.length() > j) {
                                                }
                                                if (z2) {
                                                }
                                            } finally {
                                                d43.m4387(r6);
                                            }
                                        }
                                        if (gbVar != null) {
                                        }
                                        d43.m4387(r6);
                                        gg0Var2 = gg0Var;
                                        mg0Var.f9611 = gg0Var2;
                                        z2 = true;
                                        if (file3.length() > j) {
                                        }
                                        if (z2) {
                                        }
                                    } catch (Throwable th7) {
                                        if (gbVar != null) {
                                            gbVar.m5515();
                                        }
                                        throw th7;
                                    }
                                }
                            }
                            gbVar4.m5515();
                            HashMap hashMap = d43.O;
                        } catch (Throwable th8) {
                            th = th8;
                            gbVar = gbVar4;
                            r6 = 0;
                            gg0Var = null;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        gbVar = null;
                        gg0Var = null;
                        r6 = randomAccessFile;
                        m7238(th);
                        r6 = new RandomAccessFile(file2, "r");
                        byte[] bArr42 = new byte[4];
                        r6.m5712(bArr42);
                        e.m4989(bArr42);
                        read = r6.read();
                        i3 = -1;
                        if (((byte) read) == -1) {
                            byte[] bArr5 = new byte[4];
                            r6.m5712(bArr5);
                            read = e.m4989(bArr5);
                        }
                        if (gg0Var == null) {
                            gg0Var.m5547();
                        } else {
                            gg0Var = new gg0(read);
                        }
                        bArr = new byte[8192];
                        while (true) {
                            m5712 = r6.m5712(bArr);
                            if (m5712 != i3) {
                                break;
                            }
                            int i6 = i4;
                            while (i6 < m5712) {
                                byte b = bArr[i6];
                                byte b2 = bArr[i6 + 1];
                                byte[] bArr6 = bArr;
                                gg0Var.m5554((bArr6[i6 + 3] & 255) | ((bArr[i6 + 2] & 255) << 8) | ((b2 & 255) << 16) | ((b & 255) << 24));
                                i6 += 4;
                                bArr = bArr6;
                                i4 = 0;
                                i3 = -1;
                            }
                        }
                        if (gbVar != null) {
                            gbVar.m5515();
                        }
                        d43.m4387(r6);
                        gg0Var2 = gg0Var;
                        mg0Var.f9611 = gg0Var2;
                        z2 = true;
                        if (file3.length() > j) {
                        }
                        if (z2) {
                            return;
                        } else {
                            return;
                        }
                    }
                } catch (Throwable th10) {
                    th = th10;
                    randomAccessFile = null;
                }
                mg0Var.f9611 = gg0Var2;
                z2 = true;
            }
            try {
                if (file3.length() > j) {
                    try {
                        RandomAccessFile randomAccessFile4 = new RandomAccessFile(file3, "r");
                        try {
                            byte[] bArr7 = new byte[(int) randomAccessFile4.length()];
                            randomAccessFile4.readFully(bArr7);
                            d43.m4387(randomAccessFile4);
                            gbVar2 = new gb(bArr7);
                            try {
                                mg0Var.f9618 = fy.m5457(gbVar2, gbVar2.m5509() != 20);
                                gbVar2.m5515();
                                z2 = true;
                            } catch (Throwable th11) {
                                th = th11;
                                d43.m4387(randomAccessFile2);
                                if (gbVar2 != null) {
                                    gbVar2.m5515();
                                }
                                throw th;
                            }
                        } catch (Throwable th12) {
                            th = th12;
                            randomAccessFile2 = randomAccessFile4;
                            gbVar2 = null;
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        gbVar2 = null;
                    }
                }
                if (z2 || !z) {
                    return;
                }
                mw.m7326("Source files parsing required");
            } finally {
                if (mg0Var.f9618 == null) {
                    mg0Var.f9618 = new fy(new ArrayList(0), l50Var);
                }
                atomicBoolean2.set(true);
            }
        } finally {
            if (mg0Var.f9616 == null) {
                i2 = 0;
                mg0Var.f9616 = new p7(new ArrayList(0), l50Var, iBadFilter);
            } else {
                i2 = 0;
            }
            if (mg0Var.f9614 == null) {
                mg0Var.f9614 = new p7(new ArrayList(i2), l50Var, iBadFilter);
            }
            if (mg0Var.f9615 == null) {
                mg0Var.f9615 = new p7(new ArrayList(i2), l50Var, iBadFilter);
            }
            if (mg0Var.f9619 == null) {
                mg0Var.f9619 = new p7(new ArrayList(i2), l50Var, iBadFilter);
            }
            if (mg0Var.f9620 == null) {
                mg0Var.f9620 = new p7(new ArrayList(i2), l50Var, iBadFilter);
            }
            if (mg0Var.f9617 == null) {
                mg0Var.f9617 = new p7(new ArrayList(i2), l50Var, iBadFilter);
            }
            if (mg0Var.f9611 == null) {
                mg0Var.f9611 = new gg0(i2);
            }
            atomicBoolean.set(true);
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static void m7231(File file) {
        if (!file.exists() || file.delete()) {
            return;
        }
        hb1.m5790(file.getName(), "Unable to delete ");
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static void m7232(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        file.delete();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static cp1 m7233(cp1 cp1Var, cp1 cp1Var2) {
        if (cp1Var != null) {
            fp1 fp1Var = cp1Var.f3812;
            int i2 = fp1Var != null ? fp1Var.f5701 : 0;
            fp1 fp1Var2 = cp1Var2.f3812;
            int i3 = fp1Var2 != null ? fp1Var2.f5701 : 0;
            if (i3 == i2) {
                int compareTo = d43.m4429(cp1Var2.f3818).compareTo(d43.m4429(cp1Var.f3818));
                if (compareTo != 0) {
                    if (compareTo >= 0) {
                        return cp1Var;
                    }
                } else if (cp1Var2.m4042() >= cp1Var.m4042()) {
                    return cp1Var;
                }
            } else if (i3 <= i2) {
                return cp1Var;
            }
        }
        return cp1Var2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m7234(cp1 cp1Var, List list, List list2, List list3, List list4, List list5, List list6) {
        int m7222 = m7222(cp1Var);
        if (m7222 == 0) {
            list5.add(cp1Var);
            return;
        }
        if (m7222 == 1) {
            list2.add(cp1Var);
            return;
        }
        if (m7222 == 2) {
            list3.add(cp1Var);
            return;
        }
        if (m7222 == 3) {
            list4.add(cp1Var);
        } else if (m7222 != 5) {
            list.add(cp1Var);
        } else {
            list6.add(cp1Var);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m7235(File file) {
        for (int i2 = 0; i2 < 7; i2++) {
            m7229(new File(file, f9608[i2]));
        }
        m7229(new File(file, "ab_raw_filters.tmp"));
        for (int i3 = 0; i3 <= 5; i3++) {
            m7229(new File(file, f30.m5269(i3, "ab_selected_bucket_pairs_", ".tmp")));
            m7229(new File(file, f30.m5269(i3, "ab_tokens_lookup_", ".tmp")));
            m7229(new File(file, f30.m5269(i3, "ab_bucket_index_", ".tmp")));
        }
        for (int i4 = 0; i4 <= 4; i4++) {
            m7229(new File(file, f30.m5269(i4, "ab_cosmetic_selected_bucket_pairs_", ".tmp")));
            m7229(new File(file, f30.m5269(i4, "ab_cosmetic_tokens_lookup_", ".tmp")));
            m7229(new File(file, f30.m5269(i4, "ab_cosmetic_bucket_index_", ".tmp")));
        }
        for (int i5 = 0; i5 < 3; i5++) {
            String str = f9606[i5];
            File file2 = new File(file, str);
            m7229(m7241(file2));
            File file3 = new File(file, vs1.m9737(str, ".bak"));
            if (file3.exists()) {
                if (file2.exists()) {
                    m7229(file3);
                } else {
                    file3.renameTo(file2);
                }
            }
        }
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static FileLock m7236(FileChannel fileChannel, xw0 xw0Var) {
        while (!xw0Var.isCancelled()) {
            try {
                FileLock tryLock = fileChannel.tryLock();
                if (tryLock != null) {
                    return tryLock;
                }
            } catch (OverlappingFileLockException unused) {
            }
            try {
                Thread.sleep(50L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                InterruptedIOException interruptedIOException = new InterruptedIOException("Interrupted while waiting for the filter compile lock");
                interruptedIOException.initCause(e);
                throw interruptedIOException;
            }
        }
        return null;
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static boolean m7237(xw0 xw0Var) {
        while (!xw0Var.isCancelled()) {
            try {
                if (f9607.tryLock(50L, TimeUnit.MILLISECONDS)) {
                    return true;
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                InterruptedIOException interruptedIOException = new InterruptedIOException("Interrupted while waiting for the filter compile lock");
                interruptedIOException.initCause(e);
                throw interruptedIOException;
            }
        }
        return false;
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static void m7238(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static int m7239(int i2, boolean z) {
        return ((i2 ^ (((((i2 >>> 6) ^ (i2 >>> 12)) ^ (i2 >>> 18)) ^ (i2 >>> 24)) ^ (i2 >>> 30))) & 63) | (z ? 64 : 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0081, code lost:
    
        if (r7 != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0083, code lost:
    
        m7228(r3, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0086, code lost:
    
        if (r5 == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0089, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x008a, code lost:
    
        if (r4 >= 3) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x008c, code lost:
    
        r7 = r8[r4];
        r7 = new java.io.File[]{new java.io.File(r13, r7), new java.io.File(r13, r7 + ".bak")};
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00af, code lost:
    
        if (r10 >= 2) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b3, code lost:
    
        m7232(r7[r10]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00b9, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00bc, code lost:
    
        m7228(r3, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00bf, code lost:
    
        if (r5 == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c1, code lost:
    
        r0.unlock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:?, code lost:
    
        return false;
     */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e9  */
    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m7240(Context context) {
        RandomAccessFile randomAccessFile;
        ReentrantLock reentrantLock = f9607;
        boolean z = false;
        try {
            Context context2 = d43.f4112;
            if (context == null) {
                context = context2;
            }
            File filesDir = context.getFilesDir();
            l50 l50Var = new l50(21);
            boolean m7237 = m7237(l50Var);
            if (m7237) {
                try {
                    randomAccessFile = new RandomAccessFile(new File(filesDir, "ab_filter_compile.lock"), "rw");
                    try {
                        try {
                            FileLock m7236 = m7236(randomAccessFile.getChannel(), l50Var);
                            if (m7236 != null) {
                                int i2 = 0;
                                boolean z2 = false;
                                while (true) {
                                    String[] strArr = f9606;
                                    if (i2 >= 3) {
                                        break;
                                    }
                                    String str = strArr[i2];
                                    File file = new File(filesDir, str);
                                    if (!str.equals("abnfp.bin")) {
                                        str.equals("abcfp.bin");
                                    }
                                    try {
                                        if (file.exists()) {
                                            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
                                            try {
                                                if (randomAccessFile2.readInt() != 20) {
                                                    z2 = true;
                                                }
                                                randomAccessFile2.close();
                                            } catch (Throwable th) {
                                                try {
                                                    randomAccessFile2.close();
                                                } catch (Throwable th2) {
                                                    th.addSuppressed(th2);
                                                }
                                                throw th;
                                                break;
                                            }
                                        } else {
                                            continue;
                                        }
                                    } catch (IOException | SecurityException unused) {
                                        z2 = true;
                                    }
                                    i2++;
                                }
                            } else {
                                m7228(m7236, randomAccessFile);
                                if (!m7237) {
                                    return true;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            z = m7237;
                            m7228(null, randomAccessFile);
                            if (z) {
                            }
                            throw th;
                        }
                    } catch (Exception e) {
                        e = e;
                        z = m7237;
                        try {
                            e.printStackTrace();
                            m7228(null, randomAccessFile);
                            if (!z) {
                                return true;
                            }
                            reentrantLock.unlock();
                            return true;
                        } catch (Throwable th4) {
                            th = th4;
                            m7228(null, randomAccessFile);
                            if (z) {
                                reentrantLock.unlock();
                            }
                            throw th;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    randomAccessFile = null;
                } catch (Throwable th5) {
                    th = th5;
                    randomAccessFile = null;
                }
            } else if (!m7237) {
                return true;
            }
        } catch (Exception e3) {
            e = e3;
            randomAccessFile = null;
        } catch (Throwable th6) {
            th = th6;
            randomAccessFile = null;
        }
        reentrantLock.unlock();
        return true;
        int i3 = i3 + 1;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static File m7241(File file) {
        return new File(file.getParentFile(), file.getName() + ".tmp");
    }

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public static void m7242(BufferedOutputStream bufferedOutputStream, int i2) {
        bufferedOutputStream.write((byte) (i2 >>> 24));
        bufferedOutputStream.write((byte) (i2 >>> 16));
        bufferedOutputStream.write((byte) (i2 >>> 8));
        bufferedOutputStream.write((byte) i2);
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public static void m7243(RandomAccessFile randomAccessFile, int i2, int i3) {
        randomAccessFile.seek(i2 << 2);
        randomAccessFile.write((byte) (i3 >>> 24));
        randomAccessFile.write((byte) (i3 >>> 16));
        randomAccessFile.write((byte) (i3 >>> 8));
        randomAccessFile.write((byte) i3);
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public static void m7244(RandomAccessFile randomAccessFile, int i2, File file) {
        FileInputStream fileInputStream;
        long j = i2 << 2;
        long length = file.length();
        if (length != j) {
            throw new IOException("Unexpected uint32 temp length. expected=" + j + ", actual=" + length);
        }
        randomAccessFile.write(e.m4986(i2));
        byte[] bArr = new byte[8192];
        try {
            fileInputStream = new FileInputStream(file);
            while (true) {
                try {
                    int read = fileInputStream.read(bArr);
                    if (read == -1) {
                        d43.m4387(fileInputStream);
                        return;
                    }
                    randomAccessFile.write(bArr, 0, read);
                } catch (Throwable th) {
                    th = th;
                    d43.m4387(fileInputStream);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static void m7245(RandomAccessFile randomAccessFile, int i2, z80 z80Var) {
        gb gbVar;
        try {
            gbVar = new gb(new byte[i2]);
            try {
                z80Var.m10335(gbVar);
                int i3 = gbVar.f6061;
                ql qlVar = (ql) gbVar.f6062;
                int i4 = qlVar.f12365;
                byte[] bArr = qlVar.f12364;
                if (i3 < i4) {
                    randomAccessFile.write(bArr, 0, i3);
                } else {
                    randomAccessFile.write(bArr);
                }
                gbVar.m5515();
            } catch (Throwable th) {
                th = th;
                if (gbVar != null) {
                    gbVar.m5515();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            gbVar = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00bc A[Catch: all -> 0x061e, TryCatch #10 {all -> 0x061e, blocks: (B:348:0x0073, B:12:0x0094, B:13:0x00b6, B:15:0x00bc, B:16:0x00c6, B:18:0x00cc, B:40:0x0115), top: B:347:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0115 A[Catch: all -> 0x061e, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x061e, blocks: (B:348:0x0073, B:12:0x0094, B:13:0x00b6, B:15:0x00bc, B:16:0x00c6, B:18:0x00cc, B:40:0x0115), top: B:347:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x067e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x06a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O(Context context, xw0 xw0Var) {
        xw0 xw0Var2;
        AtomicBoolean atomicBoolean;
        AtomicBoolean atomicBoolean2;
        IBadFilter iBadFilter;
        int i2;
        IBadFilter iBadFilter2;
        AtomicBoolean atomicBoolean3;
        AtomicBoolean atomicBoolean4;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        HashMap hashMap;
        Iterator it;
        int i3;
        fy fyVar;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        IBadFilter iBadFilter3;
        int i11;
        zj0 m8972;
        ArrayList arrayList5;
        IBadFilter iBadFilter4 = this.f9613;
        AtomicBoolean atomicBoolean5 = this.f9622;
        atomicBoolean5.set(false);
        AtomicBoolean atomicBoolean6 = this.f9621;
        atomicBoolean6.set(false);
        try {
            int m4671 = d43.m4671(context);
            this.f9609 = false;
            this.f9610.m5547();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            ArrayList arrayList9 = new ArrayList();
            try {
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                atomicBoolean2 = atomicBoolean6;
                try {
                    ArrayList arrayList12 = new ArrayList();
                    gg0 gg0Var = new gg0();
                    AdblockerListSource m7363 = mz.m7342(context).m7363(d43.f4098);
                    try {
                        if (m7363 != null) {
                            try {
                                if (m7363.isEnabled()) {
                                    d43.m4460(context);
                                    iBadFilter2 = iBadFilter4;
                                    atomicBoolean3 = atomicBoolean5;
                                    atomicBoolean4 = atomicBoolean2;
                                    try {
                                        m7258(context, m7363, xw0Var, m4671, arrayList6, arrayList7, arrayList8, arrayList9, arrayList10, arrayList11, arrayList12, gg0Var, true, null, null);
                                        arrayList = arrayList12;
                                        xw0Var2 = xw0Var;
                                        arrayList2 = arrayList6;
                                        arrayList3 = arrayList8;
                                        arrayList4 = arrayList10;
                                    } catch (Throwable th) {
                                        th = th;
                                        xw0Var2 = xw0Var;
                                        iBadFilter = iBadFilter2;
                                        atomicBoolean = atomicBoolean3;
                                        atomicBoolean2 = atomicBoolean4;
                                        if (this.f9616 == null) {
                                        }
                                        if (this.f9614 == null) {
                                        }
                                        if (this.f9615 == null) {
                                        }
                                        if (this.f9619 == null) {
                                        }
                                        if (this.f9620 == null) {
                                        }
                                        if (this.f9617 == null) {
                                        }
                                        if (this.f9611 == null) {
                                        }
                                        if (this.f9618 == null) {
                                        }
                                        atomicBoolean.set(true);
                                        atomicBoolean2.set(true);
                                        throw th;
                                    }
                                    try {
                                        this.f9610.m5547();
                                        hashMap = new HashMap();
                                        it = Arrays.asList(arrayList2, arrayList7, arrayList3, arrayList9, arrayList4, arrayList11).iterator();
                                        while (it.hasNext()) {
                                            for (cp1 cp1Var : (List) it.next()) {
                                                hashMap.put(Integer.valueOf(cp1Var.m4042()), cp1Var);
                                            }
                                        }
                                        if (d43.m4265() && (m8972 = rz0.m8972(context)) != null) {
                                            try {
                                                arrayList5 = arrayList;
                                                try {
                                                    dg0 dg0Var = new dg0(this, gg0Var, hashMap, arrayList2, arrayList7, arrayList3, arrayList9, arrayList4, arrayList11, m4671, arrayList5);
                                                    gg0Var = gg0Var;
                                                    arrayList = arrayList5;
                                                    arrayList11 = arrayList11;
                                                    arrayList9 = arrayList9;
                                                    arrayList7 = arrayList7;
                                                    m8972.m10389(dg0Var, xw0Var2);
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    gg0Var = gg0Var;
                                                    arrayList = arrayList5;
                                                    arrayList11 = arrayList11;
                                                    arrayList9 = arrayList9;
                                                    arrayList7 = arrayList7;
                                                    m7238(th);
                                                    th.printStackTrace();
                                                    if (xw0Var2.isCancelled()) {
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                            }
                                        }
                                        if (xw0Var2.isCancelled()) {
                                            arrayList.clear();
                                            if (this.f9616 == null) {
                                                i11 = 0;
                                                iBadFilter3 = iBadFilter2;
                                                this.f9616 = new p7(new ArrayList(0), xw0Var2, iBadFilter3);
                                            } else {
                                                iBadFilter3 = iBadFilter2;
                                                i11 = 0;
                                            }
                                            if (this.f9614 == null) {
                                                this.f9614 = new p7(new ArrayList(i11), xw0Var2, iBadFilter3);
                                            }
                                            if (this.f9615 == null) {
                                                this.f9615 = new p7(new ArrayList(i11), xw0Var2, iBadFilter3);
                                            }
                                            if (this.f9619 == null) {
                                                this.f9619 = new p7(new ArrayList(i11), xw0Var2, iBadFilter3);
                                            }
                                            if (this.f9620 == null) {
                                                this.f9620 = new p7(new ArrayList(i11), xw0Var2, iBadFilter3);
                                            }
                                            if (this.f9617 == null) {
                                                this.f9617 = new p7(new ArrayList(i11), xw0Var2, iBadFilter3);
                                            }
                                            if (this.f9611 == null) {
                                                this.f9611 = new gg0(i11);
                                            }
                                            if (this.f9618 == null) {
                                                fyVar = new fy(new ArrayList(i11), xw0Var2);
                                                this.f9618 = fyVar;
                                            }
                                            atomicBoolean3.set(true);
                                            atomicBoolean4.set(true);
                                            return;
                                        }
                                        iBadFilter = iBadFilter2;
                                        try {
                                            this.f9616 = new p7(arrayList4, xw0Var2, iBadFilter);
                                            try {
                                                if (xw0Var2.isCancelled()) {
                                                    arrayList.clear();
                                                    if (this.f9616 == null) {
                                                        i10 = 0;
                                                        this.f9616 = new p7(new ArrayList(0), xw0Var2, iBadFilter);
                                                    } else {
                                                        i10 = 0;
                                                    }
                                                    if (this.f9614 == null) {
                                                        this.f9614 = new p7(new ArrayList(i10), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9615 == null) {
                                                        this.f9615 = new p7(new ArrayList(i10), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9619 == null) {
                                                        this.f9619 = new p7(new ArrayList(i10), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9620 == null) {
                                                        this.f9620 = new p7(new ArrayList(i10), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9617 == null) {
                                                        this.f9617 = new p7(new ArrayList(i10), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9611 == null) {
                                                        this.f9611 = new gg0(i10);
                                                    }
                                                    if (this.f9618 == null) {
                                                        fyVar = new fy(new ArrayList(i10), xw0Var2);
                                                        this.f9618 = fyVar;
                                                    }
                                                    atomicBoolean3.set(true);
                                                    atomicBoolean4.set(true);
                                                    return;
                                                }
                                                this.f9614 = new p7(arrayList7, xw0Var2, iBadFilter);
                                                if (xw0Var2.isCancelled()) {
                                                    arrayList.clear();
                                                    if (this.f9616 == null) {
                                                        i9 = 0;
                                                        this.f9616 = new p7(new ArrayList(0), xw0Var2, iBadFilter);
                                                    } else {
                                                        i9 = 0;
                                                    }
                                                    if (this.f9614 == null) {
                                                        this.f9614 = new p7(new ArrayList(i9), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9615 == null) {
                                                        this.f9615 = new p7(new ArrayList(i9), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9619 == null) {
                                                        this.f9619 = new p7(new ArrayList(i9), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9620 == null) {
                                                        this.f9620 = new p7(new ArrayList(i9), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9617 == null) {
                                                        this.f9617 = new p7(new ArrayList(i9), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9611 == null) {
                                                        this.f9611 = new gg0(i9);
                                                    }
                                                    if (this.f9618 == null) {
                                                        fyVar = new fy(new ArrayList(i9), xw0Var2);
                                                        this.f9618 = fyVar;
                                                    }
                                                    atomicBoolean3.set(true);
                                                    atomicBoolean4.set(true);
                                                    return;
                                                }
                                                this.f9615 = new p7(arrayList3, xw0Var2, iBadFilter);
                                                if (xw0Var2.isCancelled()) {
                                                    arrayList.clear();
                                                    if (this.f9616 == null) {
                                                        i8 = 0;
                                                        this.f9616 = new p7(new ArrayList(0), xw0Var2, iBadFilter);
                                                    } else {
                                                        i8 = 0;
                                                    }
                                                    if (this.f9614 == null) {
                                                        this.f9614 = new p7(new ArrayList(i8), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9615 == null) {
                                                        this.f9615 = new p7(new ArrayList(i8), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9619 == null) {
                                                        this.f9619 = new p7(new ArrayList(i8), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9620 == null) {
                                                        this.f9620 = new p7(new ArrayList(i8), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9617 == null) {
                                                        this.f9617 = new p7(new ArrayList(i8), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9611 == null) {
                                                        this.f9611 = new gg0(i8);
                                                    }
                                                    if (this.f9618 == null) {
                                                        fyVar = new fy(new ArrayList(i8), xw0Var2);
                                                        this.f9618 = fyVar;
                                                    }
                                                    atomicBoolean3.set(true);
                                                    atomicBoolean4.set(true);
                                                    return;
                                                }
                                                this.f9619 = new p7(arrayList9, xw0Var2, iBadFilter);
                                                if (xw0Var2.isCancelled()) {
                                                    arrayList.clear();
                                                    if (this.f9616 == null) {
                                                        i7 = 0;
                                                        this.f9616 = new p7(new ArrayList(0), xw0Var2, iBadFilter);
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    if (this.f9614 == null) {
                                                        this.f9614 = new p7(new ArrayList(i7), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9615 == null) {
                                                        this.f9615 = new p7(new ArrayList(i7), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9619 == null) {
                                                        this.f9619 = new p7(new ArrayList(i7), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9620 == null) {
                                                        this.f9620 = new p7(new ArrayList(i7), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9617 == null) {
                                                        this.f9617 = new p7(new ArrayList(i7), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9611 == null) {
                                                        this.f9611 = new gg0(i7);
                                                    }
                                                    if (this.f9618 == null) {
                                                        fyVar = new fy(new ArrayList(i7), xw0Var2);
                                                        this.f9618 = fyVar;
                                                    }
                                                    atomicBoolean3.set(true);
                                                    atomicBoolean4.set(true);
                                                    return;
                                                }
                                                this.f9620 = new p7(arrayList2, xw0Var2, iBadFilter);
                                                if (xw0Var2.isCancelled()) {
                                                    arrayList.clear();
                                                    if (this.f9616 == null) {
                                                        i6 = 0;
                                                        this.f9616 = new p7(new ArrayList(0), xw0Var2, iBadFilter);
                                                    } else {
                                                        i6 = 0;
                                                    }
                                                    if (this.f9614 == null) {
                                                        this.f9614 = new p7(new ArrayList(i6), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9615 == null) {
                                                        this.f9615 = new p7(new ArrayList(i6), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9619 == null) {
                                                        this.f9619 = new p7(new ArrayList(i6), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9620 == null) {
                                                        this.f9620 = new p7(new ArrayList(i6), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9617 == null) {
                                                        this.f9617 = new p7(new ArrayList(i6), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9611 == null) {
                                                        this.f9611 = new gg0(i6);
                                                    }
                                                    if (this.f9618 == null) {
                                                        fyVar = new fy(new ArrayList(i6), xw0Var2);
                                                        this.f9618 = fyVar;
                                                    }
                                                    atomicBoolean3.set(true);
                                                    atomicBoolean4.set(true);
                                                    return;
                                                }
                                                this.f9617 = new p7(arrayList11, xw0Var2, iBadFilter);
                                                if (xw0Var2.isCancelled()) {
                                                    arrayList.clear();
                                                    if (this.f9616 == null) {
                                                        i5 = 0;
                                                        this.f9616 = new p7(new ArrayList(0), xw0Var2, iBadFilter);
                                                    } else {
                                                        i5 = 0;
                                                    }
                                                    if (this.f9614 == null) {
                                                        this.f9614 = new p7(new ArrayList(i5), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9615 == null) {
                                                        this.f9615 = new p7(new ArrayList(i5), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9619 == null) {
                                                        this.f9619 = new p7(new ArrayList(i5), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9620 == null) {
                                                        this.f9620 = new p7(new ArrayList(i5), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9617 == null) {
                                                        this.f9617 = new p7(new ArrayList(i5), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9611 == null) {
                                                        this.f9611 = new gg0(i5);
                                                    }
                                                    if (this.f9618 == null) {
                                                        fyVar = new fy(new ArrayList(i5), xw0Var2);
                                                        this.f9618 = fyVar;
                                                    }
                                                    atomicBoolean3.set(true);
                                                    atomicBoolean4.set(true);
                                                    return;
                                                }
                                                this.f9611 = gg0Var;
                                                if (xw0Var2.isCancelled()) {
                                                    arrayList.clear();
                                                    if (this.f9616 == null) {
                                                        i4 = 0;
                                                        this.f9616 = new p7(new ArrayList(0), xw0Var2, iBadFilter);
                                                    } else {
                                                        i4 = 0;
                                                    }
                                                    if (this.f9614 == null) {
                                                        this.f9614 = new p7(new ArrayList(i4), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9615 == null) {
                                                        this.f9615 = new p7(new ArrayList(i4), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9619 == null) {
                                                        this.f9619 = new p7(new ArrayList(i4), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9620 == null) {
                                                        this.f9620 = new p7(new ArrayList(i4), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9617 == null) {
                                                        this.f9617 = new p7(new ArrayList(i4), xw0Var2, iBadFilter);
                                                    }
                                                    if (this.f9611 == null) {
                                                        this.f9611 = new gg0(i4);
                                                    }
                                                    if (this.f9618 == null) {
                                                        fyVar = new fy(new ArrayList(i4), xw0Var2);
                                                        this.f9618 = fyVar;
                                                    }
                                                    atomicBoolean3.set(true);
                                                    atomicBoolean4.set(true);
                                                    return;
                                                }
                                                this.f9618 = new fy(arrayList, xw0Var2);
                                                arrayList.clear();
                                                if (this.f9616 == null) {
                                                    i3 = 0;
                                                    this.f9616 = new p7(new ArrayList(0), xw0Var2, iBadFilter);
                                                } else {
                                                    i3 = 0;
                                                }
                                                if (this.f9614 == null) {
                                                    this.f9614 = new p7(new ArrayList(i3), xw0Var2, iBadFilter);
                                                }
                                                if (this.f9615 == null) {
                                                    this.f9615 = new p7(new ArrayList(i3), xw0Var2, iBadFilter);
                                                }
                                                if (this.f9619 == null) {
                                                    this.f9619 = new p7(new ArrayList(i3), xw0Var2, iBadFilter);
                                                }
                                                if (this.f9620 == null) {
                                                    this.f9620 = new p7(new ArrayList(i3), xw0Var2, iBadFilter);
                                                }
                                                if (this.f9617 == null) {
                                                    this.f9617 = new p7(new ArrayList(i3), xw0Var2, iBadFilter);
                                                }
                                                if (this.f9611 == null) {
                                                    this.f9611 = new gg0(i3);
                                                }
                                                if (this.f9618 == null) {
                                                    fyVar = new fy(new ArrayList(i3), xw0Var2);
                                                    this.f9618 = fyVar;
                                                }
                                                atomicBoolean3.set(true);
                                                atomicBoolean4.set(true);
                                                return;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                atomicBoolean = atomicBoolean3;
                                                atomicBoolean2 = atomicBoolean4;
                                                if (this.f9616 == null) {
                                                }
                                                if (this.f9614 == null) {
                                                }
                                                if (this.f9615 == null) {
                                                }
                                                if (this.f9619 == null) {
                                                }
                                                if (this.f9620 == null) {
                                                }
                                                if (this.f9617 == null) {
                                                }
                                                if (this.f9611 == null) {
                                                }
                                                if (this.f9618 == null) {
                                                }
                                                atomicBoolean.set(true);
                                                atomicBoolean2.set(true);
                                                throw th;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            atomicBoolean = atomicBoolean3;
                                            atomicBoolean2 = atomicBoolean4;
                                            try {
                                                arrayList.clear();
                                                throw th;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                if (this.f9616 == null) {
                                                }
                                                if (this.f9614 == null) {
                                                }
                                                if (this.f9615 == null) {
                                                }
                                                if (this.f9619 == null) {
                                                }
                                                if (this.f9620 == null) {
                                                }
                                                if (this.f9617 == null) {
                                                }
                                                if (this.f9611 == null) {
                                                }
                                                if (this.f9618 == null) {
                                                }
                                                atomicBoolean.set(true);
                                                atomicBoolean2.set(true);
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        iBadFilter = iBadFilter2;
                                        atomicBoolean = atomicBoolean3;
                                        atomicBoolean2 = atomicBoolean4;
                                        if (this.f9616 == null) {
                                        }
                                        if (this.f9614 == null) {
                                        }
                                        if (this.f9615 == null) {
                                        }
                                        if (this.f9619 == null) {
                                        }
                                        if (this.f9620 == null) {
                                        }
                                        if (this.f9617 == null) {
                                        }
                                        if (this.f9611 == null) {
                                        }
                                        if (this.f9618 == null) {
                                        }
                                        atomicBoolean.set(true);
                                        atomicBoolean2.set(true);
                                        throw th;
                                    }
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                xw0Var2 = xw0Var;
                                iBadFilter2 = iBadFilter4;
                                atomicBoolean3 = atomicBoolean5;
                                atomicBoolean4 = atomicBoolean2;
                            }
                        }
                        if (d43.m4265()) {
                            arrayList5 = arrayList;
                            dg0 dg0Var2 = new dg0(this, gg0Var, hashMap, arrayList2, arrayList7, arrayList3, arrayList9, arrayList4, arrayList11, m4671, arrayList5);
                            gg0Var = gg0Var;
                            arrayList = arrayList5;
                            arrayList11 = arrayList11;
                            arrayList9 = arrayList9;
                            arrayList7 = arrayList7;
                            m8972.m10389(dg0Var2, xw0Var2);
                        }
                        if (xw0Var2.isCancelled()) {
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        iBadFilter = iBadFilter2;
                    }
                    iBadFilter2 = iBadFilter4;
                    atomicBoolean3 = atomicBoolean5;
                    arrayList2 = arrayList6;
                    arrayList3 = arrayList8;
                    arrayList4 = arrayList10;
                    arrayList = arrayList12;
                    atomicBoolean4 = atomicBoolean2;
                    xw0Var2 = xw0Var;
                    hashMap = new HashMap();
                    it = Arrays.asList(arrayList2, arrayList7, arrayList3, arrayList9, arrayList4, arrayList11).iterator();
                    while (it.hasNext()) {
                    }
                } catch (Throwable th10) {
                    th = th10;
                    xw0Var2 = xw0Var;
                    atomicBoolean = atomicBoolean5;
                    iBadFilter = iBadFilter4;
                    if (this.f9616 == null) {
                        i2 = 0;
                        this.f9616 = new p7(new ArrayList(0), xw0Var2, iBadFilter);
                    } else {
                        i2 = 0;
                    }
                    if (this.f9614 == null) {
                        this.f9614 = new p7(new ArrayList(i2), xw0Var2, iBadFilter);
                    }
                    if (this.f9615 == null) {
                        this.f9615 = new p7(new ArrayList(i2), xw0Var2, iBadFilter);
                    }
                    if (this.f9619 == null) {
                        this.f9619 = new p7(new ArrayList(i2), xw0Var2, iBadFilter);
                    }
                    if (this.f9620 == null) {
                        this.f9620 = new p7(new ArrayList(i2), xw0Var2, iBadFilter);
                    }
                    if (this.f9617 == null) {
                        this.f9617 = new p7(new ArrayList(i2), xw0Var2, iBadFilter);
                    }
                    if (this.f9611 == null) {
                        this.f9611 = new gg0(i2);
                    }
                    if (this.f9618 == null) {
                        this.f9618 = new fy(new ArrayList(i2), xw0Var2);
                    }
                    atomicBoolean.set(true);
                    atomicBoolean2.set(true);
                    throw th;
                }
            } catch (Throwable th11) {
                th = th11;
                atomicBoolean = atomicBoolean5;
                atomicBoolean2 = atomicBoolean6;
                xw0Var2 = xw0Var;
            }
        } catch (Throwable th12) {
            th = th12;
            xw0Var2 = xw0Var;
            atomicBoolean = atomicBoolean5;
            atomicBoolean2 = atomicBoolean6;
        }
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final lt1 m7246(a52 a52Var, boolean z, ArrayList arrayList) {
        if (this.f9622.get()) {
            Iterator it = arrayList.iterator();
            int i2 = 0;
            cp1 cp1Var = null;
            while (it.hasNext()) {
                cp1 cp1Var2 = (cp1) it.next();
                if (cp1Var2.O()) {
                    fp1 fp1Var = cp1Var2.f3812;
                    if (fp1Var != null && (fp1Var.f5705 & 16) != 0) {
                        i2 |= 2;
                        if (cp1Var == null) {
                            cp1Var = cp1Var2;
                        }
                    }
                    if (fp1Var != null && (fp1Var.f5705 & 8) != 0) {
                        i2 |= 4;
                    }
                }
            }
            p7 p7Var = this.f9614;
            if (z && p7Var != null) {
                l50 l50Var = new l50(22);
                AtomicReference atomicReference = new AtomicReference();
                ((m62) p7Var.f11547).m7177(a52Var.m3337(), new g4(p7Var, l50Var, a52Var, atomicReference, 16));
                cp1 cp1Var3 = (cp1) atomicReference.get();
                if (cp1Var3 != null) {
                    i2 |= 1;
                    cp1Var = cp1Var3;
                }
            }
            if (i2 != 0) {
                return new lt1(i2, cp1Var);
            }
        }
        return lt1.f9144;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final synchronized void m7247() {
        this.f9610 = new gg0();
        p7 p7Var = this.f9616;
        if (p7Var != null) {
            p7Var.m8089();
        }
        p7 p7Var2 = this.f9614;
        if (p7Var2 != null) {
            p7Var2.m8089();
        }
        p7 p7Var3 = this.f9615;
        if (p7Var3 != null) {
            p7Var3.m8089();
        }
        p7 p7Var4 = this.f9619;
        if (p7Var4 != null) {
            p7Var4.m8089();
        }
        p7 p7Var5 = this.f9620;
        if (p7Var5 != null) {
            p7Var5.m8089();
        }
        p7 p7Var6 = this.f9617;
        if (p7Var6 != null) {
            p7Var6.m8089();
        }
        gg0 gg0Var = this.f9611;
        if (gg0Var != null) {
            gg0Var.m5547();
        }
        fy fyVar = this.f9618;
        if (fyVar != null) {
            fyVar.m5460();
        }
        this.f9623.clear();
        this.f9616 = null;
        this.f9614 = null;
        this.f9615 = null;
        this.f9619 = null;
        this.f9620 = null;
        this.f9617 = null;
        this.f9611 = null;
        this.f9618 = null;
        this.f9622.set(false);
        this.f9621.set(false);
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final ArrayList m7248(a52 a52Var) {
        p7 p7Var = this.f9616;
        ArrayList m8097 = p7Var != null ? p7Var.m8097(a52Var) : new ArrayList(0);
        for (int size = m8097.size() - 1; size >= 0; size--) {
            if (!((cp1) m8097.get(size)).O()) {
                m8097.remove(size);
            }
        }
        return m8097;
    }

    /* JADX WARN: Type inference failed for: r12v11, types: [i.gy, java.lang.Object] */
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final gy m7249(a52 a52Var, List list, boolean z, boolean z2, mm mmVar) {
        int i2;
        String str;
        if (!this.f9621.get() || this.f9618 == null || a52Var == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        boolean z3 = true;
        while (true) {
            i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            cp1 cp1Var = (cp1) it.next();
            if (cp1Var.f3824) {
                z = false;
            }
            if (e.m4993(cp1Var.f3823, 2097152) && e.m4993(cp1Var.f3823, 524288)) {
                z2 = false;
                z3 = false;
            } else if (e.m4993(cp1Var.f3823, 2097152)) {
                arrayList2.add(cp1Var);
            } else if (e.m4993(cp1Var.f3823, 524288)) {
                arrayList.add(cp1Var);
            }
        }
        if (z2) {
            z2 = !e.m5009(arrayList);
        }
        if (z3) {
            z3 = !e.m5009(arrayList2);
        }
        fy fyVar = this.f9618;
        String m4429 = d43.m4429(a52Var.f2528);
        String str2 = a52Var.f2527;
        String str3 = a52Var.f2536;
        fyVar.getClass();
        rr rrVar = new rr(str2, m4429, str3);
        int[] iArr = (int[]) rrVar.f13003;
        ArrayList arrayList3 = new ArrayList();
        boolean z4 = z2 && !((HashMap) mmVar.f9696).isEmpty();
        fyVar.f5811.m7177(iArr, new s3(z3, rrVar, arrayList3));
        if (z4) {
            synchronized (fyVar) {
                fy.m5458(fyVar.f5810, rrVar, z2, arrayList3);
            }
        } else {
            fy.m5458(fyVar.m5459().f7401, rrVar, z2, arrayList3);
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        if (arrayList3.size() > 0) {
            mm mmVar2 = new mm();
            dy dyVar = new dy(rrVar, mmVar2, i2);
            fyVar.f5807.m7177(iArr, dyVar);
            Iterator it2 = fyVar.f5808.iterator();
            while (it2.hasNext()) {
                dyVar.mo4981((cy) it2.next());
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                cy cyVar = (cy) it3.next();
                if (cyVar.m4144()) {
                    if (z || cyVar.m4143()) {
                        if (!mmVar2.m7302(cyVar) && !mmVar.m7302(cyVar)) {
                            arrayList4.add(cyVar);
                        }
                    }
                } else if (!mmVar2.m7299(cyVar) && !mmVar.m7299(cyVar)) {
                    arrayList5.add(cyVar);
                }
            }
        }
        StringBuilder sb = new StringBuilder((!z2 || z4) ? "" : fyVar.m5459().f7402);
        if (arrayList5.size() > 0) {
            e.m4995(arrayList5, sb);
        }
        Pair pair = new Pair(arrayList4, sb.toString());
        LinkedHashSet linkedHashSet = new LinkedHashSet(((List) pair.getKey()).size());
        for (cy cyVar2 : (List) pair.getKey()) {
            String str4 = cyVar2.f3923;
            if (str4.startsWith("\u0003\u0001\u0002")) {
                str = str4.substring(3);
            } else {
                ct m4132 = cy.m4132(str4);
                if (m4132 == null && cyVar2.m4144()) {
                    if (!cy.m4126(str4) && !str4.startsWith("\u0001\u0002\u0003") && !str4.startsWith("\u0002\u0003\u0001") && !str4.startsWith("\u0003\u0001\u0002")) {
                        List list2 = Collections.EMPTY_LIST;
                        if (str4.indexOf(44) != -1) {
                            ArrayList arrayList6 = new ArrayList();
                            int i3 = 0;
                            for (int i4 = 0; i4 < str4.length(); i4++) {
                                if (str4.charAt(i4) == ',' && (i4 == 0 || str4.charAt(i4 - 1) != '\\')) {
                                    arrayList6.add(str4.substring(i3, i4));
                                    i3 = i4 + 1;
                                }
                            }
                            arrayList6.add(str4.substring(i3));
                            while (arrayList6.size() > 1 && ((String) vs1.m9742(1, arrayList6)).length() == 0) {
                                arrayList6.remove(arrayList6.size() - 1);
                            }
                            if (arrayList6.size() != 0 && !cy.m4126((CharSequence) arrayList6.get(0))) {
                                str4 = (String) arrayList6.get(0);
                                ArrayList arrayList7 = new ArrayList(arrayList6.size() - 1);
                                for (int i5 = 1; i5 < arrayList6.size(); i5++) {
                                    arrayList7.add(((String) arrayList6.get(i5)).replace("\\,", ",").trim());
                                }
                                list2 = arrayList7;
                            }
                        }
                        idm.internet.download.manager.adblocker.a m10901 = idm.internet.download.manager.adblocker.b.m10901(1, str4);
                        if (m10901 != null && !m10901.f18054) {
                            m4132 = new ct(1, m10901.f18056, list2);
                        }
                    }
                    m4132 = null;
                }
                if (m4132 != null) {
                    int i6 = m4132.f3841;
                    String str5 = (String) m4132.f3843;
                    List list3 = (List) m4132.f3842;
                    Object obj = idm.internet.download.manager.adblocker.b.f18059;
                    if (i6 != 0 && str5 != null && list3 != null) {
                        try {
                            idm.internet.download.manager.adblocker.a m109012 = idm.internet.download.manager.adblocker.b.m10901(i6, str5);
                            if (m109012 != null) {
                                StringBuilder sb2 = new StringBuilder(m109012.f18053.length() + 512);
                                if (i6 == 1 ? idm.internet.download.manager.adblocker.b.m10905(m109012, list3, sb2) : idm.internet.download.manager.adblocker.b.m10906(m109012, list3, sb2)) {
                                    str = sb2.toString();
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
                str = null;
            }
            if (str != null && str.length() != 0) {
                linkedHashSet.add(str);
            }
        }
        String[] strArr = linkedHashSet.size() > 0 ? (String[]) linkedHashSet.toArray(new String[0]) : null;
        String str6 = (String) pair.getValue();
        ?? obj2 = new Object();
        obj2.f6384 = strArr;
        obj2.f6383 = str6;
        return obj2;
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final void m7250(RandomAccessFile randomAccessFile, jg0 jg0Var, int i2, int i3, xw0 xw0Var) {
        randomAccessFile.write(e.m4986(i3));
        int[] iArr = new int[1];
        jg0Var.m6256(i2, xw0Var, new cg0(this, randomAccessFile, iArr));
        if (xw0Var.isCancelled() || iArr[0] == i3) {
            return;
        }
        StringBuilder m10439 = zw1.m10439(i3, "Network bad filter count changed while writing: expected ", ", got ");
        m10439.append(iArr[0]);
        throw new IOException(m10439.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009f  */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r6v2, types: [i.eg0, java.lang.Object] */
    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7251(File file, jg0 jg0Var, xw0 xw0Var) {
        mg0 mg0Var;
        Throwable th;
        RandomAccessFile randomAccessFile;
        eg0 eg0Var;
        File file2;
        fy fyVar;
        mg0 mg0Var2;
        try {
            ?? obj = new Object();
            obj.f5022 = new ArrayList();
            jg0Var.m6254(xw0Var, new z80(obj, 12));
            try {
                if (xw0Var.isCancelled()) {
                    obj.m5125();
                    fy fyVar2 = this.f9618;
                    if (fyVar2 != null) {
                        fyVar2.m5460();
                    }
                    this.f9618 = null;
                    HashMap hashMap = d43.O;
                    return;
                }
                File file3 = new File(file, "abcfp.bin");
                file2 = m7241(file3);
                try {
                    randomAccessFile = new RandomAccessFile(file2, "rw");
                    try {
                        randomAccessFile.setLength(0L);
                        randomAccessFile.write(e.m4987());
                        mg0Var2 = this;
                    } catch (Throwable th2) {
                        th = th2;
                        mg0Var2 = this;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    mg0Var2 = this;
                }
                try {
                    mg0Var2.m7266(randomAccessFile, jg0Var, file, obj, xw0Var);
                    if (xw0Var.isCancelled()) {
                        obj.m5125();
                        fy fyVar3 = mg0Var2.f9618;
                        if (fyVar3 != null) {
                            fyVar3.m5460();
                        }
                        mg0Var2.f9618 = null;
                        d43.m4387(randomAccessFile);
                        m7232(file2);
                        return;
                    }
                    d43.m4387(randomAccessFile);
                    try {
                        m7226(file2, file3);
                        obj.m5125();
                        fy fyVar4 = mg0Var2.f9618;
                        if (fyVar4 != null) {
                            fyVar4.m5460();
                        }
                        mg0Var2.f9618 = null;
                    } catch (Throwable th4) {
                        th = th4;
                        th = th;
                        randomAccessFile = null;
                        mg0Var = mg0Var2;
                        eg0Var = obj;
                        if (eg0Var != null) {
                            eg0Var.m5125();
                        }
                        fyVar = mg0Var.f9618;
                        if (fyVar != null) {
                            fyVar.m5460();
                        }
                        mg0Var.f9618 = null;
                        d43.m4387(randomAccessFile);
                        m7232(file2);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    th = th;
                    mg0Var = mg0Var2;
                    eg0Var = obj;
                    if (eg0Var != null) {
                    }
                    fyVar = mg0Var.f9618;
                    if (fyVar != null) {
                    }
                    mg0Var.f9618 = null;
                    d43.m4387(randomAccessFile);
                    m7232(file2);
                    throw th;
                }
            } catch (Throwable th6) {
                mg0Var = this;
                th = th6;
                randomAccessFile = null;
                file2 = null;
                eg0Var = obj;
            }
        } catch (Throwable th7) {
            mg0Var = this;
            th = th7;
            randomAccessFile = null;
            eg0Var = null;
            file2 = null;
        }
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final void m7252(File file, gg0 gg0Var) {
        Throwable th;
        File file2;
        File file3;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            file3 = new File(file, "abnhp.bin");
            file2 = m7241(file3);
            try {
                randomAccessFile = new RandomAccessFile(file2, "rw");
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            file2 = null;
        }
        try {
            randomAccessFile.setLength(0L);
            randomAccessFile.write(e.m4987());
            randomAccessFile.write(e.m4986(gg0Var.f6173));
            if (gg0Var.f6173 > 0) {
                gg0Var.m5563(randomAccessFile, new byte[8192]);
            }
            d43.m4387(randomAccessFile);
            m7226(file2, file3);
            gg0Var.m5547();
        } catch (Throwable th4) {
            th = th4;
            randomAccessFile2 = randomAccessFile;
            gg0Var.m5547();
            d43.m4387(randomAccessFile2);
            m7232(file2);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x0163, code lost:
    
        if (r10 != null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x01a1, code lost:
    
        if (r10 != null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0067, code lost:
    
        if (r10 != null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x01a3, code lost:
    
        r10.m8089();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a6, code lost:
    
        if (r10 != null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00e5, code lost:
    
        if (r10 != null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0124, code lost:
    
        if (r10 != null) goto L127;
     */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x022f  */
    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7253(File file, jg0 jg0Var, xw0 xw0Var) {
        mg0 mg0Var;
        Throwable th;
        File file2;
        RandomAccessFile randomAccessFile;
        p7 p7Var;
        p7 p7Var2;
        p7 p7Var3;
        p7 p7Var4;
        p7 p7Var5;
        p7 p7Var6;
        File file3;
        p7 p7Var7;
        try {
            file3 = new File(file, "abnfp.bin");
            file2 = m7241(file3);
            try {
                randomAccessFile = new RandomAccessFile(file2, "rw");
                try {
                    randomAccessFile.setLength(0L);
                    this.f9612 = 20;
                    randomAccessFile.write(e.m4987());
                    randomAccessFile.write(this.f9609 ? 1 : 0);
                    mg0Var = this;
                } catch (Throwable th2) {
                    th = th2;
                    mg0Var = this;
                }
            } catch (Throwable th3) {
                th = th3;
                mg0Var = this;
            }
        } catch (Throwable th4) {
            mg0Var = this;
            th = th4;
            file2 = null;
            randomAccessFile = null;
        }
        try {
            mg0Var.m7264(randomAccessFile, jg0Var, 0, "hideExceptions", file, xw0Var);
            if (xw0Var.isCancelled()) {
                p7 p7Var8 = mg0Var.f9616;
                if (p7Var8 != null) {
                    p7Var8.m8089();
                }
                mg0Var.f9616 = null;
                p7 p7Var9 = mg0Var.f9614;
                if (p7Var9 != null) {
                    p7Var9.m8089();
                }
                mg0Var.f9614 = null;
                p7 p7Var10 = mg0Var.f9615;
                if (p7Var10 != null) {
                    p7Var10.m8089();
                }
                mg0Var.f9615 = null;
                p7 p7Var11 = mg0Var.f9619;
                if (p7Var11 != null) {
                    p7Var11.m8089();
                }
                mg0Var.f9619 = null;
                p7 p7Var12 = mg0Var.f9620;
                if (p7Var12 != null) {
                    p7Var12.m8089();
                }
                mg0Var.f9620 = null;
                p7Var7 = mg0Var.f9617;
            } else {
                mg0Var.m7264(randomAccessFile, jg0Var, 1, "exceptions", file, xw0Var);
                if (xw0Var.isCancelled()) {
                    p7 p7Var13 = mg0Var.f9616;
                    if (p7Var13 != null) {
                        p7Var13.m8089();
                    }
                    mg0Var.f9616 = null;
                    p7 p7Var14 = mg0Var.f9614;
                    if (p7Var14 != null) {
                        p7Var14.m8089();
                    }
                    mg0Var.f9614 = null;
                    p7 p7Var15 = mg0Var.f9615;
                    if (p7Var15 != null) {
                        p7Var15.m8089();
                    }
                    mg0Var.f9615 = null;
                    p7 p7Var16 = mg0Var.f9619;
                    if (p7Var16 != null) {
                        p7Var16.m8089();
                    }
                    mg0Var.f9619 = null;
                    p7 p7Var17 = mg0Var.f9620;
                    if (p7Var17 != null) {
                        p7Var17.m8089();
                    }
                    mg0Var.f9620 = null;
                    p7Var7 = mg0Var.f9617;
                } else {
                    mg0Var.m7264(randomAccessFile, jg0Var, 2, "importants", file, xw0Var);
                    if (xw0Var.isCancelled()) {
                        p7 p7Var18 = mg0Var.f9616;
                        if (p7Var18 != null) {
                            p7Var18.m8089();
                        }
                        mg0Var.f9616 = null;
                        p7 p7Var19 = mg0Var.f9614;
                        if (p7Var19 != null) {
                            p7Var19.m8089();
                        }
                        mg0Var.f9614 = null;
                        p7 p7Var20 = mg0Var.f9615;
                        if (p7Var20 != null) {
                            p7Var20.m8089();
                        }
                        mg0Var.f9615 = null;
                        p7 p7Var21 = mg0Var.f9619;
                        if (p7Var21 != null) {
                            p7Var21.m8089();
                        }
                        mg0Var.f9619 = null;
                        p7 p7Var22 = mg0Var.f9620;
                        if (p7Var22 != null) {
                            p7Var22.m8089();
                        }
                        mg0Var.f9620 = null;
                        p7Var7 = mg0Var.f9617;
                    } else {
                        mg0Var.m7264(randomAccessFile, jg0Var, 3, "redirects", file, xw0Var);
                        if (xw0Var.isCancelled()) {
                            p7 p7Var23 = mg0Var.f9616;
                            if (p7Var23 != null) {
                                p7Var23.m8089();
                            }
                            mg0Var.f9616 = null;
                            p7 p7Var24 = mg0Var.f9614;
                            if (p7Var24 != null) {
                                p7Var24.m8089();
                            }
                            mg0Var.f9614 = null;
                            p7 p7Var25 = mg0Var.f9615;
                            if (p7Var25 != null) {
                                p7Var25.m8089();
                            }
                            mg0Var.f9615 = null;
                            p7 p7Var26 = mg0Var.f9619;
                            if (p7Var26 != null) {
                                p7Var26.m8089();
                            }
                            mg0Var.f9619 = null;
                            p7 p7Var27 = mg0Var.f9620;
                            if (p7Var27 != null) {
                                p7Var27.m8089();
                            }
                            mg0Var.f9620 = null;
                            p7Var7 = mg0Var.f9617;
                        } else {
                            mg0Var.m7264(randomAccessFile, jg0Var, 4, "filters", file, xw0Var);
                            if (xw0Var.isCancelled()) {
                                p7 p7Var28 = mg0Var.f9616;
                                if (p7Var28 != null) {
                                    p7Var28.m8089();
                                }
                                mg0Var.f9616 = null;
                                p7 p7Var29 = mg0Var.f9614;
                                if (p7Var29 != null) {
                                    p7Var29.m8089();
                                }
                                mg0Var.f9614 = null;
                                p7 p7Var30 = mg0Var.f9615;
                                if (p7Var30 != null) {
                                    p7Var30.m8089();
                                }
                                mg0Var.f9615 = null;
                                p7 p7Var31 = mg0Var.f9619;
                                if (p7Var31 != null) {
                                    p7Var31.m8089();
                                }
                                mg0Var.f9619 = null;
                                p7 p7Var32 = mg0Var.f9620;
                                if (p7Var32 != null) {
                                    p7Var32.m8089();
                                }
                                mg0Var.f9620 = null;
                                p7Var7 = mg0Var.f9617;
                            } else {
                                mg0Var.m7264(randomAccessFile, jg0Var, 5, "urlSkips", file, xw0Var);
                                if (!xw0Var.isCancelled()) {
                                    d43.m4387(randomAccessFile);
                                    try {
                                        m7226(file2, file3);
                                        p7 p7Var33 = mg0Var.f9616;
                                        if (p7Var33 != null) {
                                            p7Var33.m8089();
                                        }
                                        mg0Var.f9616 = null;
                                        p7 p7Var34 = mg0Var.f9614;
                                        if (p7Var34 != null) {
                                            p7Var34.m8089();
                                        }
                                        mg0Var.f9614 = null;
                                        p7 p7Var35 = mg0Var.f9615;
                                        if (p7Var35 != null) {
                                            p7Var35.m8089();
                                        }
                                        mg0Var.f9615 = null;
                                        p7 p7Var36 = mg0Var.f9619;
                                        if (p7Var36 != null) {
                                            p7Var36.m8089();
                                        }
                                        mg0Var.f9619 = null;
                                        p7 p7Var37 = mg0Var.f9620;
                                        if (p7Var37 != null) {
                                            p7Var37.m8089();
                                        }
                                        mg0Var.f9620 = null;
                                        p7 p7Var38 = mg0Var.f9617;
                                        if (p7Var38 != null) {
                                            p7Var38.m8089();
                                        }
                                        mg0Var.f9617 = null;
                                        return;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        th = th;
                                        randomAccessFile = null;
                                        p7Var = mg0Var.f9616;
                                        if (p7Var != null) {
                                            p7Var.m8089();
                                        }
                                        mg0Var.f9616 = null;
                                        p7Var2 = mg0Var.f9614;
                                        if (p7Var2 != null) {
                                            p7Var2.m8089();
                                        }
                                        mg0Var.f9614 = null;
                                        p7Var3 = mg0Var.f9615;
                                        if (p7Var3 != null) {
                                            p7Var3.m8089();
                                        }
                                        mg0Var.f9615 = null;
                                        p7Var4 = mg0Var.f9619;
                                        if (p7Var4 != null) {
                                            p7Var4.m8089();
                                        }
                                        mg0Var.f9619 = null;
                                        p7Var5 = mg0Var.f9620;
                                        if (p7Var5 != null) {
                                            p7Var5.m8089();
                                        }
                                        mg0Var.f9620 = null;
                                        p7Var6 = mg0Var.f9617;
                                        if (p7Var6 != null) {
                                            p7Var6.m8089();
                                        }
                                        mg0Var.f9617 = null;
                                        d43.m4387(randomAccessFile);
                                        m7232(file2);
                                        throw th;
                                    }
                                }
                                p7 p7Var39 = mg0Var.f9616;
                                if (p7Var39 != null) {
                                    p7Var39.m8089();
                                }
                                mg0Var.f9616 = null;
                                p7 p7Var40 = mg0Var.f9614;
                                if (p7Var40 != null) {
                                    p7Var40.m8089();
                                }
                                mg0Var.f9614 = null;
                                p7 p7Var41 = mg0Var.f9615;
                                if (p7Var41 != null) {
                                    p7Var41.m8089();
                                }
                                mg0Var.f9615 = null;
                                p7 p7Var42 = mg0Var.f9619;
                                if (p7Var42 != null) {
                                    p7Var42.m8089();
                                }
                                mg0Var.f9619 = null;
                                p7 p7Var43 = mg0Var.f9620;
                                if (p7Var43 != null) {
                                    p7Var43.m8089();
                                }
                                mg0Var.f9620 = null;
                                p7Var7 = mg0Var.f9617;
                            }
                        }
                    }
                }
            }
            mg0Var.f9617 = null;
            d43.m4387(randomAccessFile);
            m7232(file2);
        } catch (Throwable th6) {
            th = th6;
            th = th;
            p7Var = mg0Var.f9616;
            if (p7Var != null) {
            }
            mg0Var.f9616 = null;
            p7Var2 = mg0Var.f9614;
            if (p7Var2 != null) {
            }
            mg0Var.f9614 = null;
            p7Var3 = mg0Var.f9615;
            if (p7Var3 != null) {
            }
            mg0Var.f9615 = null;
            p7Var4 = mg0Var.f9619;
            if (p7Var4 != null) {
            }
            mg0Var.f9619 = null;
            p7Var5 = mg0Var.f9620;
            if (p7Var5 != null) {
            }
            mg0Var.f9620 = null;
            p7Var6 = mg0Var.f9617;
            if (p7Var6 != null) {
            }
            mg0Var.f9617 = null;
            d43.m4387(randomAccessFile);
            m7232(file2);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0148, code lost:
    
        if (r0.f2739 != null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00ba, code lost:
    
        if (r13 == null) goto L84;
     */
    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ai m7254(final a52 a52Var, boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        final ArrayList arrayList3;
        List list;
        boolean z3;
        ai aiVar;
        AtomicBoolean atomicBoolean = this.f9622;
        ai aiVar2 = null;
        if (arrayList2 != null) {
            final ArrayList arrayList4 = new ArrayList();
            arrayList3 = new ArrayList();
            final p7 p7Var = this.f9619;
            if (atomicBoolean.get() && p7Var != null) {
                final int i2 = u02.other.f14362;
                final int i3 = u02.script.f14362;
                ((m62) p7Var.f11547).m7176(a52Var.m3337(), a52Var.f2531.length, i3, new l62() { // from class: i.dp1
                    @Override // i.l62
                    /* renamed from: ۦۖ۫, reason: contains not printable characters */
                    public final int mo4872(b01 b01Var, int i4) {
                        cp1 cp1Var = (cp1) b01Var;
                        p7 p7Var2 = p7.this;
                        p7Var2.getClass();
                        int m4045 = cp1Var.m4045(a52Var, i4);
                        int i5 = i2;
                        int i6 = i3;
                        if (m4045 != 0 && !p7Var2.O(cp1Var)) {
                            if ((m4045 & i5) != 0) {
                                arrayList4.add(cp1Var);
                            }
                            if ((m4045 & i6) != 0) {
                                arrayList3.add(cp1Var);
                            }
                        }
                        return i5 | i6;
                    }
                });
            }
            arrayList2.addAll(arrayList3);
            list = arrayList4;
        } else {
            arrayList3 = null;
            list = m7259(a52Var);
        }
        arrayList.addAll(list);
        boolean z4 = true;
        if (a52Var.f2541 != u02.document || d43.m4460(d43.f4112).isUseHostEntriesToBlockWebsites()) {
            int m4432 = d43.m4432(a52Var.f2532);
            try {
                z3 = this.f9623.contains(Integer.valueOf(m4432));
            } catch (Throwable unused) {
                z3 = false;
            }
            bk0 bk0Var = bk0.HOSTS;
            if (z3) {
                ai aiVar3 = new ai();
                aiVar3.f2732 = bk0Var;
                aiVar3.f2730 = true;
                return aiVar3;
            }
            if (atomicBoolean.get()) {
                if (!a52Var.f2526) {
                    gg0 gg0Var = this.f9611;
                    int length = ((int[]) gg0Var.f6172).length - 1;
                    int m5544 = gg0.m5544(m4432);
                    while (true) {
                        int i4 = m5544 & length;
                        if (((byte[]) gg0Var.f6174)[i4] == 0) {
                            break;
                        }
                        if (((int[]) gg0Var.f6172)[i4] == m4432) {
                            IBadFilter iBadFilter = this.f9613;
                            if (iBadFilter == null || !iBadFilter.isBadFilter(m4432)) {
                                aiVar = new ai();
                                aiVar.f2732 = bk0Var;
                                cp1 m8096 = this.f9614.m8096(a52Var);
                                aiVar.f2737 = m8096;
                            }
                        } else {
                            m5544 = i4 + 1;
                        }
                    }
                    z4 = false;
                    aiVar2 = aiVar;
                    aiVar2.f2738 = z4;
                }
            }
            return aiVar2;
        }
        if (atomicBoolean.get()) {
            aiVar = new ai();
            p7 p7Var2 = this.f9615;
            if (z2) {
                p7Var2.m8099(a52Var, aiVar, false);
            } else {
                aiVar.f2739 = p7Var2.m8096(a52Var);
            }
            if (aiVar.f2739 == null) {
                boolean z5 = aiVar.f2733 != null;
                cp1 m7223 = m7223(list);
                if (z2 && !z5) {
                    aiVar.f2733 = m7223(arrayList3);
                }
                if (m7223 == null) {
                    if (z2 && aiVar.f2733 == null) {
                        this.f9620.m8099(a52Var, aiVar, false);
                        m7223 = aiVar.f2739;
                    } else {
                        m7223 = this.f9620.m8096(a52Var);
                    }
                }
                if (m7223 != null) {
                    aiVar.f2739 = m7223;
                }
                if (z2 && aiVar.f2739 == null && !z5 && z) {
                    this.f9614.m8099(a52Var, aiVar, true);
                } else if (aiVar.f2739 != null || z) {
                    aiVar.f2737 = this.f9614.m8096(a52Var);
                } else if (z2 && !z5 && aiVar.f2733 != null) {
                    aiVar.f2734 = this.f9614.m8096(a52Var.m3334(u02.script));
                }
            }
            if (aiVar.f2737 == null) {
            }
            z4 = false;
            aiVar2 = aiVar;
            aiVar2.f2738 = z4;
        }
        return aiVar2;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final ai m7255(a52 a52Var, boolean z) {
        cp1 cp1Var;
        boolean z2;
        if (!this.f9622.get()) {
            return null;
        }
        ai aiVar = new ai();
        cp1 m8096 = this.f9615.m8096(a52Var);
        aiVar.f2739 = m8096;
        if (m8096 == null) {
            cp1 m80962 = this.f9620.m8096(a52Var);
            aiVar.f2739 = m80962;
            if (m80962 != null || z) {
                p7 p7Var = this.f9614;
                if (p7Var != null) {
                    aiVar.f2737 = p7Var.m8096(a52Var);
                }
                if (aiVar.f2737 == null && (cp1Var = aiVar.f2739) != null && (cp1Var.f3823 & (-2147418125)) == -2147418125) {
                    try {
                        z2 = this.f9623.contains(Integer.valueOf(d43.m4432(a52Var.f2532)));
                    } catch (Throwable unused) {
                        z2 = false;
                    }
                    if (z2) {
                        aiVar.f2738 = false;
                        aiVar.f2730 = true;
                        return aiVar;
                    }
                }
            }
        }
        aiVar.f2738 = aiVar.f2737 == null && aiVar.f2739 != null;
        return aiVar;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final void m7256() {
        HashSet hashSet = this.f9623;
        try {
            hashSet.clear();
            hashSet.addAll(t80.m9252().m9257().m7362(new l50(23)));
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01dc  */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7257(Context context, ArrayList arrayList, xw0 xw0Var, File file) {
        boolean z;
        Throwable th;
        jg0 jg0Var;
        boolean z2;
        kg0 kg0Var;
        jg0 jg0Var2;
        kg0 kg0Var2;
        Iterator it;
        xw0 xw0Var2;
        kg0 kg0Var3;
        File[] fileArr;
        File[] fileArr2;
        jg0 jg0Var3;
        zj0 m8972;
        jg0 jg0Var4 = null;
        boolean z3 = false;
        try {
            Process.setThreadPriority(0);
        } catch (Throwable unused) {
        }
        kg0 kg0Var4 = null;
        try {
            this.f9622.set(false);
            this.f9621.set(false);
            AdblockerSettingsInfo m4460 = d43.m4460(context);
            int m4671 = d43.m4671(context);
            this.f9609 = false;
            this.f9610 = new gg0();
            gg0 gg0Var = new gg0();
            jg0 jg0Var5 = new jg0(file, m4671);
            File[] fileArr3 = jg0Var5.f7800;
            try {
                try {
                    if (!jg0Var5.f7795 && !jg0Var5.f7796) {
                        for (BufferedWriter bufferedWriter : jg0Var5.f7799) {
                            if (bufferedWriter != null) {
                            }
                        }
                        if (arrayList.size() > 0) {
                            try {
                                if (!m4460.isSaveRawFilterLines() || (m8972 = rz0.m8972(context)) == null) {
                                    kg0Var = null;
                                } else {
                                    kg0Var = new kg0(m8972, file, m7221(context, arrayList));
                                    try {
                                        if (kg0Var.f8408 != null && !kg0Var.f8411) {
                                            if (!kg0Var.f8412) {
                                                kg0Var4 = kg0Var;
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        try {
                                            m7238(th);
                                            th.printStackTrace();
                                            if (kg0Var != null) {
                                                try {
                                                    kg0Var.m6532();
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    z = false;
                                                    jg0Var = jg0Var5;
                                                    kg0Var4 = kg0Var;
                                                    if (kg0Var4 != null) {
                                                        kg0Var4.m6532();
                                                    }
                                                    if (jg0Var != null) {
                                                        jg0Var.m6255(z);
                                                        File[] fileArr4 = jg0Var.f7800;
                                                        int length = fileArr4.length;
                                                        for (?? r12 = z; r12 < length; r12++) {
                                                            File file2 = fileArr4[r12];
                                                            if (file2 != null && file2.exists()) {
                                                                file2.delete();
                                                            }
                                                        }
                                                    }
                                                    try {
                                                        m7247();
                                                        throw th;
                                                    } catch (Throwable th4) {
                                                        m7238(th4);
                                                        th4.printStackTrace();
                                                        throw th;
                                                    }
                                                }
                                            }
                                            kg0Var2 = null;
                                            it = arrayList.iterator();
                                            int i2 = 1;
                                            while (it.hasNext()) {
                                            }
                                            xw0Var2 = xw0Var;
                                            kg0Var3 = kg0Var4;
                                            jg0Var2 = jg0Var5;
                                            fileArr = fileArr3;
                                            try {
                                                this.f9610 = new gg0();
                                                kg0Var4 = kg0Var3;
                                                if (kg0Var4 != null) {
                                                }
                                                jg0Var2.m6255(!xw0Var2.isCancelled());
                                                jg0Var2.m6253();
                                                jg0Var4 = jg0Var2;
                                                jg0Var4.m6255(!xw0Var2.isCancelled());
                                                jg0Var4.m6253();
                                                if (xw0Var2.isCancelled()) {
                                                }
                                                try {
                                                    m7247();
                                                    return;
                                                } catch (Throwable th5) {
                                                    m7238(th5);
                                                    th5.printStackTrace();
                                                    return;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                kg0Var4 = kg0Var3;
                                                th = th;
                                                z = false;
                                                jg0Var = jg0Var2;
                                                if (kg0Var4 != null) {
                                                }
                                                if (jg0Var != null) {
                                                }
                                                m7247();
                                                throw th;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            jg0Var2 = jg0Var5;
                                            kg0Var4 = kg0Var;
                                            th = th;
                                            z = false;
                                            jg0Var = jg0Var2;
                                            if (kg0Var4 != null) {
                                            }
                                            if (jg0Var != null) {
                                            }
                                            m7247();
                                            throw th;
                                        }
                                    }
                                }
                                kg0Var2 = kg0Var4;
                                kg0Var4 = kg0Var;
                            } catch (Throwable th8) {
                                th = th8;
                                kg0Var = null;
                            }
                            try {
                                it = arrayList.iterator();
                                int i22 = 1;
                                while (it.hasNext()) {
                                    try {
                                        AdblockerListSource adblockerListSource = (AdblockerListSource) it.next();
                                        if (!adblockerListSource.isOneDMSource()) {
                                            if (xw0Var.isCancelled()) {
                                                break;
                                            }
                                            int i3 = i22 + 1;
                                            if (kg0Var4 != null) {
                                                try {
                                                    kg0Var4.f8407 = i3;
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    z = z3;
                                                    jg0Var = jg0Var5;
                                                    if (kg0Var4 != null) {
                                                    }
                                                    if (jg0Var != null) {
                                                    }
                                                    m7247();
                                                    throw th;
                                                }
                                            }
                                            jg0 jg0Var6 = jg0Var5;
                                            kg0Var3 = kg0Var4;
                                            fileArr2 = fileArr3;
                                            try {
                                                m7258(context, adblockerListSource, xw0Var, m4671, null, null, null, null, null, null, null, gg0Var, false, kg0Var2, jg0Var6);
                                                jg0Var3 = jg0Var6;
                                                i22 = i3;
                                            } catch (Throwable th10) {
                                                th = th10;
                                                jg0Var2 = jg0Var6;
                                                kg0Var4 = kg0Var3;
                                                th = th;
                                                z = false;
                                                jg0Var = jg0Var2;
                                                if (kg0Var4 != null) {
                                                }
                                                if (jg0Var != null) {
                                                }
                                                m7247();
                                                throw th;
                                            }
                                        } else {
                                            kg0Var3 = kg0Var4;
                                            jg0Var3 = jg0Var5;
                                            fileArr2 = fileArr3;
                                        }
                                        jg0Var5 = jg0Var3;
                                        fileArr3 = fileArr2;
                                        kg0Var4 = kg0Var3;
                                        z3 = false;
                                    } catch (Throwable th11) {
                                        th = th11;
                                        kg0Var3 = kg0Var4;
                                        jg0Var2 = jg0Var5;
                                    }
                                }
                                xw0Var2 = xw0Var;
                                kg0Var3 = kg0Var4;
                                jg0Var2 = jg0Var5;
                                fileArr = fileArr3;
                                this.f9610 = new gg0();
                                kg0Var4 = kg0Var3;
                                if (kg0Var4 != null) {
                                    try {
                                        kg0Var4.m6534(!xw0Var2.isCancelled());
                                    } catch (Throwable th12) {
                                        th = th12;
                                        th = th;
                                        z = false;
                                        jg0Var = jg0Var2;
                                        if (kg0Var4 != null) {
                                        }
                                        if (jg0Var != null) {
                                        }
                                        m7247();
                                        throw th;
                                    }
                                }
                                jg0Var2.m6255(!xw0Var2.isCancelled());
                                jg0Var2.m6253();
                                jg0Var4 = jg0Var2;
                            } catch (Throwable th13) {
                                th = th13;
                                jg0Var2 = jg0Var5;
                            }
                        } else {
                            xw0Var2 = xw0Var;
                            jg0Var4 = jg0Var5;
                            fileArr = fileArr3;
                        }
                        try {
                            jg0Var4.m6255(!xw0Var2.isCancelled());
                            jg0Var4.m6253();
                            if (xw0Var2.isCancelled()) {
                                File[] fileArr5 = fileArr;
                                m7252(file, gg0Var);
                                m7253(file, jg0Var4, xw0Var2);
                                if (xw0Var2.isCancelled()) {
                                    if (kg0Var4 != null) {
                                        kg0Var4.m6532();
                                    }
                                    jg0Var4.m6255(false);
                                    for (File file3 : fileArr5) {
                                        if (file3 != null && file3.exists()) {
                                            file3.delete();
                                        }
                                    }
                                } else {
                                    m7251(file, jg0Var4, xw0Var2);
                                    if (kg0Var4 != null) {
                                        kg0Var4.m6531(!xw0Var2.isCancelled());
                                        kg0Var4.m6532();
                                    }
                                    jg0Var4.m6255(false);
                                    for (File file4 : fileArr5) {
                                        if (file4 != null && file4.exists()) {
                                            file4.delete();
                                        }
                                    }
                                }
                            } else {
                                if (kg0Var4 != null) {
                                    kg0Var4.m6532();
                                }
                                jg0Var4.m6255(false);
                                for (File file5 : fileArr) {
                                    if (file5 != null && file5.exists()) {
                                        file5.delete();
                                    }
                                }
                            }
                            m7247();
                            return;
                        } catch (Throwable th14) {
                            th = th14;
                            z2 = false;
                            th = th;
                            jg0Var = jg0Var4;
                            z = z2;
                            if (kg0Var4 != null) {
                            }
                            if (jg0Var != null) {
                            }
                            m7247();
                            throw th;
                        }
                    }
                    throw new IOException("Unable to create parsed filter spool");
                } catch (Throwable th15) {
                    th = th15;
                }
            } catch (Throwable th16) {
                th = th16;
                z2 = false;
                jg0Var4 = jg0Var5;
            }
        } catch (Throwable th17) {
            z = false;
            th = th17;
            jg0Var = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01b8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01b9, code lost:
    
        m7238(r0);
        r0.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01ad, code lost:
    
        r26.setTotalFilterCount(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01b0, code lost:
    
        i.mz.m7342(r25).m7431(r26);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.ArrayList] */
    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7258(Context context, AdblockerListSource adblockerListSource, xw0 xw0Var, int i2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, ArrayList arrayList7, gg0 gg0Var, boolean z, kg0 kg0Var, jg0 jg0Var) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        int i3;
        StringBuilder sb;
        ?? arrayList8;
        int i4;
        cy m4140;
        int m4145;
        int m41452;
        cp1 cp1Var;
        fp1 fp1Var;
        lx0 lx0Var = new lx0(adblockerListSource.getLocalPath(true));
        if (lx0Var.m7014()) {
            boolean z2 = false;
            try {
                ZipInputStream zipInputStream = new ZipInputStream(lx0Var.m7012());
                zipInputStream.getNextEntry();
                bufferedReader2 = new BufferedReader(new InputStreamReader(zipInputStream));
                try {
                    sb = new StringBuilder();
                    arrayList8 = new ArrayList(4);
                    i4 = 0;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    bufferedReader2 = bufferedReader;
                    i3 = 0;
                    try {
                        m7238(th);
                        th.printStackTrace();
                        adblockerListSource.setTotalFilterCount(i3);
                        try {
                            mz.m7342(context).m7431(adblockerListSource);
                        } catch (Throwable th2) {
                            m7238(th2);
                            th2.printStackTrace();
                        }
                    } finally {
                        d43.m4387(bufferedReader2);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
            while (true) {
                try {
                    String readLine = bufferedReader2.readLine();
                    if (readLine == null) {
                        break;
                    }
                    try {
                    } catch (Throwable th4) {
                        m7238(th4);
                        th4.getMessage();
                        th4.printStackTrace();
                    }
                    if (xw0Var.isCancelled()) {
                        break;
                    }
                    String trim = readLine.trim();
                    bk0 m4999 = e.m4999(trim, sb, arrayList8);
                    if (m4999 == bk0.HOSTS) {
                        for (?? r0 = z2; r0 < arrayList8.size(); r0++) {
                            gg0Var.m5554(d43.m4432((CharSequence) arrayList8.get(r0)));
                            i4++;
                        }
                    } else {
                        if (m4999 == bk0.NETWORK) {
                            cp1 m4034 = cp1.m4034(trim);
                            if (m4034 != null && (fp1Var = m4034.f3812) != null && fp1Var.f5702 != null && !m4034.m4038() && !m4034.mo3575() && !adblockerListSource.isTrusted() && !adblockerListSource.isOneDMSource()) {
                                m4034 = null;
                            }
                            if (m4034 != null) {
                                gg0 gg0Var2 = this.f9610;
                                int m4042 = m4034.m4042();
                                int m4024 = cp1.m4024(cp1.m4024(cp1.m4024(((m4034.f3824 ? 1 : 0) ^ ((m4034.f3823 ^ (-2128831035)) * 16777619)) * 16777619, m4034.f3817), m4034.f3815), m4034.f3818);
                                l80 l80Var = m4034.f3820;
                                if (l80Var != null) {
                                    m4024 = l80Var.m6716(m4024) * 16777619;
                                }
                                l80 l80Var2 = m4034.f3821;
                                if (l80Var2 != null) {
                                    m4024 = l80Var2.m6716(m4024 ^ 95) * 16777619;
                                }
                                fp1 fp1Var2 = m4034.f3812;
                                if (fp1Var2 != null) {
                                    m4024 = fp1Var2.m5415(m4024) * 16777619;
                                }
                                if (gg0Var2.m5558(m4042, m7239(m4024, z2))) {
                                    if (z) {
                                        m4034.f3814 = trim;
                                        m4034.f3811 = zj0.f17347;
                                    }
                                    if (jg0Var != null) {
                                        jg0Var.m6252(m7222(m4034), trim);
                                        cp1Var = m4034;
                                    } else {
                                        cp1 cp1Var2 = m4034;
                                        m7234(cp1Var2, arrayList, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6);
                                        cp1Var = cp1Var2;
                                    }
                                    if (e.m4993(cp1Var.f3823, 2048)) {
                                        this.f9609 = true;
                                    }
                                    if (kg0Var != null) {
                                        m41452 = cp1Var.m4042();
                                        kg0Var.m6529(m41452, trim);
                                    }
                                } else {
                                    cp1 cp1Var3 = m4034;
                                    if (kg0Var != null) {
                                        m4145 = cp1Var3.m4042();
                                        kg0Var.m6529(m4145, null);
                                    }
                                }
                            }
                        } else if (m4999 == bk0.COSMETIC && (m4140 = cy.m4140(i2, trim, adblockerListSource.isTrusted())) != null) {
                            gg0 gg0Var3 = this.f9610;
                            int m41453 = m4140.m4145();
                            int m40242 = (cp1.m4024(cp1.m4024(cp1.m4024((m4140.f3924 ^ (-2128831035)) * 16777619, m4140.f3923), m4140.f3919), m4140.f3917) ^ (m4140.f3918 ? 1 : 0)) * 16777619;
                            l80 l80Var3 = m4140.f3925;
                            if (l80Var3 != null) {
                                m40242 = l80Var3.m6716(m40242) * 16777619;
                            }
                            if (gg0Var3.m5558(m41453, m7239(m40242, true))) {
                                if (jg0Var != null) {
                                    jg0Var.m6252(6, trim);
                                } else {
                                    arrayList7.add(m4140);
                                }
                                if (kg0Var != null) {
                                    m41452 = m4140.m4145();
                                    kg0Var.m6529(m41452, trim);
                                }
                            } else if (kg0Var != null) {
                                m4145 = m4140.m4145();
                                kg0Var.m6529(m4145, null);
                            }
                        }
                        i4++;
                    }
                    z2 = false;
                } catch (Throwable th5) {
                    th = th5;
                    i3 = i4;
                }
                th = th5;
                i3 = i4;
                m7238(th);
                th.printStackTrace();
                adblockerListSource.setTotalFilterCount(i3);
                mz.m7342(context).m7431(adblockerListSource);
            }
        }
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final List m7259(a52 a52Var) {
        p7 p7Var;
        return (!this.f9622.get() || (p7Var = this.f9619) == null) ? Collections.EMPTY_LIST : p7Var.m8097(a52Var);
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final void m7260(Context context, ArrayList arrayList, xw0 xw0Var) {
        RandomAccessFile randomAccessFile;
        ReentrantLock reentrantLock = f9607;
        Context context2 = d43.f4112;
        if (context != null) {
            context2 = context;
        }
        File filesDir = context2.getFilesDir();
        if (!m7237(xw0Var)) {
            return;
        }
        FileLock fileLock = null;
        try {
            randomAccessFile = new RandomAccessFile(new File(filesDir, "ab_filter_compile.lock"), "rw");
            try {
                fileLock = m7236(randomAccessFile.getChannel(), xw0Var);
                if (fileLock != null) {
                    m7257(context, arrayList, xw0Var, filesDir);
                }
                m7228(fileLock, randomAccessFile);
                reentrantLock.unlock();
            } catch (Throwable th) {
                th = th;
                m7228(fileLock, randomAccessFile);
                reentrantLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final mm m7261(a52 a52Var) {
        fy fyVar;
        if (!this.f9621.get() || (fyVar = this.f9618) == null || a52Var == null) {
            return new mm();
        }
        rr rrVar = new rr(a52Var.f2527, d43.m4429(a52Var.f2528), a52Var.f2536);
        mm mmVar = new mm();
        int[] iArr = (int[]) rrVar.f13003;
        dy dyVar = new dy(rrVar, mmVar, 1);
        fyVar.f5807.m7177(iArr, dyVar);
        Iterator it = fyVar.f5808.iterator();
        while (it.hasNext()) {
            dyVar.mo4981((cy) it.next());
        }
        return mmVar;
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final void m7262(RandomAccessFile randomAccessFile, jg0 jg0Var, int i2, String str, File file, hg0 hg0Var, xw0 xw0Var) {
        File file2;
        File file3;
        BufferedOutputStream bufferedOutputStream;
        RandomAccessFile randomAccessFile2;
        BufferedOutputStream bufferedOutputStream2;
        BufferedOutputStream bufferedOutputStream3;
        RandomAccessFile randomAccessFile3;
        int max = Math.max(2, m62.m7174(hg0Var.f6636));
        int i3 = max - 1;
        int[][] iArr = {new int[max]};
        byte b = (byte) ((hg0Var.f6636 > 0 ? 3 : 1) | 4);
        File file4 = new File(file, f30.m5269(i2, "ab_selected_bucket_pairs_", ".tmp"));
        File file5 = new File(file, f30.m5269(i2, "ab_tokens_lookup_", ".tmp"));
        File file6 = new File(file, f30.m5269(i2, "ab_bucket_index_", ".tmp"));
        BufferedOutputStream bufferedOutputStream4 = null;
        try {
            randomAccessFile.write(b);
            randomAccessFile.write(e.m4986(hg0Var.f6632));
            try {
                BufferedOutputStream bufferedOutputStream5 = new BufferedOutputStream(new FileOutputStream(file4, false));
                try {
                    int[] iArr2 = {0};
                    file2 = file6;
                    try {
                        si siVar = new si(this, randomAccessFile, hg0Var, iArr, i3, bufferedOutputStream5, iArr2);
                        bufferedOutputStream3 = bufferedOutputStream5;
                        try {
                            jg0Var.m6256(i2, xw0Var, siVar);
                            d43.m4387(bufferedOutputStream3);
                            try {
                                if (!xw0Var.isCancelled()) {
                                    try {
                                        if (iArr2[0] != hg0Var.f6632) {
                                            throw new IOException("Network " + str + " non-bad count changed while writing: expected " + hg0Var.f6632 + ", got " + iArr2[0]);
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        bufferedOutputStream2 = null;
                                        file3 = file4;
                                        bufferedOutputStream = null;
                                        randomAccessFile2 = null;
                                        bufferedOutputStream4 = bufferedOutputStream2;
                                        d43.m4387(bufferedOutputStream4);
                                        d43.m4387(bufferedOutputStream);
                                        d43.m4387(randomAccessFile2);
                                        m7232(file3);
                                        m7232(file5);
                                        m7232(file2);
                                        throw th;
                                    }
                                }
                                if (xw0Var.isCancelled()) {
                                    m7232(file4);
                                } else {
                                    lg0 lg0Var = hg0Var.f6639;
                                    if (lg0Var != null) {
                                        lg0Var.m6767();
                                        hg0Var.f6639 = null;
                                    }
                                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file5, false));
                                    int i4 = 0;
                                    for (int i5 = 0; i5 < max; i5++) {
                                        try {
                                            m7242(bufferedOutputStream, i4);
                                            int[] iArr3 = iArr[0];
                                            int i6 = iArr3[i5];
                                            iArr3[i5] = i4;
                                            i4 += i6 << 1;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            file3 = file4;
                                            randomAccessFile2 = null;
                                            d43.m4387(bufferedOutputStream4);
                                            d43.m4387(bufferedOutputStream);
                                            d43.m4387(randomAccessFile2);
                                            m7232(file3);
                                            m7232(file5);
                                            m7232(file2);
                                            throw th;
                                        }
                                    }
                                    d43.m4387(bufferedOutputStream);
                                    if (hg0Var.f6636 > 0) {
                                        randomAccessFile3 = new RandomAccessFile(file2, "rw");
                                        try {
                                            randomAccessFile3.setLength(hg0Var.f6636 << 3);
                                            file3 = file4;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            file3 = file4;
                                        }
                                        try {
                                            m7225(randomAccessFile3, file3, iArr[0], i3, hg0Var.f6636, xw0Var);
                                            if (xw0Var.isCancelled()) {
                                                iArr[0] = null;
                                                d43.m4387(randomAccessFile3);
                                                m7232(file3);
                                            } else {
                                                iArr[0] = null;
                                                m7244(randomAccessFile, hg0Var.f6636 << 1, file2);
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            randomAccessFile2 = randomAccessFile3;
                                            bufferedOutputStream = null;
                                            d43.m4387(bufferedOutputStream4);
                                            d43.m4387(bufferedOutputStream);
                                            d43.m4387(randomAccessFile2);
                                            m7232(file3);
                                            m7232(file5);
                                            m7232(file2);
                                            throw th;
                                        }
                                    } else {
                                        file3 = file4;
                                        try {
                                            iArr[0] = null;
                                            randomAccessFile3 = null;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            bufferedOutputStream = null;
                                            randomAccessFile2 = null;
                                            d43.m4387(bufferedOutputStream4);
                                            d43.m4387(bufferedOutputStream);
                                            d43.m4387(randomAccessFile2);
                                            m7232(file3);
                                            m7232(file5);
                                            m7232(file2);
                                            throw th;
                                        }
                                    }
                                    m7244(randomAccessFile, max, file5);
                                    d43.m4387(randomAccessFile3);
                                    m7232(file3);
                                }
                                m7232(file5);
                                m7232(file2);
                            } catch (Throwable th6) {
                                th = th6;
                                file3 = file4;
                                bufferedOutputStream = null;
                                randomAccessFile2 = null;
                                d43.m4387(bufferedOutputStream4);
                                d43.m4387(bufferedOutputStream);
                                d43.m4387(randomAccessFile2);
                                m7232(file3);
                                m7232(file5);
                                m7232(file2);
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            file3 = file4;
                            bufferedOutputStream = null;
                            randomAccessFile2 = null;
                            bufferedOutputStream4 = bufferedOutputStream3;
                            d43.m4387(bufferedOutputStream4);
                            d43.m4387(bufferedOutputStream);
                            d43.m4387(randomAccessFile2);
                            m7232(file3);
                            m7232(file5);
                            m7232(file2);
                            throw th;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        bufferedOutputStream3 = bufferedOutputStream5;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    file2 = file6;
                    file3 = file4;
                    bufferedOutputStream2 = bufferedOutputStream5;
                }
            } catch (Throwable th10) {
                th = th10;
                file2 = file6;
            }
        } catch (Throwable th11) {
            th = th11;
            file2 = file6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final void m7263(RandomAccessFile randomAccessFile, jg0 jg0Var, File file, String str, int i2, eg0 eg0Var, xw0 xw0Var) {
        File file2;
        File file3;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        BufferedOutputStream bufferedOutputStream3;
        BufferedOutputStream bufferedOutputStream4;
        Closeable closeable;
        Closeable closeable2;
        int max = Math.max(2, m62.m7174(eg0Var.f5021));
        int i3 = max - 1;
        int[][] iArr = {new int[max]};
        byte b = (byte) ((eg0Var.f5021 > 0 ? 3 : 1) | 4);
        File file4 = new File(file, f30.m5269(i2, "ab_cosmetic_selected_bucket_pairs_", ".tmp"));
        File file5 = new File(file, f30.m5269(i2, "ab_cosmetic_tokens_lookup_", ".tmp"));
        File file6 = new File(file, f30.m5269(i2, "ab_cosmetic_bucket_index_", ".tmp"));
        try {
            randomAccessFile.write(b);
            randomAccessFile.write(e.m4986(eg0Var.f5026));
            try {
                bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file4, false));
                try {
                    int[] iArr2 = {0};
                    file2 = file6;
                    bufferedOutputStream = null;
                    try {
                        jg0Var.m6254(xw0Var, new w40(this, i2, randomAccessFile, eg0Var, iArr, i3, bufferedOutputStream2, iArr2));
                        d43.m4387(bufferedOutputStream2);
                        try {
                            if (!xw0Var.isCancelled() && iArr2[0] != eg0Var.f5026) {
                                throw new IOException("Cosmetic " + str + " count changed while writing: expected " + eg0Var.f5026 + ", got " + iArr2[0]);
                            }
                            if (xw0Var.isCancelled()) {
                                m7232(file4);
                            } else {
                                eg0Var.m5126();
                                bufferedOutputStream3 = new BufferedOutputStream(new FileOutputStream(file5, false));
                                int i4 = 0;
                                for (int i5 = 0; i5 < max; i5++) {
                                    try {
                                        m7242(bufferedOutputStream3, i4);
                                        int[] iArr3 = iArr[0];
                                        int i6 = iArr3[i5];
                                        iArr3[i5] = i4;
                                        i4 += i6 << 1;
                                    } catch (Throwable th) {
                                        th = th;
                                        file3 = file4;
                                        bufferedOutputStream4 = null;
                                        bufferedOutputStream2 = null;
                                        d43.m4387(bufferedOutputStream2);
                                        d43.m4387(bufferedOutputStream3);
                                        d43.m4387(bufferedOutputStream4);
                                        m7232(file3);
                                        m7232(file5);
                                        m7232(file2);
                                        throw th;
                                    }
                                }
                                d43.m4387(bufferedOutputStream3);
                                if (eg0Var.f5021 > 0) {
                                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                                    try {
                                        randomAccessFile2.setLength(eg0Var.f5021 << 3);
                                        file3 = file4;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        file3 = file4;
                                    }
                                    try {
                                        m7225(randomAccessFile2, file3, iArr[0], i3, eg0Var.f5021, xw0Var);
                                        if (xw0Var.isCancelled()) {
                                            iArr[0] = null;
                                            closeable2 = randomAccessFile2;
                                            d43.m4387(closeable2);
                                            m7232(file3);
                                        } else {
                                            iArr[0] = null;
                                            m7244(randomAccessFile, eg0Var.f5021 << 1, file2);
                                            closeable = randomAccessFile2;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        bufferedOutputStream2 = null;
                                        bufferedOutputStream4 = randomAccessFile2;
                                        bufferedOutputStream3 = null;
                                        d43.m4387(bufferedOutputStream2);
                                        d43.m4387(bufferedOutputStream3);
                                        d43.m4387(bufferedOutputStream4);
                                        m7232(file3);
                                        m7232(file5);
                                        m7232(file2);
                                        throw th;
                                    }
                                } else {
                                    file3 = file4;
                                    try {
                                        iArr[0] = null;
                                        closeable = null;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        bufferedOutputStream2 = bufferedOutputStream;
                                        bufferedOutputStream3 = bufferedOutputStream;
                                        bufferedOutputStream4 = bufferedOutputStream3;
                                        d43.m4387(bufferedOutputStream2);
                                        d43.m4387(bufferedOutputStream3);
                                        d43.m4387(bufferedOutputStream4);
                                        m7232(file3);
                                        m7232(file5);
                                        m7232(file2);
                                        throw th;
                                    }
                                }
                                m7244(randomAccessFile, max, file5);
                                closeable2 = closeable;
                                d43.m4387(closeable2);
                                m7232(file3);
                            }
                            m7232(file5);
                            m7232(file2);
                        } catch (Throwable th5) {
                            th = th5;
                            file3 = file4;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        file3 = file4;
                        bufferedOutputStream3 = bufferedOutputStream;
                        bufferedOutputStream4 = bufferedOutputStream3;
                        d43.m4387(bufferedOutputStream2);
                        d43.m4387(bufferedOutputStream3);
                        d43.m4387(bufferedOutputStream4);
                        m7232(file3);
                        m7232(file5);
                        m7232(file2);
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    file2 = file6;
                    file3 = file4;
                    bufferedOutputStream = null;
                }
            } catch (Throwable th8) {
                th = th8;
                file2 = file6;
                file3 = file4;
                bufferedOutputStream = null;
                bufferedOutputStream2 = bufferedOutputStream;
                bufferedOutputStream3 = bufferedOutputStream;
                bufferedOutputStream4 = bufferedOutputStream3;
                d43.m4387(bufferedOutputStream2);
                d43.m4387(bufferedOutputStream3);
                d43.m4387(bufferedOutputStream4);
                m7232(file3);
                m7232(file5);
                m7232(file2);
                throw th;
            }
        } catch (Throwable th9) {
            th = th9;
            file2 = file6;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        if (r0 != null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0058, code lost:
    
        if (r0 != null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0070, code lost:
    
        if (r0 != null) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002c A[Catch: all -> 0x0092, TRY_ENTER, TryCatch #0 {all -> 0x0092, blocks: (B:8:0x0020, B:16:0x002c, B:19:0x0031, B:21:0x0035, B:22:0x0038, B:24:0x003c, B:25:0x003f, B:27:0x0046, B:28:0x0050, B:32:0x005b, B:34:0x005f, B:35:0x0068, B:39:0x0073, B:41:0x0077), top: B:7:0x0020 }] */
    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7264(RandomAccessFile randomAccessFile, jg0 jg0Var, int i2, String str, File file, xw0 xw0Var) {
        hg0 hg0Var;
        int i3;
        gg0 gg0Var;
        lg0 lg0Var;
        try {
            if (i2 >= 0) {
                int[] iArr = jg0Var.f7801;
                if (i2 < iArr.length) {
                    i3 = iArr[i2];
                    hg0Var = new hg0(i3);
                    gg0Var = hg0Var.f6634;
                    jg0Var.m6256(i2, xw0Var, new z80(hg0Var, 10));
                    if (xw0Var.isCancelled()) {
                        byte b = hg0Var.f6632 > 0 ? (byte) 1 : (byte) 0;
                        if (hg0Var.f6633 > 0) {
                            b = (byte) (b | 2);
                        }
                        if (gg0Var.f6173 > 0) {
                            b = (byte) (b | 4);
                        }
                        randomAccessFile.write(b);
                        if (hg0Var.f6632 > 0) {
                            m7262(randomAccessFile, jg0Var, i2, str, file, hg0Var, xw0Var);
                        }
                        if (xw0Var.isCancelled()) {
                            lg0Var = hg0Var.f6639;
                        } else {
                            int i4 = hg0Var.f6633;
                            if (i4 > 0) {
                                m7250(randomAccessFile, jg0Var, i2, i4, xw0Var);
                            }
                            if (xw0Var.isCancelled()) {
                                lg0Var = hg0Var.f6639;
                            } else {
                                int i5 = gg0Var.f6173;
                                if (i5 > 0) {
                                    randomAccessFile.write(e.m4986(i5));
                                    gg0Var.m5563(randomAccessFile, new byte[8192]);
                                }
                            }
                        }
                    } else {
                        lg0Var = hg0Var.f6639;
                    }
                    return;
                }
            }
            if (xw0Var.isCancelled()) {
            }
            return;
        } finally {
            lg0 lg0Var2 = hg0Var.f6639;
            if (lg0Var2 != null) {
                lg0Var2.m6767();
                hg0Var.f6639 = null;
            }
            gg0Var.m5547();
        }
        i3 = 0;
        hg0Var = new hg0(i3);
        gg0Var = hg0Var.f6634;
        jg0Var.m6256(i2, xw0Var, new z80(hg0Var, 10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [i.eg0, java.lang.Object] */
    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final void m7265(RandomAccessFile randomAccessFile, jg0 jg0Var, File file, String str, int i2, int i3, xw0 xw0Var) {
        ?? obj = new Object();
        int max = Math.max(m62.m7174(i3 << 1), Barcode.QR_CODE);
        obj.f5025 = max;
        obj.f5024 = max - 1;
        obj.f5022 = new lg0(i3, 1);
        try {
            jg0Var.m6254(xw0Var, new rf(i2, (Object) obj));
            if (xw0Var.isCancelled() || obj.f5026 == i3) {
                try {
                    if (!xw0Var.isCancelled()) {
                        m7263(randomAccessFile, jg0Var, file, str, i2, obj, xw0Var);
                    }
                    return;
                } finally {
                    obj.m5126();
                }
            }
            throw new IOException("Cosmetic " + str + " count changed while analyzing: expected " + i3 + ", got " + obj.f5026);
        } catch (Throwable th) {
            obj.m5126();
            m7238(th);
            if (!(th instanceof Exception)) {
                throw new IOException("Unable to analyze parsed cosmetic filter spool", th);
            }
            throw th;
        }
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final void m7266(RandomAccessFile randomAccessFile, jg0 jg0Var, File file, eg0 eg0Var, xw0 xw0Var) {
        mg0 mg0Var;
        RandomAccessFile randomAccessFile2;
        jg0 jg0Var2;
        File file2;
        xw0 xw0Var2;
        byte b = eg0Var.f5025 > 0 ? (byte) 1 : (byte) 0;
        if (eg0Var.f5024 > 0) {
            b = (byte) (b | 4);
        }
        if (eg0Var.f5026 > 0) {
            b = (byte) (b | 16);
        }
        if (eg0Var.f5023 > 0) {
            b = (byte) (b | 64);
        }
        if (eg0Var.f5021 > 0) {
            b = (byte) (b | 128);
        }
        randomAccessFile.write(b);
        int i2 = eg0Var.f5025;
        if (i2 > 0) {
            randomAccessFile.write(e.m4986(i2));
            int[] iArr = new int[1];
            jg0Var.m6254(xw0Var, new cg0(this, randomAccessFile, iArr));
            if (!xw0Var.isCancelled() && iArr[0] != i2) {
                StringBuilder m10439 = zw1.m10439(i2, "Cosmetic list 0 count changed while writing: expected ", ", got ");
                m10439.append(iArr[0]);
                throw new IOException(m10439.toString());
            }
        }
        if (xw0Var.isCancelled()) {
            return;
        }
        int i3 = eg0Var.f5024;
        if (i3 > 0) {
            mg0Var = this;
            randomAccessFile2 = randomAccessFile;
            jg0Var2 = jg0Var;
            file2 = file;
            xw0Var2 = xw0Var;
            mg0Var.m7265(randomAccessFile2, jg0Var2, file2, "hostname", 1, i3, xw0Var2);
        } else {
            mg0Var = this;
            randomAccessFile2 = randomAccessFile;
            jg0Var2 = jg0Var;
            file2 = file;
            xw0Var2 = xw0Var;
        }
        if (xw0Var2.isCancelled()) {
            return;
        }
        int i4 = eg0Var.f5026;
        if (i4 > 0) {
            mg0Var.m7265(randomAccessFile2, jg0Var2, file2, "html", 2, i4, xw0Var2);
        }
        if (xw0Var2.isCancelled()) {
            return;
        }
        int i5 = eg0Var.f5023;
        if (i5 > 0) {
            mg0Var.m7265(randomAccessFile2, jg0Var2, file2, "unhide", 3, i5, xw0Var2);
        }
        if (xw0Var2.isCancelled() || eg0Var.f5021 <= 0) {
            return;
        }
        ArrayList<cy> arrayList = (ArrayList) eg0Var.f5022;
        randomAccessFile2.write(e.m4986(arrayList.size()));
        for (cy cyVar : arrayList) {
            if (xw0Var2.isCancelled()) {
                return;
            } else {
                m7245(randomAccessFile2, cyVar.m4146(), new z80(cyVar, 13));
            }
        }
    }
}

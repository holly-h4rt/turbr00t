package i;

import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.core.AlphanumComparator;
import com.turbr00t.idm.R;
import java.util.Comparator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o80 implements Comparator {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10604;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f10605;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final AlphanumComparator f10606;

    public o80(int i2, int i3) {
        AlphanumComparator alphanumComparator;
        this.f10604 = i3;
        if (i3 == 1) {
            this.f10605 = 2;
            alphanumComparator = new AlphanumComparator();
        } else if (i3 == 2) {
            this.f10605 = R.id.name_asc;
            alphanumComparator = new AlphanumComparator();
        } else if (i3 != 3) {
            alphanumComparator = new AlphanumComparator();
        } else {
            this.f10605 = 2;
            alphanumComparator = new AlphanumComparator();
        }
        this.f10606 = alphanumComparator;
        this.f10605 = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x004d, code lost:
    
        if (r8.getOrderNum() <= 0) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0065, code lost:
    
        if (r7 != 5) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0100, code lost:
    
        if (r8.getOrderNum() <= 0) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x010a, code lost:
    
        if (r9.getOrderNum() == r8.getOrderNum()) goto L62;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:37:0x003e. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:61:0x00b9. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bd A[Catch: Exception -> 0x0126, PHI: r8 r9
      0x00bd: PHI (r8v7 com.aspsine.multithreaddownload.DownloadInfo) = (r8v1 com.aspsine.multithreaddownload.DownloadInfo), (r8v17 com.aspsine.multithreaddownload.DownloadInfo) binds: [B:61:0x00b9, B:37:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00bd: PHI (r9v6 com.aspsine.multithreaddownload.DownloadInfo) = (r9v1 com.aspsine.multithreaddownload.DownloadInfo), (r9v13 com.aspsine.multithreaddownload.DownloadInfo) binds: [B:61:0x00b9, B:37:0x003e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0126, blocks: (B:7:0x0013, B:14:0x0067, B:15:0x00f0, B:18:0x0076, B:19:0x0115, B:20:0x0121, B:22:0x0085, B:23:0x0093, B:24:0x00d5, B:25:0x00e2, B:27:0x009c, B:28:0x00a5, B:29:0x0020, B:32:0x0026, B:33:0x002f, B:35:0x0033, B:36:0x003c, B:37:0x003e, B:39:0x010c, B:40:0x0043, B:42:0x0049, B:44:0x004f, B:47:0x0117, B:48:0x00bd, B:49:0x00c7, B:50:0x00d1, B:51:0x00da, B:52:0x00e7, B:53:0x005b, B:60:0x00b7, B:61:0x00b9, B:63:0x00f6, B:65:0x00fc, B:67:0x0102), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7 A[Catch: Exception -> 0x0126, PHI: r8 r9
      0x00c7: PHI (r8v6 com.aspsine.multithreaddownload.DownloadInfo) = (r8v1 com.aspsine.multithreaddownload.DownloadInfo), (r8v17 com.aspsine.multithreaddownload.DownloadInfo) binds: [B:61:0x00b9, B:37:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00c7: PHI (r9v5 com.aspsine.multithreaddownload.DownloadInfo) = (r9v1 com.aspsine.multithreaddownload.DownloadInfo), (r9v13 com.aspsine.multithreaddownload.DownloadInfo) binds: [B:61:0x00b9, B:37:0x003e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0126, blocks: (B:7:0x0013, B:14:0x0067, B:15:0x00f0, B:18:0x0076, B:19:0x0115, B:20:0x0121, B:22:0x0085, B:23:0x0093, B:24:0x00d5, B:25:0x00e2, B:27:0x009c, B:28:0x00a5, B:29:0x0020, B:32:0x0026, B:33:0x002f, B:35:0x0033, B:36:0x003c, B:37:0x003e, B:39:0x010c, B:40:0x0043, B:42:0x0049, B:44:0x004f, B:47:0x0117, B:48:0x00bd, B:49:0x00c7, B:50:0x00d1, B:51:0x00da, B:52:0x00e7, B:53:0x005b, B:60:0x00b7, B:61:0x00b9, B:63:0x00f6, B:65:0x00fc, B:67:0x0102), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d1 A[Catch: Exception -> 0x0126, PHI: r8 r9
      0x00d1: PHI (r8v5 com.aspsine.multithreaddownload.DownloadInfo) = (r8v1 com.aspsine.multithreaddownload.DownloadInfo), (r8v17 com.aspsine.multithreaddownload.DownloadInfo) binds: [B:61:0x00b9, B:37:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00d1: PHI (r9v4 com.aspsine.multithreaddownload.DownloadInfo) = (r9v1 com.aspsine.multithreaddownload.DownloadInfo), (r9v13 com.aspsine.multithreaddownload.DownloadInfo) binds: [B:61:0x00b9, B:37:0x003e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0126, blocks: (B:7:0x0013, B:14:0x0067, B:15:0x00f0, B:18:0x0076, B:19:0x0115, B:20:0x0121, B:22:0x0085, B:23:0x0093, B:24:0x00d5, B:25:0x00e2, B:27:0x009c, B:28:0x00a5, B:29:0x0020, B:32:0x0026, B:33:0x002f, B:35:0x0033, B:36:0x003c, B:37:0x003e, B:39:0x010c, B:40:0x0043, B:42:0x0049, B:44:0x004f, B:47:0x0117, B:48:0x00bd, B:49:0x00c7, B:50:0x00d1, B:51:0x00da, B:52:0x00e7, B:53:0x005b, B:60:0x00b7, B:61:0x00b9, B:63:0x00f6, B:65:0x00fc, B:67:0x0102), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00da A[Catch: Exception -> 0x0126, PHI: r8 r9
      0x00da: PHI (r8v3 com.aspsine.multithreaddownload.DownloadInfo) = (r8v1 com.aspsine.multithreaddownload.DownloadInfo), (r8v17 com.aspsine.multithreaddownload.DownloadInfo) binds: [B:61:0x00b9, B:37:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00da: PHI (r9v3 com.aspsine.multithreaddownload.DownloadInfo) = (r9v1 com.aspsine.multithreaddownload.DownloadInfo), (r9v13 com.aspsine.multithreaddownload.DownloadInfo) binds: [B:61:0x00b9, B:37:0x003e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0126, blocks: (B:7:0x0013, B:14:0x0067, B:15:0x00f0, B:18:0x0076, B:19:0x0115, B:20:0x0121, B:22:0x0085, B:23:0x0093, B:24:0x00d5, B:25:0x00e2, B:27:0x009c, B:28:0x00a5, B:29:0x0020, B:32:0x0026, B:33:0x002f, B:35:0x0033, B:36:0x003c, B:37:0x003e, B:39:0x010c, B:40:0x0043, B:42:0x0049, B:44:0x004f, B:47:0x0117, B:48:0x00bd, B:49:0x00c7, B:50:0x00d1, B:51:0x00da, B:52:0x00e7, B:53:0x005b, B:60:0x00b7, B:61:0x00b9, B:63:0x00f6, B:65:0x00fc, B:67:0x0102), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e7 A[Catch: Exception -> 0x0126, PHI: r8 r9
      0x00e7: PHI (r8v2 com.aspsine.multithreaddownload.DownloadInfo) = (r8v1 com.aspsine.multithreaddownload.DownloadInfo), (r8v17 com.aspsine.multithreaddownload.DownloadInfo) binds: [B:61:0x00b9, B:37:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00e7: PHI (r9v2 com.aspsine.multithreaddownload.DownloadInfo) = (r9v1 com.aspsine.multithreaddownload.DownloadInfo), (r9v13 com.aspsine.multithreaddownload.DownloadInfo) binds: [B:61:0x00b9, B:37:0x003e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0126, blocks: (B:7:0x0013, B:14:0x0067, B:15:0x00f0, B:18:0x0076, B:19:0x0115, B:20:0x0121, B:22:0x0085, B:23:0x0093, B:24:0x00d5, B:25:0x00e2, B:27:0x009c, B:28:0x00a5, B:29:0x0020, B:32:0x0026, B:33:0x002f, B:35:0x0033, B:36:0x003c, B:37:0x003e, B:39:0x010c, B:40:0x0043, B:42:0x0049, B:44:0x004f, B:47:0x0117, B:48:0x00bd, B:49:0x00c7, B:50:0x00d1, B:51:0x00da, B:52:0x00e7, B:53:0x005b, B:60:0x00b7, B:61:0x00b9, B:63:0x00f6, B:65:0x00fc, B:67:0x0102), top: B:2:0x0004 }] */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        DownloadInfo downloadInfo;
        DownloadInfo downloadInfo2;
        double addedOn;
        long addedOn2;
        String name;
        String name2;
        double length;
        long length2;
        double orderNum;
        int i2 = this.f10604;
        AlphanumComparator alphanumComparator = this.f10606;
        try {
            if (i2 != 0) {
                s80 s80Var = (s80) obj;
                s80 s80Var2 = (s80) obj2;
                if (i2 == 1) {
                    int i3 = this.f10605;
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                }
                                addedOn = s80Var.f13383.getLength();
                                addedOn2 = s80Var2.f13383.getLength();
                                return Double.compare(addedOn, addedOn2);
                            }
                            name = s80Var2.f13383.getName();
                            downloadInfo = s80Var.f13383;
                            name2 = downloadInfo.getName();
                            return alphanumComparator.compare(name, name2);
                        }
                        name = s80Var.f13383.getName();
                        downloadInfo = s80Var2.f13383;
                        name2 = downloadInfo.getName();
                        return alphanumComparator.compare(name, name2);
                    }
                    length = s80Var2.f13383.getAddedOn();
                    length2 = s80Var.f13383.getAddedOn();
                    orderNum = length2;
                    return Double.compare(length, orderNum);
                }
                if (i2 != 2) {
                    int i4 = this.f10605;
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 != 4) {
                                    if (i4 != 5) {
                                        addedOn = s80Var.f13383.getAddedOn();
                                        addedOn2 = s80Var2.f13383.getAddedOn();
                                        return Double.compare(addedOn, addedOn2);
                                    }
                                    length = s80Var2.f13383.getLength();
                                    length2 = s80Var.f13383.getLength();
                                    orderNum = length2;
                                    return Double.compare(length, orderNum);
                                }
                                addedOn = s80Var.f13383.getLength();
                                addedOn2 = s80Var2.f13383.getLength();
                                return Double.compare(addedOn, addedOn2);
                            }
                            name = s80Var2.f13383.getName();
                            downloadInfo = s80Var.f13383;
                            name2 = downloadInfo.getName();
                            return alphanumComparator.compare(name, name2);
                        }
                        name = s80Var.f13383.getName();
                        downloadInfo = s80Var2.f13383;
                        name2 = downloadInfo.getName();
                        return alphanumComparator.compare(name, name2);
                    }
                    length = s80Var2.f13383.getAddedOn();
                    length2 = s80Var.f13383.getAddedOn();
                    orderNum = length2;
                    return Double.compare(length, orderNum);
                }
                downloadInfo = s80Var.f13383;
                if (downloadInfo == null) {
                    downloadInfo = new DownloadInfo(true).setName("");
                }
                downloadInfo2 = s80Var2.f13383;
                if (downloadInfo2 == null) {
                    downloadInfo2 = new DownloadInfo(true).setName("");
                }
                switch (this.f10605) {
                    case R.id.custom /* 2131362405 */:
                        if (downloadInfo2.getOrderNum() <= 0) {
                            break;
                        }
                        if (downloadInfo2.getOrderNum() == downloadInfo.getOrderNum()) {
                            length = downloadInfo2.getAddedOn();
                            length2 = downloadInfo.getAddedOn();
                            orderNum = length2;
                            return Double.compare(length, orderNum);
                        }
                        length = downloadInfo2.getOrderNum();
                        orderNum = downloadInfo.getOrderNum();
                        return Double.compare(length, orderNum);
                    case R.id.date_asc /* 2131362425 */:
                        addedOn = downloadInfo.getAddedOn();
                        addedOn2 = downloadInfo2.getAddedOn();
                        return Double.compare(addedOn, addedOn2);
                    case R.id.name_asc /* 2131363026 */:
                        name = downloadInfo.getName();
                        name2 = downloadInfo2.getName();
                        return alphanumComparator.compare(name, name2);
                    case R.id.name_desc /* 2131363027 */:
                        name = downloadInfo2.getName();
                        name2 = downloadInfo.getName();
                        return alphanumComparator.compare(name, name2);
                    case R.id.size_asc /* 2131363371 */:
                        addedOn = downloadInfo.getLength();
                        addedOn2 = downloadInfo2.getLength();
                        return Double.compare(addedOn, addedOn2);
                    case R.id.size_desc /* 2131363372 */:
                        length = downloadInfo2.getLength();
                        length2 = downloadInfo.getLength();
                        orderNum = length2;
                        return Double.compare(length, orderNum);
                    default:
                        length = downloadInfo2.getAddedOn();
                        length2 = downloadInfo.getAddedOn();
                        orderNum = length2;
                        return Double.compare(length, orderNum);
                }
            }
            downloadInfo = (DownloadInfo) obj;
            downloadInfo2 = (DownloadInfo) obj2;
            switch (this.f10605) {
                case R.id.custom /* 2131362405 */:
                    if (downloadInfo2.getOrderNum() <= 0) {
                        break;
                    }
                    break;
                case R.id.date_asc /* 2131362425 */:
                    break;
                case R.id.name_asc /* 2131363026 */:
                    break;
                case R.id.name_desc /* 2131363027 */:
                    break;
                case R.id.size_asc /* 2131363371 */:
                    break;
                case R.id.size_desc /* 2131363372 */:
                    break;
                default:
                    length = downloadInfo2.getAddedOn();
                    length2 = downloadInfo.getAddedOn();
                    orderNum = length2;
                    return Double.compare(length, orderNum);
            }
        } catch (Exception unused) {
            return 0;
        }
    }
}

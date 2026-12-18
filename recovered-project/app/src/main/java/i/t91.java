package i;

import acr.browser.lightning.utils.RemoteFile;
import com.aspsine.multithreaddownload.core.AlphanumComparator;
import java.util.Comparator;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class t91 implements Comparator {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final u91 f13887;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final AlphanumComparator f13888 = new AlphanumComparator();

    public t91(u91 u91Var) {
        this.f13887 = u91Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0074, code lost:
    
        if (r3.isVideo() != false) goto L37;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x000c. Please report as an issue. */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        double id;
        int id2;
        RemoteFile remoteFile = (RemoteFile) obj;
        RemoteFile remoteFile2 = (RemoteFile) obj2;
        try {
            int ordinal = this.f13887.ordinal();
            AlphanumComparator alphanumComparator = this.f13888;
            switch (ordinal) {
                case 1:
                    return Double.compare(remoteFile2.getId(), remoteFile.getId());
                case 2:
                    id = remoteFile.getId();
                    id2 = remoteFile2.getId();
                    return Double.compare(id, id2);
                case 3:
                default:
                case 4:
                    return Double.compare(remoteFile.getLengthOrApproxLength(), remoteFile2.getLengthOrApproxLength());
                case 5:
                    int compare = alphanumComparator.compare(remoteFile2.getFileName(), remoteFile.getFileName());
                    if (compare != 0) {
                        return compare;
                    }
                case 6:
                    int compare2 = alphanumComparator.compare(remoteFile.getFileName(), remoteFile2.getFileName());
                    return compare2 == 0 ? Double.compare(remoteFile2.getLengthOrApproxLength(), remoteFile.getLengthOrApproxLength()) : compare2;
                case 7:
                    if (!remoteFile2.isVideo() || !remoteFile.isVideo()) {
                        if (!remoteFile2.isVideo()) {
                            break;
                        }
                        return 1;
                    }
                    if (remoteFile.isM3u8() && remoteFile2.isM3u8() && remoteFile.isHasNoAudio() != remoteFile2.isHasNoAudio()) {
                        if (remoteFile.isHasNoAudio()) {
                            return 1;
                        }
                        return -1;
                    }
                case 8:
                    if (!remoteFile2.isAudio() || !remoteFile.isAudio()) {
                        if (!remoteFile2.isAudio()) {
                            if (remoteFile.isAudio()) {
                                return 1;
                            }
                        }
                        return -1;
                    }
                case 9:
                    if (remoteFile.getTypeForSorting() != remoteFile2.getTypeForSorting()) {
                        id = remoteFile.getTypeForSorting();
                        id2 = remoteFile2.getTypeForSorting();
                        return Double.compare(id, id2);
                    }
            }
        } catch (Exception unused) {
            return 0;
        }
    }
}

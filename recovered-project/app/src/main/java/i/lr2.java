package i;

import android.content.Context;
import com.aspsine.multithreaddownload.TorrentFile;
import com.aspsine.multithreaddownload.core.AlphanumComparator;
import com.turbr00t.idm.R;
import java.util.Comparator;
import java.util.LinkedHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lr2 implements Comparator {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f9099;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f9100;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final AlphanumComparator f9101 = new AlphanumComparator();

    public lr2() {
        int i2;
        this.f9100 = false;
        Context context = d43.f4112;
        LinkedHashMap linkedHashMap = rz0.O;
        switch (d43.m4567(context).f11074) {
            case 1:
                i2 = R.id.name_desc;
                break;
            case 2:
                i2 = R.id.name_asc;
                break;
            case 3:
                i2 = R.id.size_desc;
                break;
            case 4:
                i2 = R.id.size_asc;
                break;
            case 5:
                i2 = R.id.progress_desc;
                break;
            case 6:
                i2 = R.id.progress_asc;
                break;
            default:
                i2 = R.id.default_sort;
                break;
        }
        if (!this.f9100) {
            this.f9100 = i2 != R.id.default_sort;
        }
        this.f9099 = i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0008. Please report as an issue. */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String name;
        String name2;
        TorrentFile torrentFile = (TorrentFile) obj;
        TorrentFile torrentFile2 = (TorrentFile) obj2;
        try {
            int i2 = this.f9099;
            AlphanumComparator alphanumComparator = this.f9101;
            switch (i2) {
                case R.id.name_asc /* 2131363026 */:
                    name = torrentFile.getName();
                    name2 = torrentFile2.getName();
                    return alphanumComparator.compare(name, name2);
                case R.id.name_desc /* 2131363027 */:
                    name = torrentFile2.getName();
                    name2 = torrentFile.getName();
                    return alphanumComparator.compare(name, name2);
                case R.id.progress_asc /* 2131363191 */:
                    int compare = Double.compare(torrentFile.getProgress(), torrentFile2.getProgress());
                    if (compare != 0) {
                        return compare;
                    }
                case R.id.progress_desc /* 2131363194 */:
                    int compare2 = Double.compare(torrentFile2.getProgress(), torrentFile.getProgress());
                    return compare2 == 0 ? m6855(torrentFile, torrentFile2) : compare2;
                case R.id.size_asc /* 2131363371 */:
                    int compare3 = Double.compare(torrentFile.getSize(), torrentFile2.getSize());
                    if (compare3 != 0) {
                        return compare3;
                    }
                case R.id.size_desc /* 2131363372 */:
                    int compare4 = Double.compare(torrentFile2.getSize(), torrentFile.getSize());
                    if (compare4 != 0) {
                        return compare4;
                    }
                default:
            }
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m6855(TorrentFile torrentFile, TorrentFile torrentFile2) {
        boolean isDir = torrentFile.isDir();
        AlphanumComparator alphanumComparator = this.f9101;
        if (isDir || torrentFile2.isDir()) {
            if (!torrentFile.isDir()) {
                return -1;
            }
            if (!torrentFile2.isDir()) {
                return 1;
            }
        }
        return alphanumComparator.compare(torrentFile.getName(), torrentFile2.getName());
    }
}

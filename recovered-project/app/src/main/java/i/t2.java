package i;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.Time;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.StreamKey;
import androidx.versionedparcelable.ParcelImpl;
import com.aspsine.multithreaddownload.CustomDNSInfo;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Peer;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.Torrent;
import com.aspsine.multithreaddownload.TorrentFile;
import com.aspsine.multithreaddownload.Tracker;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.aspsine.multithreaddownload.util.LongPair;
import com.codetroopers.betterpickers.calendardatepicker.MonthAdapter$CalendarDay;
import idm.internet.download.manager.AppSettingInfo;
import idm.internet.download.manager.CustomColor;
import idm.internet.download.manager.IntegerPair;
import idm.internet.download.manager.backup.BackupImporter$ImportResult;
import java.util.Calendar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t2 implements Parcelable.Creator {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f13770;

    /* JADX WARN: Type inference failed for: r4v10, types: [idm.internet.download.manager.IntegerPair, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v12, types: [com.aspsine.multithreaddownload.util.LongPair, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13, types: [com.codetroopers.betterpickers.calendardatepicker.MonthAdapter$CalendarDay, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.lang.Object, com.aspsine.multithreaddownload.db.ThreadInfo] */
    /* JADX WARN: Type inference failed for: r4v4, types: [idm.internet.download.manager.AppSettingInfo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [idm.internet.download.manager.backup.BackupImporter$ImportResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6, types: [idm.internet.download.manager.CustomColor, java.lang.Object] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ActivityResult activityResult;
        switch (this.f13770) {
            case 0:
                parcel.getClass();
                activityResult = new ActivityResult(parcel.readInt(), parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel));
                return activityResult;
            case 1:
                ?? obj = new Object();
                obj.f17542 = -1;
                obj.f17543 = -1;
                obj.f17554 = -1;
                obj.f17555 = -1;
                obj.f17544 = parcel.readByte() != 0;
                obj.f17545 = parcel.readString();
                obj.f17547 = parcel.readString();
                obj.f17546 = parcel.readString();
                obj.f17542 = parcel.readInt();
                obj.f17543 = parcel.readInt();
                obj.f17554 = parcel.readInt();
                obj.f17555 = parcel.readInt();
                obj.f17550 = parcel.readString();
                obj.f17548 = parcel.readString();
                obj.f17549 = parcel.readString();
                obj.f17552 = parcel.readString();
                obj.f17553 = parcel.readString();
                obj.f17551 = parcel.readString();
                obj.O = parcel.readString();
                activityResult = obj;
                return activityResult;
            case 2:
                ?? obj2 = new Object();
                obj2.f18088 = parcel.readByte() != 0;
                obj2.f18089 = parcel.readString();
                obj2.f18091 = parcel.readByte() != 0;
                obj2.f18090 = parcel.readByte() != 0;
                obj2.f18085 = parcel.readByte() != 0;
                obj2.f18086 = parcel.readByte() != 0;
                obj2.f18087 = parcel.readByte() != 0;
                obj2.f18093 = parcel.readByte() != 0;
                obj2.f18092 = parcel.readByte() != 0;
                obj2.f18094 = parcel.readByte() != 0;
                return obj2;
            case 3:
                ?? obj3 = new Object();
                obj3.f17604 = false;
                obj3.f17600 = parcel.readInt();
                obj3.f17601 = parcel.readString();
                obj3.f17603 = parcel.readString();
                obj3.f17602 = parcel.readString();
                obj3.f17597 = parcel.readString();
                obj3.f17598 = parcel.readInt();
                obj3.f17599 = parcel.readInt();
                obj3.f17604 = parcel.readByte() != 0;
                return obj3;
            case 4:
                return new CustomDNSInfo(parcel);
            case 5:
                return new DownloadInfo(parcel);
            case 6:
                return new DrmInitData(parcel);
            case 7:
                ?? obj4 = new Object();
                obj4.f17888 = parcel.readInt();
                obj4.f17889 = parcel.readInt();
                return obj4;
            case 8:
                parcel.getClass();
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                readParcelable.getClass();
                return new IntentSenderRequest((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 9:
                ?? obj5 = new Object();
                obj5.f1804 = parcel.readLong();
                obj5.f1805 = parcel.readLong();
                return obj5;
            case 10:
                ?? obj6 = new Object();
                obj6.f1824 = parcel.readLong();
                Calendar calendar = Calendar.getInstance();
                obj6.f1823 = calendar;
                calendar.setTimeInMillis(obj6.f1824);
                obj6.f1825 = parcel.readLong();
                Time time = new Time();
                obj6.f1826 = time;
                time.set(obj6.f1825);
                obj6.f1820 = parcel.readInt();
                obj6.f1821 = parcel.readInt();
                obj6.f1822 = parcel.readInt();
                return obj6;
            case 11:
                return new ParcelImpl(parcel);
            case 12:
                return new Peer(parcel);
            case 13:
                return new StreamKey(parcel);
            case 14:
                return new StringPair(parcel);
            case 15:
                ?? obj7 = new Object();
                obj7.f1787 = 0L;
                obj7.f1788 = 0L;
                obj7.f1789 = 0L;
                obj7.f1796 = 0;
                obj7.f1800 = 0L;
                obj7.f1801 = 0.0d;
                obj7.f1798 = false;
                obj7.f1799 = 0;
                obj7.f1790 = parcel.readInt();
                obj7.f1791 = parcel.readString();
                obj7.f1793 = parcel.readLong();
                obj7.f1792 = parcel.readLong();
                obj7.f1787 = parcel.readLong();
                obj7.f1788 = parcel.readLong();
                obj7.f1789 = parcel.readLong();
                obj7.f1802 = parcel.readString();
                obj7.f1803 = parcel.readString();
                obj7.f1797 = parcel.readString();
                obj7.f1795 = parcel.readString();
                obj7.f1796 = parcel.readInt();
                obj7.f1800 = parcel.readLong();
                obj7.f1801 = parcel.readDouble();
                obj7.f1798 = parcel.readByte() != 0;
                obj7.O = parcel.readString();
                obj7.f1799 = parcel.readInt();
                obj7.f1794 = parcel.readString();
                return obj7;
            case 16:
                return new Torrent(parcel);
            case 17:
                return new TorrentFile(parcel);
            case 18:
                return new Tracker(parcel);
            default:
                return new WebsiteSettingsInfo(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f13770) {
            case 0:
                return new ActivityResult[i2];
            case 1:
                return new AppSettingInfo[i2];
            case 2:
                return new BackupImporter$ImportResult[i2];
            case 3:
                return new CustomColor[i2];
            case 4:
                return new CustomDNSInfo[i2];
            case 5:
                return new DownloadInfo[i2];
            case 6:
                return new DrmInitData[i2];
            case 7:
                return new IntegerPair[i2];
            case 8:
                return new IntentSenderRequest[i2];
            case 9:
                return new LongPair[i2];
            case 10:
                return new MonthAdapter$CalendarDay[i2];
            case 11:
                return new ParcelImpl[i2];
            case 12:
                return new Peer[i2];
            case 13:
                return new StreamKey[i2];
            case 14:
                return new StringPair[i2];
            case 15:
                return new ThreadInfo[i2];
            case 16:
                return new Torrent[i2];
            case 17:
                return new TorrentFile[i2];
            case 18:
                return new Tracker[i2];
            default:
                return new WebsiteSettingsInfo[i2];
        }
    }
}

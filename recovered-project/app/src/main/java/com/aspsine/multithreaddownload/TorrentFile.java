package com.aspsine.multithreaddownload;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.frostwire.jlibtorrent.Priority;
import com.turbr00t.idm.R;
import i.d43;
import i.t2;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class TorrentFile implements Parcelable {
    public static final Parcelable.Creator<TorrentFile> CREATOR = new t2(17);
    private boolean dir;
    private volatile long downloaded;
    private String fullpath;
    private int index;
    private String name;
    private Priority priority;
    private boolean selected;
    private volatile long size;
    private int type;

    public TorrentFile(int i2, String str, String str2, long j, long j2, Priority priority) {
        this.index = i2;
        this.name = str;
        this.fullpath = str2;
        this.downloaded = j;
        this.size = j2;
        this.priority = priority;
        this.selected = priority != Priority.IGNORE;
        if (str == null || !str.equals("../")) {
            this.type = d43.m4533(str, "");
        } else {
            this.type = 0;
        }
        this.dir = false;
    }

    public TorrentFile(Parcel parcel) {
        this.name = parcel.readString();
        this.fullpath = parcel.readString();
        this.downloaded = parcel.readLong();
        this.size = parcel.readLong();
        int readInt = parcel.readInt();
        this.priority = readInt == -1 ? null : Priority.values()[readInt];
        this.selected = parcel.readByte() != 0;
        this.dir = parcel.readByte() != 0;
        this.type = parcel.readInt();
    }

    public TorrentFile addDownloaded(long j) {
        this.downloaded += j;
        return this;
    }

    public TorrentFile addSize(long j) {
        this.size += j;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getDownloaded() {
        return this.downloaded;
    }

    public String getFullpath() {
        return this.fullpath;
    }

    public int getIndex() {
        return this.index;
    }

    public int getIndexFromPriority() {
        Priority priority = this.priority;
        if (priority == Priority.SEVEN) {
            return 2;
        }
        return priority == Priority.FOUR ? 1 : 0;
    }

    public String getName() {
        return this.name;
    }

    public Priority getPriority() {
        return this.priority;
    }

    public Priority getPriorityFromIndex(int i2) {
        return i2 == 2 ? Priority.SEVEN : i2 == 1 ? Priority.FOUR : Priority.NORMAL;
    }

    public String getPriorityText(Context context) {
        Priority priority = this.priority;
        return context.getString(priority == Priority.SEVEN ? R.string.high : priority == Priority.FOUR ? R.string.medium : R.string.normal);
    }

    public int getProgress() {
        if (this.size > 0) {
            return (int) ((this.downloaded * 100) / this.size);
        }
        return 0;
    }

    public String getProgressText() {
        return d43.m4674(this.downloaded, false) + "/" + d43.m4674(this.size, false);
    }

    public long getSize() {
        return this.size;
    }

    public String getSizeText() {
        return d43.m4673(this.size, null, 1, false, false);
    }

    public int getType() {
        return this.type;
    }

    public boolean isDir() {
        return this.dir;
    }

    public boolean isFinished() {
        return this.size > 0 && this.size == this.downloaded;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public TorrentFile setDir(boolean z) {
        this.dir = z;
        return this;
    }

    public void setDownloaded(long j) {
        this.downloaded = j;
    }

    public void setIndex(int i2) {
        this.index = i2;
    }

    public void setName(String str) {
        this.name = str;
        this.type = (str == null || !str.equals("../")) ? d43.m4533(str, "") : 0;
    }

    public void setPriority(int i2) {
        Priority priority = Priority.NORMAL;
        HashMap hashMap = d43.O;
        if (i2 != 0) {
            switch (i2) {
                case 2:
                    priority = Priority.TWO;
                    break;
                case 3:
                    priority = Priority.THREE;
                    break;
                case 4:
                    priority = Priority.FOUR;
                    break;
                case 5:
                    priority = Priority.FIVE;
                    break;
                case 6:
                    priority = Priority.SIX;
                    break;
                case 7:
                    priority = Priority.SEVEN;
                    break;
            }
        } else {
            priority = Priority.IGNORE;
        }
        this.priority = priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public TorrentFile setSelected(boolean z) {
        this.selected = z;
        return this;
    }

    public void setSize(long j) {
        this.size = j;
    }

    public TorrentFile setType(int i2) {
        this.type = i2;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.name);
        parcel.writeString(this.fullpath);
        parcel.writeLong(this.downloaded);
        parcel.writeLong(this.size);
        Priority priority = this.priority;
        parcel.writeInt(priority == null ? -1 : priority.ordinal());
        parcel.writeByte(this.selected ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.dir ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.type);
    }
}

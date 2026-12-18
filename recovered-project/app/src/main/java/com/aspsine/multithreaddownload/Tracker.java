package com.aspsine.multithreaddownload;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.frostwire.jlibtorrent.AnnounceEntry;
import com.frostwire.jlibtorrent.Vectors;
import com.frostwire.jlibtorrent.swig.announce_endpoint;
import com.frostwire.jlibtorrent.swig.announce_endpoint_vector;
import com.frostwire.jlibtorrent.swig.announce_entry;
import com.frostwire.jlibtorrent.swig.announce_infohash;
import com.frostwire.jlibtorrent.swig.byte_vector;
import com.turbr00t.idm.R;
import i.d43;
import i.t2;
import i.z41;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Tracker implements Parcelable {
    public static final Parcelable.Creator<Tracker> CREATOR = new t2(18);
    private String announceUrl;
    private String message;
    private boolean nonTracker;
    private volatile int state;

    public Tracker(Parcel parcel) {
        this.state = 3;
        this.message = "";
        this.nonTracker = false;
        this.announceUrl = parcel.readString();
        this.state = parcel.readInt();
        this.message = parcel.readString();
        this.nonTracker = parcel.readByte() != 0;
    }

    public Tracker(AnnounceEntry announceEntry) {
        this(announceEntry.swig());
    }

    public Tracker(announce_entry announce_entryVar) {
        announce_infohash announce_infohashVar;
        this.state = 3;
        String str = "";
        this.message = "";
        this.nonTracker = false;
        try {
            byte_vector byte_vectorVar = announce_entryVar.get_url();
            try {
                this.announceUrl = new String(Vectors.byte_vector2bytes(byte_vectorVar));
                byte_vectorVar.delete();
                this.nonTracker = false;
                if (announce_entryVar.getEndpoints().size() > 0) {
                    announce_endpoint bestEndpoint = getBestEndpoint(announce_entryVar.getEndpoints());
                    if (bestEndpoint == null) {
                        announce_infohashVar = null;
                    } else {
                        announce_infohashVar = bestEndpoint.get_infohash_v1();
                        if (announce_infohashVar == null) {
                            announce_infohashVar = bestEndpoint.get_infohash_v2();
                        }
                    }
                    if (announce_infohashVar != null) {
                        try {
                            str = announce_infohashVar.getMessage();
                        } finally {
                            announce_infohashVar.delete();
                        }
                    }
                    if (announce_infohashVar != null) {
                    }
                    this.message = str;
                    this.state = makeStatus(announce_entryVar, bestEndpoint);
                }
            } catch (Throwable th) {
                byte_vectorVar.delete();
                throw th;
            }
        } catch (Throwable unused) {
        }
    }

    public Tracker(String str, int i2, String str2) {
        this.state = 3;
        this.message = "";
        this.nonTracker = false;
        this.announceUrl = str;
        this.state = i2;
        this.message = str2;
        this.nonTracker = false;
    }

    public Tracker(String str, int i2, String str2, boolean z) {
        this.state = 3;
        this.message = "";
        this.nonTracker = false;
        this.announceUrl = str;
        this.state = i2;
        this.message = str2;
        this.nonTracker = z;
    }

    private String capitalizeFirst(String str, Locale locale) {
        if (d43.m4749(str)) {
            return str;
        }
        return str.substring(0, 1).toUpperCase(locale) + str.substring(1);
    }

    private announce_endpoint getBestEndpoint(announce_endpoint_vector announce_endpoint_vectorVar) {
        if (announce_endpoint_vectorVar.size() == 1) {
            return announce_endpoint_vectorVar.get(0);
        }
        announce_endpoint announce_endpointVar = announce_endpoint_vectorVar.get(0);
        for (int i2 = 0; i2 < announce_endpoint_vectorVar.size(); i2++) {
            if (z41.m10298(announce_endpoint_vectorVar.get(i2)) < z41.m10298(announce_endpointVar)) {
                announce_endpointVar = announce_endpoint_vectorVar.get(i2);
            }
        }
        return announce_endpointVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int makeStatus(announce_entry announce_entryVar, announce_endpoint announce_endpointVar) {
        announce_infohash announce_infohashVar;
        boolean z;
        if (announce_entryVar == null) {
            return -1;
        }
        boolean verified = announce_entryVar.getVerified();
        announce_infohash announce_infohashVar2 = null;
        boolean z2 = false;
        if (verified) {
            if (announce_endpointVar == null) {
                announce_infohashVar = null;
            } else {
                announce_infohashVar = announce_endpointVar.get_infohash_v1();
                if (announce_infohashVar == null) {
                    announce_infohashVar = announce_endpointVar.get_infohash_v2();
                }
            }
            if (announce_infohashVar2 != null) {
                try {
                    if (announce_infohashVar2.getFails() == 0) {
                        if (!announce_infohashVar2.getUpdating()) {
                            z = true;
                            if (announce_infohashVar2 != null) {
                            }
                            if (z) {
                                return 0;
                            }
                        }
                    }
                } finally {
                }
            }
            z = false;
            if (announce_infohashVar2 != null) {
            }
            if (z) {
            }
        }
        if (z41.m10298(announce_endpointVar) == 0) {
            if (announce_endpointVar != null && (announce_infohashVar2 = announce_endpointVar.get_infohash_v1()) == null) {
                announce_infohashVar2 = announce_endpointVar.get_infohash_v2();
            }
            if (announce_infohashVar2 != null) {
                try {
                    if (announce_infohashVar2.getUpdating()) {
                        z2 = true;
                    }
                } finally {
                }
            }
            if (announce_infohashVar2 != null) {
            }
            if (z2) {
                return 1;
            }
        }
        return z41.m10298(announce_endpointVar) == 0 ? 2 : 3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAnnounceUrl() {
        return this.announceUrl;
    }

    public String getMessage() {
        return this.message;
    }

    public int getState() {
        return this.state;
    }

    public String getStateText(Context context) {
        int i2;
        boolean z = this.nonTracker;
        int i3 = this.state;
        if (z) {
            if (i3 != 1) {
                if (this.state == 2) {
                    i2 = R.string.state_disabled;
                }
                i2 = R.string.state_working;
            }
            i2 = R.string.state_not_working;
        } else {
            if (i3 != 0) {
                if (this.state == 1) {
                    i2 = R.string.state_updating;
                } else if (this.state == 2) {
                    i2 = R.string.state_not_contacted;
                } else {
                    if (this.state != 3) {
                        return capitalizeFirst(context.getString(R.string.unknown), context.getResources().getConfiguration().locale);
                    }
                    i2 = R.string.state_not_working;
                }
            }
            i2 = R.string.state_working;
        }
        return context.getString(i2);
    }

    public boolean isNonTracker() {
        return this.nonTracker;
    }

    public void setAnnounceUrl(String str) {
        this.announceUrl = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setState(int i2) {
        this.state = i2;
    }

    public void setState(announce_entry announce_entryVar) {
        try {
            if (announce_entryVar.getEndpoints().size() > 0) {
                this.state = makeStatus(announce_entryVar, getBestEndpoint(announce_entryVar.getEndpoints()));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.announceUrl);
        parcel.writeInt(this.state);
        parcel.writeString(this.message);
        parcel.writeByte(this.nonTracker ? (byte) 1 : (byte) 0);
    }
}

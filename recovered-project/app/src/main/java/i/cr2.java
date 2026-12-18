package i;

import com.frostwire.jlibtorrent.alerts.AlertType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class cr2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final /* synthetic */ int[] f3832;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final /* synthetic */ int[] f3833;

    static {
        int[] iArr = new int[AlertType.values().length];
        f3832 = iArr;
        try {
            iArr[AlertType.ADD_TORRENT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f3832[AlertType.METADATA_RECEIVED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f3832[AlertType.STATE_CHANGED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f3832[AlertType.TORRENT_FINISHED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f3832[AlertType.TORRENT_REMOVED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f3832[AlertType.TORRENT_PAUSED.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f3832[AlertType.FILE_ERROR.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f3832[AlertType.TORRENT_RESUMED.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f3832[AlertType.PIECE_FINISHED.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f3832[AlertType.SAVE_RESUME_DATA.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        int[] iArr2 = new int[vs1.m9749(4).length];
        f3833 = iArr2;
        try {
            iArr2[1] = 1;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            f3833[2] = 2;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            f3833[3] = 3;
        } catch (NoSuchFieldError unused13) {
        }
    }
}

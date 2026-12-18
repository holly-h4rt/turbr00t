package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import com.dropbox.core.oauth.DbxOAuthError;
import i.c0;
import i.f30;
import i.fa;
import i.g10;
import i.ja;
import i.jk;
import i.lr;
import i.xf0;
import i.y21;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class BinaryVersion {
    public static final Companion Companion = new Companion(null);
    private final int major;
    private final int minor;
    private final int[] numbers;
    private final int patch;
    private final List<Integer> rest;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }
    }

    public BinaryVersion(int... iArr) {
        List<Integer> list;
        iArr.getClass();
        this.numbers = iArr;
        Integer m6226 = ja.m6226(0, iArr);
        this.major = m6226 != null ? m6226.intValue() : -1;
        Integer m62262 = ja.m6226(1, iArr);
        this.minor = m62262 != null ? m62262.intValue() : -1;
        Integer m62263 = ja.m6226(2, iArr);
        this.patch = m62263 != null ? m62263.intValue() : -1;
        int length = iArr.length;
        if (length <= 3) {
            list = xf0.f16260;
        } else {
            if (length > 1024) {
                jk.m6316(f30.m5297(new StringBuilder("BinaryVersion with length more than 1024 are not supported. Provided length "), length, '.'));
                throw null;
            }
            list = lr.m6836(new c0(new fa(iArr), 3, length));
        }
        this.rest = list;
    }

    public boolean equals(Object obj) {
        if (obj != null && getClass().equals(obj.getClass())) {
            BinaryVersion binaryVersion = (BinaryVersion) obj;
            if (this.major == binaryVersion.major && this.minor == binaryVersion.minor && this.patch == binaryVersion.patch && y21.m9980(this.rest, binaryVersion.rest)) {
                return true;
            }
        }
        return false;
    }

    public final int getMajor() {
        return this.major;
    }

    public final int getMinor() {
        return this.minor;
    }

    public int hashCode() {
        int i2 = this.major;
        int i3 = (i2 * 31) + this.minor + i2;
        int i4 = (i3 * 31) + this.patch + i3;
        return this.rest.hashCode() + (i4 * 31) + i4;
    }

    public final boolean isAtLeast(int i2, int i3, int i4) {
        int i5 = this.major;
        if (i5 > i2) {
            return true;
        }
        if (i5 >= i2) {
            int i6 = this.minor;
            if (i6 > i3) {
                return true;
            }
            if (i6 >= i3 && this.patch >= i4) {
                return true;
            }
        }
        return false;
    }

    public final boolean isAtLeast(BinaryVersion binaryVersion) {
        binaryVersion.getClass();
        return isAtLeast(binaryVersion.major, binaryVersion.minor, binaryVersion.patch);
    }

    public final boolean isAtMost(int i2, int i3, int i4) {
        int i5 = this.major;
        if (i5 < i2) {
            return true;
        }
        if (i5 <= i2) {
            int i6 = this.minor;
            if (i6 < i3) {
                return true;
            }
            if (i6 <= i3 && this.patch <= i4) {
                return true;
            }
        }
        return false;
    }

    public final boolean isCompatibleTo(BinaryVersion binaryVersion) {
        binaryVersion.getClass();
        int i2 = this.major;
        int i3 = binaryVersion.major;
        if (i2 == 0) {
            if (i3 != 0 || this.minor != binaryVersion.minor) {
                return false;
            }
        } else if (i2 != i3 || this.minor > binaryVersion.minor) {
            return false;
        }
        return true;
    }

    public final int[] toArray() {
        return this.numbers;
    }

    public String toString() {
        int[] array = toArray();
        ArrayList arrayList = new ArrayList();
        for (int i2 : array) {
            if (i2 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i2));
        }
        return arrayList.isEmpty() ? DbxOAuthError.UNKNOWN : lr.m6817(arrayList, ".", null, null, null, 62);
    }
}

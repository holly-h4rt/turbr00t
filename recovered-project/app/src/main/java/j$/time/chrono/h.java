package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class h implements Serializable {
    public static final /* synthetic */ int e = 0;
    private static final long serialVersionUID = 57387258289L;
    public final m a;
    public final int b;
    public final int c;
    public final int d;

    static {
        Object[] objArr = {j$.time.temporal.b.YEARS, j$.time.temporal.b.MONTHS, j$.time.temporal.b.DAYS};
        ArrayList arrayList = new ArrayList(3);
        for (int i2 = 0; i2 < 3; i2++) {
            Object obj = objArr[i2];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        Collections.unmodifiableList(arrayList);
    }

    public h(m mVar, int i2, int i3, int i4) {
        this.a = mVar;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.b == hVar.b && this.c == hVar.c && this.d == hVar.d && this.a.equals(hVar.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ (Integer.rotateLeft(this.d, 16) + (Integer.rotateLeft(this.c, 8) + this.b));
    }

    public final String toString() {
        StringBuilder sb;
        if (this.b == 0 && this.c == 0 && this.d == 0) {
            String mVar = this.a.toString();
            sb = new StringBuilder();
            sb.append(mVar);
            sb.append(" P0D");
        } else {
            sb = new StringBuilder();
            sb.append(this.a.toString());
            sb.append(" P");
            int i2 = this.b;
            if (i2 != 0) {
                sb.append(i2);
                sb.append('Y');
            }
            int i3 = this.c;
            if (i3 != 0) {
                sb.append(i3);
                sb.append('M');
            }
            int i4 = this.d;
            if (i4 != 0) {
                sb.append(i4);
                sb.append('D');
            }
        }
        return sb.toString();
    }

    public Object writeReplace() {
        return new f0((byte) 9, this);
    }
}

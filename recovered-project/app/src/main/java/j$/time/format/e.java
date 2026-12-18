package j$.time.format;

import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e implements f {
    public final f[] a;
    public final boolean b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e(List list, boolean z) {
        this((f[]) r2.toArray(new f[r2.size()]), z);
        ArrayList arrayList = (ArrayList) list;
    }

    public e(f[] fVarArr, boolean z) {
        this.a = fVarArr;
        this.b = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        r8.setLength(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
    
        if (r1 == false) goto L15;
     */
    @Override // j$.time.format.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(p pVar, StringBuilder sb) {
        int length = sb.length();
        boolean z = this.b;
        if (z) {
            pVar.c++;
        }
        try {
            f[] fVarArr = this.a;
            int length2 = fVarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length2) {
                    if (!fVarArr[i2].r(pVar, sb)) {
                        break;
                    }
                    i2++;
                }
            }
            return true;
        } finally {
            if (z) {
                pVar.c--;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        f[] fVarArr = this.a;
        if (fVarArr != null) {
            boolean z = this.b;
            sb.append(z ? "[" : "(");
            for (f fVar : fVarArr) {
                sb.append(fVar);
            }
            sb.append(z ? "]" : ")");
        }
        return sb.toString();
    }
}

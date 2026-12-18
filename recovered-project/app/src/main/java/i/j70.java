package i;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j70 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f7620;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f7621;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ArrayList f7622;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public long f7623;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final /* synthetic */ n70 f7624;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public qm f7625;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f7626;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final long[] f7627;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f7628;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ArrayList f7629;

    public j70(n70 n70Var, String str) {
        str.getClass();
        this.f7624 = n70Var;
        this.f7628 = str;
        n70Var.getClass();
        this.f7627 = new long[2];
        this.f7629 = new ArrayList();
        this.f7622 = new ArrayList();
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i2 = 0; i2 < 2; i2++) {
            sb.append(i2);
            this.f7629.add(this.f7624.f10030.m10427(sb.toString()));
            sb.append(".tmp");
            this.f7622.add(this.f7624.f10030.m10427(sb.toString()));
            sb.setLength(length);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final k70 m6201() {
        String str = ve3.f15212;
        if (this.f7620) {
            n70 n70Var = this.f7624;
            if (n70Var.f10037 || (this.f7625 == null && !this.f7621)) {
                ArrayList arrayList = new ArrayList();
                long[] jArr = (long[]) this.f7627.clone();
                for (int i2 = 0; i2 < 2; i2++) {
                    try {
                        fg2 mo7189 = n70Var.f10031.mo7189((zu1) this.f7629.get(i2));
                        if (!n70Var.f10037) {
                            this.f7626++;
                            mo7189 = new i70(mo7189, n70Var, this);
                        }
                        arrayList.add(mo7189);
                    } catch (FileNotFoundException unused) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            te3.m9321((fg2) it.next());
                        }
                        try {
                            n70Var.m7493(this);
                        } catch (IOException unused2) {
                        }
                    }
                }
                return new k70(this.f7624, this.f7628, this.f7623, arrayList, jArr);
            }
        }
        return null;
    }
}

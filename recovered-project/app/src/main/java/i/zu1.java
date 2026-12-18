package i;

import java.io.File;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zu1 implements Comparable {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final String f17489;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final xl f17490;

    static {
        String str = File.separator;
        str.getClass();
        f17489 = str;
    }

    public zu1(xl xlVar) {
        xlVar.getClass();
        this.f17490 = xlVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        zu1 zu1Var = (zu1) obj;
        zu1Var.getClass();
        return this.f17490.compareTo(zu1Var.f17490);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zu1) && y21.m9980(((zu1) obj).f17490, this.f17490);
    }

    public final int hashCode() {
        return this.f17490.hashCode();
    }

    public final File toFile() {
        return new File(this.f17490.m9928());
    }

    public final String toString() {
        return this.f17490.m9928();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Character m10426() {
        char mo9135;
        xl xlVar = c.f3512;
        xl xlVar2 = this.f17490;
        if (xl.m9927(xlVar2, xlVar) != -1 || xlVar2.mo9134() < 2 || xlVar2.mo9135(1) != 58 || (('a' > (mo9135 = (char) xlVar2.mo9135(0)) || mo9135 >= '{') && ('A' > mo9135 || mo9135 >= '['))) {
            return null;
        }
        return Character.valueOf(mo9135);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i.zk, java.lang.Object] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final zu1 m10427(String str) {
        str.getClass();
        ?? obj = new Object();
        obj.m10406(str);
        return c.m3878(this, c.m3877(obj, false), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0080, code lost:
    
        if (r1.mo9130(0, r3, r3.mo9134()) == false) goto L29;
     */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zu1 m10428() {
        xl xlVar = c.f3510;
        xl xlVar2 = this.f17490;
        if (!y21.m9980(xlVar2, xlVar)) {
            xl xlVar3 = c.f3512;
            if (!y21.m9980(xlVar2, xlVar3)) {
                xl xlVar4 = c.f3511;
                if (!y21.m9980(xlVar2, xlVar4)) {
                    xl xlVar5 = c.f3509;
                    xlVar2.getClass();
                    xlVar5.getClass();
                    int mo9134 = xlVar2.mo9134();
                    int length = xlVar5.f16323.length;
                    if (!xlVar2.mo9130(mo9134 - length, xlVar5, length) || (xlVar2.mo9134() != 2 && !xlVar2.mo9130(xlVar2.mo9134() - 3, xlVar3, 1) && !xlVar2.mo9130(xlVar2.mo9134() - 3, xlVar4, 1))) {
                        int m9925 = xl.m9925(xlVar2, xlVar3);
                        if (m9925 == -1) {
                            m9925 = xl.m9925(xlVar2, xlVar4);
                        }
                        if (m9925 != 2 || m10426() == null) {
                            if (m9925 == 1) {
                                xlVar4.getClass();
                            }
                            if (m9925 != -1) {
                                return new zu1(m9925 == 0 ? xl.m9926(xlVar2, 0, 1, 1) : xl.m9926(xlVar2, 0, m9925, 1));
                            }
                            if (m10426() == null) {
                                return new zu1(xlVar);
                            }
                            if (xlVar2.mo9134() != 2) {
                                return new zu1(xl.m9926(xlVar2, 0, 2, 1));
                            }
                        } else if (xlVar2.mo9134() != 3) {
                            return new zu1(xl.m9926(xlVar2, 0, 3, 1));
                        }
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList m10429() {
        ArrayList arrayList = new ArrayList();
        int m3879 = c.m3879(this);
        xl xlVar = this.f17490;
        if (m3879 == -1) {
            m3879 = 0;
        } else if (m3879 < xlVar.mo9134() && xlVar.mo9135(m3879) == 92) {
            m3879++;
        }
        int mo9134 = xlVar.mo9134();
        int i2 = m3879;
        while (m3879 < mo9134) {
            if (xlVar.mo9135(m3879) == 47 || xlVar.mo9135(m3879) == 92) {
                arrayList.add(xlVar.mo9131(i2, m3879));
                i2 = m3879 + 1;
            }
            m3879++;
        }
        if (i2 < xlVar.mo9134()) {
            arrayList.add(xlVar.mo9131(i2, xlVar.mo9134()));
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [i.zk, java.lang.Object] */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final zu1 m10430(zu1 zu1Var) {
        String str;
        zu1Var.getClass();
        xl xlVar = zu1Var.f17490;
        int m3879 = c.m3879(this);
        xl xlVar2 = this.f17490;
        zu1 zu1Var2 = m3879 == -1 ? null : new zu1(xlVar2.mo9131(0, m3879));
        int m38792 = c.m3879(zu1Var);
        if (y21.m9980(zu1Var2, m38792 == -1 ? null : new zu1(xlVar.mo9131(0, m38792)))) {
            ArrayList m10429 = m10429();
            ArrayList m104292 = zu1Var.m10429();
            int min = Math.min(m10429.size(), m104292.size());
            int i2 = 0;
            while (i2 < min && y21.m9980(m10429.get(i2), m104292.get(i2))) {
                i2++;
            }
            if (i2 == min && xlVar2.mo9134() == xlVar.mo9134()) {
                return bu0.m3837(".");
            }
            if (m104292.subList(i2, m104292.size()).indexOf(c.f3509) == -1) {
                if (y21.m9980(xlVar, c.f3510)) {
                    return this;
                }
                ?? obj = new Object();
                xl m3880 = c.m3880(zu1Var);
                if (m3880 == null && (m3880 = c.m3880(this)) == null) {
                    m3880 = c.m3876(f17489);
                }
                int size = m104292.size();
                for (int i3 = i2; i3 < size; i3++) {
                    obj.m10410(c.f3509);
                    obj.m10410(m3880);
                }
                int size2 = m10429.size();
                while (i2 < size2) {
                    obj.m10410((xl) m10429.get(i2));
                    obj.m10410(m3880);
                    i2++;
                }
                return c.m3877(obj, false);
            }
            str = "Impossible relative path to resolve: ";
        } else {
            str = "Paths of different roots cannot be relative to each other: ";
        }
        ao1.m3531(str, this, " and ", zu1Var);
        return null;
    }
}

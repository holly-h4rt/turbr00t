package i;

import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class c {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final xl f3509;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final xl f3510;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final xl f3511;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final xl f3512;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final xl f3513;

    static {
        xl xlVar = xl.f16322;
        f3512 = p12.m8025("/");
        f3511 = p12.m8025("\\");
        f3513 = p12.m8025("/\\");
        f3510 = p12.m8025(".");
        f3509 = p12.m8025("..");
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final xl m3875(byte b) {
        if (b == 47) {
            return f3512;
        }
        if (b == 92) {
            return f3511;
        }
        jk.m6316(f30.m5276(b, "not a directory separator: "));
        return null;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final xl m3876(String str) {
        if (y21.m9980(str, "/")) {
            return f3512;
        }
        if (y21.m9980(str, "\\")) {
            return f3511;
        }
        jk.m6316(f30.m5292("not a directory separator: ", str));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fe A[EDGE_INSN: B:53:0x00fe->B:54:0x00fe BREAK  A[LOOP:1: B:20:0x009c->B:31:0x00fc], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0096  */
    /* JADX WARN: Type inference failed for: r1v0, types: [i.zk, java.lang.Object] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final zu1 m3877(zk zkVar, boolean z) {
        xl xlVar;
        char m10394;
        boolean z2;
        boolean m10396;
        xl xlVar2;
        int size;
        int i2;
        xl mo3603;
        ?? obj = new Object();
        xl xlVar3 = null;
        int i3 = 0;
        while (true) {
            if (!zkVar.m10399(f3512)) {
                xlVar = f3511;
                if (!zkVar.m10399(xlVar)) {
                    break;
                }
            }
            byte readByte = zkVar.readByte();
            if (xlVar3 == null) {
                xlVar3 = m3875(readByte);
            }
            i3++;
        }
        boolean z3 = i3 >= 2 && y21.m9980(xlVar3, xlVar);
        xl xlVar4 = f3513;
        if (z3) {
            xlVar3.getClass();
            obj.m10410(xlVar3);
        } else {
            if (i3 <= 0) {
                long m10393 = zkVar.m10393(xlVar4);
                if (xlVar3 == null) {
                    xlVar3 = m10393 == -1 ? m3876(zu1.f17489) : m3875(zkVar.m10394(m10393));
                }
                if (y21.m9980(xlVar3, xlVar)) {
                    if (zkVar.f17356 >= 2 && zkVar.m10394(1L) == 58 && (('a' <= (m10394 = (char) zkVar.m10394(0L)) && m10394 < '{') || ('A' <= m10394 && m10394 < '['))) {
                        obj.write(zkVar, m10393 == 2 ? 3L : 2L);
                    }
                }
                z2 = obj.f17356 <= 0;
                ArrayList arrayList = new ArrayList();
                while (true) {
                    m10396 = zkVar.m10396();
                    xlVar2 = f3510;
                    if (!m10396) {
                        break;
                    }
                    boolean z4 = z2;
                    long m103932 = zkVar.m10393(xlVar4);
                    if (m103932 == -1) {
                        mo3603 = zkVar.mo3603(zkVar.f17356);
                    } else {
                        mo3603 = zkVar.mo3603(m103932);
                        zkVar.readByte();
                    }
                    xl xlVar5 = f3509;
                    if (y21.m9980(mo3603, xlVar5)) {
                        if (!z4 || !arrayList.isEmpty()) {
                            if (z && (z4 || (!arrayList.isEmpty() && !y21.m9980(lr.m6846(arrayList), xlVar5)))) {
                                if (!z3 || arrayList.size() != 1) {
                                    lr.m6840(arrayList);
                                }
                            }
                            arrayList.add(mo3603);
                        }
                    } else if (!y21.m9980(mo3603, xlVar2)) {
                        if (y21.m9980(mo3603, xl.f16322)) {
                        }
                        arrayList.add(mo3603);
                    }
                    z2 = z4;
                }
                size = arrayList.size();
                for (i2 = 0; i2 < size; i2++) {
                    if (i2 > 0) {
                        obj.m10410(xlVar3);
                    }
                    obj.m10410((xl) arrayList.get(i2));
                }
                if (obj.f17356 == 0) {
                    obj.m10410(xlVar2);
                }
                return new zu1(obj.mo3603(obj.f17356));
            }
            xlVar3.getClass();
        }
        obj.m10410(xlVar3);
        if (obj.f17356 <= 0) {
        }
        ArrayList arrayList2 = new ArrayList();
        while (true) {
            m10396 = zkVar.m10396();
            xlVar2 = f3510;
            if (!m10396) {
            }
            z2 = z4;
        }
        size = arrayList2.size();
        while (i2 < size) {
        }
        if (obj.f17356 == 0) {
        }
        return new zu1(obj.mo3603(obj.f17356));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [i.zk, java.lang.Object] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final zu1 m3878(zu1 zu1Var, zu1 zu1Var2, boolean z) {
        zu1Var2.getClass();
        if (m3879(zu1Var2) != -1 || zu1Var2.m10426() != null) {
            return zu1Var2;
        }
        xl m3880 = m3880(zu1Var);
        if (m3880 == null && (m3880 = m3880(zu1Var2)) == null) {
            m3880 = m3876(zu1.f17489);
        }
        ?? obj = new Object();
        obj.m10410(zu1Var.f17490);
        if (obj.f17356 > 0) {
            obj.m10410(m3880);
        }
        obj.m10410(zu1Var2.f17490);
        return m3877(obj, z);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final int m3879(zu1 zu1Var) {
        xl xlVar = zu1Var.f17490;
        if (xlVar.mo9134() == 0) {
            return -1;
        }
        if (xlVar.mo9135(0) != 47) {
            if (xlVar.mo9135(0) != 92) {
                if (xlVar.mo9134() <= 2 || xlVar.mo9135(1) != 58 || xlVar.mo9135(2) != 92) {
                    return -1;
                }
                char mo9135 = (char) xlVar.mo9135(0);
                return (('a' > mo9135 || mo9135 >= '{') && ('A' > mo9135 || mo9135 >= '[')) ? -1 : 3;
            }
            if (xlVar.mo9134() > 2 && xlVar.mo9135(1) == 92) {
                xl xlVar2 = f3511;
                xlVar2.getClass();
                int mo9133 = xlVar.mo9133(2, xlVar2.mo9137());
                return mo9133 == -1 ? xlVar.mo9134() : mo9133;
            }
        }
        return 1;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final xl m3880(zu1 zu1Var) {
        xl xlVar = zu1Var.f17490;
        xl xlVar2 = f3512;
        if (xl.m9927(xlVar, xlVar2) != -1) {
            return xlVar2;
        }
        xl xlVar3 = zu1Var.f17490;
        xl xlVar4 = f3511;
        if (xl.m9927(xlVar3, xlVar4) == -1) {
            return null;
        }
        return xlVar4;
    }
}

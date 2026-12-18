package i;

import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nu0 {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f10371;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f10373;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final b22 f10376;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f10375 = 4096;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ArrayList f10374 = new ArrayList();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public bt0[] f10372 = new bt0[8];

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f10370 = 7;

    public nu0(kw0 kw0Var) {
        this.f10376 = new b22(kw0Var);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int m7570(int i2, int i3) {
        int i4 = i2 & i3;
        if (i4 < i3) {
            return i4;
        }
        int i5 = 0;
        while (true) {
            byte readByte = this.f10376.readByte();
            byte[] bArr = te3.f14049;
            int i6 = readByte & 255;
            if ((readByte & 128) == 0) {
                return i3 + (i6 << i5);
            }
            i3 += (readByte & Byte.MAX_VALUE) << i5;
            i5 += 7;
        }
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [i.zk, java.lang.Object] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final xl m7571() {
        b22 b22Var = this.f10376;
        byte readByte = b22Var.readByte();
        byte[] bArr = te3.f14049;
        int i2 = readByte & 255;
        int i3 = 0;
        boolean z = (readByte & 128) == 128;
        long m7570 = m7570(i2, 127);
        if (!z) {
            return b22Var.mo3603(m7570);
        }
        ?? obj = new Object();
        eh ehVar = uw0.f14909;
        eh ehVar2 = ehVar;
        int i4 = 0;
        for (long j = 0; j < m7570; j++) {
            byte readByte2 = b22Var.readByte();
            byte[] bArr2 = te3.f14049;
            i3 = (i3 << 8) | (readByte2 & 255);
            i4 += 8;
            while (i4 >= 8) {
                int i5 = i4 - 8;
                eh[] ehVarArr = (eh[]) ehVar2.f5044;
                ehVarArr.getClass();
                ehVar2 = ehVarArr[(i3 >>> i5) & 255];
                ehVar2.getClass();
                if (((eh[]) ehVar2.f5044) == null) {
                    obj.m10413(ehVar2.f5043);
                    i4 -= ehVar2.f5042;
                    ehVar2 = ehVar;
                } else {
                    i4 = i5;
                }
            }
        }
        while (i4 > 0) {
            eh[] ehVarArr2 = (eh[]) ehVar2.f5044;
            ehVarArr2.getClass();
            eh ehVar3 = ehVarArr2[(i3 << (8 - i4)) & 255];
            ehVar3.getClass();
            int i6 = ehVar3.f5042;
            if (((eh[]) ehVar3.f5044) != null || i6 > i4) {
                break;
            }
            obj.m10413(ehVar3.f5043);
            i4 -= i6;
            ehVar2 = ehVar;
        }
        return obj.mo3603(obj.f17356);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final xl m7572(int i2) {
        bt0 bt0Var;
        if (i2 >= 0) {
            bt0[] bt0VarArr = pu0.f11857;
            if (i2 <= bt0VarArr.length - 1) {
                bt0Var = bt0VarArr[i2];
                return bt0Var.f3417;
            }
        }
        int length = this.f10370 + 1 + (i2 - pu0.f11857.length);
        if (length >= 0) {
            bt0[] bt0VarArr2 = this.f10372;
            if (length < bt0VarArr2.length) {
                bt0Var = bt0VarArr2[length];
                bt0Var.getClass();
                return bt0Var.f3417;
            }
        }
        jw0.m6368(i2 + 1, "Header index too large ");
        return null;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m7573(int i2) {
        int i3;
        int i4 = 0;
        if (i2 > 0) {
            int length = this.f10372.length;
            while (true) {
                length--;
                i3 = this.f10370;
                if (length < i3 || i2 <= 0) {
                    break;
                }
                bt0 bt0Var = this.f10372[length];
                bt0Var.getClass();
                int i5 = bt0Var.f3418;
                i2 -= i5;
                this.f10373 -= i5;
                this.f10371--;
                i4++;
            }
            bt0[] bt0VarArr = this.f10372;
            int i6 = i3 + 1;
            System.arraycopy(bt0VarArr, i6, bt0VarArr, i6 + i4, this.f10371);
            this.f10370 += i4;
        }
        return i4;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m7574(bt0 bt0Var) {
        this.f10374.add(bt0Var);
        int i2 = bt0Var.f3418;
        int i3 = this.f10375;
        if (i2 > i3) {
            ja.m6210(r6, null, 0, this.f10372.length);
            this.f10370 = this.f10372.length - 1;
            this.f10371 = 0;
            this.f10373 = 0;
            return;
        }
        m7573((this.f10373 + i2) - i3);
        int i4 = this.f10371 + 1;
        bt0[] bt0VarArr = this.f10372;
        int length = bt0VarArr.length;
        if (i4 > length) {
            bt0[] bt0VarArr2 = new bt0[length << 1];
            System.arraycopy(bt0VarArr, 0, bt0VarArr2, length, length);
            this.f10370 = this.f10372.length - 1;
            this.f10372 = bt0VarArr2;
            bt0VarArr = bt0VarArr2;
        }
        int i5 = this.f10370;
        this.f10370 = i5 - 1;
        bt0VarArr[i5] = bt0Var;
        this.f10371++;
        this.f10373 += i2;
    }
}

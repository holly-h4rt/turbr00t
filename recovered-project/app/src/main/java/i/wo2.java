package i;

import java.util.Arrays;
import org.jsoup.nodes.Document;
import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum wo2 extends mq2 {
    public wo2() {
        super("AttributeName", 34);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0084, code lost:
    
        if ((r8.f14762 instanceof i.sn2) != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0097, code lost:
    
        if (r9 > (-1)) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c5, code lost:
    
        r7.f12983 = r0;
        r7.f12984 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c4, code lost:
    
        r0 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c2, code lost:
    
        if (r9 > (-1)) goto L52;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x0076. Please report as an issue. */
    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        rn2 rn2Var;
        int pos;
        int i2;
        mq2 mq2Var;
        int pos2 = characterReader.pos();
        characterReader.m11118();
        int i3 = characterReader.f18579;
        int i4 = characterReader.f18574;
        char[] cArr = characterReader.f18580;
        int i5 = i3;
        while (i5 < i4) {
            if (Arrays.binarySearch(mq2.f9812, cArr[i5]) >= 0) {
                break;
            } else {
                i5++;
            }
        }
        String m11117 = characterReader.m11117(i3, i5);
        rn2 rn2Var2 = un2Var.f14762;
        int pos3 = characterReader.pos();
        rn2Var2.getClass();
        rn2Var2.f12985.m5370(m11117.replace((char) 0, (char) 65533));
        if (rn2Var2.f12979) {
            int i6 = rn2Var2.f12983;
            if (i6 > -1) {
                pos2 = i6;
            }
            rn2Var2.f12983 = pos2;
            rn2Var2.f12984 = pos3;
        }
        int pos4 = characterReader.pos();
        char consume = characterReader.consume();
        xo2 xo2Var = mq2.f9779;
        if (consume != '\t' && consume != '\n' && consume != '\f' && consume != '\r' && consume != ' ') {
            if (consume != '\"' && consume != '\'') {
                if (consume != '/') {
                    fo2 fo2Var = mq2.f9753;
                    if (consume != 65535) {
                        switch (consume) {
                            case '<':
                                break;
                            case '=':
                                mq2Var = mq2.f9780;
                                break;
                            case '>':
                                un2Var.m9508();
                                break;
                            case '?':
                                if (un2Var.f14772 == Document.OutputSettings.Syntax.xml) {
                                    break;
                                }
                            default:
                                rn2Var = un2Var.f14762;
                                pos = characterReader.pos();
                                rn2Var.f12985.m5367(consume);
                                if (rn2Var.f12979) {
                                    i2 = rn2Var.f12983;
                                    break;
                                } else {
                                    return;
                                }
                        }
                    } else {
                        un2Var.m9502(this);
                    }
                    un2Var.m9501(fo2Var);
                    return;
                }
                mq2Var = mq2.f9778;
                un2Var.m9501(mq2Var);
                return;
            }
            un2Var.m9503(this);
            rn2Var = un2Var.f14762;
            pos = characterReader.pos();
            rn2Var.f12985.m5367(consume);
            if (!rn2Var.f12979) {
                return;
            } else {
                i2 = rn2Var.f12983;
            }
        }
        un2Var.m9501(xo2Var);
    }
}

package i;

import java.util.Arrays;
import java.util.Objects;
import org.jsoup.helper.Validate;
import org.jsoup.internal.LineMap;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.NodeInternals;
import org.jsoup.parser.ParseSettings;
import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class rn2 extends u0 {
    public int O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public String f12972;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f12973;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public Attributes f12974;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final fd1 f12975;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int[] f12976;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public int f12977;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final rt2 f12978;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final boolean f12979;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f12980;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public int f12981;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public String[] f12982;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public int f12983;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public int f12984;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final fd1 f12985;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final fd1 f12986;

    public rn2(Token$TokenType token$TokenType, rt2 rt2Var) {
        super(token$TokenType);
        int i2 = 17;
        boolean z = false;
        this.f12975 = new fd1(i2, z);
        this.f12973 = false;
        this.f12985 = new fd1(i2, z);
        this.f12986 = new fd1(i2, z);
        this.f12980 = false;
        this.f12978 = rt2Var;
        this.f12979 = rt2Var.f13063;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void m8843(int i2, int i3) {
        if (this.f12979) {
            int i4 = this.f12981;
            if (i4 > -1) {
                i2 = i4;
            }
            this.f12981 = i2;
            this.O = i3;
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m8844(ParseSettings parseSettings) {
        int i2;
        rt2 rt2Var = this.f12978;
        if (!rt2Var.f13063 || (i2 = this.f12977) == 0 || this.f12974 == null) {
            return;
        }
        this.f12977 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            String str = this.f12982[i3];
            Objects.requireNonNull(str);
            String normalizeAttribute = parseSettings.normalizeAttribute(str);
            if (!this.f12974.sourceRange(normalizeAttribute).isTracked()) {
                int i4 = i3 << 2;
                Attributes attributes = this.f12974;
                LineMap lineMap = rt2Var.f13064;
                int[] iArr = this.f12976;
                NodeInternals.attributeRange(attributes, normalizeAttribute, lineMap, iArr[i4], iArr[i4 + 1], iArr[i4 + 2], iArr[i4 + 3]);
            }
            this.f12982[i3] = null;
        }
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m8845(String str) {
        fd1 fd1Var = this.f12975;
        fd1Var.m5363();
        fd1Var.f5530 = str;
        this.f12972 = Normalizer.lowerCase(fd1Var.m5364());
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m8846(int i2, int i3, char c) {
        this.f12986.m5367(c);
        m8843(i2, i3);
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m8847(String str) {
        String replace = str.replace((char) 0, (char) 65533);
        fd1 fd1Var = this.f12975;
        fd1Var.m5370(replace);
        this.f12972 = Normalizer.lowerCase(fd1Var.m5364());
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m8848(int i2, int i3, int[] iArr) {
        for (int i4 : iArr) {
            fd1 fd1Var = this.f12986;
            StringBuilder sb = (StringBuilder) fd1Var.f5531;
            if (sb != null) {
                sb.appendCodePoint(i4);
            } else if (((String) fd1Var.f5530) != null) {
                StringBuilder borrowBuilder = StringUtil.borrowBuilder();
                fd1Var.f5531 = borrowBuilder;
                borrowBuilder.append((String) fd1Var.f5530);
                fd1Var.f5530 = null;
                ((StringBuilder) fd1Var.f5531).appendCodePoint(i4);
            } else {
                fd1Var.f5530 = String.valueOf(Character.toChars(i4));
            }
        }
        m8843(i2, i3);
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final String m8849() {
        String m5364 = this.f12975.m5364();
        return m5364.isEmpty() ? "[unset]" : m5364;
    }

    @Override // i.u0
    /* renamed from: ۦۗۤ, reason: merged with bridge method [inline-methods] */
    public rn2 mo6777() {
        this.f14320 = -1;
        this.f14321 = -1;
        this.f12975.m5363();
        this.f12972 = null;
        this.f12973 = false;
        this.f12974 = null;
        String[] strArr = this.f12982;
        if (strArr != null) {
            Arrays.fill(strArr, 0, this.f12977, (Object) null);
        }
        this.f12977 = 0;
        this.f12985.m5363();
        this.f12986.m5363();
        this.f12980 = false;
        if (this.f12979) {
            this.O = -1;
            this.f12981 = -1;
            this.f12984 = -1;
            this.f12983 = -1;
        }
        return this;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final void m8850() {
        int i2;
        if (this.f12974 == null) {
            this.f12974 = new Attributes();
        }
        fd1 fd1Var = this.f12985;
        boolean m5369 = fd1Var.m5369();
        fd1 fd1Var2 = this.f12986;
        if (m5369 && this.f12974.size() < 512) {
            String trim = fd1Var.m5364().trim();
            if (!trim.isEmpty()) {
                this.f12974.add(trim, fd1Var2.m5369() ? fd1Var2.m5364() : this.f12980 ? "" : null);
                if (this.f12978.f13063 && m9413()) {
                    if (!fd1Var2.m5369()) {
                        int i3 = this.f12984;
                        this.O = i3;
                        this.f12981 = i3;
                    }
                    int i4 = this.f12983;
                    int i5 = this.f12984;
                    int i6 = this.f12981;
                    int i7 = this.O;
                    int i8 = this.f12977 + 1;
                    String[] strArr = this.f12982;
                    if (strArr != null) {
                        int length = strArr.length;
                        if (length < i8) {
                            i2 = length << 1;
                        }
                        String[] strArr2 = this.f12982;
                        int i9 = this.f12977;
                        strArr2[i9] = trim;
                        int i10 = i9 << 2;
                        int[] iArr = this.f12976;
                        iArr[i10] = i4;
                        iArr[i10 + 1] = i5;
                        iArr[i10 + 2] = i6;
                        iArr[i10 + 3] = i7;
                        this.f12977 = i9 + 1;
                    } else {
                        i2 = 3;
                    }
                    if (i2 >= i8) {
                        i8 = i2;
                    }
                    this.f12982 = strArr == null ? new String[i8] : (String[]) Arrays.copyOf(strArr, i8);
                    int[] iArr2 = this.f12976;
                    int i11 = i8 << 2;
                    this.f12976 = iArr2 == null ? new int[i11] : Arrays.copyOf(iArr2, i11);
                    String[] strArr22 = this.f12982;
                    int i92 = this.f12977;
                    strArr22[i92] = trim;
                    int i102 = i92 << 2;
                    int[] iArr3 = this.f12976;
                    iArr3[i102] = i4;
                    iArr3[i102 + 1] = i5;
                    iArr3[i102 + 2] = i6;
                    iArr3[i102 + 3] = i7;
                    this.f12977 = i92 + 1;
                }
            }
        }
        fd1Var.m5363();
        fd1Var2.m5363();
        this.f12980 = false;
        if (this.f12979) {
            this.O = -1;
            this.f12981 = -1;
            this.f12984 = -1;
            this.f12983 = -1;
        }
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final String m8851() {
        String str = this.f12972;
        Validate.isFalse(str == null || str.isEmpty());
        return this.f12972;
    }
}

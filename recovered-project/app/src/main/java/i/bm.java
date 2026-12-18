package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bm extends gg0 {
    public bm(String str) {
        super(str.replaceAll("(?s)/\\*.*?\\*/", ""));
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final String m3798() {
        int i2;
        String str = (String) this.f6172;
        boolean m5545 = m5545();
        int i3 = this.f6173;
        if (m5545) {
            i2 = i3;
        } else {
            int charAt = str.charAt(i3);
            if (charAt == 45) {
                charAt = m5557();
            }
            if ((charAt < 65 || charAt > 90) && ((charAt < 97 || charAt > 122) && charAt != 95)) {
                i2 = i3;
            } else {
                while (true) {
                    int m5557 = m5557();
                    if (m5557 < 65 || m5557 > 90) {
                        if (m5557 < 97 || m5557 > 122) {
                            if (m5557 < 48 || m5557 > 57) {
                                if (m5557 != 45 && m5557 != 95) {
                                    break;
                                }
                            }
                        }
                    }
                }
                i2 = this.f6173;
            }
            this.f6173 = i3;
        }
        if (i2 == i3) {
            return null;
        }
        String substring = str.substring(i3, i2);
        this.f6173 = i2;
        return substring;
    }
}

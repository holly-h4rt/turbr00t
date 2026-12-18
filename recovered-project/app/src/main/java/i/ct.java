package i;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Xml;
import com.aspsine.multithreaddownload.HostSource;
import idm.internet.download.manager.HostsSourceManagement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ct implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3840;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f3841;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final Object f3842;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Object f3843;

    public ct(int i2, String str, List list) {
        this.f3840 = 1;
        this.f3841 = i2;
        this.f3843 = str;
        this.f3842 = list;
    }

    public ct(cu0 cu0Var, HostSource hostSource, int i2) {
        this.f3840 = 2;
        this.f3842 = cu0Var;
        this.f3843 = hostSource;
        this.f3841 = i2;
    }

    public ct(qz1 qz1Var, int i2, String str) {
        this.f3840 = 5;
        this.f3843 = qz1Var;
        this.f3841 = i2;
        this.f3842 = str;
    }

    public ct(rg2 rg2Var) {
        this.f3840 = 4;
        np npVar = np.f10332;
        this.f3842 = rg2Var;
        this.f3843 = npVar;
        this.f3841 = Integer.MAX_VALUE;
    }

    public /* synthetic */ ct(Object obj, Parcelable parcelable, int i2, int i3) {
        this.f3840 = i3;
        this.f3843 = obj;
        this.f3842 = parcelable;
        this.f3841 = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0292, code lost:
    
        r0 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0295, code lost:
    
        r0 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x02b5, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x023d, code lost:
    
        r15 = 2;
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0215, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01dc, code lost:
    
        if (r10.size() <= 0) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01de, code lost:
    
        r0 = new java.lang.Object();
        r1 = r10.size();
        r0.f17017 = new int[r1];
        r0.f17018 = new float[r1];
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01f0, code lost:
    
        if (r2 >= r1) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01f2, code lost:
    
        ((int[]) r0.f17017)[r2] = ((java.lang.Integer) r10.get(r2)).intValue();
        ((float[]) r0.f17018)[r2] = ((java.lang.Float) r8.get(r2)).floatValue();
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0216, code lost:
    
        if (r0 != 0) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0218, code lost:
    
        r0 = new java.lang.Object();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x021d, code lost:
    
        if (r20 == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x021f, code lost:
    
        r0.f17017 = new int[]{r5, r11, r6};
        r0.f17018 = new float[]{0.0f, 0.5f, 1.0f};
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x022e, code lost:
    
        r0.f17017 = new int[]{r5, r6};
        r15 = 2;
        r0.f17018 = new float[]{0.0f, 1.0f};
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x023f, code lost:
    
        if (r12 == 1) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0241, code lost:
    
        if (r12 == r15) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0243, code lost:
    
        r17 = (int[]) r0.f17017;
        r18 = (float[]) r0.f17018;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0251, code lost:
    
        if (r13 == 1) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0253, code lost:
    
        if (r13 == r15) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0255, code lost:
    
        r0 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x025d, code lost:
    
        r12 = new android.graphics.LinearGradient(r22, r25, r26, r16, r17, r18, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x02a6, code lost:
    
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x02ad, code lost:
    
        return new i.ct(r12, null, r13, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0258, code lost:
    
        r0 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x025b, code lost:
    
        r0 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0269, code lost:
    
        r12 = new android.graphics.SweepGradient(r7, r9, (int[]) r0.f17017, (float[]) r0.f17018);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x027b, code lost:
    
        if (r24 <= 0.0f) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x027d, code lost:
    
        r1 = (int[]) r0.f17017;
        r22 = (float[]) r0.f17018;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x028a, code lost:
    
        if (r13 == 1) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x028d, code lost:
    
        if (r13 == 2) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x028f, code lost:
    
        r0 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0297, code lost:
    
        r12 = new android.graphics.RadialGradient(r7, r9, r24, r1, r22, r0);
     */
    /* JADX WARN: Type inference failed for: r0v21, types: [i.yy, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v22, types: [i.yy, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ct m4063(Resources resources, int i2, Resources.Theme theme) {
        int next;
        float f;
        int i3;
        float f2;
        XmlResourceParser xml = resources.getXml(i2);
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                String name = xml.getName();
                name.getClass();
                Object obj = null;
                int i4 = 0;
                if (!name.equals("gradient")) {
                    if (name.equals("selector")) {
                        ColorStateList m7568 = ns.m7568(resources, xml, asAttributeSet, theme);
                        return new ct(obj, m7568, m7568.getDefaultColor(), i4);
                    }
                    throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
                }
                String name2 = xml.getName();
                if (!name2.equals("gradient")) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
                }
                TypedArray m9577 = uv2.m9577(resources, theme, asAttributeSet, o02.f10498);
                float f3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? m9577.getFloat(8, 0.0f) : 0.0f;
                float f4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? m9577.getFloat(9, 0.0f) : 0.0f;
                float f5 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? m9577.getFloat(10, 0.0f) : 0.0f;
                float f6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? m9577.getFloat(11, 0.0f) : 0.0f;
                float f7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? m9577.getFloat(3, 0.0f) : 0.0f;
                float f8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? m9577.getFloat(4, 0.0f) : 0.0f;
                int i5 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null ? m9577.getInt(2, 0) : 0;
                int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? m9577.getColor(0, 0) : 0;
                boolean z = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
                int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? m9577.getColor(7, 0) : 0;
                int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? m9577.getColor(1, 0) : 0;
                if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null) {
                    f = f3;
                    i3 = m9577.getInt(6, 0);
                } else {
                    f = f3;
                    i3 = 0;
                }
                float f9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? m9577.getFloat(5, 0.0f) : 0.0f;
                m9577.recycle();
                int depth = xml.getDepth() + 1;
                ArrayList arrayList = new ArrayList(20);
                float f10 = f9;
                ArrayList arrayList2 = new ArrayList(20);
                while (true) {
                    int next2 = xml.next();
                    float f11 = f4;
                    if (next2 == 1) {
                        f2 = f5;
                        break;
                    }
                    int depth2 = xml.getDepth();
                    f2 = f5;
                    if (depth2 < depth && next2 == 3) {
                        break;
                    }
                    if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                        TypedArray m95772 = uv2.m9577(resources, theme, asAttributeSet, o02.f10497);
                        boolean hasValue = m95772.hasValue(0);
                        boolean hasValue2 = m95772.hasValue(1);
                        if (!hasValue || !hasValue2) {
                            break;
                        }
                        int color4 = m95772.getColor(0, 0);
                        float f12 = m95772.getFloat(1, 0.0f);
                        m95772.recycle();
                        arrayList2.add(Integer.valueOf(color4));
                        arrayList.add(Float.valueOf(f12));
                    }
                    f4 = f11;
                    f5 = f2;
                }
                throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
            }
        } while (next != 1);
        throw new XmlPullParserException("No start tag found");
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static ct m4064(String str) {
        if (!str.isEmpty()) {
            return str.length() == 1 ? new ct(new le1(new qp(str.charAt(0)), 15)) : new ct(new mf(str, 4));
        }
        jk.m6316("The separator may not be the empty string.");
        return null;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        new hs(this, (HostsSourceManagement) ((cu0) this.f3842).f3852.f4615.f5779).execute();
    }

    public String toString() {
        if (this.f3840 != 5) {
            return super.toString();
        }
        return (((qz1) this.f3843) == qz1.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1") + ' ' + this.f3841 + ' ' + ((String) this.f3842);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public List m4065(CharSequence charSequence) {
        charSequence.getClass();
        Iterator mo6761 = ((rg2) this.f3842).mo6761(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (true) {
            pg2 pg2Var = (pg2) mo6761;
            if (!pg2Var.hasNext()) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add((String) pg2Var.next());
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean m4066() {
        ColorStateList colorStateList;
        return ((Shader) this.f3843) == null && (colorStateList = (ColorStateList) this.f3842) != null && colorStateList.isStateful();
    }
}

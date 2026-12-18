package org.jsoup.nodes;

import i.jw0;
import i.qa;
import i.sa;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.QuietAppendable;
import org.jsoup.internal.SharedConstants;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Range;
import org.jsoup.parser.ParseSettings;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Attributes implements Iterable<Attribute>, Cloneable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f18498 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public String[] f18499 = new String[3];

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Object[] f18500 = new Object[3];

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static boolean m11051(String str) {
        return str.length() > 1 && str.charAt(0) == '/';
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static String m11052(Object obj) {
        return obj instanceof String ? (String) obj : "";
    }

    public Attributes add(String str, String str2) {
        m11063(str2, str);
        return this;
    }

    public void addAll(Attributes attributes) {
        int size = attributes.size();
        if (size != 0) {
            m11062(this.f18498 + size);
            boolean z = this.f18498 != 0;
            Iterator<Attribute> it = attributes.iterator();
            while (it.hasNext()) {
                Attribute next = it.next();
                if (z) {
                    put(next);
                } else {
                    m11063(next.getValue(), next.getKey());
                }
            }
        }
    }

    public List<Attribute> asList() {
        ArrayList arrayList = new ArrayList(this.f18498);
        for (int i2 = 0; i2 < this.f18498; i2++) {
            String str = this.f18499[i2];
            if (!m11051(str)) {
                arrayList.add(new Attribute(str, (String) this.f18500[i2], this));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public Attribute attribute(String str) {
        int m11057 = m11057(str);
        if (m11057 == -1) {
            return null;
        }
        return new Attribute(str, m11052(this.f18500[m11057]), this);
    }

    public Attributes clone() {
        try {
            Attributes attributes = (Attributes) super.clone();
            attributes.f18498 = this.f18498;
            attributes.f18499 = (String[]) Arrays.copyOf(this.f18499, this.f18498);
            attributes.f18500 = Arrays.copyOf(this.f18500, this.f18498);
            int m11057 = m11057(SharedConstants.UserDataKey);
            if (m11057 != -1) {
                attributes.f18500[m11057] = new HashMap((Map) this.f18500[m11057]);
            }
            int m110572 = m11057(SharedConstants.RangeSpansKey);
            if (m110572 == -1) {
                return attributes;
            }
            attributes.f18500[m110572] = ((e) this.f18500[m110572]).m11111();
            return attributes;
        } catch (CloneNotSupportedException e) {
            jw0.m6359(e);
            return null;
        }
    }

    public Map<String, String> dataset() {
        return new sa(this);
    }

    public int deduplicate(ParseSettings parseSettings) {
        int i2 = 0;
        if (this.f18498 == 0) {
            return 0;
        }
        boolean preserveAttributeCase = parseSettings.preserveAttributeCase();
        int i3 = 0;
        while (i2 < this.f18498) {
            String str = this.f18499[i2];
            i2++;
            int i4 = i2;
            while (i4 < this.f18498) {
                String str2 = this.f18499[i4];
                if (preserveAttributeCase ? str.equals(str2) : str.equalsIgnoreCase(str2)) {
                    i3++;
                    m11060(i4);
                    i4--;
                }
                i4++;
            }
        }
        return i3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Attributes attributes = (Attributes) obj;
            if (this.f18498 != attributes.f18498) {
                return false;
            }
            for (int i2 = 0; i2 < this.f18498; i2++) {
                int m11057 = attributes.m11057(this.f18499[i2]);
                if (m11057 == -1 || !Objects.equals(this.f18500[i2], attributes.f18500[m11057])) {
                    return false;
                }
            }
        }
        return true;
    }

    public String get(String str) {
        int m11057 = m11057(str);
        return m11057 == -1 ? "" : m11052(this.f18500[m11057]);
    }

    public String getIgnoreCase(String str) {
        int m11061 = m11061(str);
        return m11061 == -1 ? "" : m11052(this.f18500[m11061]);
    }

    public boolean hasDeclaredValueForKey(String str) {
        int m11057 = m11057(str);
        return (m11057 == -1 || this.f18500[m11057] == null) ? false : true;
    }

    public boolean hasDeclaredValueForKeyIgnoreCase(String str) {
        int m11061 = m11061(str);
        return (m11061 == -1 || this.f18500[m11061] == null) ? false : true;
    }

    public boolean hasKey(String str) {
        return m11057(str) != -1;
    }

    public boolean hasKeyIgnoreCase(String str) {
        return m11061(str) != -1;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f18500) + (((this.f18498 * 31) + Arrays.hashCode(this.f18499)) * 31);
    }

    public String html() {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        m11056(QuietAppendable.wrap(borrowBuilder), new Document.OutputSettings());
        return StringUtil.releaseBuilder(borrowBuilder);
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<Attribute> iterator() {
        return new qa(this);
    }

    public void normalize() {
        for (int i2 = 0; i2 < this.f18498; i2++) {
            String str = this.f18499[i2];
            if (!m11051(str)) {
                this.f18499[i2] = Normalizer.lowerCase(str);
            }
        }
    }

    public Attributes put(String str, String str2) {
        Validate.notNull(str);
        int m11057 = m11057(str);
        if (m11057 != -1) {
            this.f18500[m11057] = str2;
        } else {
            m11063(str2, str);
        }
        return this;
    }

    public Attributes put(String str, boolean z) {
        if (z) {
            m11059(str, null);
        } else {
            remove(str);
        }
        return this;
    }

    public Attributes put(Attribute attribute) {
        Validate.notNull(attribute);
        put(attribute.getKey(), attribute.getValue());
        attribute.f18497 = this;
        return this;
    }

    public void remove(String str) {
        int m11057 = m11057(str);
        if (m11057 != -1) {
            m11060(m11057);
        }
    }

    public void removeIgnoreCase(String str) {
        int m11061 = m11061(str);
        if (m11061 != -1) {
            m11060(m11061);
        }
    }

    public int size() {
        if (this.f18498 == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f18498; i3++) {
            if (!m11051(this.f18499[i3])) {
                i2++;
            }
        }
        return i2;
    }

    public Attributes sourceRange(String str, Range.AttributeRange attributeRange) {
        Validate.notNull(str);
        Validate.notNull(attributeRange);
        NodeInternals.attributeRange(this, str, attributeRange);
        return this;
    }

    public Range.AttributeRange sourceRange(String str) {
        e m11054;
        int m11053 = m11053(str);
        if (m11053 != -1 && (m11054 = m11054()) != null && m11053 >= 0) {
            int[] iArr = m11054.f18567;
            int i2 = m11053 << 2;
            int i3 = i2 + 2;
            int i4 = i2 + 3;
            if (i4 < iArr.length) {
                int i5 = iArr[i2];
                int i6 = iArr[i2 + 1];
                int i7 = iArr[i3];
                int i8 = iArr[i4];
                if (i5 != -1) {
                    return new Range.AttributeRange(m11054.f18570, i5, i6, i7, i8);
                }
            }
        }
        return Range.AttributeRange.f18552;
    }

    public String toString() {
        return html();
    }

    public Object userData(String str) {
        Validate.notNull(str);
        if (hasKey(SharedConstants.UserDataKey)) {
            return m11055().get(str);
        }
        return null;
    }

    public Attributes userData(String str, Object obj) {
        Validate.notNull(str);
        if (obj != null || hasKey(SharedConstants.UserDataKey)) {
            Map m11055 = m11055();
            if (obj == null) {
                m11055.remove(str);
            } else {
                m11055.put(str, obj);
            }
        }
        return this;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int m11053(String str) {
        Validate.notNull(str);
        int i2 = 0;
        for (int i3 = 0; i3 < this.f18498; i3++) {
            String str2 = this.f18499[i3];
            if (!m11051(str2)) {
                if (str.equals(str2)) {
                    return i2;
                }
                i2++;
            }
        }
        return -1;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final e m11054() {
        int m11057 = m11057(SharedConstants.RangeSpansKey);
        if (m11057 == -1) {
            return null;
        }
        return (e) this.f18500[m11057];
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final Map m11055() {
        int m11057 = m11057(SharedConstants.UserDataKey);
        if (m11057 != -1) {
            return (Map) this.f18500[m11057];
        }
        HashMap hashMap = new HashMap();
        m11063(hashMap, SharedConstants.UserDataKey);
        return hashMap;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m11056(QuietAppendable quietAppendable, Document.OutputSettings outputSettings) {
        int i2 = this.f18498;
        Document.OutputSettings.Syntax syntax = outputSettings.syntax();
        HashSet hashSet = null;
        for (int i3 = 0; i3 < i2; i3++) {
            String str = this.f18499[i3];
            if (!m11051(str)) {
                String validKey = Attribute.getValidKey(str, syntax);
                if (!validKey.equals(str)) {
                    if (hashSet == null) {
                        hashSet = new HashSet(this.f18498);
                        for (int i4 = 0; i4 < this.f18498; i4++) {
                            String str2 = this.f18499[i4];
                            if (!m11051(str2)) {
                                if (syntax != Document.OutputSettings.Syntax.xml) {
                                    str2 = Normalizer.lowerCase(str2);
                                }
                                hashSet.add(str2);
                            }
                        }
                    }
                    while (true) {
                        if (hashSet.add(syntax == Document.OutputSettings.Syntax.xml ? validKey : Normalizer.lowerCase(validKey))) {
                            break;
                        } else {
                            validKey = StringUtil.concat('_', validKey);
                        }
                    }
                }
                Attribute.m11049(validKey, (String) this.f18500[i3], quietAppendable.append(' '), outputSettings);
            }
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int m11057(String str) {
        Validate.notNull(str);
        for (int i2 = 0; i2 < this.f18498; i2++) {
            if (str.equals(this.f18499[i2])) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final e m11058() {
        e m11054 = m11054();
        if (m11054 != null) {
            return m11054;
        }
        e eVar = new e();
        m11063(eVar, SharedConstants.RangeSpansKey);
        return eVar;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m11059(String str, String str2) {
        int m11061 = m11061(str);
        if (m11061 == -1) {
            m11063(str2, str);
            return;
        }
        this.f18500[m11061] = str2;
        if (this.f18499[m11061].equals(str)) {
            return;
        }
        this.f18499[m11061] = str;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m11060(int i2) {
        int[] iArr;
        int i3;
        int length;
        Validate.isFalse(i2 >= this.f18498);
        e m11054 = m11054();
        if (m11054 != null && !m11051(this.f18499[i2])) {
            int i4 = 0;
            for (int i5 = 0; i5 < i2; i5++) {
                if (!m11051(this.f18499[i5])) {
                    i4++;
                }
            }
            if (i4 >= 0 && (i3 = i4 << 2) < (length = (iArr = m11054.f18567).length)) {
                int i6 = i3 + 4;
                int i7 = length - i6;
                if (i7 > 0) {
                    System.arraycopy(iArr, i6, iArr, i3, i7);
                }
                Arrays.fill(iArr, length - 4, length, -1);
            }
        }
        int i8 = (this.f18498 - i2) - 1;
        if (i8 > 0) {
            String[] strArr = this.f18499;
            int i9 = i2 + 1;
            System.arraycopy(strArr, i9, strArr, i2, i8);
            Object[] objArr = this.f18500;
            System.arraycopy(objArr, i9, objArr, i2, i8);
        }
        int i10 = this.f18498 - 1;
        this.f18498 = i10;
        this.f18499[i10] = null;
        this.f18500[i10] = null;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final int m11061(String str) {
        Validate.notNull(str);
        for (int i2 = 0; i2 < this.f18498; i2++) {
            if (str.equalsIgnoreCase(this.f18499[i2])) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m11062(int i2) {
        Validate.isTrue(i2 >= this.f18498);
        String[] strArr = this.f18499;
        int length = strArr.length;
        if (length < i2) {
            int i3 = length >= 3 ? this.f18498 << 1 : 3;
            if (i2 <= i3) {
                i2 = i3;
            }
            this.f18499 = (String[]) Arrays.copyOf(strArr, i2);
            this.f18500 = Arrays.copyOf(this.f18500, i2);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m11063(Object obj, String str) {
        m11062(this.f18498 + 1);
        String[] strArr = this.f18499;
        int i2 = this.f18498;
        strArr[i2] = str;
        this.f18500[i2] = obj;
        this.f18498 = i2 + 1;
    }
}

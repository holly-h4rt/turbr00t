package i;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ik2 extends MenuInflater {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final Class[] f7302;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final Class[] f7303;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public Object f7304;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object[] f7305;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object[] f7306;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Context f7307;

    static {
        Class[] clsArr = {Context.class};
        f7302 = clsArr;
        f7303 = clsArr;
    }

    public ik2(Context context) {
        super(context);
        this.f7307 = context;
        Object[] objArr = {context};
        this.f7306 = objArr;
        this.f7305 = objArr;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static Object m6128(Object obj) {
        return ((obj instanceof Activity) || !(obj instanceof ContextWrapper)) ? obj : m6128(((ContextWrapper) obj).getBaseContext());
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i2, Menu menu) {
        if (!(menu instanceof tk1)) {
            super.inflate(i2, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        boolean z = false;
        try {
            try {
                xmlResourceParser = this.f7307.getResources().getLayout(i2);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                tk1 tk1Var = (tk1) menu;
                if (tk1Var.isDispatchingItemsChanged()) {
                    tk1Var.stopDispatchingItemsChanged();
                    z = true;
                }
                m6129(xmlResourceParser, asAttributeSet, menu);
                if (z) {
                    ((tk1) menu).startDispatchingItemsChanged();
                }
                xmlResourceParser.close();
            } catch (IOException e) {
                throw new InflateException("Error inflating menu XML", e);
            } catch (XmlPullParserException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            }
        } catch (Throwable th) {
            if (z) {
                ((tk1) menu).startDispatchingItemsChanged();
            }
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003a, code lost:
    
        r12 = r2.f6705;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0041, code lost:
    
        if (r3 == r4) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0043, code lost:
    
        if (r3 != 3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        r3 = r17.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
    
        if (r10 == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
    
        if (r3.equals(r11) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        r7 = r17;
        r14 = r4;
        r10 = false;
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0230, code lost:
    
        r3 = r7.next();
        r4 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (r3.equals("group") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        r2.f6704 = 0;
        r2.f6706 = 0;
        r2.f6699 = 0;
        r2.f6697 = 0;
        r2.f6698 = true;
        r2.f6702 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        if (r3.equals("item") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0073, code lost:
    
        if (r2.f6703 != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        r3 = r2.f6715;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        if (r3 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007d, code lost:
    
        if (r3.hasSubMenu() == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
    
        r2.f6703 = true;
        r3 = r12.addSubMenu(r2.f6704, r2.f6700, r2.f6701, r2.f6693).getItem();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a0, code lost:
    
        r2.m5850(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0092, code lost:
    
        r2.f6703 = true;
        r3 = r12.add(r2.f6704, r2.f6700, r2.f6701, r2.f6693);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a8, code lost:
    
        if (r3.equals("menu") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00aa, code lost:
    
        r14 = r4;
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0208, code lost:
    
        r7 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b0, code lost:
    
        r14 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ae, code lost:
    
        if (r10 == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b3, code lost:
    
        r3 = r17.getName();
        r14 = r3.equals("group");
        r7 = r16.f7307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00be, code lost:
    
        if (r14 == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c0, code lost:
    
        r3 = r7.obtainStyledAttributes(r18, i.t02.f13737);
        r2.f6704 = r3.getResourceId(1, 0);
        r2.f6706 = r3.getInt(3, 0);
        r2.f6699 = r3.getInt(4, 0);
        r2.f6697 = r3.getInt(5, 0);
        r14 = 2;
        r2.f6698 = r3.getBoolean(2, true);
        r2.f6702 = r3.getBoolean(0, true);
        r3.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f1, code lost:
    
        r14 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f6, code lost:
    
        if (r3.equals("item") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f8, code lost:
    
        r3 = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(r7, r18, i.t02.f13738);
        r2.f6700 = r3.getResourceId(2, 0);
        r2.f6701 = (r3.getInt(5, r2.f6706) & (-65536)) | (r3.getInt(6, r2.f6699) & 65535);
        r2.f6693 = r3.getText(7);
        r2.f6694 = r3.getText(8);
        r2.f6691 = r3.getResourceId(0, 0);
        r7 = r3.getString(9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0137, code lost:
    
        if (r7 != null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0139, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x013f, code lost:
    
        r2.f6692 = r7;
        r2.f6696 = r3.getInt(16, 4096);
        r7 = r3.getString(10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0151, code lost:
    
        if (r7 != null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0153, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0159, code lost:
    
        r2.f6695 = r7;
        r2.f6688 = r3.getInt(20, 4096);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0169, code lost:
    
        if (r3.hasValue(11) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x016b, code lost:
    
        r7 = r3.getBoolean(11, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0172, code lost:
    
        r2.f6689 = r7;
        r2.f6690 = r3.getBoolean(3, false);
        r2.f6716 = r3.getBoolean(4, r2.f6698);
        r2.f6717 = r3.getBoolean(1, r2.f6702);
        r2.f6711 = r3.getInt(21, -1);
        r2.f6714 = r3.getString(12);
        r2.f6709 = r3.getResourceId(13, 0);
        r2.f6710 = r3.getString(15);
        r4 = r3.getString(14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01b1, code lost:
    
        if (r4 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01b5, code lost:
    
        if (r2.f6709 != 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01b9, code lost:
    
        if (r2.f6710 != null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01bb, code lost:
    
        r4 = (i.m2) r2.m5851(r4, i.ik2.f7303, r16.f7305);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01c7, code lost:
    
        r2.f6715 = r4;
        r2.f6712 = r3.getText(17);
        r2.O = r3.getText(22);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01df, code lost:
    
        if (r3.hasValue(19) == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01e1, code lost:
    
        r2.f6707 = androidx.appcompat.widget.DrawableUtils.parseTintMode(r3.getInt(19, -1), r2.f6707);
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01f8, code lost:
    
        if (r3.hasValue(18) == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01fa, code lost:
    
        r2.f6713 = r3.getColorStateList(18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0203, code lost:
    
        r3.recycle();
        r2.f6703 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0201, code lost:
    
        r2.f6713 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01ef, code lost:
    
        r4 = null;
        r2.f6707 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01c6, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0170, code lost:
    
        r7 = r2.f6697;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0155, code lost:
    
        r7 = r7.charAt(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x013b, code lost:
    
        r7 = r7.charAt(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x020f, code lost:
    
        if (r3.equals("menu") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0211, code lost:
    
        r2.f6703 = true;
        r3 = r12.addSubMenu(r2.f6704, r2.f6700, r2.f6701, r2.f6693);
        r2.m5850(r3.getItem());
        r7 = r17;
        m6129(r7, r18, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x022c, code lost:
    
        r7 = r17;
        r11 = r3;
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0032, code lost:
    
        r9 = false;
        r10 = false;
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0237, code lost:
    
        r0 = "Unexpected end of document";
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0036, code lost:
    
        if (r9 != false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (r3 == 1) goto L89;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m6129(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) {
        String concat;
        hk2 hk2Var = new hk2(this, menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            int i2 = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                } else {
                    concat = "Expecting menu, got ".concat(name);
                }
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        jw0.m6363(concat);
    }
}

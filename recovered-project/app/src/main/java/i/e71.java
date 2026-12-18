package i;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e71 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final HashMap f4899;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public HashMap f4900 = new HashMap();

    static {
        HashMap hashMap = new HashMap();
        f4899 = hashMap;
        try {
            hashMap.put("KeyAttribute", y61.class.getConstructor(null));
            hashMap.put("KeyPosition", g71.class.getConstructor(null));
            hashMap.put("KeyCycle", a71.class.getConstructor(null));
            hashMap.put("KeyTimeCycle", i71.class.getConstructor(null));
            hashMap.put("KeyTrigger", k71.class.getConstructor(null));
        } catch (NoSuchMethodException unused) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x0035. Please report as an issue. */
    public e71(Context context, XmlResourceParser xmlResourceParser) {
        w61 i71Var;
        try {
            int eventType = xmlResourceParser.getEventType();
            w61 w61Var = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    if (f4899.containsKey(name)) {
                        switch (name.hashCode()) {
                            case -300573030:
                                if (!name.equals("KeyTimeCycle")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                i71Var = new i71();
                                i71Var.mo3353(context, Xml.asAttributeSet(xmlResourceParser));
                                m5084(i71Var);
                                w61Var = i71Var;
                                break;
                            case -298435811:
                                if (!name.equals("KeyAttribute")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                i71Var = new y61();
                                i71Var.mo3353(context, Xml.asAttributeSet(xmlResourceParser));
                                m5084(i71Var);
                                w61Var = i71Var;
                                break;
                            case 540053991:
                                if (!name.equals("KeyCycle")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                i71Var = new a71();
                                i71Var.mo3353(context, Xml.asAttributeSet(xmlResourceParser));
                                m5084(i71Var);
                                w61Var = i71Var;
                                break;
                            case 1153397896:
                                if (!name.equals("KeyPosition")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                i71Var = new g71();
                                i71Var.mo3353(context, Xml.asAttributeSet(xmlResourceParser));
                                m5084(i71Var);
                                w61Var = i71Var;
                                break;
                            case 1308496505:
                                if (!name.equals("KeyTrigger")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                i71Var = new k71();
                                i71Var.mo3353(context, Xml.asAttributeSet(xmlResourceParser));
                                m5084(i71Var);
                                w61Var = i71Var;
                                break;
                            default:
                                throw new NullPointerException("Key " + name + " not found");
                        }
                    } else if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (w61Var != null && (r0 = w61Var.f15582) != null) {
                            ev.m5207(context, xmlResourceParser, r0);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod")) {
                        if (w61Var != null) {
                            HashMap hashMap = w61Var.f15582;
                            if (hashMap == null) {
                            }
                            ev.m5207(context, xmlResourceParser, hashMap);
                        }
                    }
                } else if (eventType == 3 && "KeyFrameSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5084(w61 w61Var) {
        HashMap hashMap = this.f4900;
        if (!hashMap.containsKey(Integer.valueOf(w61Var.f15583))) {
            hashMap.put(Integer.valueOf(w61Var.f15583), new ArrayList());
        }
        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(w61Var.f15583));
        if (arrayList != null) {
            arrayList.add(w61Var);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5085(jm1 jm1Var) {
        HashMap hashMap = this.f4900;
        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(jm1Var.f7904));
        if (arrayList != null) {
            jm1Var.f7910.addAll(arrayList);
        }
        ArrayList arrayList2 = (ArrayList) hashMap.get(-1);
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                w61 w61Var = (w61) it.next();
                String str = ((ConstraintLayout.LayoutParams) jm1Var.f7902.getLayoutParams()).f923;
                String str2 = w61Var.f15585;
                if ((str2 == null || str == null) ? false : str.matches(str2)) {
                    jm1Var.m6341(w61Var);
                }
            }
        }
    }
}

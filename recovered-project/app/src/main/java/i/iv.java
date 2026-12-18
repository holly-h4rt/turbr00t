package i;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class iv {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ConstraintLayout f7440;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f7439 = -1;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f7441 = -1;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final SparseArray f7438 = new SparseArray();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final SparseArray f7437 = new SparseArray();

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0033. Please report as an issue. */
    public iv(Context context, ConstraintLayout constraintLayout, int i2) {
        String str;
        this.f7440 = constraintLayout;
        XmlResourceParser xml = context.getResources().getXml(i2);
        try {
            gv gvVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                m6162(context, xml);
                                break;
                            } else {
                                break;
                            }
                        case 80204913:
                            if (name.equals("State")) {
                                gv gvVar2 = new gv(context, xml);
                                this.f7438.put(gvVar2.f6334, gvVar2);
                                gvVar = gvVar2;
                                break;
                            } else {
                                break;
                            }
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                hv hvVar = new hv(context, xml);
                                if (gvVar != null) {
                                    gvVar.f6333.add(hvVar);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                    }
                }
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m6161(float f, float f2, int i2) {
        androidx.constraintlayout.widget.e eVar;
        int i3 = this.f7439;
        ConstraintLayout constraintLayout = this.f7440;
        SparseArray sparseArray = this.f7438;
        int i4 = 0;
        if (i3 == i2) {
            gv gvVar = (gv) (i2 == -1 ? sparseArray.valueAt(0) : sparseArray.get(i3));
            int i5 = this.f7441;
            if (i5 != -1 && ((hv) gvVar.f6333.get(i5)).m5934(f, f2)) {
                return;
            }
            ArrayList arrayList = gvVar.f6333;
            while (true) {
                if (i4 >= arrayList.size()) {
                    i4 = -1;
                    break;
                } else if (((hv) arrayList.get(i4)).m5934(f, f2)) {
                    break;
                } else {
                    i4++;
                }
            }
            ArrayList arrayList2 = gvVar.f6333;
            if (this.f7441 == i4) {
                return;
            }
            if (i4 == -1) {
                eVar = null;
            } else {
                androidx.constraintlayout.widget.e eVar2 = ((hv) arrayList2.get(i4)).f6858;
                int i6 = ((hv) arrayList2.get(i4)).f6857;
                eVar = eVar2;
            }
            if (eVar == null) {
                return;
            }
        } else {
            this.f7439 = i2;
            gv gvVar2 = (gv) sparseArray.get(i2);
            ArrayList arrayList3 = gvVar2.f6333;
            while (true) {
                if (i4 >= arrayList3.size()) {
                    i4 = -1;
                    break;
                } else if (((hv) arrayList3.get(i4)).m5934(f, f2)) {
                    break;
                } else {
                    i4++;
                }
            }
            ArrayList arrayList4 = gvVar2.f6333;
            if (i4 == -1) {
                eVar = gvVar2.f6332;
            } else {
                androidx.constraintlayout.widget.e eVar3 = ((hv) arrayList4.get(i4)).f6858;
                int i7 = ((hv) arrayList4.get(i4)).f6857;
                eVar = eVar3;
            }
            if (eVar == null) {
                return;
            }
        }
        this.f7441 = i4;
        eVar.m2223(constraintLayout);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6162(Context context, XmlResourceParser xmlResourceParser) {
        androidx.constraintlayout.widget.e eVar = new androidx.constraintlayout.widget.e();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            String attributeName = xmlResourceParser.getAttributeName(i2);
            String attributeValue = xmlResourceParser.getAttributeValue(i2);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1 && attributeValue.length() > 1) {
                    identifier = Integer.parseInt(attributeValue.substring(1));
                }
                eVar.m2218(context, xmlResourceParser);
                this.f7437.put(identifier, eVar);
                return;
            }
        }
    }
}

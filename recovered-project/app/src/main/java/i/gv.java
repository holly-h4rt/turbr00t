package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gv {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final androidx.constraintlayout.widget.e f6332;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ArrayList f6333 = new ArrayList();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f6334;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f6335;

    public gv(Context context, XmlResourceParser xmlResourceParser) {
        this.f6335 = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), m02.O);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                this.f6334 = obtainStyledAttributes.getResourceId(index, this.f6334);
            } else if (index == 1) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.f6335);
                this.f6335 = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    androidx.constraintlayout.widget.e eVar = new androidx.constraintlayout.widget.e();
                    this.f6332 = eVar;
                    eVar.m2219((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            }
        }
        obtainStyledAttributes.recycle();
    }
}

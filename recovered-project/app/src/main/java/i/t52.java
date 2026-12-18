package i;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.TypedValue;
import androidx.collection.LruCache;
import i.ab2;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class t52 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final ThreadLocal f13827 = new ThreadLocal();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final WeakHashMap f13826 = new WeakHashMap(0);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final Object f13828 = new Object();

    /* JADX WARN: Code restructure failed: missing block: B:13:0x008b, code lost:
    
        r15.callbackFailAsync(-3, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0089, code lost:
    
        if (r15 != null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
    
        if (r15 != null) goto L33;
     */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface m9231(Context context, int i2, TypedValue typedValue, int i3, s52 s52Var, boolean z, boolean z2) {
        String str;
        Resources resources = context.getResources();
        resources.getValue(i2, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i2) + "\" (" + Integer.toHexString(i2) + ") is not a Font: " + typedValue);
        }
        String charSequence2 = charSequence.toString();
        Typeface typeface = null;
        if (charSequence2.startsWith("res/")) {
            int i4 = typedValue.assetCookie;
            LruCache lruCache = zv2.f17498;
            Typeface typeface2 = (Typeface) lruCache.get(zv2.m10431(resources, i2, charSequence2, i4, i3));
            if (typeface2 != null) {
                if (s52Var != null) {
                    s52Var.callbackSuccessAsync(typeface2, null);
                }
                typeface = typeface2;
            } else if (!z2) {
                try {
                    if (charSequence2.toLowerCase().endsWith(".xml")) {
                        tn0 m8533 = qe3.m8533(resources.getXml(i2), resources);
                        if (m8533 != null) {
                            typeface = zv2.m10432(context, m8533, resources, i2, charSequence2, typedValue.assetCookie, i3, s52Var, z);
                        } else if (s52Var != null) {
                            s52Var.callbackFailAsync(-3, null);
                        }
                    } else {
                        int i5 = typedValue.assetCookie;
                        Typeface mo3780 = zv2.f17499.mo3780(context, resources, i2, charSequence2, i3);
                        if (mo3780 != null) {
                            lruCache.put(zv2.m10431(resources, i2, charSequence2, i5, i3), mo3780);
                        }
                        if (s52Var != null) {
                            if (mo3780 != null) {
                                s52Var.callbackSuccessAsync(mo3780, null);
                            } else {
                                s52Var.callbackFailAsync(-3, null);
                            }
                        }
                        typeface = mo3780;
                    }
                } catch (IOException unused) {
                    str = "Failed to read xml resource ";
                    str.concat(charSequence2);
                } catch (XmlPullParserException unused2) {
                    str = "Failed to parse xml resource ";
                    str.concat(charSequence2);
                }
            }
        }
        if (typeface == null && s52Var == null && !z2) {
            throw new Resources.NotFoundException(ab2.AnonymousClass0.m("Font resource ID #0x", Integer.toHexString(i2), " could not be retrieved."));
        }
        return typeface;
    }
}

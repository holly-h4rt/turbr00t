package i;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.turbr00t.idm.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class h63 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final ArrayList f6492 = new ArrayList();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public SparseArray f6493;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public WeakHashMap f6494;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public WeakReference f6495;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final View m5735(View view) {
        int size;
        WeakHashMap weakHashMap = this.f6494;
        if (weakHashMap == null || !weakHashMap.containsKey(view)) {
            return null;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View m5735 = m5735(viewGroup.getChildAt(childCount));
                if (m5735 != null) {
                    return m5735;
                }
            }
        }
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
        if (arrayList == null || arrayList.size() - 1 < 0) {
            return null;
        }
        arrayList.get(size).getClass();
        mw.m7332();
        return null;
    }
}

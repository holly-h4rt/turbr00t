package androidx.media3.ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import i.c2;
import i.is2;
import i.mw;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class TrackSelectionView extends LinearLayout {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f1387;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f1388;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public CheckedTextView[][] f1389;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final CheckedTextView f1390;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final CheckedTextView f1391;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final HashMap f1392;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ArrayList f1393;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f1394;

    public TrackSelectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        setOrientation(1);
        setSaveFromParentEnabled(false);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        LayoutInflater from = LayoutInflater.from(context);
        c2 c2Var = new c2(this, 6);
        getResources().getClass();
        this.f1393 = new ArrayList();
        this.f1392 = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) from.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f1390 = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(com.turbr00t.idm.R.string.exo_track_selection_none);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(c2Var);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(from.inflate(com.turbr00t.idm.R.layout.exo_list_divider, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) from.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f1391 = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(com.turbr00t.idm.R.string.exo_track_selection_auto);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(c2Var);
        addView(checkedTextView2);
    }

    public boolean getIsDisabled() {
        return this.f1394;
    }

    public Map<Object, Object> getOverrides() {
        return this.f1392;
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.f1387 != z) {
            this.f1387 = z;
            m2387();
        }
    }

    public void setAllowMultipleOverrides(boolean z) {
        if (this.f1388 != z) {
            this.f1388 = z;
            if (!z) {
                HashMap hashMap = this.f1392;
                if (hashMap.size() > 1) {
                    HashMap hashMap2 = new HashMap();
                    ArrayList arrayList = this.f1393;
                    if (arrayList.size() > 0) {
                        arrayList.get(0).getClass();
                        mw.m7332();
                        return;
                    } else {
                        hashMap.clear();
                        hashMap.putAll(hashMap2);
                    }
                }
            }
            m2387();
        }
    }

    public void setShowDisableOption(boolean z) {
        this.f1390.setVisibility(z ? 0 : 8);
    }

    public void setTrackNameProvider(is2 is2Var) {
        is2Var.getClass();
        m2387();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2387() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        ArrayList arrayList = this.f1393;
        boolean isEmpty = arrayList.isEmpty();
        CheckedTextView checkedTextView = this.f1391;
        CheckedTextView checkedTextView2 = this.f1390;
        if (isEmpty) {
            checkedTextView2.setEnabled(false);
            checkedTextView.setEnabled(false);
            return;
        }
        checkedTextView2.setEnabled(true);
        checkedTextView.setEnabled(true);
        this.f1389 = new CheckedTextView[arrayList.size()];
        if (this.f1388) {
            arrayList.size();
        }
        if (arrayList.size() <= 0) {
            m2388();
        } else {
            arrayList.get(0).getClass();
            mw.m7332();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2388() {
        this.f1390.setChecked(this.f1394);
        this.f1391.setChecked(!this.f1394 && this.f1392.isEmpty());
        if (this.f1389.length > 0) {
            this.f1393.get(0).getClass();
            mw.m7332();
        }
    }
}

package i;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.rengwuxian.materialedittext.ESeekBar;
import com.rengwuxian.materialedittext.ESwitch;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.IntegerPair;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class to1 extends androidx.recyclerview.widget.m implements View.OnTouchListener {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final AtomicBoolean f14202 = new AtomicBoolean(false);

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final HashMap f14203 = new HashMap();

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public String f14204 = "nav_all_selection";

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayList f14205;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ArrayList f14206;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f14207;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final MainActivity f14208;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final Drawable f14209;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final int f14210;

    public to1(MainActivity mainActivity, MainActivity mainActivity2) {
        Drawable drawable;
        LinkedHashMap linkedHashMap = rz0.O;
        this.f14206 = rz0.m8999(mainActivity, d43.m4562(mainActivity));
        this.f14205 = new ArrayList();
        this.f14208 = mainActivity2;
        this.f14207 = false;
        Integer m7860 = d43.m4567(mainActivity).m7860(null);
        this.f14210 = d43.m4259(d43.m4567(mainActivity).m7877(null), m7860, d43.m4567(mainActivity).f11018);
        if (m7860 != null) {
            drawable = new ColorDrawable(d43.m4418(1.2f, 0.2f, m7860.intValue()));
        } else {
            drawable = ContextCompat.getDrawable(mainActivity, d43.m4716(mainActivity) ? R.color.item_selected_dark : R.color.item_selected_light);
        }
        this.f14209 = drawable;
        m9367();
    }

    @Override // androidx.recyclerview.widget.m
    public final int getItemCount() {
        return this.f14205.size();
    }

    @Override // androidx.recyclerview.widget.m
    public final int getItemViewType(int i2) {
        int i3 = ((uo1) this.f14205.get(i2)).f14794;
        boolean z = this.f14207;
        return i3 == 1 ? z ? 2 : 1 : i3 == 4 ? z ? 6 : 5 : i3 == 5 ? z ? 8 : 7 : i3 == 6 ? z ? 10 : 9 : i3 == 3 ? z ? 12 : 11 : z ? 4 : 3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x009f, code lost:
    
        if (r8.getProgress() != r9.f14790) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.y yVar, int i2) {
        int i3;
        uo1 uo1Var = (uo1) this.f14205.get(i2);
        boolean z = false;
        if (yVar instanceof jo1) {
            uo1Var.f14792 = true;
            ((jo1) yVar).setSelected(uo1Var.f14796);
            uo1Var.f14792 = false;
        }
        if (yVar instanceof io1) {
            ETextView eTextView = ((io1) yVar).f7376;
            boolean m4716 = d43.m4716(eTextView.getContext());
            boolean z2 = this.f14207;
            if (m4716) {
                i3 = z2 ? uo1Var.f14799 : uo1Var.f14798 ? R.drawable.ic_action_expand_dark : R.drawable.ic_action_collapse_dark;
            } else {
                i3 = z2 ? uo1Var.f14799 : uo1Var.f14798 ? R.drawable.ic_action_expand_light : R.drawable.ic_action_collapse_light;
            }
            eTextView.setEndDrawable(i3);
            eTextView.setText(uo1Var.f14802);
            return;
        }
        ViewGroup.LayoutParams layoutParams = yVar.itemView.getLayoutParams();
        if (layoutParams != null) {
            boolean z3 = this.f14207 ? uo1Var.f14799 : uo1Var.f14798;
            int i4 = layoutParams.height;
            if (z3) {
                if (i4 != 0) {
                    layoutParams.height = 0;
                    yVar.itemView.setLayoutParams(layoutParams);
                }
            } else if (i4 != -2) {
                layoutParams.height = -2;
                yVar.itemView.setLayoutParams(layoutParams);
            }
        }
        boolean z4 = yVar instanceof lo1;
        int i5 = this.f14210;
        if (z4) {
            lo1 lo1Var = (lo1) yVar;
            ETextView eTextView2 = lo1Var.f9070;
            ESeekBar eSeekBar = lo1Var.f9071;
            eTextView2.setText(uo1Var.f14802);
            int max = eSeekBar.getMax();
            int i6 = uo1Var.f14787;
            if (max != i6) {
                eSeekBar.setMax(i6);
            }
            uo1Var.f14791 = true;
            eSeekBar.setProgress(uo1Var.f14790);
            uo1Var.f14791 = false;
            eTextView2.setEnabled(uo1Var.f14797, i5);
            eSeekBar.setEnabled(uo1Var.f14797);
            return;
        }
        if (yVar instanceof no1) {
            ESwitch eSwitch = ((no1) yVar).f10329;
            eSwitch.setText(uo1Var.f14802);
            uo1Var.f14791 = true;
            boolean z5 = uo1Var.f14789;
            if (z5 != eSwitch.isChecked()) {
                eSwitch.setChecked(z5);
            }
            uo1Var.f14791 = false;
            eSwitch.setEnabled(uo1Var.f14797);
            return;
        }
        boolean z6 = yVar instanceof qo1;
        Drawable drawable = this.f14209;
        if (z6) {
            ETextView eTextView3 = ((qo1) yVar).f12419;
            eTextView3.setText(uo1Var.f14802);
            eTextView3.setStartDrawable(uo1Var.f14801);
            if (this.f14207 ? uo1Var.f14799 : uo1Var.f14798) {
                return;
            }
            if (!TextUtils.isEmpty(this.f14204) && this.f14204.equals(uo1Var.f14795)) {
                z = true;
            }
            eTextView3.select(z, drawable);
            return;
        }
        if (yVar instanceof so1) {
            so1 so1Var = (so1) yVar;
            ETextView eTextView4 = so1Var.f13570;
            eTextView4.setText(uo1Var.f14802);
            eTextView4.setStartDrawable(uo1Var.f14801);
            so1Var.f13571.setImageResource(uo1Var.f14800);
            if (this.f14207 ? uo1Var.f14799 : uo1Var.f14798) {
                return;
            }
            if (!TextUtils.isEmpty(this.f14204) && this.f14204.equals(uo1Var.f14795)) {
                z = true;
            }
            eTextView4.select(z, drawable);
            return;
        }
        if (yVar instanceof go1) {
            go1 go1Var = (go1) yVar;
            ETextView eTextView5 = go1Var.f6264;
            MaterialBetterSpinner materialBetterSpinner = go1Var.f6265;
            eTextView5.setText(uo1Var.f14802);
            uo1Var.f14791 = true;
            materialBetterSpinner.setAdapter(new rh1(materialBetterSpinner.getContext(), d43.m4567(materialBetterSpinner.getContext()).m7854(null), uo1Var.f14785, 1));
            materialBetterSpinner.setSelectedIndexAndText(uo1Var.f14790);
            uo1Var.f14791 = false;
            materialBetterSpinner.setEnabled(uo1Var.f14797);
            eTextView5.setEnabled(uo1Var.f14797, i5);
        }
    }

    @Override // androidx.recyclerview.widget.m
    public final androidx.recyclerview.widget.y onCreateViewHolder(ViewGroup viewGroup, int i2) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        switch (i2) {
            case 1:
                return new io1(this, from.inflate(R.layout.navigation_header, viewGroup, false));
            case 2:
                return new ho1(this, from.inflate(R.layout.navigation_header_selection, viewGroup, false));
            case 3:
            default:
                return new qo1(this, from.inflate(R.layout.navigation_textview, viewGroup, false));
            case 4:
                return new oo1(this, from.inflate(R.layout.navigation_textview_selection, viewGroup, false));
            case 5:
                return new lo1(this, from.inflate(R.layout.navigation_seekbar, viewGroup, false));
            case 6:
                return new ko1(this, from.inflate(R.layout.navigation_seekbar_selection, viewGroup, false));
            case 7:
                return new no1(this, from.inflate(R.layout.navigation_switch, viewGroup, false));
            case 8:
                return new mo1(this, from.inflate(R.layout.navigation_switch_selection, viewGroup, false));
            case 9:
                return new go1(this, from.inflate(R.layout.navigation_dropdown, viewGroup, false));
            case 10:
                return new fo1(this, from.inflate(R.layout.navigation_dropdown_selection, viewGroup, false));
            case 11:
                return new so1(this, from.inflate(R.layout.navigation_textview_with_end_icon, viewGroup, false));
            case 12:
                return new po1(this, from.inflate(R.layout.navigation_textview_with_end_icon_selection, viewGroup, false));
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.f14208 == null || !(view instanceof ESeekBar)) {
            return false;
        }
        ESeekBar eSeekBar = (ESeekBar) view;
        if (eSeekBar.getParent() == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            eSeekBar.getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 1) {
            eSeekBar.getParent().requestDisallowInterceptTouchEvent(false);
        }
        eSeekBar.onTouchEvent(motionEvent);
        return true;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m9364(boolean z, boolean z2, boolean z3) {
        if (this.f14207 != z || z2) {
            this.f14207 = z;
            ArrayList arrayList = this.f14205;
            arrayList.clear();
            if (z) {
                HashMap hashMap = this.f14203;
                hashMap.clear();
                ArrayList arrayList2 = this.f14206;
                Iterator it = arrayList2.iterator();
                int i2 = -1;
                while (it.hasNext()) {
                    uo1 uo1Var = (uo1) it.next();
                    i2++;
                    uo1Var.f14799 = false;
                    IntegerPair integerPair = new IntegerPair(i2, i2);
                    hashMap.put(uo1Var.f14795, integerPair);
                    if (!TextUtils.isEmpty(uo1Var.f14793)) {
                        hashMap.put(uo1Var.f14793, integerPair);
                    }
                }
                arrayList.addAll(arrayList2);
            } else {
                m9367();
            }
            if (z3) {
                notifyDataSetChanged();
            }
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m9365(String str, CharSequence charSequence) {
        int i2;
        IntegerPair integerPair = (IntegerPair) this.f14203.get(str);
        if (integerPair == null || (i2 = integerPair.f17888) < 0) {
            return;
        }
        uo1 uo1Var = (uo1) this.f14206.get(i2);
        if (d43.m4681(charSequence, uo1Var.f14802)) {
            return;
        }
        uo1Var.f14802 = charSequence;
        int i3 = integerPair.f17889;
        if (i3 >= 0) {
            notifyItemChanged(i3);
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m9366(String str, boolean z) {
        int i2;
        IntegerPair integerPair = (IntegerPair) this.f14203.get(str);
        if (integerPair == null || (i2 = integerPair.f17888) < 0) {
            return;
        }
        uo1 uo1Var = (uo1) this.f14206.get(i2);
        if (uo1Var.f14797 != z) {
            uo1Var.f14797 = z;
            int i3 = integerPair.f17889;
            if (i3 >= 0) {
                notifyItemChanged(i3);
            }
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m9367() {
        HashMap hashMap = this.f14203;
        hashMap.clear();
        uo1 uo1Var = null;
        int i2 = 0;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.f14206;
            if (i2 >= arrayList.size()) {
                return;
            }
            uo1 uo1Var2 = (uo1) arrayList.get(i2);
            IntegerPair integerPair = new IntegerPair(i2, -1);
            hashMap.put(uo1Var2.f14795, integerPair);
            if (!TextUtils.isEmpty(uo1Var2.f14793)) {
                hashMap.put(uo1Var2.f14793, integerPair);
            }
            int i4 = uo1Var2.f14794;
            ArrayList arrayList2 = this.f14205;
            if (i4 == 1) {
                if (uo1Var2.f14796) {
                    i3++;
                    integerPair.f17889 = i3;
                    arrayList2.add(uo1Var2);
                }
                uo1Var = uo1Var2;
            } else if (uo1Var != null && uo1Var.f14796 && uo1Var2.f14796) {
                i3++;
                integerPair.f17889 = i3;
                arrayList2.add(uo1Var2);
            }
            i2++;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9368(String str) {
        int i2;
        HashMap hashMap = this.f14203;
        IntegerPair integerPair = (IntegerPair) hashMap.get(str);
        if (integerPair == null || integerPair.f17889 < 0) {
            this.f14204 = str;
            return;
        }
        if (TextUtils.isEmpty(this.f14204)) {
            this.f14204 = str;
        } else {
            IntegerPair integerPair2 = (IntegerPair) hashMap.get(this.f14204);
            this.f14204 = str;
            if (integerPair2 != null && (i2 = integerPair2.f17889) >= 0) {
                notifyItemChanged(i2);
            }
        }
        notifyItemChanged(integerPair.f17889);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m9369(String str) {
        IntegerPair integerPair;
        return (TextUtils.isEmpty(str) || (integerPair = (IntegerPair) this.f14203.get(str)) == null || integerPair.f17889 < 0) ? false : true;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m9370(boolean z) {
        this.f14202.set(z);
    }
}

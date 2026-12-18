package i;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.core.AlphanumComparator;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.FolderPicker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jk1 extends et0 {

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static final AlphanumComparator f7859 = new AlphanumComparator();

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public CheckBox f7860;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public CheckBox f7861;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public CheckBox f7862;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Activity f7863;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean f7864;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public MaterialEditText f7865;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public View f7866;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final int f7867;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f7868;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final long f7869;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public TextView f7870;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public TextView f7871;

    public jk1(Activity activity, List list, int i2, long j, boolean z, boolean z2) {
        super(dt0.f4603, list, false);
        this.f7868 = -1;
        this.f7863 = activity;
        this.f7864 = z;
        this.f7867 = i2;
        this.f7869 = j;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static ArrayList m6323(int i2, List list) {
        k1 k1Var;
        String m5276;
        k1 k1Var2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                ArrayList arrayList2 = new ArrayList(linkedHashMap.values());
                if (i2 != -1) {
                    if (i2 == 0) {
                        k1Var = new k1(21);
                    } else if (i2 == 1) {
                        k1Var = new k1(22);
                    } else if (i2 != 2) {
                        if (i2 == 3) {
                            k1Var = new k1(24);
                        }
                        m5276 = f30.m5276(i2, "Unsupported sort id: ");
                    } else {
                        k1Var = new k1(23);
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Collections.sort(((hk1) it2.next()).f6685, k1Var);
                    }
                    Collections.sort(arrayList, k1Var);
                    if (i2 == 0) {
                        k1Var2 = new k1(25);
                    } else if (i2 == 1) {
                        k1Var2 = new k1(26);
                    } else if (i2 != 2) {
                        if (i2 == 3) {
                            k1Var2 = new k1(28);
                        }
                        m5276 = f30.m5276(i2, "Unsupported sort id: ");
                    } else {
                        k1Var2 = new k1(27);
                    }
                    Collections.sort(arrayList2, k1Var2);
                }
                ArrayList arrayList3 = new ArrayList(arrayList2.size() + list.size());
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    hk1 hk1Var = (hk1) it3.next();
                    String str = hk1Var.f6686;
                    ck1 ck1Var = new ck1();
                    ck1Var.f3769 = str;
                    ck1Var.f3763 = true;
                    ck1Var.f3760 = hk1Var.f6687;
                    ck1Var.f3766 = hk1Var.f6684;
                    arrayList3.add(ck1Var);
                    arrayList3.addAll(hk1Var.f6685);
                    ck1Var.f3759 = arrayList3.size();
                }
                arrayList3.addAll(arrayList);
                return arrayList3;
            }
            ck1 ck1Var2 = (ck1) it.next();
            if (ck1Var2.f3763) {
                m5276 = "Expected file rows only";
                break;
            }
            String str2 = ck1Var2.f3769;
            if (str2 == null || str2.length() == 0) {
                arrayList.add(ck1Var2);
            } else {
                hk1 hk1Var2 = (hk1) linkedHashMap.get(str2);
                if (hk1Var2 == null) {
                    hk1Var2 = new hk1(str2);
                    linkedHashMap.put(str2, hk1Var2);
                }
                hk1Var2.f6685.add(ck1Var2);
                hk1Var2.f6687 = ck1Var2.m4010(true) + hk1Var2.f6687;
                hk1Var2.f6684 = ck1Var2.f3766 & hk1Var2.f6684;
            }
        }
        jk.m6316(m5276);
        return null;
    }

    @Override // i.et0
    public final View getFooterView(et0 et0Var, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    @Override // i.et0
    public final View getHeaderView(et0 et0Var, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (this.f7866 == null) {
            final int i2 = 0;
            View inflate = layoutInflater.inflate(R.layout.hedaer_mega_file, viewGroup, false);
            this.f7866 = inflate;
            this.f7865 = (MaterialEditText) inflate.findViewById(R.id.location);
            CheckBox checkBox = (CheckBox) this.f7866.findViewById(R.id.select_all);
            this.f7860 = (CheckBox) this.f7866.findViewById(R.id.skip_existing_url);
            this.f7861 = (CheckBox) this.f7866.findViewById(R.id.wifi);
            this.f7862 = (CheckBox) this.f7866.findViewById(R.id.keep_folder_structure);
            checkBox.setOnCheckedChangeListener(new xh1(this, 8));
            CheckBox checkBox2 = this.f7861;
            Activity activity = this.f7863;
            checkBox2.setChecked(d43.m4567(activity).f11001);
            this.f7865.setText(d43.m4567(activity).m7897());
            this.f7870 = (TextView) this.f7866.findViewById(R.id.total_selected);
            this.f7871 = (TextView) this.f7866.findViewById(R.id.total_size);
            ImageView imageView = (ImageView) this.f7866.findViewById(R.id.mega_sort);
            imageView.setImageResource(this.f7864 ? R.drawable.ic_action_sort_dark : R.drawable.ic_action_sort_light);
            imageView.setOnClickListener(new View.OnClickListener(this) { // from class: i.ek1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ jk1 f5073;

                {
                    this.f5073 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = i2;
                    jk1 jk1Var = this.f5073;
                    if (i3 == 0) {
                        Activity activity2 = jk1Var.f7863;
                        new ei1(activity2).title(R.string.sort).items(activity2.getString(R.string.name_desc), activity2.getString(R.string.name_asc), activity2.getString(R.string.size_desc), activity2.getString(R.string.size_asc)).itemsCallbackSingleChoice(jk1Var.f7868, new hb1(26)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel).onPositive(new dk1(jk1Var)).show();
                    } else {
                        if (i3 != 1) {
                            Activity activity3 = jk1Var.f7863;
                            activity3.startActivityForResult((TextUtils.isEmpty(jk1Var.f7865.getText()) || !new lx0(jk1Var.f7865.getText().toString()).m7005()) ? new Intent(activity3, (Class<?>) FolderPicker.class).putExtra("ext_disable_finish_anim", true).putExtra("type", 140).putExtra("path", d43.m4567(activity3).m7897()) : new Intent(activity3, (Class<?>) FolderPicker.class).putExtra("ext_disable_finish_anim", true).putExtra("type", 140).putExtra("path", jk1Var.f7865.getText().toString()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor);
                            return;
                        }
                        try {
                            ArrayList m7400 = t80.m9252().m9257().m7400();
                            if (m7400.size() > 0) {
                                Activity activity4 = jk1Var.f7863;
                                new ce0(activity4, view, m7400, ContextCompat.getDrawable(activity4, jk1Var.f7864 ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new ed1(jk1Var, 4)).m3956();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
            m6324();
            final int i3 = 1;
            this.f7866.findViewById(R.id.fmDestRecent).setOnClickListener(new View.OnClickListener(this) { // from class: i.ek1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ jk1 f5073;

                {
                    this.f5073 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i32 = i3;
                    jk1 jk1Var = this.f5073;
                    if (i32 == 0) {
                        Activity activity2 = jk1Var.f7863;
                        new ei1(activity2).title(R.string.sort).items(activity2.getString(R.string.name_desc), activity2.getString(R.string.name_asc), activity2.getString(R.string.size_desc), activity2.getString(R.string.size_asc)).itemsCallbackSingleChoice(jk1Var.f7868, new hb1(26)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel).onPositive(new dk1(jk1Var)).show();
                    } else {
                        if (i32 != 1) {
                            Activity activity3 = jk1Var.f7863;
                            activity3.startActivityForResult((TextUtils.isEmpty(jk1Var.f7865.getText()) || !new lx0(jk1Var.f7865.getText().toString()).m7005()) ? new Intent(activity3, (Class<?>) FolderPicker.class).putExtra("ext_disable_finish_anim", true).putExtra("type", 140).putExtra("path", d43.m4567(activity3).m7897()) : new Intent(activity3, (Class<?>) FolderPicker.class).putExtra("ext_disable_finish_anim", true).putExtra("type", 140).putExtra("path", jk1Var.f7865.getText().toString()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor);
                            return;
                        }
                        try {
                            ArrayList m7400 = t80.m9252().m9257().m7400();
                            if (m7400.size() > 0) {
                                Activity activity4 = jk1Var.f7863;
                                new ce0(activity4, view, m7400, ContextCompat.getDrawable(activity4, jk1Var.f7864 ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new ed1(jk1Var, 4)).m3956();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
            final int i4 = 2;
            this.f7866.findViewById(R.id.fmDestBrowse).setOnClickListener(new View.OnClickListener(this) { // from class: i.ek1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ jk1 f5073;

                {
                    this.f5073 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i32 = i4;
                    jk1 jk1Var = this.f5073;
                    if (i32 == 0) {
                        Activity activity2 = jk1Var.f7863;
                        new ei1(activity2).title(R.string.sort).items(activity2.getString(R.string.name_desc), activity2.getString(R.string.name_asc), activity2.getString(R.string.size_desc), activity2.getString(R.string.size_asc)).itemsCallbackSingleChoice(jk1Var.f7868, new hb1(26)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel).onPositive(new dk1(jk1Var)).show();
                    } else {
                        if (i32 != 1) {
                            Activity activity3 = jk1Var.f7863;
                            activity3.startActivityForResult((TextUtils.isEmpty(jk1Var.f7865.getText()) || !new lx0(jk1Var.f7865.getText().toString()).m7005()) ? new Intent(activity3, (Class<?>) FolderPicker.class).putExtra("ext_disable_finish_anim", true).putExtra("type", 140).putExtra("path", d43.m4567(activity3).m7897()) : new Intent(activity3, (Class<?>) FolderPicker.class).putExtra("ext_disable_finish_anim", true).putExtra("type", 140).putExtra("path", jk1Var.f7865.getText().toString()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor);
                            return;
                        }
                        try {
                            ArrayList m7400 = t80.m9252().m9257().m7400();
                            if (m7400.size() > 0) {
                                Activity activity4 = jk1Var.f7863;
                                new ce0(activity4, view, m7400, ContextCompat.getDrawable(activity4, jk1Var.f7864 ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new ed1(jk1Var, 4)).m3956();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
        }
        return this.f7866;
    }

    @Override // i.et0
    public final Object getItemInstance() {
        return new ck1();
    }

    @Override // i.et0
    public final int getItemViewType(int i2) {
        if (((ck1) getItem(i2)).f3763) {
            return 1;
        }
        return super.getItemViewType(i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0049, code lost:
    
        if (r0 >= 0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x002e, code lost:
    
        if (r0 < 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x004b, code lost:
    
        r2 = i.d43.m4674(r0, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x004f, code lost:
    
        r6.setText(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0052, code lost:
    
        return;
     */
    @Override // i.et0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(et0 et0Var, gt0 gt0Var, int i2) {
        TextView textView;
        ck1 ck1Var = (ck1) getItem(i2);
        long m4010 = ck1Var.m4010(false);
        String str = "N/A";
        if (gt0Var instanceof gk1) {
            gk1 gk1Var = (gk1) gt0Var;
            gk1Var.f6213.setImageResource(ck1Var.f3764);
            gk1Var.f6212.setText(ck1Var.f3762);
            gk1Var.f6214.setChecked(ck1Var.f3766);
            textView = gk1Var.f6211;
        } else {
            if (!(gt0Var instanceof ik1)) {
                return;
            }
            ik1 ik1Var = (ik1) gt0Var;
            ik1Var.f7300.setText(ck1Var.f3769);
            ik1Var.f7301.setChecked(ck1Var.f3766);
            textView = ik1Var.f7299;
        }
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [i.gt0, i.gk1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v3, types: [i.gt0, i.ik1, java.lang.Object] */
    @Override // i.et0
    public final gt0 onCreateViewHolder(et0 et0Var, ViewGroup viewGroup, int i2) {
        View itemView;
        r60 r60Var;
        gt0 gt0Var;
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        if (i2 == 1) {
            View inflate = from.inflate(R.layout.row_mega_folder_name, viewGroup, false);
            ?? gt0Var2 = new gt0(inflate);
            inflate.setBackgroundResource(this.f7864 ? R.color.back_dark : R.color.efefef);
            gt0Var2.f7300 = (TextView) inflate.findViewById(R.id.name);
            gt0Var2.f7301 = (CheckBox) inflate.findViewById(R.id.select);
            gt0Var2.f7299 = (TextView) inflate.findViewById(R.id.size);
            itemView = gt0Var2.getItemView();
            r60Var = new r60(20, this, gt0Var2);
            gt0Var = gt0Var2;
        } else {
            View inflate2 = from.inflate(R.layout.row_mega_file, viewGroup, false);
            ?? gt0Var3 = new gt0(inflate2);
            gt0Var3.f6213 = (ImageView) inflate2.findViewById(R.id.icon);
            gt0Var3.f6212 = (TextView) inflate2.findViewById(R.id.name);
            gt0Var3.f6214 = (CheckBox) inflate2.findViewById(R.id.select);
            gt0Var3.f6211 = (TextView) inflate2.findViewById(R.id.size);
            itemView = gt0Var3.getItemView();
            r60Var = new r60(21, this, gt0Var3);
            gt0Var = gt0Var3;
        }
        itemView.setOnClickListener(r60Var);
        return gt0Var;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m6324() {
        TextView textView = this.f7870;
        Activity activity = this.f7863;
        if (textView != null) {
            Iterator<Object> it = getValues().iterator();
            int i2 = 0;
            while (it.hasNext()) {
                ck1 ck1Var = (ck1) it.next();
                if (!ck1Var.f3763 && ck1Var.f3766) {
                    i2++;
                }
            }
            textView.setText(activity.getString(R.string.total_selected, Integer.valueOf(i2), Integer.valueOf(this.f7867)));
        }
        TextView textView2 = this.f7871;
        if (textView2 != null) {
            String string = activity.getString(R.string.total_size);
            Iterator<Object> it2 = getValues().iterator();
            long j = 0;
            while (it2.hasNext()) {
                ck1 ck1Var2 = (ck1) it2.next();
                if (!ck1Var2.f3763 && ck1Var2.f3766) {
                    j = ck1Var2.m4010(true) + j;
                }
            }
            textView2.setText(TextUtils.concat(string, ": ", d43.m4674(j, false), "/", d43.m4674(this.f7869, false)));
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ArrayList m6325() {
        ArrayList arrayList = new ArrayList();
        Iterator<Object> it = getValues().iterator();
        while (it.hasNext()) {
            ck1 ck1Var = (ck1) it.next();
            if (!ck1Var.f3763 && ck1Var.f3766) {
                arrayList.add(ck1Var);
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m6326(ArrayList arrayList, boolean z, boolean z2, nk1 nk1Var) {
        if (this.f7866 == null) {
            return false;
        }
        boolean isChecked = this.f7861.isChecked();
        new fk1(this, this.f7863, this.f7860.isChecked(), arrayList, this.f7862.isChecked(), d43.m4519(this.f7865.getText().toString().trim(), "/").trim(), isChecked, z2, z, nk1Var).execute();
        return true;
    }
}

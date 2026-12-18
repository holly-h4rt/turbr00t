package i;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import carbon.widget.CheckBox;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.FolderPicker;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class r11 extends xg0 {
    public final LinkedHashMap O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final String f12650;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final Collection f12651;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final ArrayList f12652;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Activity f12653;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final vw0 f12654;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int f12655;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final o01 f12656;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final int f12657;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final n11 f12658;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final String f12659;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public String f12660;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public HashSet f12661;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final ei1 f12662;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public mi1 f12663;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final ArrayList f12664;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final boolean f12665;

    public r11(Activity activity, vw0 vw0Var, o01 o01Var, int i2, String str, AbstractCollection abstractCollection, ArrayList arrayList, ArrayList arrayList2, boolean z, CharSequence charSequence, String str2, int i3, n11 n11Var) {
        this.O = new LinkedHashMap();
        this.f12653 = activity;
        this.f12654 = vw0Var;
        this.f12656 = o01Var;
        this.f12655 = i2;
        this.f12650 = str;
        this.f12651 = abstractCollection;
        this.f12652 = arrayList;
        this.f12664 = arrayList2;
        this.f12665 = z;
        this.f12659 = str2;
        this.f12657 = i3;
        this.f12658 = n11Var;
        this.f12662 = new ei1(activity).autoDismiss(false).cancelable(false).progress(true, 0).title(charSequence).content(activity.getString(R.string.please_wait));
    }

    public r11(Downloader downloader, Downloader downloader2, Downloader downloader3, ArrayList arrayList, ArrayList arrayList2, boolean z, String str, String str2, fc0 fc0Var) {
        this(downloader, downloader2, downloader3, 1, null, null, arrayList, arrayList2, z, str, str2, R.string.add, fc0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    @Override // i.xg0
    public final Object doInBackground() {
        Exception e;
        BufferedReader bufferedReader;
        int i2;
        LinkedHashMap linkedHashMap;
        int i3;
        ArrayList arrayList = this.f12664;
        ArrayList arrayList2 = this.f12652;
        ?? r2 = 0;
        try {
            try {
                this.f12661 = t80.m9252().m9257().m7379();
                i2 = this.f12655;
                linkedHashMap = this.O;
                i3 = 0;
            } catch (Throwable th) {
                th = th;
                r2 = arrayList;
                d43.m4387(r2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            d43.m4387(r2);
            throw th;
        }
        if (i2 == 1) {
            while (i3 < arrayList2.size()) {
                if (!TextUtils.isEmpty((CharSequence) arrayList2.get(i3))) {
                    linkedHashMap.put((String) arrayList2.get(i3), i3 < arrayList.size() ? (String) arrayList.get(i3) : null);
                }
                i3++;
            }
        } else {
            if (i2 != 2) {
                bufferedReader = new BufferedReader(new InputStreamReader(new lx0(this.f12650).m7012()));
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        String[] split = readLine.trim().split("\t");
                        String trim = split[0].trim();
                        if (!d43.m4749(trim)) {
                            String str = (String) linkedHashMap.get(trim);
                            String trim2 = split.length > 1 ? split[1].trim() : "";
                            if (TextUtils.isEmpty(str)) {
                                linkedHashMap.put(trim, trim2);
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        this.f12660 = e.getMessage();
                        d43.m4387(bufferedReader);
                        return null;
                    }
                }
                d43.m4387(bufferedReader);
                return null;
            }
            Collection collection = this.f12651;
            if (collection != null && collection.size() > 0) {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    linkedHashMap.put((String) it.next(), null);
                }
            }
        }
        bufferedReader = null;
        d43.m4387(bufferedReader);
        return null;
    }

    @Override // i.xg0
    public final void onCancelled(Object obj, Throwable th) {
        super.onCancelled((Void) obj, th);
        this.f12658.onDismissed();
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        final int i2;
        Context applicationContext;
        String string;
        this.f12663.dismiss();
        boolean m4749 = d43.m4749(this.f12660);
        n11 n11Var = this.f12658;
        Activity activity = this.f12653;
        if (m4749) {
            LinkedHashMap linkedHashMap = this.O;
            if (linkedHashMap.size() != 0) {
                boolean z = false;
                View inflate = activity.getLayoutInflater().inflate(R.layout.import_urls, (ViewGroup) null, false);
                final ListView listView = (ListView) inflate.findViewById(R.id.urlList);
                TextView textView = (TextView) inflate.findViewById(R.id.noRecord);
                textView.setTextColor(d43.m4483(activity.getApplicationContext()));
                final CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.cbSelectAll);
                final CheckBox checkBox2 = (CheckBox) inflate.findViewById(R.id.cbSkipServerConnection);
                final Button button = (Button) inflate.findViewById(R.id.cbHideDuplicate);
                final MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.location);
                materialEditText.setText(d43.m4567(activity.getApplicationContext()).m7897());
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                Context applicationContext2 = activity.getApplicationContext();
                ArrayList arrayList = new ArrayList();
                for (Iterator it = linkedHashMap.entrySet().iterator(); it.hasNext(); it = it) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!atomicBoolean.get() && this.f12661.size() > 0 && this.f12661.contains(entry.getKey())) {
                        atomicBoolean.set(true);
                    }
                    arrayList.add(new p11((String) entry.getKey(), (String) entry.getValue(), false));
                    z = false;
                    textView = textView;
                }
                final TextView textView2 = textView;
                boolean z2 = z;
                final o11 o11Var = new o11(this, applicationContext2, arrayList, this.f12665);
                final AtomicBoolean atomicBoolean2 = new AtomicBoolean(z2);
                listView.setAdapter((ListAdapter) o11Var);
                if (o11Var.getCount() > 15) {
                    i2 = 1;
                    checkBox2.setChecked(true);
                } else {
                    i2 = 1;
                }
                View findViewById = inflate.findViewById(R.id.fmDestRecent);
                final int i3 = z2 ? 1 : 0;
                findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: i.k11

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ r11 f8101;

                    {
                        this.f8101 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Intent putExtra;
                        String m7897;
                        int i4 = i3;
                        MaterialEditText materialEditText2 = materialEditText;
                        r11 r11Var = this.f8101;
                        if (i4 == 0) {
                            try {
                                ArrayList m7400 = t80.m9252().m9257().m7400();
                                if (m7400.size() > 0) {
                                    Activity activity2 = r11Var.f12653;
                                    new ce0(activity2, view, m7400, ContextCompat.getDrawable(activity2, r11Var.f12656.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new mz(materialEditText2, 27)).m3956();
                                    return;
                                }
                                return;
                            } catch (Throwable unused) {
                                return;
                            }
                        }
                        Activity activity3 = r11Var.f12653;
                        if (TextUtils.isEmpty(materialEditText2.getText()) || !new lx0(materialEditText2.getText().toString()).m7005()) {
                            putExtra = new Intent(activity3.getApplicationContext(), (Class<?>) FolderPicker.class).putExtra("ext_disable_finish_anim", true).putExtra("type", 140);
                            m7897 = d43.m4567(activity3.getApplicationContext()).m7897();
                        } else {
                            putExtra = new Intent(activity3.getApplicationContext(), (Class<?>) FolderPicker.class).putExtra("ext_disable_finish_anim", true).putExtra("type", 140);
                            m7897 = materialEditText2.getText().toString();
                        }
                        activity3.startActivityForResult(putExtra.putExtra("path", m7897), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor);
                    }
                });
                inflate.findViewById(R.id.fmDestBrowse).setOnClickListener(new View.OnClickListener(this) { // from class: i.k11

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ r11 f8101;

                    {
                        this.f8101 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Intent putExtra;
                        String m7897;
                        int i4 = i2;
                        MaterialEditText materialEditText2 = materialEditText;
                        r11 r11Var = this.f8101;
                        if (i4 == 0) {
                            try {
                                ArrayList m7400 = t80.m9252().m9257().m7400();
                                if (m7400.size() > 0) {
                                    Activity activity2 = r11Var.f12653;
                                    new ce0(activity2, view, m7400, ContextCompat.getDrawable(activity2, r11Var.f12656.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new mz(materialEditText2, 27)).m3956();
                                    return;
                                }
                                return;
                            } catch (Throwable unused) {
                                return;
                            }
                        }
                        Activity activity3 = r11Var.f12653;
                        if (TextUtils.isEmpty(materialEditText2.getText()) || !new lx0(materialEditText2.getText().toString()).m7005()) {
                            putExtra = new Intent(activity3.getApplicationContext(), (Class<?>) FolderPicker.class).putExtra("ext_disable_finish_anim", true).putExtra("type", 140);
                            m7897 = d43.m4567(activity3.getApplicationContext()).m7897();
                        } else {
                            putExtra = new Intent(activity3.getApplicationContext(), (Class<?>) FolderPicker.class).putExtra("ext_disable_finish_anim", true).putExtra("type", 140);
                            m7897 = materialEditText2.getText().toString();
                        }
                        activity3.startActivityForResult(putExtra.putExtra("path", m7897), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor);
                    }
                });
                checkBox.setOnClickListener(new r60(13, o11Var, checkBox));
                button.setOnClickListener(new View.OnClickListener() { // from class: i.l11
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        o11 o11Var2 = o11Var;
                        o11Var2.clear();
                        ArrayList arrayList2 = o11Var2.f10509;
                        AtomicBoolean atomicBoolean3 = atomicBoolean2;
                        atomicBoolean3.set(!atomicBoolean3.get());
                        boolean z3 = atomicBoolean3.get();
                        r11 r11Var = r11.this;
                        Activity activity2 = r11Var.f12653;
                        Button button2 = button;
                        if (z3) {
                            button2.setText(activity2.getString(R.string.show_duplicate));
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                p11 p11Var = (p11) it2.next();
                                if (!r11Var.f12661.contains(p11Var.f11445)) {
                                    o11Var2.add(p11Var);
                                }
                            }
                        } else {
                            button2.setText(activity2.getString(R.string.hide_duplicate));
                            Iterator it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                o11Var2.add((p11) it3.next());
                            }
                        }
                        int count = o11Var2.getCount();
                        TextView textView3 = textView2;
                        ListView listView2 = listView;
                        CheckBox checkBox3 = checkBox;
                        CheckBox checkBox4 = checkBox2;
                        if (count == 0) {
                            textView3.setVisibility(0);
                            listView2.setVisibility(8);
                            checkBox3.setVisibility(8);
                            checkBox4.setVisibility(8);
                        } else {
                            textView3.setVisibility(8);
                            listView2.setVisibility(0);
                            checkBox3.setVisibility(0);
                            checkBox4.setVisibility(0);
                        }
                        o11Var2.notifyDataSetChanged();
                    }
                });
                if (atomicBoolean.get()) {
                    button.setVisibility(0);
                }
                final int i4 = 0;
                ei1 onNegative = new ei1(activity).title(this.f12659).autoDismiss(false).cancelable(false).titleRightIcon(this.f12656.isDarkTheme() ? R.drawable.ic_action_sort_dark : R.drawable.ic_action_sort_light, new hu0(7, this, o11Var)).customView(inflate, false).positiveText(activity.getString(R.string.action_download)).negativeText(activity.getString(R.string.action_cancel)).neutralText(activity.getString(this.f12657)).onPositive(new li1(this) { // from class: i.m11

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ r11 f9327;

                    {
                        this.f9327 = this;
                    }

                    @Override // i.li1
                    public final void onClick(mi1 mi1Var, m30 m30Var) {
                        Activity activity2;
                        ArrayList m7622;
                        n11 n11Var2;
                        int i5;
                        HashSet hashSet;
                        boolean z3;
                        boolean isChecked;
                        String m4649;
                        boolean z4;
                        ei1 ei1Var;
                        StringBuilder sb;
                        int i6 = i4;
                        MaterialEditText materialEditText2 = materialEditText;
                        CheckBox checkBox3 = checkBox2;
                        AtomicBoolean atomicBoolean3 = atomicBoolean2;
                        o11 o11Var2 = o11Var;
                        r11 r11Var = this.f9327;
                        if (i6 != 0) {
                            activity2 = r11Var.f12653;
                            m7622 = o11Var2.m7622();
                            if (m7622.size() == 0) {
                                ei1Var = new ei1(activity2);
                                sb = new StringBuilder();
                                sb.append(activity2.getString(R.string.title_error));
                                sb.append("!");
                                ei1Var.title(sb.toString()).content(activity2.getString(R.string.no_link_selected)).positiveText(activity2.getString(R.string.action_ok)).show();
                                return;
                            }
                            n11Var2 = r11Var.f12658;
                            i5 = o11Var2.f10506;
                            hashSet = r11Var.f12661;
                            z3 = atomicBoolean3.get();
                            isChecked = checkBox3.isChecked();
                            m4649 = d43.m4649(materialEditText2);
                            z4 = false;
                            boolean z5 = z4;
                            boolean z6 = isChecked;
                            int i7 = i5;
                            ArrayList arrayList2 = m7622;
                            boolean z7 = z3;
                            n11Var2.mo5343(i7, hashSet, arrayList2, z7, z6, m4649, z5);
                            mi1Var.dismiss();
                        }
                        activity2 = r11Var.f12653;
                        m7622 = o11Var2.m7622();
                        if (m7622.size() == 0) {
                            ei1Var = new ei1(activity2);
                            sb = new StringBuilder();
                            sb.append(activity2.getString(R.string.title_error));
                            sb.append("!");
                            ei1Var.title(sb.toString()).content(activity2.getString(R.string.no_link_selected)).positiveText(activity2.getString(R.string.action_ok)).show();
                            return;
                        }
                        n11Var2 = r11Var.f12658;
                        i5 = o11Var2.f10506;
                        hashSet = r11Var.f12661;
                        z3 = atomicBoolean3.get();
                        isChecked = checkBox3.isChecked();
                        m4649 = d43.m4649(materialEditText2);
                        z4 = true;
                        boolean z52 = z4;
                        boolean z62 = isChecked;
                        int i72 = i5;
                        ArrayList arrayList22 = m7622;
                        boolean z72 = z3;
                        n11Var2.mo5343(i72, hashSet, arrayList22, z72, z62, m4649, z52);
                        mi1Var.dismiss();
                    }
                }).onNegative(new z80(this, 21));
                final int i5 = 1;
                ei1 onNeutral = onNegative.onNeutral(new li1(this) { // from class: i.m11

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ r11 f9327;

                    {
                        this.f9327 = this;
                    }

                    @Override // i.li1
                    public final void onClick(mi1 mi1Var, m30 m30Var) {
                        Activity activity2;
                        ArrayList m7622;
                        n11 n11Var2;
                        int i52;
                        HashSet hashSet;
                        boolean z3;
                        boolean isChecked;
                        String m4649;
                        boolean z4;
                        ei1 ei1Var;
                        StringBuilder sb;
                        int i6 = i5;
                        MaterialEditText materialEditText2 = materialEditText;
                        CheckBox checkBox3 = checkBox2;
                        AtomicBoolean atomicBoolean3 = atomicBoolean2;
                        o11 o11Var2 = o11Var;
                        r11 r11Var = this.f9327;
                        if (i6 != 0) {
                            activity2 = r11Var.f12653;
                            m7622 = o11Var2.m7622();
                            if (m7622.size() == 0) {
                                ei1Var = new ei1(activity2);
                                sb = new StringBuilder();
                                sb.append(activity2.getString(R.string.title_error));
                                sb.append("!");
                                ei1Var.title(sb.toString()).content(activity2.getString(R.string.no_link_selected)).positiveText(activity2.getString(R.string.action_ok)).show();
                                return;
                            }
                            n11Var2 = r11Var.f12658;
                            i52 = o11Var2.f10506;
                            hashSet = r11Var.f12661;
                            z3 = atomicBoolean3.get();
                            isChecked = checkBox3.isChecked();
                            m4649 = d43.m4649(materialEditText2);
                            z4 = false;
                            boolean z52 = z4;
                            boolean z62 = isChecked;
                            int i72 = i52;
                            ArrayList arrayList22 = m7622;
                            boolean z72 = z3;
                            n11Var2.mo5343(i72, hashSet, arrayList22, z72, z62, m4649, z52);
                            mi1Var.dismiss();
                        }
                        activity2 = r11Var.f12653;
                        m7622 = o11Var2.m7622();
                        if (m7622.size() == 0) {
                            ei1Var = new ei1(activity2);
                            sb = new StringBuilder();
                            sb.append(activity2.getString(R.string.title_error));
                            sb.append("!");
                            ei1Var.title(sb.toString()).content(activity2.getString(R.string.no_link_selected)).positiveText(activity2.getString(R.string.action_ok)).show();
                            return;
                        }
                        n11Var2 = r11Var.f12658;
                        i52 = o11Var2.f10506;
                        hashSet = r11Var.f12661;
                        z3 = atomicBoolean3.get();
                        isChecked = checkBox3.isChecked();
                        m4649 = d43.m4649(materialEditText2);
                        z4 = true;
                        boolean z522 = z4;
                        boolean z622 = isChecked;
                        int i722 = i52;
                        ArrayList arrayList222 = m7622;
                        boolean z722 = z3;
                        n11Var2.mo5343(i722, hashSet, arrayList222, z722, z622, m4649, z522);
                        mi1Var.dismiss();
                    }
                });
                int i6 = 4;
                onNeutral.showListener(new u4(i6, this, materialEditText)).dismissListener(new k60(this, i6)).show();
                return;
            }
            applicationContext = activity.getApplicationContext();
            string = activity.getString(R.string.err_invalid_url);
        } else {
            applicationContext = activity.getApplicationContext();
            string = this.f12660;
        }
        d43.m4315(applicationContext, string, 1);
        n11Var.onDismissed();
    }

    @Override // i.xg0
    public final void onPreExecute() {
        this.f12663 = this.f12662.show();
    }
}

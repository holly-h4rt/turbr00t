package i;

import acr.browser.lightning.adapters.SearchableAdapter;
import acr.browser.lightning.bottomsheets.TranslationBottomSheet;
import android.app.Activity;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.rengwuxian.materialedittext.ESwitch;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.userscript.UserScriptWebsiteSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class c50 implements View.OnClickListener {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f3559;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f3560;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3561;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f3562;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f3563;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f3564;

    public /* synthetic */ c50(TranslationBottomSheet translationBottomSheet, ESwitch eSwitch, MaterialBetterSpinner materialBetterSpinner, ArrayList arrayList, AtomicBoolean atomicBoolean) {
        this.f3561 = 2;
        this.f3563 = translationBottomSheet;
        this.f3559 = eSwitch;
        this.f3560 = materialBetterSpinner;
        this.f3564 = arrayList;
        this.f3562 = atomicBoolean;
    }

    public /* synthetic */ c50(wr2 wr2Var, ImageView imageView, TextView textView, MaterialEditText materialEditText, ImageView imageView2) {
        this.f3561 = 1;
        this.f3564 = wr2Var;
        this.f3563 = imageView;
        this.f3562 = textView;
        this.f3559 = materialEditText;
        this.f3560 = imageView2;
    }

    public /* synthetic */ c50(Object obj, Object obj2, Object obj3, Object obj4, KeyEvent.Callback callback, int i2) {
        this.f3561 = i2;
        this.f3564 = obj;
        this.f3563 = obj2;
        this.f3559 = obj3;
        this.f3560 = obj4;
        this.f3562 = callback;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        int i2 = this.f3561;
        Object obj = this.f3562;
        Object obj2 = this.f3560;
        Object obj3 = this.f3559;
        Object obj4 = this.f3563;
        Object obj5 = this.f3564;
        char c = 2;
        int i3 = 3;
        if (i2 != 0) {
            if (i2 == 1) {
                ImageView imageView = (ImageView) obj4;
                TextView textView = (TextView) obj;
                MaterialEditText materialEditText = (MaterialEditText) obj3;
                ImageView imageView2 = (ImageView) obj2;
                imageView.setVisibility(8);
                textView.setVisibility(8);
                materialEditText.setVisibility(0);
                imageView2.setVisibility(0);
                materialEditText.addTextChangedListener(new bb((wr2) obj5, materialEditText, i3));
                imageView2.setOnClickListener(new nk(imageView, textView, materialEditText, imageView2, 9));
                return;
            }
            if (i2 == 2) {
                ((TranslationBottomSheet) obj4).lambda$onSheetViewCreated$3((ESwitch) obj3, (MaterialBetterSpinner) obj2, (ArrayList) obj5, (AtomicBoolean) obj, view);
                return;
            }
            sz2 sz2Var = (sz2) obj5;
            UserScriptWebsiteSource userScriptWebsiteSource = (UserScriptWebsiteSource) obj2;
            mi1 mi1Var = (mi1) obj;
            UserScriptWebsiteSource m9217 = sz2Var.m9217((EditText) obj4, (EditText) obj3, true, userScriptWebsiteSource == null ? -1L : userScriptWebsiteSource.getId());
            if (m9217 != null) {
                if (userScriptWebsiteSource != null) {
                    m9217.setId(userScriptWebsiteSource.getId());
                    z = false;
                } else {
                    z = true;
                }
                new nz2(sz2Var, sz2Var, m9217, m9217.getId() > 0, z, mi1Var).execute();
                return;
            }
            return;
        }
        ArrayList arrayList = (ArrayList) obj5;
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj4;
        LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
        Activity activity = (Activity) obj2;
        TextView textView2 = (TextView) obj;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            arrayList2.add(new kt2(str, d43.m4429((CharSequence) linkedHashMap.get(str), str), linkedHashSet.contains(str)));
        }
        String string = activity.getString(R.string.translate_never_languages);
        ok okVar = new ok(linkedHashSet, textView2, linkedHashMap, 1);
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_searchable_list, (ViewGroup) null);
        EditText editText = (EditText) inflate.findViewById(R.id.search);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.list);
        TextView textView3 = (TextView) inflate.findViewById(R.id.noRecord);
        textView3.setTextColor(d43.m4483(d43.f4112));
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            n01 n01Var = (n01) it2.next();
            if (n01Var.isSelected()) {
                arrayList3.add(n01Var);
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            n01 n01Var2 = (n01) it3.next();
            if (!n01Var2.isSelected()) {
                arrayList3.add(n01Var2);
            }
        }
        HashMap hashMap = new HashMap(arrayList3.size());
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            char c2 = c;
            n01 n01Var3 = (n01) it4.next();
            hashMap.put(n01Var3, Boolean.valueOf(n01Var3.isSelected()));
            c = c2;
            i3 = i3;
        }
        char c3 = c;
        SearchableAdapter searchableAdapter = new SearchableAdapter(textView3, false, null, arrayList3, true);
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(searchableAdapter);
        editText.addTextChangedListener(new x50(searchableAdapter, 1));
        ei1 ei1Var = new ei1(activity);
        CharSequence[] charSequenceArr = new CharSequence[4];
        charSequenceArr[c3] = String.valueOf(arrayList3.size());
        charSequenceArr[0] = string;
        charSequenceArr[1] = " (";
        charSequenceArr[i3] = ")";
        mi1 build = ei1Var.title(TextUtils.concat(charSequenceArr)).autoDismiss(false).canceledOnTouchOutside(false).cancelable(false).customView(inflate, false).positiveText(R.string.select).negativeText(R.string.action_cancel).neutralText(R.string.reset).onPositive(new s4(18, okVar, arrayList2)).onNegative(new s4(19, arrayList2, hashMap)).onNeutral(new s4(20, arrayList3, searchableAdapter)).build();
        searchableAdapter.setListener(new bi1(searchableAdapter, 25));
        build.show();
    }
}

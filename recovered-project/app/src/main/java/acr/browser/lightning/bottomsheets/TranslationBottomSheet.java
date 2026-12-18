package acr.browser.lightning.bottomsheets;

import acr.browser.lightning.bottomsheets.TranslationBottomSheet;
import acr.browser.lightning.utils.PageTranslator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.rengwuxian.materialedittext.EButton;
import com.rengwuxian.materialedittext.ESwitch;
import com.rengwuxian.materialedittext.ETextView;
import com.rengwuxian.materialedittext.NonCustomColorImageView;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import i.a5;
import i.c50;
import i.ck2;
import i.d43;
import i.kt2;
import i.m01;
import i.n01;
import i.nr2;
import i.ox0;
import i.p;
import i.q;
import i.r;
import i.rh1;
import i.sh1;
import i.yi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class TranslationBottomSheet extends r {
    private TranslationCallback callback;
    private boolean currentlyTranslated;
    private String selectedLanguageCode;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.bottomsheets.TranslationBottomSheet$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements sh1 {
        final /* synthetic */ List val$languageItems;
        final /* synthetic */ q val$sheetContext;
        final /* synthetic */ MaterialBetterSpinner val$spinnerLanguage;
        final /* synthetic */ AtomicBoolean val$userSelected;

        public AnonymousClass1(q qVar, List list, MaterialBetterSpinner materialBetterSpinner, AtomicBoolean atomicBoolean) {
            this.val$sheetContext = qVar;
            this.val$languageItems = list;
            this.val$spinnerLanguage = materialBetterSpinner;
            this.val$userSelected = atomicBoolean;
        }

        public static /* synthetic */ void lambda$showPopup$0(MaterialBetterSpinner materialBetterSpinner, AtomicBoolean atomicBoolean, int i2, int i3, kt2 kt2Var) {
            materialBetterSpinner.setSelectedIndexAndText(i3);
            atomicBoolean.set(true);
        }

        @Override // i.sh1
        public boolean isDisablePopup(View view) {
            return true;
        }

        @Override // i.sh1
        public boolean showPopup(View view) {
            q qVar = this.val$sheetContext;
            Activity activity = qVar.f11924;
            String string = qVar.f11923.getString(R.string.select_language);
            List list = this.val$languageItems;
            final MaterialBetterSpinner materialBetterSpinner = this.val$spinnerLanguage;
            final AtomicBoolean atomicBoolean = this.val$userSelected;
            idm.internet.download.manager.a.m10888(activity, string, false, list, new m01() { // from class: acr.browser.lightning.bottomsheets.j
                @Override // i.m01
                /* renamed from: ۦۖ۠ */
                public final void mo1158(int i2, int i3, n01 n01Var) {
                    TranslationBottomSheet.AnonymousClass1.lambda$showPopup$0(MaterialBetterSpinner.this, atomicBoolean, i2, i3, (kt2) n01Var);
                }
            });
            return true;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface TranslationCallback {
        void onShowOriginal();

        void onTranslate(String str, boolean z);
    }

    public /* synthetic */ void lambda$onSheetViewCreated$0(View view) {
        dismiss();
    }

    public static /* synthetic */ void lambda$onSheetViewCreated$2(MaterialBetterSpinner materialBetterSpinner, TextView textView, CompoundButton compoundButton, boolean z) {
        boolean z2 = !z;
        materialBetterSpinner.setEnabled(z2);
        textView.setEnabled(z2);
    }

    public /* synthetic */ void lambda$onSheetViewCreated$3(ESwitch eSwitch, MaterialBetterSpinner materialBetterSpinner, List list, AtomicBoolean atomicBoolean, View view) {
        TranslationCallback translationCallback;
        if (eSwitch.isChecked()) {
            TranslationCallback translationCallback2 = this.callback;
            if (translationCallback2 != null) {
                translationCallback2.onShowOriginal();
            }
        } else {
            int selectedIndex = materialBetterSpinner.getSelectedIndex();
            String str = (selectedIndex < 0 || selectedIndex >= list.size()) ? null : (String) list.get(selectedIndex);
            if (!TextUtils.isEmpty(str) && (translationCallback = this.callback) != null) {
                translationCallback.onTranslate(str, atomicBoolean.get());
            }
        }
        dismiss();
    }

    public void lambda$onSheetViewCreated$4(q qVar, View view) {
        dismiss();
        idm.internet.download.manager.a.m10880(qVar.f11924);
    }

    public static TranslationBottomSheet newInstance(boolean z, String str) {
        TranslationBottomSheet translationBottomSheet = new TranslationBottomSheet();
        translationBottomSheet.currentlyTranslated = z;
        translationBottomSheet.selectedLanguageCode = str;
        return translationBottomSheet;
    }

    @Override // i.r
    public void configureSheet(p pVar) {
        pVar.f11425 = true;
        pVar.f11426 = true;
    }

    @Override // i.r
    public View onCreateSheetView(q qVar, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(R.layout.bottom_sheet_translation, viewGroup, false);
    }

    @Override // i.r
    public void onSheetViewCreated(q qVar, View view) {
        boolean z;
        ox0 m4567 = d43.m4567(qVar.f11923);
        View findViewById = view.findViewById(R.id.header);
        View findViewById2 = view.findViewById(R.id.content);
        ETextView eTextView = (ETextView) view.findViewById(R.id.tvTitle);
        NonCustomColorImageView nonCustomColorImageView = (NonCustomColorImageView) view.findViewById(R.id.btnClose);
        boolean z2 = true;
        boolean z3 = false;
        applyStandardSheetChrome(findViewById, null, eTextView, new View[]{nonCustomColorImageView}, findViewById2, null, new View[0]);
        nonCustomColorImageView.setOnClickListener(new nr2(this, 3));
        ESwitch eSwitch = (ESwitch) view.findViewById(R.id.switchShowOriginal);
        MaterialBetterSpinner materialBetterSpinner = (MaterialBetterSpinner) view.findViewById(R.id.spinnerLanguage);
        TextView textView = (TextView) view.findViewById(R.id.spinnerLanguageLabel);
        EButton eButton = (EButton) view.findViewById(R.id.btnApply);
        EButton eButton2 = (EButton) view.findViewById(R.id.btnSettings);
        LinkedHashMap<String, String> languages = PageTranslator.getLanguages();
        ArrayList arrayList = new ArrayList(languages.values());
        ArrayList arrayList2 = new ArrayList(languages.keySet());
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        Iterator it = arrayList2.iterator();
        while (true) {
            z = z2;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            boolean z4 = z3;
            CharSequence[] charSequenceArr = new CharSequence[2];
            charSequenceArr[z4 ? 1 : 0] = languages.get(str);
            charSequenceArr[z ? 1 : 0] = str;
            arrayList3.add(new kt2(str, d43.m4429(charSequenceArr), z4));
            z3 = z4 ? 1 : 0;
            z2 = z ? 1 : 0;
            languages = languages;
        }
        int i2 = z3;
        materialBetterSpinner.setAdapter(new rh1(qVar.f11923, m4567.m7854(null), (String[]) arrayList.toArray(new String[i2])));
        String str2 = this.selectedLanguageCode;
        String translationLanguage = PageTranslator.getTranslationLanguage(m4567);
        CharSequence[] charSequenceArr2 = new CharSequence[2];
        charSequenceArr2[i2] = str2;
        charSequenceArr2[z ? 1 : 0] = translationLanguage;
        int indexOf = arrayList2.indexOf(d43.m4429(charSequenceArr2));
        if (indexOf >= 0) {
            materialBetterSpinner.setSelectedIndexAndText(indexOf);
        } else if (!arrayList2.isEmpty()) {
            materialBetterSpinner.setSelectedIndexAndText(i2);
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(i2);
        materialBetterSpinner.setOnItemClickListener(new yi(materialBetterSpinner, 5));
        materialBetterSpinner.setCallback(new AnonymousClass1(qVar, arrayList3, materialBetterSpinner, atomicBoolean));
        if (!this.currentlyTranslated) {
            eSwitch.setChecked(z);
        }
        eSwitch.setOnCheckedChangeListener(new a5(5, materialBetterSpinner, textView));
        if (!this.currentlyTranslated) {
            materialBetterSpinner.setEnabled(false);
            textView.setEnabled(false);
        }
        eButton.setOnClickListener(new c50(this, eSwitch, materialBetterSpinner, arrayList2, atomicBoolean));
        eButton2.setOnClickListener(new ck2(1, this, qVar));
    }

    public void setCallback(TranslationCallback translationCallback) {
        this.callback = translationCallback;
    }
}

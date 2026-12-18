package i;

import acr.browser.lightning.view.SettingsSearchAdapter;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.turbr00t.idm.R;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vd2 extends r {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayList f15188;

    public vd2(ArrayList arrayList) {
        this.f15188 = arrayList;
    }

    @Override // i.r
    public final void configureSheet(p pVar) {
        pVar.f11424 = 16;
        pVar.f11425 = true;
        pVar.f11426 = true;
    }

    @Override // i.r
    public final View onCreateSheetView(q qVar, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(R.layout.bottom_sheet_settings_search, (ViewGroup) null, false);
    }

    @Override // i.r
    public final void onSheetShown(q qVar, BottomSheetDialog bottomSheetDialog) {
        bottomSheetDialog.setCanceledOnTouchOutside(false);
    }

    @Override // i.r
    public final void onSheetViewCreated(q qVar, View view) {
        Activity activity = qVar.f11924;
        View findViewById = view.findViewById(R.id.settingsSearchHeader);
        View findViewById2 = view.findViewById(R.id.settingsSearchToolbar);
        TextView textView = (TextView) view.findViewById(R.id.settingsSearchTitle);
        View findViewById3 = view.findViewById(R.id.settingsSearchClose);
        View findViewById4 = view.findViewById(R.id.settingsSearchContent);
        EditText editText = (EditText) view.findViewById(R.id.search);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.list);
        TextView textView2 = (TextView) view.findViewById(R.id.noRecord);
        applyStandardSheetChrome(findViewById, findViewById2, textView, new View[]{findViewById3}, findViewById4, null, new View[0]);
        findViewById3.setOnClickListener(new n2(this, 23));
        textView2.setTextColor(d43.m4483(d43.f4112));
        SettingsSearchAdapter settingsSearchAdapter = new SettingsSearchAdapter(textView2, this.f15188, d43.m4716(activity), new b40(activity, 8));
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(settingsSearchAdapter);
        editText.addTextChangedListener(new ai1(settingsSearchAdapter, 5));
    }
}

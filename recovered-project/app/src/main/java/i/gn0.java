package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.FolderPicker;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gn0 extends ArrayAdapter {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayList f6254;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ArrayList f6255;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ FolderPicker f6256;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f6257;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn0(FolderPicker folderPicker, FolderPicker folderPicker2, ArrayList arrayList) {
        super(folderPicker2, 0, arrayList);
        this.f6256 = folderPicker;
        this.f6257 = 0;
        this.f6254 = arrayList;
        this.f6255 = new ArrayList(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, i.hn0] */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        View view2;
        hn0 hn0Var;
        Resources resources;
        int i3;
        en0 en0Var = (en0) getItem(i2);
        String str = en0Var.f5151;
        boolean z = en0Var.f5150;
        boolean equals = str.equals("../");
        FolderPicker folderPicker = this.f6256;
        if (view == null) {
            View inflate = folderPicker.getLayoutInflater().inflate(R.layout.folder_picker_row, (ViewGroup) null, false);
            ?? obj = new Object();
            obj.f6761 = (TextView) inflate.findViewById(R.id.folderName);
            obj.f6760 = (ImageView) inflate.findViewById(R.id.folderIcon);
            obj.f6762 = inflate.findViewById(R.id.size_layout);
            obj.f6759 = (TextView) inflate.findViewById(R.id.size);
            obj.f6758 = (TextView) inflate.findViewById(R.id.lastModified);
            this.f6257 = obj.f6761.getTextColors().getDefaultColor();
            inflate.setTag(obj);
            hn0Var = obj;
            view2 = inflate;
        } else {
            hn0Var = (hn0) view.getTag();
            view2 = view;
        }
        hn0Var.f6761.setText(str);
        try {
            if (folderPicker.f17814 && !d43.m4749(folderPicker.f17802) && str.equals(folderPicker.f17802)) {
                hn0Var.f6761.setTextColor(d43.m4483(folderPicker));
            } else {
                hn0Var.f6761.setTextColor(this.f6257);
            }
        } catch (Throwable unused) {
        }
        boolean isDarkTheme = folderPicker.isDarkTheme();
        ImageView imageView = hn0Var.f6760;
        if (isDarkTheme) {
            resources = folderPicker.getResources();
            i3 = equals ? R.drawable.ic_action_browse_folder_dark : z ? R.drawable.ic_file_dark : R.drawable.ic_action_folder_dark;
        } else {
            resources = folderPicker.getResources();
            i3 = equals ? R.drawable.ic_action_browse_folder_light : z ? R.drawable.ic_file_light : R.drawable.ic_action_folder_light;
        }
        imageView.setImageDrawable(resources.getDrawable(i3));
        if (equals) {
            hn0Var.f6758.setText("");
            hn0Var.f6759.setText("");
            MyAppCompatActivity.setVisibility(hn0Var.f6762, 8);
        } else {
            hn0Var.f6759.setText(z ? d43.m4674(en0Var.f5149, false) : "");
            hn0Var.f6758.setText(d43.m4246(en0Var.f5152, true));
            MyAppCompatActivity.setVisibility(hn0Var.f6762, 0);
        }
        return view2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5682(String str) {
        clear();
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.f6255;
        if (isEmpty) {
            addAll(arrayList);
            return;
        }
        String upperCase = str.toUpperCase(getContext().getResources().getConfiguration().locale);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            en0 en0Var = (en0) it.next();
            if (en0Var.f5151.equals("../") || en0Var.f5151.toUpperCase(getContext().getResources().getConfiguration().locale).contains(upperCase)) {
                arrayList2.add(en0Var);
            }
        }
        addAll(arrayList2);
        arrayList2.clear();
    }
}

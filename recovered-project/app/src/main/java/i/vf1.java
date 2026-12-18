package i;

import acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import carbon.widget.CheckBox;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class vf1 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ TextView f15230;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f15231;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15232;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ View f15233;

    public /* synthetic */ vf1(Object obj, View view, TextView textView, int i2) {
        this.f15232 = i2;
        this.f15231 = obj;
        this.f15233 = view;
        this.f15230 = textView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (r1.isChecked() != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        if (r7 != false) goto L14;
     */
    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        MainActivity.a aVar;
        int i2 = this.f15232;
        TextView textView = this.f15230;
        View view = this.f15233;
        Object obj = this.f15231;
        boolean z2 = false;
        if (i2 == 0) {
            aVar = (MainActivity.a) obj;
            CheckBox checkBox = (CheckBox) textView;
            if (z) {
            }
            aVar.m10815(view, z2);
        }
        if (i2 != 1) {
            ((ShortcutMenuStripSettingsActivity.ShortcutAdapter) obj).lambda$getHeaderView$1((EditText) view, (EditText) textView, compoundButton, z);
            return;
        }
        aVar = (MainActivity.a) obj;
        if (((CheckBox) textView).isChecked()) {
        }
        aVar.m10815(view, z2);
    }
}

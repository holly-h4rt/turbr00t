package acr.browser.lightning.activity;

import acr.browser.lightning.activity.BrowserActivity;
import android.widget.CompoundButton;
import carbon.widget.CheckBox;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class r implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ Object f183;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f184;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f185 = 0;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f186;

    public /* synthetic */ r(CheckBox checkBox, BrowserActivity.LinkAdapter linkAdapter, CheckBox checkBox2) {
        this.f184 = checkBox;
        this.f183 = linkAdapter;
        this.f186 = checkBox2;
    }

    public /* synthetic */ r(Set set, Long l, Runnable[] runnableArr) {
        this.f184 = set;
        this.f186 = l;
        this.f183 = runnableArr;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i2 = this.f185;
        Object obj = this.f183;
        Object obj2 = this.f186;
        Object obj3 = this.f184;
        if (i2 != 0) {
            BrowserActivity.AnonymousClass28.lambda$onBindViewHolder$0((Set) obj3, (Long) obj2, (Runnable[]) obj, compoundButton, z);
        } else {
            BrowserActivity.AnonymousClass25.lambda$getHeaderView$7((CheckBox) obj3, (BrowserActivity.LinkAdapter) obj, (CheckBox) obj2, compoundButton, z);
        }
    }
}

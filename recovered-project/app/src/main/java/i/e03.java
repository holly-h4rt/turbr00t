package i;

import acr.browser.lightning.activity.ObjectCrudActivity;
import android.view.View;
import android.widget.TextView;
import com.rengwuxian.materialedittext.ESwitch;
import com.turbr00t.idm.R;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e03 extends ObjectCrudActivity.ViewHolder {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final TextView f4771;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final TextView f4772;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ UserScriptListActivity f4773;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ESwitch f4774;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e03(UserScriptListActivity userScriptListActivity, View view) {
        super(view);
        this.f4773 = userScriptListActivity;
        this.f4771 = (TextView) view.findViewById(R.id.scriptName);
        this.f4772 = (TextView) view.findViewById(R.id.description);
        ESwitch eSwitch = (ESwitch) view.findViewById(R.id.toggle);
        this.f4774 = eSwitch;
        eSwitch.setOnClickListener(new nr2(this, 5));
    }
}

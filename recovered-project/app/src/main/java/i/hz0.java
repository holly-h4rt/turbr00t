package i;

import android.content.Context;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hz0 extends ClickableSpan {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ Context f6935;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ URLSpan f6936;

    public hz0(Context context, URLSpan uRLSpan) {
        this.f6935 = context;
        this.f6936 = uRLSpan;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        String url = this.f6936.getURL();
        Context context = this.f6935;
        if (d43.m4371(context, url, false)) {
            d43.m4244(context, context.getString(R.string.message_link_copied), 1);
        } else {
            d43.m4315(context, context.getString(R.string.unable_to_copy_text), 1);
        }
    }
}

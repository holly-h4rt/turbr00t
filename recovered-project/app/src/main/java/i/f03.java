package i;

import android.widget.TextView;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class f03 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ TextView f5300;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ UserScriptLogActivity f5301;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f5302;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ AtomicLong f5303;

    public /* synthetic */ f03(UserScriptLogActivity userScriptLogActivity, AtomicLong atomicLong, TextView textView, int i2) {
        this.f5302 = i2;
        this.f5301 = userScriptLogActivity;
        this.f5303 = atomicLong;
        this.f5300 = textView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        if (r6 > 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0013, code lost:
    
        if (r6 > 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0026, code lost:
    
        r5 = r5.getString(com.turbr00t.idm.R.string.select_time);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        r5 = android.text.format.DateFormat.format("yyyy-MM-dd HH:mm", r6);
     */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5225(long j) {
        CharSequence format;
        int i2 = this.f5302;
        TextView textView = this.f5300;
        AtomicLong atomicLong = this.f5303;
        UserScriptLogActivity userScriptLogActivity = this.f5301;
        if (i2 != 0) {
            int i3 = UserScriptLogActivity.f18282;
            atomicLong.set(j);
        } else {
            int i4 = UserScriptLogActivity.f18282;
            atomicLong.set(j);
        }
        textView.setText(format);
    }
}

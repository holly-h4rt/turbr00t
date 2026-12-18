package i;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class r23 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ String f12680;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ Uri f12681;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ lx0 f12682;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f12683;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Context f12684;

    public /* synthetic */ r23(lx0 lx0Var, Context context, Uri uri, String str, int i2) {
        this.f12683 = i2;
        this.f12682 = lx0Var;
        this.f12684 = context;
        this.f12681 = uri;
        this.f12680 = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a1, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x013d, code lost:
    
        r1.setDataAndType(r3, "*\/*");
        r4.startActivity(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0143, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0137, code lost:
    
        r18.m8758(r18, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0135, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) != false) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0110  */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8758(r23 r23Var, String str) {
        Intent intent;
        Intent intent2;
        String str2;
        Intent intent3;
        StringBuilder sb;
        Intent intent4;
        String str3;
        int i2 = this.f12683;
        String str4 = this.f12680;
        Uri uri = this.f12681;
        Context context = this.f12684;
        lx0 lx0Var = this.f12682;
        if (i2 != 0) {
            if (lx0Var.m7023()) {
                Uri m7010 = lx0Var.m7010();
                if (m7010 == null) {
                    m7010 = uri;
                }
                intent4 = d43.m4529(context, m7010);
            } else {
                intent4 = null;
            }
            try {
                if (intent4 == null) {
                    intent4 = new Intent("android.intent.action.VIEW");
                    if (d43.m4749(str4)) {
                        intent4.setDataAndType(uri, "*/*");
                    } else if (!str4.equals("application/vnd.android.package-archive") || !d43.m4663(str)) {
                        intent4.setDataAndType(uri, str4);
                    } else {
                        if (d43.m4358(context)) {
                            intent4.setAction("android.intent.action.INSTALL_PACKAGE");
                            intent4.setDataAndType(uri, str4);
                            intent2 = intent4;
                            str3 = null;
                            if (!TextUtils.isEmpty(str3)) {
                                if (str3.contains("`~>")) {
                                    String[] split = str3.split("\\Q`~>\\E");
                                    intent2.setComponent(new ComponentName(split[0], split[1]));
                                } else {
                                    intent2.setPackage(str3);
                                }
                            }
                            intent2.addFlags(268435459);
                            context.startActivity(intent2);
                            return;
                        }
                        intent3 = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
                        sb = new StringBuilder("package:");
                    }
                }
                context.startActivity(intent2);
                return;
            } catch (Exception unused) {
            }
            intent2 = intent4;
            str3 = str;
            if (!TextUtils.isEmpty(str3)) {
            }
            intent2.addFlags(268435459);
        } else {
            if (lx0Var.m7023()) {
                Uri m70102 = lx0Var.m7010();
                if (m70102 == null) {
                    m70102 = uri;
                }
                intent = d43.m4529(context, m70102);
            } else {
                intent = null;
            }
            try {
                if (intent == null) {
                    intent = new Intent("android.intent.action.VIEW");
                    if (d43.m4749(str4)) {
                        intent.setDataAndType(uri, "*/*");
                    } else if (!str4.equals("application/vnd.android.package-archive") || !d43.m4663(str)) {
                        intent.setDataAndType(uri, str4);
                    } else {
                        if (d43.m4358(context)) {
                            intent.setAction("android.intent.action.INSTALL_PACKAGE");
                            intent.setDataAndType(uri, str4);
                            intent2 = intent;
                            str2 = null;
                            if (!TextUtils.isEmpty(str2)) {
                                if (str2.contains("`~>")) {
                                    String[] split2 = str2.split("\\Q`~>\\E");
                                    intent2.setComponent(new ComponentName(split2[0], split2[1]));
                                } else {
                                    intent2.setPackage(str2);
                                }
                            }
                            intent2.addFlags(268435459);
                            context.startActivity(intent2);
                            return;
                        }
                        intent3 = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
                        sb = new StringBuilder("package:");
                    }
                }
                context.startActivity(intent2);
                return;
            } catch (Exception unused2) {
            }
            intent2 = intent;
            str2 = str;
            if (!TextUtils.isEmpty(str2)) {
            }
            intent2.addFlags(268435459);
        }
        sb.append(context.getPackageName());
        intent3.setData(Uri.parse(sb.toString()));
        context.startActivity(intent3);
    }
}

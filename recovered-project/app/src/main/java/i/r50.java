package i;

import android.app.Activity;
import android.text.TextUtils;
import android.webkit.WebView;
import android.widget.ImageView;
import com.aspsine.multithreaddownload.StringPair;
import com.rengwuxian.materialedittext.ETextView;
import java.util.HashMap;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class r50 implements n9 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ Object f12748;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ Object f12749;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ Object f12750;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f12751;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f12752;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f12753;

    public /* synthetic */ r50(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2) {
        this.f12752 = i2;
        this.f12751 = obj;
        this.f12753 = obj2;
        this.f12750 = obj3;
        this.f12748 = obj4;
        this.f12749 = obj5;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        HashMap hashMap;
        ImageView imageView;
        ETextView eTextView;
        ETextView eTextView2;
        StringPair stringPair;
        ox0 m4567;
        int i2;
        int i3 = this.f12752;
        Object obj2 = this.f12749;
        Object obj3 = this.f12748;
        Object obj4 = this.f12750;
        Object obj5 = this.f12753;
        Object obj6 = this.f12751;
        switch (i3) {
            case 0:
                hashMap = (HashMap) obj5;
                imageView = (ImageView) obj4;
                eTextView = (ETextView) obj3;
                eTextView2 = (ETextView) obj2;
                stringPair = (StringPair) obj;
                m4567 = d43.m4567((Activity) obj6);
                i2 = 4;
                break;
            case 1:
                hashMap = (HashMap) obj5;
                imageView = (ImageView) obj4;
                eTextView = (ETextView) obj3;
                eTextView2 = (ETextView) obj2;
                stringPair = (StringPair) obj;
                m4567 = d43.m4567((Activity) obj6);
                i2 = 96;
                break;
            case 2:
                hashMap = (HashMap) obj5;
                imageView = (ImageView) obj4;
                eTextView = (ETextView) obj3;
                eTextView2 = (ETextView) obj2;
                stringPair = (StringPair) obj;
                m4567 = d43.m4567((Activity) obj6);
                i2 = 99;
                break;
            case 3:
                hashMap = (HashMap) obj5;
                imageView = (ImageView) obj4;
                eTextView = (ETextView) obj3;
                eTextView2 = (ETextView) obj2;
                stringPair = (StringPair) obj;
                m4567 = d43.m4567((Activity) obj6);
                i2 = 98;
                break;
            case 4:
                hashMap = (HashMap) obj5;
                imageView = (ImageView) obj4;
                eTextView = (ETextView) obj3;
                eTextView2 = (ETextView) obj2;
                stringPair = (StringPair) obj;
                m4567 = d43.m4567((Activity) obj6);
                i2 = 3;
                break;
            case 5:
                hashMap = (HashMap) obj5;
                imageView = (ImageView) obj4;
                eTextView = (ETextView) obj3;
                eTextView2 = (ETextView) obj2;
                stringPair = (StringPair) obj;
                m4567 = d43.m4567((Activity) obj6);
                i2 = 97;
                break;
            case 6:
                hashMap = (HashMap) obj5;
                imageView = (ImageView) obj4;
                eTextView = (ETextView) obj3;
                eTextView2 = (ETextView) obj2;
                stringPair = (StringPair) obj;
                m4567 = d43.m4567((Activity) obj6);
                i2 = 5;
                break;
            default:
                String str = (String) obj6;
                WebView webView = (WebView) obj5;
                String str2 = (String) obj4;
                Set set = (Set) obj3;
                String str3 = (String) obj2;
                if (Boolean.TRUE.equals((Boolean) obj) && TextUtils.equals(str, webView.getUrl())) {
                    rz0.m8942(webView, str2, str3, set);
                    return;
                }
                return;
        }
        m4567.m7980(i2, stringPair);
        idm.internet.download.manager.a.m10852(hashMap, imageView, eTextView, eTextView2, i2);
    }
}

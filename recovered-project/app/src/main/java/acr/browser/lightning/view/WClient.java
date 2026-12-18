package acr.browser.lightning.view;

import android.webkit.WebView;
import i.vb1;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public interface WClient {
    void onAddResource(int i2, String str);

    void onDownloadStart(int i2, String str);

    void onLoadResource(WebView webView, int i2, String str, String str2, String str3, String str4, int i3, Map<String, String> map);

    void onPageLoadStart(WebView webView, String str, int i2, boolean z);

    void onPotentialM3u8AesKey(int i2, String str, String str2, String str3, String str4);

    void onResourcesNotFetched(int i2, Set<String> set, boolean z);

    void onResponse(int i2, String str, int i3, String str2, String str3, String str4, String str5, String str6, String str7, long j, boolean z, String str8, String str9, List<vb1> list, String str10, boolean z2, String str11, int i4, int i5, int i6, String str12, boolean z3, String str13, String str14);

    default void onResponse(int i2, String str, int i3, String str2, String str3, String str4, String str5, String str6, String str7, long j, boolean z, String str8, String str9, List<vb1> list, String str10, boolean z2, String str11, int i4, int i5, int i6, String str12, boolean z3, String str13, String str14, boolean z4) {
        onResponse(i2, str, i3, str2, str3, str4, str5, str6, str7, j, z, str8, str9, list, str10, z2, str11, i4, i5, i6, str12, z3, str13, str14);
    }
}

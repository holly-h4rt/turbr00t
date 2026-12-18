package i;

import android.net.Uri;
import android.os.storage.StorageManager;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ir0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final List f7401;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f7402;

    public /* synthetic */ ir0(String str, List list) {
        this.f7402 = str;
        this.f7401 = list;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static ir0 m6141(String str, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            if (!str.equals(str2)) {
                if (!str.startsWith(str2 + "/")) {
                    continue;
                }
            }
            List m6142 = m6142((List) entry.getValue());
            if (!m6142.isEmpty() || ((List) entry.getValue()).isEmpty()) {
                return new ir0(str2, m6142);
            }
        }
        return null;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static List m6142(List list) {
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < list.size(); i2++) {
            List<String> pathSegments = ((Uri) list.get(i2)).getPathSegments();
            if (pathSegments.size() == 2 || (pathSegments.size() == 4 && pathSegments.get(1).equals(pathSegments.get(3)))) {
                if (arrayList != null) {
                    arrayList.add((Uri) list.get(i2));
                }
            } else if (arrayList == null) {
                arrayList = new ArrayList(list.subList(0, i2));
            }
        }
        return arrayList != null ? arrayList : list;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static ir0 m6143(String str) {
        Map map;
        fd1 m4641;
        try {
            m4641 = d43.m4641(d43.f4112, false);
        } catch (Throwable unused) {
        }
        if (m4641 != null) {
            map = (Map) m4641.f5531;
            return m6141(str, map);
        }
        map = Collections.EMPTY_MAP;
        return m6141(str, map);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean m6144(String str) {
        String str2 = this.f7402;
        if (!str.equals(str2)) {
            if (!str.startsWith(str2 + "/")) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public Uri m6145(String str, boolean z) {
        Uri m6149 = m6149(null, str);
        return m6149 == null ? m6146(str, z) : m6149;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public Uri m6146(String str, boolean z) {
        if (!m6144(str)) {
            return null;
        }
        List list = this.f7401;
        Uri uri = list.isEmpty() ? null : (Uri) list.get(0);
        Uri m6933 = z ? lx0.m6933(uri, str) : null;
        String str2 = str;
        while (m6933 == null && !str2.equals(this.f7402)) {
            str2 = lx0.m6988(str2);
            if (str2 == null) {
                return null;
            }
            if (z) {
                m6933 = lx0.m6933(uri, str2);
            }
        }
        boolean z2 = m6933 != null;
        if (m6933 == null) {
            if (uri == null) {
                return null;
            }
            m6933 = DocumentsContract.buildDocumentUriUsingTree(uri, lx0.m6952(uri));
        }
        try {
            int length = str2.length() + 1;
            while (length <= str.length()) {
                int indexOf = str.indexOf(47, length);
                if (indexOf < 0) {
                    indexOf = str.length();
                }
                String substring = str.substring(0, indexOf);
                m6933 = lx0.m6934(m6933, str.substring(length, indexOf), substring);
                if (m6933 == null) {
                    return null;
                }
                f80 m6977 = lx0.m6977(d43.f4112, m6933);
                if (m6977 != null) {
                    d43.f4104.put(substring, m6977);
                }
                length = indexOf + 1;
            }
            return m6933;
        } catch (IOException e) {
            if (!z2 || uri == null) {
                throw e;
            }
            d43.f4104.remove(str2);
            return m6146(str, false);
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean m6147() {
        List list = this.f7401;
        return !list.isEmpty() && lx0.m6968((Uri) list.get(0));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public Uri m6148(String str) {
        List list = this.f7401;
        if (list.isEmpty()) {
            return null;
        }
        return lx0.m6933((Uri) list.get(0), str);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public Uri m6149(StorageManager storageManager, String str) {
        String substring;
        String m6931;
        String str2 = this.f7402;
        String m6978 = lx0.m6978(str2);
        String m6972 = lx0.m6972(str);
        if (m6972.length() > 1) {
            m6972 = d43.m4519(m6972, "/");
        }
        if (m6972.equals(m6978)) {
            substring = "";
        } else if ("/".equals(m6978) && m6972.startsWith("/")) {
            substring = d43.m4251(m6972, "/");
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(m6978);
            sb.append("/");
            substring = m6972.startsWith(sb.toString()) ? m6972.substring(m6978.length() + 1) : null;
        }
        if (substring == null) {
            return null;
        }
        for (Uri uri : this.f7401) {
            String m6952 = lx0.m6952(uri);
            if ("com.android.externalstorage.documents".equals(uri.getAuthority()) || (m6952.indexOf(58) > 0 && m6952.indexOf(R.styleable.AppCompatTheme_windowMinWidthMajor) < 0 && !m6952.startsWith("raw:") && !m6952.startsWith("/"))) {
                m6931 = m6952.indexOf(58) > 0 ? lx0.m6931(m6952, substring) : null;
            } else {
                if (storageManager == null) {
                    storageManager = (StorageManager) d43.f4112.getSystemService("storage");
                }
                m6931 = lx0.m6939(storageManager, lx0.m6952(uri), str2.replace('\\', '/'), substring, 0);
            }
            if (!TextUtils.isEmpty(m6931)) {
                return DocumentsContract.buildDocumentUriUsingTree(uri, m6931);
            }
        }
        return null;
    }
}

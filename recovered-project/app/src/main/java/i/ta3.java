package i;

import android.text.TextUtils;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ta3 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean f13907;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final HashMap f13906 = new HashMap();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final HashMap f13908 = new HashMap();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final HashMap f13905 = new HashMap();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final HashMap f13903 = new HashMap();

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final HashMap f13904 = new HashMap();

    public ta3(boolean z) {
        this.f13907 = z;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final synchronized void m9291(WebsiteSettingsInfo websiteSettingsInfo) {
        if (websiteSettingsInfo != null) {
            try {
                this.f13906.remove(Long.valueOf(websiteSettingsInfo.getId()));
                Iterator it = this.f13908.entrySet().iterator();
                while (it.hasNext()) {
                    if (((Long) ((Map.Entry) it.next()).getValue()).longValue() == websiteSettingsInfo.getId()) {
                        it.remove();
                    }
                }
                Iterator it2 = this.f13905.entrySet().iterator();
                while (it2.hasNext()) {
                    if (((Long) ((Map.Entry) it2.next()).getValue()).longValue() == websiteSettingsInfo.getId()) {
                        it2.remove();
                    }
                }
                Iterator it3 = this.f13903.entrySet().iterator();
                while (it3.hasNext()) {
                    if (((Long) ((Map.Entry) it3.next()).getValue()).longValue() == websiteSettingsInfo.getId()) {
                        it3.remove();
                    }
                }
                Iterator it4 = this.f13904.entrySet().iterator();
                while (it4.hasNext()) {
                    if (((Long) ((Map.Entry) it4.next()).getValue()).longValue() == websiteSettingsInfo.getId()) {
                        it4.remove();
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final synchronized void m9292(WebsiteSettingsInfo websiteSettingsInfo) {
        int hashCode;
        HashMap hashMap;
        if (websiteSettingsInfo != null) {
            if (this.f13906.containsKey(Long.valueOf(websiteSettingsInfo.getId()))) {
                m9291(websiteSettingsInfo);
            }
            if (!TextUtils.isEmpty(websiteSettingsInfo.getDomain())) {
                if (this.f13907 && websiteSettingsInfo.getDomain().endsWith(".*")) {
                    hashCode = websiteSettingsInfo.getDomain().substring(0, websiteSettingsInfo.getDomain().length() - 2).hashCode();
                    this.f13903.put(Integer.valueOf(hashCode), Long.valueOf(websiteSettingsInfo.getId()));
                    if (websiteSettingsInfo.isUseForSubDomain()) {
                        hashMap = this.f13904;
                        hashMap.put(Integer.valueOf(hashCode), Long.valueOf(websiteSettingsInfo.getId()));
                    }
                    this.f13906.put(Long.valueOf(websiteSettingsInfo.getId()), websiteSettingsInfo);
                } else {
                    hashCode = websiteSettingsInfo.getDomain().hashCode();
                    this.f13908.put(Integer.valueOf(hashCode), Long.valueOf(websiteSettingsInfo.getId()));
                    if (websiteSettingsInfo.isUseForSubDomain()) {
                        hashMap = this.f13905;
                        hashMap.put(Integer.valueOf(hashCode), Long.valueOf(websiteSettingsInfo.getId()));
                    }
                    this.f13906.put(Long.valueOf(websiteSettingsInfo.getId()), websiteSettingsInfo);
                }
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final synchronized WebsiteSettingsInfo m9293(String str, boolean z) {
        Long l;
        Object obj;
        Long l2 = (Long) this.f13908.get(Integer.valueOf(str.hashCode()));
        if (l2 == null) {
            if (z && this.f13905.size() > 0) {
                int indexOf = str.indexOf(46);
                String str2 = str;
                while (true) {
                    if (indexOf == -1) {
                        break;
                    }
                    str2 = str2.substring(indexOf + 1);
                    if (d43.m4343(str2)) {
                        l = (Long) this.f13905.get(Integer.valueOf(str2.hashCode()));
                        if (l != null) {
                            break;
                        }
                        indexOf = str2.indexOf(46);
                    } else if (this.f13907) {
                        if (this.f13903.size() <= 0) {
                            if (this.f13904.size() > 0) {
                            }
                        }
                    }
                }
            }
            if (this.f13907) {
                String m4221 = d43.m4221(str);
                l = (Long) this.f13903.get(Integer.valueOf(m4221.hashCode()));
                if (l == null) {
                    if (z && this.f13904.size() > 0) {
                        int indexOf2 = m4221.indexOf(46);
                        while (indexOf2 != -1) {
                            m4221 = m4221.substring(indexOf2 + 1);
                            Long l3 = (Long) this.f13904.get(Integer.valueOf(m4221.hashCode()));
                            if (l3 != null) {
                                obj = this.f13906.get(l3);
                            } else {
                                indexOf2 = m4221.indexOf(46);
                            }
                        }
                    }
                }
                obj = this.f13906.get(l);
            }
            return null;
        }
        obj = this.f13906.get(l2);
        return (WebsiteSettingsInfo) obj;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final synchronized void m9294() {
        this.f13906.clear();
        this.f13908.clear();
        this.f13905.clear();
        this.f13903.clear();
        this.f13904.clear();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final synchronized void m9295(Collection collection) {
        m9294();
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                m9292((WebsiteSettingsInfo) it.next());
            }
        }
    }
}

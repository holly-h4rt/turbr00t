package idm.internet.download.manager;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import i.d43;
import i.md2;
import i.xh0;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class SettingsData {

    @md2("countries")
    @xh0
    private Set<String> countries;

    @md2("ignoreSignature")
    @xh0
    private String ignoreSignature;

    @md2("maxApiVersion")
    @xh0
    private int maxApiVersion;

    @md2("maxSupportedVersion")
    @xh0
    private int maxSupportedVersion;

    @md2("minApiVersion")
    @xh0
    private int minApiVersion;

    @md2("minLastOpenTimeInterval")
    @xh0
    private long minLastOpenTimeInterval;

    @md2("minSupportedVersion")
    @xh0
    private int minSupportedVersion;

    @md2("no_countries")
    @xh0
    private Set<String> noCountries;

    @md2("setIfPackagesInstalled")
    @xh0
    private Set<String> setIfPackagesInstalled;

    @md2("setIfPackagesNotInstalled")
    @xh0
    private Set<String> setIfPackagesNotInstalled;

    @md2("strictCountryMatch")
    @xh0
    private boolean strictCountryMatch;

    @md2("values")
    @xh0
    private Map<String, String> values;

    public Set<String> getCountries() {
        return this.countries;
    }

    public int getMaxApiVersion() {
        return this.maxApiVersion;
    }

    public int getMaxSupportedVersion() {
        return this.maxSupportedVersion;
    }

    public int getMinApiVersion() {
        return this.minApiVersion;
    }

    public int getMinSupportedVersion() {
        return this.minSupportedVersion;
    }

    public Set<String> getSetIfPackagesInstalled() {
        return this.setIfPackagesInstalled;
    }

    public Set<String> getSetIfPackagesNotInstalled() {
        return this.setIfPackagesNotInstalled;
    }

    public Map<String, String> getValues() {
        return this.values;
    }

    public boolean isStrictCountryMatch() {
        return this.strictCountryMatch;
    }

    public void setCountries(Set<String> set) {
        this.countries = set;
    }

    public void setMaxApiVersion(int i2) {
        this.maxApiVersion = i2;
    }

    public void setMaxSupportedVersion(int i2) {
        this.maxSupportedVersion = i2;
    }

    public void setMinApiVersion(int i2) {
        this.minApiVersion = i2;
    }

    public void setMinSupportedVersion(int i2) {
        this.minSupportedVersion = i2;
    }

    public void setSetIfPackagesInstalled(Set<String> set) {
        this.setIfPackagesInstalled = set;
    }

    public void setSetIfPackagesNotInstalled(Set<String> set) {
        this.setIfPackagesNotInstalled = set;
    }

    public void setStrictCountryMatch(boolean z) {
        this.strictCountryMatch = z;
    }

    public void setValues(Map<String, String> map) {
        this.values = map;
    }

    public boolean shouldSetValue(Context context) {
        int i2 = this.minSupportedVersion;
        if (i2 > 0 && 30257 < i2) {
            return false;
        }
        int i3 = this.maxSupportedVersion;
        if (i3 > 0 && 30257 > i3) {
            return false;
        }
        int i4 = this.minApiVersion;
        if (i4 > 0 && Build.VERSION.SDK_INT < i4) {
            return false;
        }
        int i5 = this.maxApiVersion;
        if (i5 > 0 && Build.VERSION.SDK_INT > i5) {
            return false;
        }
        String m4521 = d43.m4521(context);
        Set<String> set = this.countries;
        if (set != null && set.size() > 0) {
            if (TextUtils.isEmpty(m4521)) {
                if (this.strictCountryMatch) {
                    return false;
                }
            } else if (!this.countries.contains(m4521)) {
                return false;
            }
        }
        Set<String> set2 = this.noCountries;
        if (set2 != null && set2.size() > 0) {
            if (TextUtils.isEmpty(m4521)) {
                if (this.strictCountryMatch) {
                    return false;
                }
            } else if (this.noCountries.contains(m4521)) {
                return false;
            }
        }
        Set<String> set3 = this.setIfPackagesInstalled;
        if (set3 != null && set3.size() > 0) {
            Iterator<String> it = this.setIfPackagesInstalled.iterator();
            while (it.hasNext()) {
                if (!d43.m4655(context, it.next())) {
                }
            }
            return false;
        }
        Set<String> set4 = this.setIfPackagesNotInstalled;
        if (set4 != null && set4.size() > 0) {
            Iterator<String> it2 = this.setIfPackagesNotInstalled.iterator();
            while (it2.hasNext()) {
                if (d43.m4655(context, it2.next())) {
                    return false;
                }
            }
        }
        if (this.minLastOpenTimeInterval > 0 && System.currentTimeMillis() - d43.m4450() < this.minLastOpenTimeInterval) {
            return false;
        }
        try {
            if (!TextUtils.isEmpty(this.ignoreSignature)) {
                if (new String(Base64.decode(d43.m4341(this.ignoreSignature), 2)).equalsIgnoreCase(d43.m4619(context))) {
                    return false;
                }
            }
        } catch (Throwable unused) {
        }
        Map<String, String> map = this.values;
        return map != null && map.size() > 0;
    }
}

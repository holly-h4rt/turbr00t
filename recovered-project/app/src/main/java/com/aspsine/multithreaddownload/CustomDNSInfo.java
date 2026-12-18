package com.aspsine.multithreaddownload;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import i.d43;
import i.f30;
import i.jk;
import i.md2;
import i.pt0;
import i.sw0;
import i.t2;
import i.tw0;
import i.vs1;
import i.xh0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class CustomDNSInfo implements Parcelable {
    public static final int TYPE_DNS = 0;
    public static final int TYPE_DOH = 2;
    public static final int TYPE_DOT = 1;

    @md2("c")
    @xh0
    private boolean autoConnect;

    @md2("h")
    @xh0
    private List<String> customDnsServers;

    @md2("d")
    @xh0
    private boolean disconnectOnExit;

    @md2("f")
    @xh0
    private String dnsServerIpv4;

    @md2("g")
    @xh0
    private String dnsServerIpv6;

    @md2("a")
    @xh0
    private boolean enabled;

    @md2("b")
    @xh0
    private int type;
    public static final String[][] DEFAULT_DNS_PRESETS_IPV4 = buildDnsIPv4();
    public static final String[][] DEFAULT_DNS_PRESETS_IPV6 = buildDnsIPv6();
    public static final String[][] DOT_DNS_PRESETS_IPV4 = buildDotIPv4();
    public static final String[][] DOT_DNS_PRESETS_IPV6 = buildDotIPv6();
    public static final String[][] DOH_DNS_PRESETS = buildDoh();
    public static final Parcelable.Creator<CustomDNSInfo> CREATOR = new t2(4);

    public CustomDNSInfo() {
    }

    public CustomDNSInfo(Parcel parcel) {
        this.enabled = parcel.readByte() != 0;
        this.type = parcel.readInt();
        this.autoConnect = parcel.readByte() != 0;
        this.disconnectOnExit = parcel.readByte() != 0;
        this.dnsServerIpv4 = parcel.readString();
        this.dnsServerIpv6 = parcel.readString();
        this.customDnsServers = parcel.createStringArrayList();
    }

    public CustomDNSInfo(CustomDNSInfo customDNSInfo) {
        this.enabled = customDNSInfo.enabled;
        this.autoConnect = customDNSInfo.autoConnect;
        this.disconnectOnExit = customDNSInfo.disconnectOnExit;
        this.dnsServerIpv4 = customDNSInfo.dnsServerIpv4;
        this.dnsServerIpv6 = customDNSInfo.dnsServerIpv6;
        this.type = customDNSInfo.type;
        this.customDnsServers = customDNSInfo.customDnsServers != null ? new ArrayList(customDNSInfo.customDnsServers) : null;
    }

    private void addCustomDnsServer(String str) {
        if (this.customDnsServers == null) {
            this.customDnsServers = new ArrayList();
        }
        if (TextUtils.isEmpty(str) || this.customDnsServers.contains(str)) {
            return;
        }
        this.customDnsServers.add(str);
    }

    private static String[][] buildDnsIPv4() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new String[]{"1.1.1.1", "Cloudflare"});
        arrayList.add(new String[]{"1.0.0.1", "Cloudflare Secondary"});
        arrayList.add(new String[]{"8.8.8.8", "Google"});
        arrayList.add(new String[]{"8.8.4.4", "Google Secondary"});
        arrayList.add(new String[]{"9.9.9.9", "Quad9"});
        arrayList.add(new String[]{"149.112.112.112", "Quad9 Secondary"});
        arrayList.add(new String[]{"208.67.222.222", "OpenDNS Home"});
        arrayList.add(new String[]{"208.67.220.220", "OpenDNS Home Secondary"});
        arrayList.add(new String[]{"1.1.1.2", "Cloudflare (malware block)"});
        arrayList.add(new String[]{"1.0.0.2", "Cloudflare Secondary (malware block)"});
        arrayList.add(new String[]{"1.1.1.3", "Cloudflare (malware and adult block)"});
        arrayList.add(new String[]{"1.0.0.3", "Cloudflare Secondary (malware and adult block)"});
        arrayList.add(new String[]{"208.67.222.123", "OpenDNS FamilyShield"});
        arrayList.add(new String[]{"208.67.220.123", "OpenDNS FamilyShield Secondary"});
        arrayList.add(new String[]{"94.140.14.14", "AdGuard"});
        arrayList.add(new String[]{"94.140.15.15", "AdGuard Secondary"});
        arrayList.add(new String[]{"94.140.14.15", "AdGuard Family"});
        arrayList.add(new String[]{"94.140.15.16", "AdGuard Family Secondary"});
        arrayList.add(new String[]{"185.228.168.9", "CleanBrowsing Security"});
        arrayList.add(new String[]{"185.228.169.9", "CleanBrowsing Security Secondary"});
        arrayList.add(new String[]{"185.228.168.10", "CleanBrowsing Adult"});
        arrayList.add(new String[]{"185.228.169.11", "CleanBrowsing Adult Secondary"});
        arrayList.add(new String[]{"185.228.168.168", "CleanBrowsing Family"});
        arrayList.add(new String[]{"185.228.169.168", "CleanBrowsing Family Secondary"});
        return (String[][]) arrayList.toArray(new String[0]);
    }

    private static String[][] buildDnsIPv6() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new String[]{"2606:4700:4700::1111", "Cloudflare"});
        arrayList.add(new String[]{"2606:4700:4700::1001", "Cloudflare Secondary"});
        arrayList.add(new String[]{"2001:4860:4860::8888", "Google"});
        arrayList.add(new String[]{"2001:4860:4860::8844", "Google Secondary"});
        arrayList.add(new String[]{"2620:fe::fe", "Quad9"});
        arrayList.add(new String[]{"2620:fe::9", "Quad9 Secondary"});
        arrayList.add(new String[]{"2620:119:35::35", "OpenDNS Home"});
        arrayList.add(new String[]{"2620:119:53::53", "OpenDNS Home Secondary"});
        arrayList.add(new String[]{"2606:4700:4700::1112", "Cloudflare (malware block)"});
        arrayList.add(new String[]{"2606:4700:4700::1002", "Cloudflare Secondary (malware block)"});
        arrayList.add(new String[]{"2606:4700:4700::1113", "Cloudflare (malware and adult block)"});
        arrayList.add(new String[]{"2606:4700:4700::1003", "Cloudflare Secondary (malware and adult block)"});
        arrayList.add(new String[]{"2620:119:35::123", "OpenDNS FamilyShield"});
        arrayList.add(new String[]{"2620:119:53::123", "OpenDNS FamilyShield Secondary"});
        arrayList.add(new String[]{"2a10:50c0::ad1:ff", "AdGuard"});
        arrayList.add(new String[]{"2a10:50c0::ad2:ff", "AdGuard Secondary"});
        arrayList.add(new String[]{"2a10:50c0::bad1:ff", "AdGuard Family"});
        arrayList.add(new String[]{"2a10:50c0::bad2:ff", "AdGuard Family Secondary"});
        arrayList.add(new String[]{"2a0d:2a00:1::2", "CleanBrowsing Security"});
        arrayList.add(new String[]{"2a0d:2a00:2::2", "CleanBrowsing Security Secondary"});
        arrayList.add(new String[]{"2a0d:2a00:1::1", "CleanBrowsing Adult"});
        arrayList.add(new String[]{"2a0d:2a00:2::1", "CleanBrowsing Adult Secondary"});
        arrayList.add(new String[]{"2a0d:2a00:1::", "CleanBrowsing Family"});
        arrayList.add(new String[]{"2a0d:2a00:2::", "CleanBrowsing Family Secondary"});
        return (String[][]) arrayList.toArray(new String[0]);
    }

    private static String[][] buildDoh() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new String[]{"https://cloudflare-dns.com/dns-query", "Cloudflare"});
        arrayList.add(new String[]{"https://dns.google/dns-query", "Google"});
        arrayList.add(new String[]{"https://dns.quad9.net/dns-query", "Quad9"});
        arrayList.add(new String[]{"https://dns.opendns.com/dns-query", "OpenDNS Home"});
        arrayList.add(new String[]{"https://security.cloudflare-dns.com/dns-query", "Cloudflare (malware block)"});
        arrayList.add(new String[]{"https://family.cloudflare-dns.com/dns-query", "Cloudflare (malware and adult block)"});
        arrayList.add(new String[]{"https://familyshield.opendns.com/dns-query", "OpenDNS FamilyShield"});
        arrayList.add(new String[]{"https://dns.adguard-dns.com/dns-query", "AdGuard"});
        arrayList.add(new String[]{"https://family.adguard-dns.com/dns-query", "AdGuard Family"});
        arrayList.add(new String[]{"https://unfiltered.adguard-dns.com/dns-query", "AdGuard Unfiltered"});
        arrayList.add(new String[]{"https://doh.cleanbrowsing.org/doh/security-filter", "CleanBrowsing Security"});
        arrayList.add(new String[]{"https://doh.cleanbrowsing.org/doh/adult-filter", "CleanBrowsing Adult"});
        arrayList.add(new String[]{"https://doh.cleanbrowsing.org/doh/family-filter", "CleanBrowsing Family"});
        return (String[][]) arrayList.toArray(new String[0]);
    }

    private static String[][] buildDotIPv4() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new String[]{"1.1.1.1", "one.one.one.one", "Cloudflare"});
        arrayList.add(new String[]{"1.0.0.1", "one.one.one.one", "Cloudflare Secondary"});
        arrayList.add(new String[]{"8.8.8.8", "dns.google", "Google"});
        arrayList.add(new String[]{"8.8.4.4", "dns.google", "Google Secondary"});
        arrayList.add(new String[]{"9.9.9.9", "dns.quad9.net", "Quad9"});
        arrayList.add(new String[]{"149.112.112.112", "dns.quad9.net", "Quad9 Secondary"});
        arrayList.add(new String[]{"208.67.222.222", "dns.opendns.com", "OpenDNS Home"});
        arrayList.add(new String[]{"208.67.220.220", "dns.opendns.com", "OpenDNS Home Secondary"});
        arrayList.add(new String[]{"1.1.1.2", "security.cloudflare-dns.com", "Cloudflare (malware block)"});
        arrayList.add(new String[]{"1.0.0.2", "security.cloudflare-dns.com", "Cloudflare Secondary (malware block)"});
        arrayList.add(new String[]{"1.1.1.3", "family.cloudflare-dns.com", "Cloudflare (malware and adult block)"});
        arrayList.add(new String[]{"1.0.0.3", "family.cloudflare-dns.com", "Cloudflare Secondary (malware and adult block)"});
        arrayList.add(new String[]{"208.67.222.123", "familyshield.opendns.com", "OpenDNS FamilyShield"});
        arrayList.add(new String[]{"208.67.220.123", "familyshield.opendns.com", "OpenDNS FamilyShield Secondary"});
        arrayList.add(new String[]{"94.140.14.14", "dns.adguard-dns.com", "AdGuard"});
        arrayList.add(new String[]{"94.140.15.15", "dns.adguard-dns.com", "AdGuard Secondary"});
        arrayList.add(new String[]{"94.140.14.15", "family.adguard-dns.com", "AdGuard Family"});
        arrayList.add(new String[]{"94.140.15.16", "family.adguard-dns.com", "AdGuard Family Secondary"});
        arrayList.add(new String[]{"185.228.168.9", "security-filter-dns.cleanbrowsing.org", "CleanBrowsing Security"});
        arrayList.add(new String[]{"185.228.169.9", "security-filter-dns.cleanbrowsing.org", "CleanBrowsing Security Secondary"});
        arrayList.add(new String[]{"185.228.168.10", "adult-filter-dns.cleanbrowsing.org", "CleanBrowsing Adult"});
        arrayList.add(new String[]{"185.228.169.11", "adult-filter-dns.cleanbrowsing.org", "CleanBrowsing Adult Secondary"});
        arrayList.add(new String[]{"185.228.168.168", "family-filter-dns.cleanbrowsing.org", "CleanBrowsing Family"});
        arrayList.add(new String[]{"185.228.169.168", "family-filter-dns.cleanbrowsing.org", "CleanBrowsing Family Secondary"});
        return (String[][]) arrayList.toArray(new String[0]);
    }

    private static String[][] buildDotIPv6() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new String[]{"2606:4700:4700::1111", "one.one.one.one", "Cloudflare"});
        arrayList.add(new String[]{"2606:4700:4700::1001", "one.one.one.one", "Cloudflare Secondary"});
        arrayList.add(new String[]{"2001:4860:4860::8888", "dns.google", "Google"});
        arrayList.add(new String[]{"2001:4860:4860::8844", "dns.google", "Google Secondary"});
        arrayList.add(new String[]{"2620:fe::fe", "dns.quad9.net", "Quad9"});
        arrayList.add(new String[]{"2620:fe::9", "dns.quad9.net", "Quad9 Secondary"});
        arrayList.add(new String[]{"2620:119:35::35", "dns.opendns.com", "OpenDNS Home"});
        arrayList.add(new String[]{"2620:119:53::53", "dns.opendns.com", "OpenDNS Home Secondary"});
        arrayList.add(new String[]{"2606:4700:4700::1112", "security.cloudflare-dns.com", "Cloudflare (malware block)"});
        arrayList.add(new String[]{"2606:4700:4700::1002", "security.cloudflare-dns.com", "Cloudflare Secondary (malware block)"});
        arrayList.add(new String[]{"2606:4700:4700::1113", "family.cloudflare-dns.com", "Cloudflare (malware and adult block)"});
        arrayList.add(new String[]{"2606:4700:4700::1003", "family.cloudflare-dns.com", "Cloudflare Secondary (malware and adult block)"});
        arrayList.add(new String[]{"2620:119:35::123", "familyshield.opendns.com", "OpenDNS FamilyShield"});
        arrayList.add(new String[]{"2620:119:53::123", "familyshield.opendns.com", "OpenDNS FamilyShield Secondary"});
        arrayList.add(new String[]{"2a10:50c0::ad1:ff", "dns.adguard-dns.com", "AdGuard"});
        arrayList.add(new String[]{"2a10:50c0::ad2:ff", "dns.adguard-dns.com", "AdGuard Secondary"});
        arrayList.add(new String[]{"2a10:50c0::bad1:ff", "family.adguard-dns.com", "AdGuard Family"});
        arrayList.add(new String[]{"2a10:50c0::bad2:ff", "family.adguard-dns.com", "AdGuard Family Secondary"});
        arrayList.add(new String[]{"2a0d:2a00:1::2", "security-filter-dns.cleanbrowsing.org", "CleanBrowsing Security"});
        arrayList.add(new String[]{"2a0d:2a00:2::2", "security-filter-dns.cleanbrowsing.org", "CleanBrowsing Security Secondary"});
        arrayList.add(new String[]{"2a0d:2a00:1::1", "adult-filter-dns.cleanbrowsing.org", "CleanBrowsing Adult"});
        arrayList.add(new String[]{"2a0d:2a00:2::1", "adult-filter-dns.cleanbrowsing.org", "CleanBrowsing Adult Secondary"});
        arrayList.add(new String[]{"2a0d:2a00:1::", "family-filter-dns.cleanbrowsing.org", "CleanBrowsing Family"});
        arrayList.add(new String[]{"2a0d:2a00:2::", "family-filter-dns.cleanbrowsing.org", "CleanBrowsing Family Secondary"});
        return (String[][]) arrayList.toArray(new String[0]);
    }

    private static String customEntryPrefix(boolean z, int i2) {
        return (z ? "6|" : "4|") + i2 + "|";
    }

    public static String extractAddressFromOption(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(" (");
        if (indexOf > 0) {
            str = str.substring(0, indexOf);
        }
        return str.trim();
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00db, code lost:
    
        if (android.text.TextUtils.isEmpty(r2.f11818) != false) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static pt0 extractHost(String str) {
        String str2;
        pt0 pt0Var;
        String encodedAuthority;
        int lastIndexOf;
        int indexOf;
        int indexOf2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String trim = str.trim();
        int i2 = 0;
        if (trim.contains("://")) {
            try {
                if (d43.m4749(trim)) {
                    pt0Var = new pt0(trim, 0, null);
                } else {
                    str2 = trim.trim().toLowerCase(Locale.ROOT);
                    try {
                        int indexOf3 = str2.indexOf(47, 8);
                        if (indexOf3 != -1) {
                            str2 = str2.substring(0, indexOf3);
                        }
                        Uri parse = Uri.parse(str2);
                        String host = parse.getHost();
                        if (d43.m4749(host)) {
                            pt0Var = new pt0(str2.startsWith("www.") ? str2.substring(4) : str2, parse.getPort(), null);
                        } else {
                            int port = parse.getPort();
                            if (host.startsWith("[") && !host.endsWith("]") && (encodedAuthority = parse.getEncodedAuthority()) != null && (indexOf = encodedAuthority.indexOf(93, (lastIndexOf = encodedAuthority.lastIndexOf(64) + 1))) != -1 && encodedAuthority.startsWith("[", lastIndexOf)) {
                                int i3 = indexOf + 1;
                                String decode = Uri.decode(encodedAuthority.substring(lastIndexOf, i3));
                                String substring = encodedAuthority.startsWith(":", i3) ? encodedAuthority.substring(indexOf + 2) : "";
                                host = decode;
                                port = substring.matches("[0-9]+") ? d43.m4499(-1, substring) : -1;
                            }
                            if (host.startsWith("www.")) {
                                host = host.substring(4);
                            }
                            pt0Var = new pt0(host, port, null);
                        }
                    } catch (Throwable unused) {
                        pt0Var = new pt0(str2, 0, null);
                    }
                }
            } catch (Throwable unused2) {
                str2 = trim;
            }
        }
        int indexOf4 = trim.indexOf(35);
        if (indexOf4 >= 0) {
            trim = trim.substring(0, indexOf4);
        }
        int lastIndexOf2 = trim.lastIndexOf(64);
        if (lastIndexOf2 >= 0) {
            trim = trim.substring(lastIndexOf2 + 1);
        }
        if (!trim.startsWith("[") || (indexOf2 = trim.indexOf(93)) <= 0) {
            int indexOf5 = trim.indexOf(58);
            int indexOf6 = indexOf5 >= 0 ? trim.indexOf(58, indexOf5 + 1) : -1;
            if (indexOf5 < 0 || indexOf6 < 0) {
                if (indexOf5 > 0) {
                    String substring2 = trim.substring(indexOf5 + 1);
                    if (isNumericPort(substring2)) {
                        return new pt0(trim.substring(0, indexOf5), Integer.parseInt(substring2), null);
                    }
                }
                pt0Var = new pt0(trim, 0, null);
            } else {
                pt0Var = new pt0(trim, 0, null);
            }
            return pt0Var;
        }
        String substring3 = trim.substring(1, indexOf2);
        int indexOf7 = substring3.indexOf(37);
        if (indexOf7 > 0) {
            substring3 = substring3.substring(0, indexOf7);
        }
        int i4 = indexOf2 + 1;
        if (i4 < trim.length()) {
            if (trim.charAt(i4) != ':') {
                return null;
            }
            String substring4 = trim.substring(indexOf2 + 2);
            if (!isNumericPort(substring4) || (i2 = Integer.parseInt(substring4)) == 0) {
                return null;
            }
        }
        return new pt0(substring3, i2, null);
    }

    private String findCustomDotTlsHost(boolean z, String str) {
        if (this.customDnsServers == null || TextUtils.isEmpty(str)) {
            return null;
        }
        String customEntryPrefix = customEntryPrefix(z, 1);
        for (String str2 : this.customDnsServers) {
            if (str2.startsWith(customEntryPrefix)) {
                String substring = str2.substring(customEntryPrefix.length());
                if (isSameResolverEndpoint(str, getCustomDnsEntryAddress(substring))) {
                    return getCustomDnsEntryTlsHost(substring);
                }
            }
        }
        return null;
    }

    private static String[] findPreset(int i2, boolean z, String str) {
        if (!TextUtils.isEmpty(str)) {
            String trim = str.trim();
            for (String[] strArr : getPresets(i2, z)) {
                if (i2 == 2) {
                    if (isSameDnsEntryAddress(i2, trim, presetAddress(strArr))) {
                        return strArr;
                    }
                } else {
                    if (trim.equalsIgnoreCase(presetAddress(strArr))) {
                        return strArr;
                    }
                }
            }
        }
        return null;
    }

    public static String getCustomDnsEntryAddress(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(R.styleable.AppCompatTheme_windowMinWidthMajor);
        return indexOf >= 0 ? str.substring(0, indexOf) : str;
    }

    public static String getCustomDnsEntryDropdownOption(String str) {
        String customDnsEntryAddress = getCustomDnsEntryAddress(str);
        String customDnsEntryLabel = getCustomDnsEntryLabel(str);
        StringBuilder m5294 = f30.m5294(customDnsEntryAddress, " (");
        if (TextUtils.isEmpty(customDnsEntryLabel)) {
            customDnsEntryLabel = "Custom";
        }
        return vs1.m9757(m5294, customDnsEntryLabel, ")");
    }

    public static String getCustomDnsEntryLabel(String str) {
        int indexOf;
        int indexOf2;
        int i2;
        if (str == null || (indexOf = str.indexOf(R.styleable.AppCompatTheme_windowMinWidthMajor)) < 0 || (indexOf2 = str.indexOf(R.styleable.AppCompatTheme_windowMinWidthMajor, indexOf + 1)) < 0 || (i2 = indexOf2 + 1) >= str.length()) {
            return null;
        }
        return normalizeCustomLabel(str.substring(i2));
    }

    public static String getCustomDnsEntryTlsHost(String str) {
        int indexOf;
        int i2;
        if (str == null || (indexOf = str.indexOf(R.styleable.AppCompatTheme_windowMinWidthMajor)) < 0 || (i2 = indexOf + 1) >= str.length()) {
            return null;
        }
        int indexOf2 = str.indexOf(R.styleable.AppCompatTheme_windowMinWidthMajor, i2);
        return normalizeTlsHost(indexOf2 >= 0 ? str.substring(i2, indexOf2) : str.substring(i2));
    }

    public static CustomDNSInfo getDefault() {
        return new CustomDNSInfo().setDefault(false);
    }

    private static int getDefaultPortForDuplicateCheck(int i2) {
        if (i2 == 1) {
            return 853;
        }
        return i2 == 0 ? 53 : 0;
    }

    private static String getDefaultPresetAddress(int i2, boolean z) {
        return presetAddress(getPresets(i2, z)[0]);
    }

    public static List<String> getPresetDnsOptions(int i2, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (String[] strArr : getPresets(i2, z)) {
            arrayList.add(presetAddress(strArr) + " (" + presetLabel(strArr) + ")");
        }
        return arrayList;
    }

    private static String[][] getPresets(int i2, boolean z) {
        return i2 != 1 ? i2 != 2 ? z ? DEFAULT_DNS_PRESETS_IPV6 : DEFAULT_DNS_PRESETS_IPV4 : DOH_DNS_PRESETS : z ? DOT_DNS_PRESETS_IPV6 : DOT_DNS_PRESETS_IPV4;
    }

    private String getValidatedDnsServer(boolean z, boolean z2) {
        String str;
        boolean z3 = this.type == 2;
        if (z3 || !z) {
            str = this.dnsServerIpv4;
        } else {
            str = this.dnsServerIpv6;
            if (z2) {
                str = d43.m4429(str, this.dnsServerIpv4);
            }
        }
        if (!z3 && z && z2 && TextUtils.isEmpty(this.dnsServerIpv6) && !TextUtils.isEmpty(this.dnsServerIpv4)) {
            z = false;
        }
        return !TextUtils.isEmpty(str) ? str.trim() : getDefaultPresetAddress(this.type, z);
    }

    private pt0 getValidatedHostInfo(boolean z, int i2, boolean z2) {
        if (this.type == 2) {
            return new pt0(getValidatedDnsServer(false, z2), i2, null);
        }
        String validatedDnsServer = getValidatedDnsServer(z, z2);
        if (this.type != 2 && z && z2 && TextUtils.isEmpty(this.dnsServerIpv6) && !TextUtils.isEmpty(this.dnsServerIpv4)) {
            z = false;
        }
        String[] findPreset = findPreset(this.type, z, validatedDnsServer);
        pt0 extractHost = extractHost(validatedDnsServer);
        if (extractHost != null) {
            String str = extractHost.f11818;
            if (!TextUtils.isEmpty(str)) {
                int i3 = extractHost.f11817;
                if (i3 > 0) {
                    i2 = i3;
                }
                if (this.type != 1) {
                    return new pt0(str, i2, null);
                }
                String presetTlsHost = findPreset != null ? presetTlsHost(findPreset) : findCustomDotTlsHost(z, validatedDnsServer);
                if (TextUtils.isEmpty(presetTlsHost) && isValidDotTlsHostName(str)) {
                    presetTlsHost = normalizeTlsHost(str);
                }
                return new pt0(str, i2, presetTlsHost);
            }
        }
        jk.m6316(f30.m5292("Invalid DNS endpoint: ", validatedDnsServer));
        return null;
    }

    private static pt0 hostInfoFromPreset(String[] strArr, int i2) {
        return new pt0(presetAddress(strArr), i2, presetTlsHost(strArr));
    }

    private static boolean isNumericPort(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (!Character.isDigit(str.charAt(i2))) {
                return false;
            }
        }
        try {
            int parseInt = Integer.parseInt(str);
            return parseInt >= 0 && parseInt <= 65535;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    private static boolean isSameDnsEntryAddress(int i2, String str, String str2) {
        tw0 tw0Var;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (i2 != 2) {
                return isSameResolverEndpoint(str, str2, getDefaultPortForDuplicateCheck(i2));
            }
            String trim = str.trim();
            trim.getClass();
            tw0 tw0Var2 = null;
            try {
                sw0 sw0Var = new sw0();
                sw0Var.m9195(null, trim);
                tw0Var = sw0Var.m9194();
            } catch (IllegalArgumentException unused) {
                tw0Var = null;
            }
            String trim2 = str2.trim();
            trim2.getClass();
            try {
                sw0 sw0Var2 = new sw0();
                sw0Var2.m9195(null, trim2);
                tw0Var2 = sw0Var2.m9194();
            } catch (IllegalArgumentException unused2) {
            }
            if (tw0Var != null && tw0Var.equals(tw0Var2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isSameResolverEndpoint(String str, String str2) {
        return isSameResolverEndpoint(str, str2, 0);
    }

    private static boolean isSameResolverEndpoint(String str, String str2, int i2) {
        String resolverEndpointKey = resolverEndpointKey(str, i2);
        return !TextUtils.isEmpty(resolverEndpointKey) && resolverEndpointKey.equals(resolverEndpointKey(str2, i2));
    }

    private static boolean isValidDotTlsHostName(String str) {
        String normalizeTlsHost = normalizeTlsHost(str);
        return (TextUtils.isEmpty(normalizeTlsHost) || !d43.m4292(normalizeTlsHost) || d43.m4744(normalizeTlsHost)) ? false : true;
    }

    private static String normalizeAddressHost(String str) {
        pt0 extractHost = extractHost(str);
        if (extractHost != null) {
            str = extractHost.f11818;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String trim = str.trim();
        if (trim.startsWith("[") && trim.endsWith("]")) {
            trim = f30.m5277(1, 1, trim);
        }
        return trim.toLowerCase(Locale.ROOT);
    }

    private static String normalizeCustomLabel(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String replace = str.trim().replace('|', ' ').replace('\r', ' ').replace('\n', ' ');
        if (TextUtils.isEmpty(replace)) {
            return null;
        }
        return replace;
    }

    private static String normalizeTlsHost(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.trim().toLowerCase(Locale.ROOT);
    }

    private static String presetAddress(String[] strArr) {
        return strArr[0];
    }

    private static String presetLabel(String[] strArr) {
        return strArr[strArr.length - 1];
    }

    private static String presetTlsHost(String[] strArr) {
        if (strArr.length > 2) {
            return strArr[1];
        }
        return null;
    }

    private void removeCustomDnsServer(String str) {
        List<String> list = this.customDnsServers;
        if (list != null) {
            list.remove(str);
        }
    }

    private static String resolverEndpointKey(String str) {
        return resolverEndpointKey(str, 0);
    }

    private static String resolverEndpointKey(String str, int i2) {
        int i3;
        pt0 extractHost = extractHost(str);
        if (extractHost != null) {
            str = extractHost.f11818;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String normalizeAddressHost = normalizeAddressHost(str);
        if (TextUtils.isEmpty(normalizeAddressHost)) {
            return null;
        }
        if (extractHost != null && (i3 = extractHost.f11817) > 0) {
            i2 = i3;
        }
        return normalizeAddressHost + "|" + i2;
    }

    public void addCustomDnsEntry(boolean z, int i2, String str) {
        addCustomDnsEntry(z, i2, str, null);
    }

    public void addCustomDnsEntry(boolean z, int i2, String str, String str2) {
        addCustomDnsEntry(z, i2, str, str2, null);
    }

    public void addCustomDnsEntry(boolean z, int i2, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || isDuplicateDnsEntry(z, i2, str)) {
            return;
        }
        removeCustomDnsEntry(z, i2, str);
        String str4 = customEntryPrefix(z, i2) + str.trim();
        String normalizeCustomLabel = normalizeCustomLabel(str3);
        if (i2 == 1) {
            String normalizeTlsHost = normalizeTlsHost(str2);
            if (TextUtils.isEmpty(normalizeTlsHost)) {
                pt0 extractHost = extractHost(str);
                String str5 = extractHost != null ? extractHost.f11818 : null;
                if (isValidDotTlsHostName(str5)) {
                    normalizeTlsHost = normalizeTlsHost(str5);
                }
            }
            if (!TextUtils.isEmpty(normalizeTlsHost) || !TextUtils.isEmpty(normalizeCustomLabel)) {
                StringBuilder m5294 = f30.m5294(str4, "|");
                if (TextUtils.isEmpty(normalizeTlsHost)) {
                    normalizeTlsHost = "";
                }
                m5294.append(normalizeTlsHost);
                str4 = m5294.toString();
                if (!TextUtils.isEmpty(normalizeCustomLabel)) {
                    str4 = f30.m5296(str4, "|", normalizeCustomLabel);
                }
            }
        } else if (!TextUtils.isEmpty(normalizeCustomLabel)) {
            str4 = f30.m5296(str4, "||", normalizeCustomLabel);
        }
        addCustomDnsServer(str4);
    }

    public void copy(CustomDNSInfo customDNSInfo) {
        this.enabled = customDNSInfo.enabled;
        this.autoConnect = customDNSInfo.autoConnect;
        this.disconnectOnExit = customDNSInfo.disconnectOnExit;
        this.dnsServerIpv4 = customDNSInfo.dnsServerIpv4;
        this.dnsServerIpv6 = customDNSInfo.dnsServerIpv6;
        this.type = customDNSInfo.type;
        this.customDnsServers = customDNSInfo.customDnsServers != null ? new ArrayList(customDNSInfo.customDnsServers) : null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        int size;
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            CustomDNSInfo customDNSInfo = (CustomDNSInfo) obj;
            if (this.enabled == customDNSInfo.enabled && this.autoConnect == customDNSInfo.autoConnect && this.disconnectOnExit == customDNSInfo.disconnectOnExit && this.type == customDNSInfo.type && d43.m4273(this.dnsServerIpv4, customDNSInfo.dnsServerIpv4) && d43.m4273(this.dnsServerIpv6, customDNSInfo.dnsServerIpv6)) {
                List<String> list = this.customDnsServers;
                List<String> list2 = customDNSInfo.customDnsServers;
                if (list == list2) {
                    return true;
                }
                if (list != null && list2 != null && list2.size() == (size = list.size())) {
                    for (int i2 = 0; i2 < size; i2++) {
                        if (list.get(i2).equals(list2.get(i2))) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public List<String> getAllDnsOptionsForDropdown(int i2, boolean z) {
        List<String> presetDnsOptions = getPresetDnsOptions(i2, z);
        Iterator<String> it = getCustomDnsEntryPayloadsForType(i2, z).iterator();
        while (it.hasNext()) {
            presetDnsOptions.add(getCustomDnsEntryDropdownOption(it.next()));
        }
        return presetDnsOptions;
    }

    public List<String> getCustomDnsEntriesForType(int i2, boolean z) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = getCustomDnsEntryPayloadsForType(i2, z).iterator();
        while (it.hasNext()) {
            arrayList.add(getCustomDnsEntryAddress(it.next()));
        }
        return arrayList;
    }

    public List<String> getCustomDnsEntryPayloadsForType(int i2, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (this.customDnsServers != null) {
            String customEntryPrefix = customEntryPrefix(z, i2);
            for (String str : this.customDnsServers) {
                if (str.startsWith(customEntryPrefix)) {
                    arrayList.add(str.substring(customEntryPrefix.length()));
                }
            }
        }
        return arrayList;
    }

    public List<String> getCustomDnsServers() {
        return this.customDnsServers;
    }

    public pt0 getDnsServerInfo(boolean z) {
        return getValidatedHostInfo(z, 0, false);
    }

    public pt0 getDnsServerInfoForResolution(boolean z, int i2) {
        return getValidatedHostInfo(z, i2, true);
    }

    public String getDnsServerIpv4() {
        return getValidatedDnsServer(false, false);
    }

    public String getDnsServerIpv6() {
        return getValidatedDnsServer(true, false);
    }

    public String getDnsServersForDisplay() {
        String str;
        String dnsServerIpv6;
        StringBuilder sb = new StringBuilder();
        int i2 = this.type;
        if (i2 == 2) {
            sb.append("DoH Url: ");
            dnsServerIpv6 = getDnsServerIpv4();
        } else {
            if (i2 == 1) {
                sb.append("DoT (Ipv4): ");
                sb.append(getDnsServerIpv4());
                str = "\nDoT (Ipv6) ";
            } else {
                sb.append("DNS (Ipv4): ");
                sb.append(getDnsServerIpv4());
                str = "\nDNS (Ipv6) ";
            }
            sb.append(str);
            dnsServerIpv6 = getDnsServerIpv6();
        }
        sb.append(dnsServerIpv6);
        return sb.toString();
    }

    public int getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.enabled), Boolean.valueOf(this.autoConnect), Boolean.valueOf(this.disconnectOnExit), this.dnsServerIpv4, this.dnsServerIpv6, Integer.valueOf(this.type), this.customDnsServers);
    }

    public boolean isAutoConnect() {
        return this.autoConnect;
    }

    public boolean isDisconnectOnExit() {
        return this.disconnectOnExit;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:?, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean isDuplicateDnsEntry(boolean z, int i2, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[][] presets = getPresets(i2, z);
        int length = presets.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                if (this.customDnsServers == null) {
                    return false;
                }
                String customEntryPrefix = customEntryPrefix(z, i2);
                for (String str2 : this.customDnsServers) {
                    if (!str2.startsWith(customEntryPrefix) || !isSameDnsEntryAddress(i2, str, getCustomDnsEntryAddress(str2.substring(customEntryPrefix.length())))) {
                    }
                }
                return false;
            }
            if (isSameDnsEntryAddress(i2, str, presetAddress(presets[i3]))) {
                break;
            }
            i3++;
        }
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void removeCustomDnsEntry(boolean z, int i2, String str) {
        if (this.customDnsServers != null) {
            String customEntryPrefix = customEntryPrefix(z, i2);
            String normalizeAddressHost = normalizeAddressHost(str);
            for (int size = this.customDnsServers.size() - 1; size >= 0; size--) {
                String str2 = this.customDnsServers.get(size);
                if (str2.startsWith(customEntryPrefix)) {
                    String customDnsEntryAddress = getCustomDnsEntryAddress(str2.substring(customEntryPrefix.length()));
                    if (i2 == 2 ? isSameDnsEntryAddress(2, str, customDnsEntryAddress) : !TextUtils.isEmpty(normalizeAddressHost) && isSameResolverEndpoint(str, customDnsEntryAddress)) {
                        this.customDnsServers.remove(size);
                    }
                }
            }
        }
    }

    public void setAutoConnect(boolean z) {
        this.autoConnect = z;
    }

    public void setCustomDnsServers(List<String> list) {
        this.customDnsServers = list;
    }

    public CustomDNSInfo setDefault(boolean z) {
        this.enabled = z;
        this.type = 0;
        this.autoConnect = true;
        this.disconnectOnExit = true;
        this.dnsServerIpv4 = DEFAULT_DNS_PRESETS_IPV4[0][0];
        this.dnsServerIpv6 = DEFAULT_DNS_PRESETS_IPV6[0][0];
        return this;
    }

    public void setDisconnectOnExit(boolean z) {
        this.disconnectOnExit = z;
    }

    public void setDnsServerIpv4(String str) {
        this.dnsServerIpv4 = str;
    }

    public void setDnsServerIpv6(String str) {
        this.dnsServerIpv6 = str;
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void setType(int i2) {
        this.type = i2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeByte(this.enabled ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.type);
        parcel.writeByte(this.autoConnect ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disconnectOnExit ? (byte) 1 : (byte) 0);
        parcel.writeString(this.dnsServerIpv4);
        parcel.writeString(this.dnsServerIpv6);
        parcel.writeStringList(this.customDnsServers);
    }
}

package idm.internet.download.manager.userscript;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Base64;
import com.aspsine.multithreaddownload.core.ObjectCrudInfo;
import com.turbr00t.idm.R;
import i.b23;
import i.d43;
import i.dy2;
import i.ey2;
import i.f30;
import i.k13;
import i.l13;
import i.lt2;
import i.nx0;
import i.ox0;
import i.p13;
import i.vs1;
import i.x21;
import i.y21;
import i.y3;
import i.zw1;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class UserScript extends ObjectCrudInfo {
    public static final String RESOURCE_TYPE_REQUIRE = "require";
    public static final String RESOURCE_TYPE_RESOURCE = "resource";
    public static final String RUN_AT_CONTEXT_MENU = "context-menu";
    private static final int URL_MATCH_CACHE_MAX_SIZE = 500;
    private static final int URL_MATCH_CACHE_MAX_URL_LENGTH = 2048;
    private static final int USERSCRIPT_VERSION = 2;
    private transient List<String> addedAccess;
    private boolean allowDownloadWithoutConfirmation;
    private volatile Set<String> allowedHosts;
    private final Map<String, Map<String, String>> antiFeaturesLocales;
    private String author;
    private volatile List<String> blockedHosts;
    private volatile transient l13 compiledRules;
    private final List<String> connectUrls;
    private String content;
    private String copyright;
    private long createdAt;
    private volatile Set<String> deniedHosts;
    private final Map<String, String> descriptionLocales;
    private String downloadUrl;
    private volatile boolean enabled;
    private final List<String> excludeMatches;
    private final List<String> excludes;
    private int executionCount;
    private volatile Set<String> grantedPermissions;
    private final Set<String> grants;
    private String homepage;
    private transient long hostPolicyRevision;
    private String icon;
    private String icon64X64;
    private long id;
    private final List<String> includes;
    private String lastError;
    private long lastExecutedAt;
    private String license;
    private final List<String> matches;
    private volatile transient Boolean menuOptional;
    private final Set<String> methodsUsed;
    private final Map<String, String> nameLocales;
    private String namespace;
    private boolean noFrames;
    private transient boolean pendingResourceReplacement;
    private transient List<String> previousConnectUrls;
    private final List<Long> requireIds;
    private final List<String> requires;
    private final List<Long> resourceIds;
    private final Map<String, String> resources;
    private String runAt;
    private String runIn;
    private transient boolean runtimeStateFromInstalled;
    private String scriptHash;
    private String scriptId;
    private transient String scriptInfoIncognito;
    private transient String scriptInfoNormal;
    private boolean showToastWhenDownloading;
    private String sourceContentHash;
    private String sourceUrl;
    private String supportUrl;
    private transient boolean syntaxChecked;
    private final List<String> tags;
    private final List<Resource> tempResourceList;
    private volatile transient Boolean topLevelAwait;
    private transient boolean unreadable;
    private transient UserScript updateOpeningSettings;
    private String updateUrl;
    private long updatedAt;
    private final transient Map<String, Boolean> urlMatchCache;
    private int usVersion = 2;
    private String version;
    private final List<UserScriptLog> warnings;

    public UserScript() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        this.nameLocales = new TreeMap(comparator);
        this.descriptionLocales = new TreeMap(comparator);
        this.antiFeaturesLocales = new TreeMap(comparator);
        this.matches = new ArrayList();
        this.excludes = new ArrayList();
        this.includes = new ArrayList();
        this.excludeMatches = new ArrayList();
        this.grants = new TreeSet(comparator);
        this.resources = new TreeMap(comparator);
        this.requires = new ArrayList();
        this.connectUrls = new ArrayList();
        this.resourceIds = new ArrayList();
        this.requireIds = new ArrayList();
        this.tags = new ArrayList();
        this.showToastWhenDownloading = true;
        this.warnings = new ArrayList();
        this.methodsUsed = new TreeSet(comparator);
        this.grantedPermissions = new TreeSet(comparator);
        Set<String> set = Collections.EMPTY_SET;
        this.allowedHosts = set;
        this.deniedHosts = set;
        this.blockedHosts = Collections.EMPTY_LIST;
        this.tempResourceList = new ArrayList();
        this.urlMatchCache = new ConcurrentHashMap();
        this.enabled = true;
        this.runAt = "document-idle";
        this.createdAt = System.currentTimeMillis();
        this.updatedAt = System.currentTimeMillis();
    }

    private static void addHashMismatchResource(List<Resource> list, Set<String> set, Resource resource) {
        if (resource == null || !resource.isHashMismatch()) {
            return;
        }
        if (set.add(d43.m4429(resource.getType(), "") + "|" + d43.m4429(resource.getName(), "") + "|" + d43.m4429(resource.getUrl(), "") + "|" + d43.m4429(resource.getSha256Hash(), "") + "|" + d43.m4429(resource.getHashRequirement(), ""))) {
            list.add(resource);
        }
    }

    private static void appendHostBadge(StringBuilder sb, String str, String str2) {
        sb.append(" <span class='badge");
        sb.append(str.isEmpty() ? "" : " ".concat(str));
        sb.append("'>");
        sb.append(TextUtils.htmlEncode(str2));
        sb.append("</span>");
    }

    private static void appendMetadataList(StringBuilder sb, String str, List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        sb.append("<div class='info-row'><div class='label'>");
        sb.append(TextUtils.htmlEncode(str));
        sb.append("</div><div class='value'>");
        for (String str2 : list) {
            sb.append("<div class='list-item'>");
            sb.append(TextUtils.htmlEncode(str2));
            sb.append("</div>");
        }
        sb.append("</div></div>");
    }

    private void appendNetworkHosts(Context context, StringBuilder sb) {
        String string;
        List<String> connectUrls = getConnectUrls();
        Set<String> allowedHosts = getAllowedHosts();
        Set<String> deniedHosts = getDeniedHosts();
        boolean isNetworkUsed = isNetworkUsed();
        if (!isNetworkUsed && connectUrls.isEmpty() && allowedHosts.isEmpty() && deniedHosts.isEmpty()) {
            return;
        }
        sb.append("<div class='info-row'><div class='label'>");
        sb.append(TextUtils.htmlEncode(context.getString(R.string.userscript_network_hosts)));
        sb.append("</div>");
        if (isNetworkUsed && allowedHosts.isEmpty()) {
            if (connectUrls != null) {
                Iterator<String> it = connectUrls.iterator();
                while (it.hasNext()) {
                    if (lt2.m6908(it.next()) != null) {
                        break;
                    }
                }
            }
            sb.append("<div class='badge-container'><span class='badge danger'>");
            sb.append(TextUtils.htmlEncode(context.getString(R.string.userscript_no_hosts_declared)));
            sb.append("</span></div>");
        }
        List<String> list = this.previousConnectUrls;
        HashSet hashSet = new HashSet();
        StringBuilder sb2 = new StringBuilder();
        for (String str : connectUrls) {
            String m6908 = lt2.m6908(str);
            if (m6908 == null || hashSet.add(m6908)) {
                sb2.append("<div class='list-item'>");
                sb2.append(TextUtils.htmlEncode(m6908 == null ? str : getHostRuleLabel(context, m6908)));
                int m6884 = lt2.m6884(str);
                if (m6884 != 0) {
                    string = context.getString(m6884 == 2 ? R.string.userscript_host_ignored_tld : R.string.userscript_host_ignored_invalid);
                } else if (deniedHosts.contains(m6908)) {
                    string = context.getString(R.string.userscript_host_blocked_by_you);
                } else {
                    if (list != null && !lt2.m6866(list, m6908)) {
                        appendHostBadge(sb2, "", context.getString(R.string.userscript_host_new));
                    }
                    sb2.append("</div>");
                }
                appendHostBadge(sb2, "danger", string);
                sb2.append("</div>");
            }
        }
        for (String str2 : allowedHosts) {
            if (hashSet.add(str2)) {
                sb2.append("<div class='list-item'>");
                sb2.append(TextUtils.htmlEncode(getHostRuleLabel(context, str2)));
                appendHostBadge(sb2, "success", context.getString(R.string.userscript_host_allowed_by_you));
                sb2.append("</div>");
            }
        }
        for (String str3 : deniedHosts) {
            if (hashSet.add(str3)) {
                sb2.append("<div class='list-item'>");
                sb2.append(TextUtils.htmlEncode(getHostRuleLabel(context, str3)));
                appendHostBadge(sb2, "danger", context.getString(R.string.userscript_host_blocked_by_you));
                sb2.append("</div>");
            }
        }
        if (sb2.length() > 0) {
            sb.append("<div class='value'>");
            sb.append((CharSequence) sb2);
            sb.append("</div>");
        }
        sb.append("</div>");
    }

    private static void appendUrlValue(StringBuilder sb, String str) {
        String htmlEncode;
        sb.append("<div class='value'>");
        if (isWebUrl(str)) {
            sb.append("<a href='");
            sb.append(TextUtils.htmlEncode(str));
            sb.append("'>");
            sb.append(TextUtils.htmlEncode(str));
            htmlEncode = "</a>";
        } else {
            htmlEncode = TextUtils.htmlEncode(str);
        }
        sb.append(htmlEncode);
        sb.append("</div></div>");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<String> copyNullable(List<String> list) {
        if (list == null) {
            return null;
        }
        return new ArrayList(list);
    }

    public static String findLocaleKey(Collection<String> collection, String str) {
        String normalizeLocaleTag = normalizeLocaleTag(str);
        String str2 = null;
        if (normalizeLocaleTag.isEmpty()) {
            return null;
        }
        int indexOf = normalizeLocaleTag.indexOf(45);
        String substring = indexOf > 0 ? normalizeLocaleTag.substring(0, indexOf) : normalizeLocaleTag;
        for (String str3 : collection) {
            String normalizeLocaleTag2 = normalizeLocaleTag(str3);
            if (!normalizeLocaleTag2.isEmpty()) {
                if (normalizeLocaleTag2.equals(normalizeLocaleTag)) {
                    return str3;
                }
                if (str2 == null && normalizeLocaleTag2.equals(substring)) {
                    str2 = str3;
                }
            }
        }
        return str2;
    }

    public static UserScript from(String str) {
        UserScript userScript = (UserScript) d43.f4186.m10087(UserScript.class, new String(Base64.decode(str, 2), StandardCharsets.UTF_8));
        if (userScript != null) {
            userScript.pendingResourceReplacement = true;
        }
        return userScript;
    }

    private static String getHashMismatchResourceName(Resource resource) {
        return d43.m4429(resource.getName(), resource.getType(), resource.getUrl());
    }

    private List<Resource> getHashMismatchResources(Context context) {
        List list;
        ArrayList arrayList = new ArrayList();
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (!this.tempResourceList.isEmpty()) {
            Iterator<Resource> it = this.tempResourceList.iterator();
            while (it.hasNext()) {
                addHashMismatchResource(arrayList, treeSet, it.next());
            }
        } else if (!TextUtils.isEmpty(this.scriptId)) {
            k13 m6389 = k13.m6389(context);
            String str = this.scriptId;
            m6389.getClass();
            if (TextUtils.isEmpty(str)) {
                list = Collections.EMPTY_LIST;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Map map = (Map) m6389.f8111.get(str);
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        m6389.m6413(arrayList2, (Long) entry.getValue(), (String) entry.getKey(), RESOURCE_TYPE_RESOURCE);
                    }
                }
                List list2 = (List) m6389.f8106.get(str);
                if (list2 != null) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        m6389.m6413(arrayList2, (Long) it2.next(), null, RESOURCE_TYPE_REQUIRE);
                    }
                }
                list = arrayList2;
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                addHashMismatchResource(arrayList, treeSet, (Resource) it3.next());
            }
        }
        return arrayList;
    }

    public static String getHostRuleLabel(Context context, String str) {
        int i2;
        if ("*".equals(str)) {
            i2 = R.string.userscript_host_any;
        } else {
            if (!"self".equals(str)) {
                return str;
            }
            i2 = R.string.userscript_host_self;
        }
        return context.getString(i2);
    }

    private static boolean isWebUrl(String str) {
        return str.regionMatches(true, 0, "https://", 0, 8) || str.regionMatches(true, 0, "http://", 0, 7);
    }

    private boolean matchesUrlInternal(String str) {
        int indexOf;
        l13 l13Var = this.compiledRules;
        if (l13Var == null) {
            l13Var = new l13(this.matches, this.includes, this.excludes, this.excludeMatches, this.content);
            this.compiledRules = l13Var;
        }
        nx0[] nx0VarArr = l13Var.f8769;
        String trim = str.trim();
        int indexOf2 = trim.indexOf(35);
        if (indexOf2 >= 0) {
            trim = trim.substring(0, indexOf2);
        }
        String str2 = null;
        if (l13Var.f8768 && (indexOf = trim.indexOf("://")) >= 0) {
            int i2 = indexOf + 3;
            int length = trim.length();
            for (int i3 = i2; i3 < trim.length(); i3++) {
                char charAt = trim.charAt(i3);
                if (charAt == '/' || charAt == '?' || charAt == '#') {
                    length = i3;
                    break;
                }
            }
            int lastIndexOf = trim.lastIndexOf(64, length - 1);
            if (lastIndexOf >= i2) {
                i2 = lastIndexOf + 1;
            }
            if (i2 < length && trim.charAt(i2) != '[') {
                int indexOf3 = trim.indexOf(58, i2);
                if (indexOf3 >= 0 && indexOf3 <= length) {
                    length = indexOf3;
                }
                try {
                    x21 x21Var = new x21(trim.substring(i2, length));
                    if (x21Var.m9873() > 0) {
                        String str3 = x21Var.f16035;
                        str2 = trim.substring(0, i2) + str3.substring(0, str3.length() - (x21Var.m9873() != -1 ? x21Var.m9872(x21Var.m9873()) : null).f16035.length()) + "tld" + trim.substring(length);
                    }
                } catch (RuntimeException unused) {
                }
            }
        }
        for (nx0 nx0Var : l13Var.f8771) {
            if (nx0Var.m7601(trim, str2)) {
                return false;
            }
        }
        for (nx0 nx0Var2 : l13Var.f8770) {
            if (nx0Var2.m7601(trim, str2)) {
                return false;
            }
        }
        nx0[] nx0VarArr2 = l13Var.f8772;
        int length2 = nx0VarArr2.length;
        if (length2 == 0 && nx0VarArr.length == 0) {
            return l13Var.f8767;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= length2) {
                for (nx0 nx0Var3 : nx0VarArr) {
                    if (!nx0Var3.m7601(trim, str2)) {
                    }
                }
                return false;
            }
            if (nx0VarArr2[i4].m7601(trim, str2)) {
                break;
            }
            i4++;
        }
        return true;
    }

    private List<String> nonEmptyMetadataValues(String str) {
        ArrayList m8052 = p13.m8052(this.content, str);
        m8052.removeIf(new y3(2));
        return m8052;
    }

    private static String normalizeLocaleTag(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String lowerCase = str.trim().replace('_', '-').toLowerCase(Locale.ROOT);
        int indexOf = lowerCase.indexOf(45);
        String substring = indexOf > 0 ? lowerCase.substring(0, indexOf) : lowerCase;
        if ("iw".equals(substring)) {
            substring = "he";
        } else if ("in".equals(substring)) {
            substring = "id";
        } else if ("ji".equals(substring)) {
            substring = "yi";
        }
        return indexOf > 0 ? substring.concat(lowerCase.substring(indexOf)) : substring;
    }

    private static UserScript openingSettingsOf(UserScript userScript) {
        UserScript userScript2 = new UserScript();
        userScript2.copyUserSettingsFrom(userScript);
        userScript2.setScriptHash(userScript.scriptHash);
        userScript2.setContent(userScript.content);
        return userScript2;
    }

    private static Set<String> toHostSet(Collection<String> collection) {
        TreeSet treeSet = new TreeSet();
        if (collection != null) {
            Iterator<String> it = collection.iterator();
            while (it.hasNext()) {
                String m6908 = lt2.m6908(it.next());
                if (m6908 != null && treeSet.size() < 200) {
                    treeSet.add(m6908);
                }
            }
        }
        return Collections.unmodifiableSet(treeSet);
    }

    public void addAntiFeature(String str, String str2) {
        addAntiFeature("", str, str2);
    }

    public void addAntiFeature(String str, String str2, String str3) {
        if (str == null) {
            str = "";
        }
        Map<String, String> map = this.antiFeaturesLocales.get(str);
        if (map == null) {
            map = new TreeMap<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
            this.antiFeaturesLocales.put(str, map);
        }
        map.put(str2, str3);
    }

    public void addRunIn(String str) {
        if (TextUtils.isEmpty(str) || hasRunIn(str)) {
            return;
        }
        if (!TextUtils.isEmpty(this.runIn)) {
            str = zw1.m10438(new StringBuilder(), this.runIn, ",", str);
        }
        setRunIn(str);
    }

    public void addWarning(String str, String str2, String str3, String str4) {
        this.warnings.add(new UserScriptLog(this.scriptId, getName(), str, str2, str3, str4));
    }

    public void beginSettingsEdit() {
        this.updateOpeningSettings = openingSettingsOf(this);
    }

    public ey2 captureSaveState() {
        return new ey2(this);
    }

    public void clearPendingResources() {
        this.tempResourceList.clear();
        this.pendingResourceReplacement = false;
    }

    public void clearUpdateReviewState() {
        this.previousConnectUrls = null;
        this.addedAccess = null;
        this.updateOpeningSettings = null;
    }

    public void clearUrlMatchCache() {
        this.urlMatchCache.clear();
        this.compiledRules = null;
    }

    public void copyFieldsOnUpdate(UserScript userScript) {
        userScript.updateOpeningSettings = openingSettingsOf(this);
        userScript.setId(this.id);
        userScript.setScriptId(this.scriptId);
        userScript.setGrantedPermissions(this.grantedPermissions);
        userScript.setAllowedHosts(getAllowedHosts());
        userScript.setDeniedHosts(getDeniedHosts());
        userScript.setBlockedHosts(getBlockedHosts());
        userScript.previousConnectUrls = new ArrayList(this.connectUrls);
        ArrayList arrayList = new ArrayList();
        b23.m3628(arrayList, "@grant ", userScript.getGrants(), getGrants());
        Iterator<String> it = userScript.getConnectUrls().iterator();
        while (it.hasNext()) {
            String m6908 = lt2.m6908(it.next());
            if (m6908 != null && !lt2.m6866(getConnectUrls(), m6908)) {
                Set<String> deniedHosts = getDeniedHosts();
                Iterator<String> it2 = getConnectUrls().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        Iterator<String> it3 = getAllowedHosts().iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                arrayList.add("@connect ".concat(m6908));
                                break;
                            } else if (!b23.m3619(it3.next(), m6908)) {
                            }
                        }
                    } else {
                        String m69082 = lt2.m6908(it2.next());
                        if (m69082 != null && ((!"*".equals(m69082) && !"self".equals(m69082)) || !lt2.m6866(deniedHosts, m69082))) {
                            if (!b23.m3619(m69082, m6908)) {
                            }
                        }
                    }
                }
            }
        }
        b23.m3628(arrayList, "@match ", userScript.getMatches(), getMatches());
        b23.m3628(arrayList, "@include ", userScript.getIncludes(), getIncludes());
        if (userScript.runsOnEverySite() && !runsOnEverySite()) {
            arrayList.add("every site (no @match or @include)");
        }
        b23.m3628(arrayList, "no @exclude ", getExcludes(), userScript.getExcludes());
        b23.m3628(arrayList, "no @exclude-match ", getExcludeMatches(), userScript.getExcludeMatches());
        if ((b23.m3656(userScript, "normal-tabs") && !b23.m3656(this, "normal-tabs")) || (b23.m3656(userScript, "incognito-tabs") && !b23.m3656(this, "incognito-tabs"))) {
            arrayList.add("@run-in " + TextUtils.join(",", userScript.getRunIns()));
        }
        if (isNoFrames() && !userScript.isNoFrames()) {
            arrayList.add("no @noframes");
        }
        if (isContextMenuScript() && !userScript.isContextMenuScript()) {
            arrayList.add("@run-at " + d43.m4429(userScript.getRunAt(), "document-idle"));
        }
        userScript.addedAccess = arrayList;
        userScript.setEnabled(this.enabled);
        userScript.setLastError(this.lastError);
        userScript.setAllowDownloadWithoutConfirmation(this.allowDownloadWithoutConfirmation);
        userScript.setShowToastWhenDownloading(this.showToastWhenDownloading);
        userScript.setExecutionCount(this.executionCount);
        userScript.setLastExecutedAt(this.lastExecutedAt);
        userScript.runtimeStateFromInstalled = true;
        userScript.setCreatedAt(this.createdAt);
        userScript.setUpdatedAt(System.currentTimeMillis());
    }

    public void copyRuntimeStateFrom(UserScript userScript) {
        this.executionCount = userScript.executionCount;
        this.lastExecutedAt = userScript.lastExecutedAt;
        this.lastError = userScript.lastError;
    }

    public void copyUserSettingsFrom(UserScript userScript) {
        setEnabled(userScript.isEnabled());
        setGrantedPermissions(new HashSet(userScript.getGrantedPermissions()));
        setAllowedHosts(userScript.getAllowedHosts());
        setDeniedHosts(userScript.getDeniedHosts());
        setBlockedHosts(userScript.getBlockedHosts());
        setAllowDownloadWithoutConfirmation(userScript.isAllowDownloadWithoutConfirmation());
        setShowToastWhenDownloading(userScript.isShowToastWhenDownloading());
    }

    public List<String> getAddedAccess() {
        List<String> list = this.addedAccess;
        return list == null ? Collections.EMPTY_LIST : new ArrayList(list);
    }

    public Set<String> getAllowedHosts() {
        Set<String> set = this.allowedHosts;
        return set == null ? Collections.EMPTY_SET : set;
    }

    public Map<String, String> getAntiFeatures() {
        return getAntiFeatures(d43.m4567(d43.f4112).m7891());
    }

    public Map<String, String> getAntiFeatures(String str) {
        Map<String, String> next;
        if (str == null) {
            str = "";
        }
        String findLocaleKey = findLocaleKey(this.antiFeaturesLocales.keySet(), str);
        Map<String, Map<String, String>> map = this.antiFeaturesLocales;
        if (findLocaleKey != null) {
            next = map.get(findLocaleKey);
        } else {
            boolean containsKey = map.containsKey("");
            Map<String, Map<String, String>> map2 = this.antiFeaturesLocales;
            if (containsKey) {
                next = map2.get("");
            } else {
                if (map2.isEmpty()) {
                    return new TreeMap(String.CASE_INSENSITIVE_ORDER);
                }
                next = this.antiFeaturesLocales.values().iterator().next();
            }
        }
        return next;
    }

    public Map<String, Map<String, String>> getAntiFeaturesLocales() {
        return this.antiFeaturesLocales;
    }

    public String getAnySourceUrl() {
        return d43.m4429(this.sourceUrl, this.downloadUrl, this.updateUrl);
    }

    public String getAuthor() {
        return this.author;
    }

    public List<String> getBlockedHosts() {
        List<String> list = this.blockedHosts;
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public List<String> getCompatible() {
        return nonEmptyMetadataValues("compatible");
    }

    public List<String> getConnectUrls() {
        return this.connectUrls;
    }

    public String getContent() {
        return this.content;
    }

    public String getContributionAmount() {
        List<String> nonEmptyMetadataValues = nonEmptyMetadataValues("contributionamount");
        if (nonEmptyMetadataValues.isEmpty()) {
            return null;
        }
        return nonEmptyMetadataValues.get(nonEmptyMetadataValues.size() - 1);
    }

    public String getContributionUrl() {
        List<String> nonEmptyMetadataValues = nonEmptyMetadataValues("contributionurl");
        if (nonEmptyMetadataValues.isEmpty()) {
            return null;
        }
        return nonEmptyMetadataValues.get(nonEmptyMetadataValues.size() - 1);
    }

    public String getCopyright() {
        return this.copyright;
    }

    public long getCreatedAt() {
        return this.createdAt;
    }

    public Set<String> getDeniedHosts() {
        Set<String> set = this.deniedHosts;
        return set == null ? Collections.EMPTY_SET : set;
    }

    public String getDescription() {
        return getDescription(d43.m4567(d43.f4112).m7891());
    }

    public String getDescription(String str) {
        String next;
        if (str == null) {
            str = "";
        }
        String findLocaleKey = findLocaleKey(this.descriptionLocales.keySet(), str);
        Map<String, String> map = this.descriptionLocales;
        if (findLocaleKey != null) {
            next = map.get(findLocaleKey);
        } else {
            boolean containsKey = map.containsKey("");
            Map<String, String> map2 = this.descriptionLocales;
            if (containsKey) {
                next = map2.get("");
            } else {
                if (map2.isEmpty()) {
                    return "";
                }
                next = this.descriptionLocales.values().iterator().next();
            }
        }
        return next;
    }

    public Map<String, String> getDescriptionLocales() {
        return this.descriptionLocales;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public List<String> getExcludeMatches() {
        return this.excludeMatches;
    }

    public List<String> getExcludes() {
        return this.excludes;
    }

    public int getExecutionCount() {
        return this.executionCount;
    }

    public Set<String> getGrantedPermissions() {
        return this.grantedPermissions;
    }

    public Set<String> getGrants() {
        return this.grants;
    }

    public String getHomepage() {
        return this.homepage;
    }

    public long getHostPolicyRevision() {
        return this.hostPolicyRevision;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getIcon64X64() {
        return this.icon64X64;
    }

    @Override // com.aspsine.multithreaddownload.core.ObjectCrudInfo
    public long getId() {
        return this.id;
    }

    public List<String> getIncludes() {
        return this.includes;
    }

    public List<String> getIncompatible() {
        return nonEmptyMetadataValues("incompatible");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v21, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r5v22, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    public String getInfo(boolean z) {
        Object obj;
        Object obj2;
        JSONObject jSONObject;
        String str = z ? this.scriptInfoIncognito : this.scriptInfoNormal;
        if (str == null) {
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("name", getName());
            jSONObject3.put("namespace", this.namespace);
            Object obj3 = this.version;
            if (obj3 == null) {
                obj3 = "";
            }
            jSONObject3.put("version", obj3);
            jSONObject3.put("description", getDescription());
            jSONObject3.put("author", this.author);
            jSONObject3.put("copyright", this.copyright);
            jSONObject3.put("homepage", this.homepage);
            jSONObject3.put("icon", this.icon);
            jSONObject3.put("icon64", this.icon64X64);
            jSONObject3.put("supportURL", this.supportUrl);
            jSONObject3.put("updateURL", this.updateUrl);
            jSONObject3.put("downloadURL", this.downloadUrl);
            jSONObject3.put("run-at", this.runAt);
            List<String> runIns = getRunIns();
            jSONObject3.put("run-in", runIns.isEmpty() ? JSONObject.NULL : new JSONArray((Collection) runIns));
            jSONObject3.put("noframes", this.noFrames);
            Object obj4 = JSONObject.NULL;
            jSONObject3.put("unwrap", obj4);
            jSONObject3.put("position", 0);
            jSONObject3.put("lastModified", this.updatedAt);
            jSONObject3.put("fileURL", this.sourceUrl);
            jSONObject3.put("matches", new JSONArray((Collection) this.matches));
            jSONObject3.put("excludes", new JSONArray((Collection) this.excludes));
            jSONObject3.put("includes", new JSONArray((Collection) this.includes));
            jSONObject3.put("grant", new JSONArray((Collection) this.grants));
            jSONObject3.put("connects", new JSONArray((Collection) this.connectUrls));
            jSONObject3.put("blockers", new JSONArray());
            jSONObject3.put("webRequest", obj4);
            if (!this.excludeMatches.isEmpty()) {
                jSONObject3.put("excludeMatches", new JSONArray((Collection) this.excludeMatches));
            }
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry<String, String> entry : this.resources.entrySet()) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("name", entry.getKey());
                jSONObject4.put("url", entry.getValue());
                jSONArray.put(jSONObject4);
            }
            jSONObject3.put("resources", jSONArray);
            if (this.nameLocales.isEmpty()) {
                obj = JSONObject.NULL;
            } else {
                obj = new JSONObject();
                for (Map.Entry<String, String> entry2 : this.nameLocales.entrySet()) {
                    obj.put(entry2.getKey().isEmpty() ? "default" : entry2.getKey(), entry2.getValue());
                }
            }
            jSONObject3.put("name_i18n", obj);
            if (this.descriptionLocales.isEmpty()) {
                obj2 = JSONObject.NULL;
            } else {
                obj2 = new JSONObject();
                for (Map.Entry<String, String> entry3 : this.descriptionLocales.entrySet()) {
                    obj2.put(entry3.getKey().isEmpty() ? "default" : entry3.getKey(), entry3.getValue());
                }
            }
            jSONObject3.put("description_i18n", obj2);
            if (this.antiFeaturesLocales.isEmpty()) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject();
                for (Map.Entry<String, Map<String, String>> entry4 : this.antiFeaturesLocales.entrySet()) {
                    JSONObject jSONObject5 = new JSONObject();
                    for (Map.Entry<String, String> entry5 : entry4.getValue().entrySet()) {
                        jSONObject5.put(entry5.getKey().isEmpty() ? "default" : entry5.getKey(), entry5.getValue());
                    }
                    jSONObject.put(entry4.getKey(), jSONObject5);
                }
            }
            jSONObject3.put("antifeatures", jSONObject);
            Matcher m8037 = p13.m8037(this.content);
            Object group = m8037 == null ? null : m8037.group();
            jSONObject3.put("header", group);
            JSONObject jSONObject6 = new JSONObject();
            String str2 = this.updateUrl;
            jSONObject6.put("check_for_updates", (str2 == null || str2.isEmpty()) ? false : true);
            Object obj5 = JSONObject.NULL;
            jSONObject6.put("comment", obj5);
            boolean z2 = false;
            jSONObject6.put("compatopts_for_requires", false);
            jSONObject6.put("compat_wrappedjsobject", false);
            jSONObject6.put("compat_metadata", false);
            jSONObject6.put("compat_foreach", false);
            jSONObject6.put("compat_powerful_this", obj5);
            jSONObject6.put("sandbox", obj5);
            jSONObject6.put("noframes", this.noFrames ? Boolean.TRUE : obj5);
            jSONObject6.put("unwrap", obj5);
            jSONObject6.put("run_at", this.runAt);
            jSONObject6.put("run_in", runIns.isEmpty() ? obj5 : this.runIn);
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("use_includes", new JSONArray((Collection) this.includes));
            jSONObject7.put("orig_includes", new JSONArray((Collection) this.includes));
            jSONObject7.put("merge_includes", true);
            jSONObject7.put("use_matches", new JSONArray((Collection) this.matches));
            jSONObject7.put("orig_matches", new JSONArray((Collection) this.matches));
            jSONObject7.put("merge_matches", true);
            jSONObject7.put("use_excludes", new JSONArray((Collection) this.excludes));
            jSONObject7.put("orig_excludes", new JSONArray((Collection) this.excludes));
            jSONObject7.put("merge_excludes", true);
            jSONObject7.put("use_connects", new JSONArray((Collection) this.connectUrls));
            jSONObject7.put("orig_connects", new JSONArray((Collection) this.connectUrls));
            jSONObject7.put("merge_connects", true);
            jSONObject7.put("use_blockers", new JSONArray());
            jSONObject7.put("orig_run_at", this.runAt);
            jSONObject7.put("orig_run_in", runIns.isEmpty() ? obj5 : new JSONArray((Collection) runIns));
            if (this.noFrames) {
                obj5 = Boolean.TRUE;
            }
            jSONObject7.put("orig_noframes", obj5);
            jSONObject6.put("override", jSONObject7);
            jSONObject3.put("options", jSONObject6);
            jSONObject2.put("script", jSONObject3);
            jSONObject2.put("scriptHandler", "1DM");
            jSONObject2.put("version", "1.0.0");
            jSONObject2.put("isIncognito", z);
            String str3 = this.updateUrl;
            if (str3 != null && !str3.isEmpty()) {
                z2 = true;
            }
            jSONObject2.put("scriptWillUpdate", z2);
            jSONObject2.put("scriptUpdateURL", this.updateUrl);
            jSONObject2.put("scriptMetaStr", group);
            jSONObject2.put("downloadMode", "native");
            jSONObject2.put("sandboxMode", "js");
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("platform", "Android");
            jSONObject8.put("mobile", true);
            jSONObject2.put("userAgentData", jSONObject8);
            str = jSONObject2.toString();
            if (z) {
                this.scriptInfoIncognito = str;
            } else {
                this.scriptInfoNormal = str;
            }
        }
        return str;
    }

    public String getLastError() {
        return this.lastError;
    }

    public long getLastExecutedAt() {
        return this.lastExecutedAt;
    }

    public String getLicense() {
        return this.license;
    }

    public List<String> getMatches() {
        return this.matches;
    }

    public Set<String> getMethodsUsed() {
        return this.methodsUsed;
    }

    @Override // com.aspsine.multithreaddownload.core.ObjectCrudInfo
    public String getName() {
        return getName(d43.m4567(d43.f4112).m7891());
    }

    public String getName(String str) {
        String next;
        if (str == null) {
            str = "";
        }
        String findLocaleKey = findLocaleKey(this.nameLocales.keySet(), str);
        Map<String, String> map = this.nameLocales;
        if (findLocaleKey != null) {
            next = map.get(findLocaleKey);
        } else {
            boolean containsKey = map.containsKey("");
            Map<String, String> map2 = this.nameLocales;
            if (containsKey) {
                next = map2.get("");
            } else {
                if (map2.isEmpty()) {
                    return "Userscript_" + this.scriptId;
                }
                next = this.nameLocales.values().iterator().next();
            }
        }
        return next;
    }

    public Map<String, String> getNameLocales() {
        return this.nameLocales;
    }

    public String getNamespace() {
        return this.namespace;
    }

    public List<String> getPreviousConnectUrls() {
        return this.previousConnectUrls;
    }

    public List<Long> getRequireIds() {
        return this.requireIds;
    }

    public List<String> getRequires() {
        return this.requires;
    }

    public List<Long> getResourceIds() {
        return this.resourceIds;
    }

    public Map<String, String> getResources() {
        return this.resources;
    }

    public String getRunAt() {
        return this.runAt;
    }

    public String getRunIn() {
        return this.runIn;
    }

    public List<String> getRunIns() {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(this.runIn)) {
            for (String str : this.runIn.split(",")) {
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    arrayList.add(trim);
                }
            }
        }
        return arrayList;
    }

    public String getScriptHash() {
        return this.scriptHash;
    }

    public String getScriptId() {
        return this.scriptId;
    }

    public String getSourceContentHash() {
        return this.sourceContentHash;
    }

    public String getSourceUrl() {
        return this.sourceUrl;
    }

    public String getSupportUrl() {
        return this.supportUrl;
    }

    public List<String> getTags() {
        return this.tags;
    }

    public List<Resource> getTempResourceList() {
        return this.tempResourceList;
    }

    public String getUpdateCheckUrl() {
        if ("none".equalsIgnoreCase(this.downloadUrl) || "none".equalsIgnoreCase(this.updateUrl)) {
            return null;
        }
        return d43.m4429(this.updateUrl, this.downloadUrl, this.sourceUrl);
    }

    public UserScript getUpdateOpeningSettings() {
        return this.updateOpeningSettings;
    }

    public String getUpdateUrl() {
        return this.updateUrl;
    }

    public long getUpdatedAt() {
        return this.updatedAt;
    }

    public int getUsVersion() {
        return this.usVersion;
    }

    public String getVersion() {
        return this.version;
    }

    public List<UserScriptLog> getWarnings(boolean z) {
        if (!d43.m4746(this.warnings) && z) {
            String name = getName();
            for (UserScriptLog userScriptLog : this.warnings) {
                userScriptLog.setScriptId(this.scriptId);
                userScriptLog.setScriptName(d43.m4429(name, this.scriptId));
            }
        }
        return this.warnings;
    }

    public boolean hasPendingResourceReplacement() {
        return this.pendingResourceReplacement || !this.tempResourceList.isEmpty();
    }

    public boolean hasRunIn(String str) {
        if (TextUtils.isEmpty(this.runIn)) {
            return false;
        }
        for (String str2 : this.runIn.split(",")) {
            if (str2.trim().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public void incrementHostPolicyRevision() {
        this.hostPolicyRevision++;
    }

    public void invalidateInfoCache() {
        this.scriptInfoNormal = null;
        this.scriptInfoIncognito = null;
    }

    public boolean isAllowDownloadWithoutConfirmation() {
        return this.allowDownloadWithoutConfirmation;
    }

    public boolean isContextMenuScript() {
        return RUN_AT_CONTEXT_MENU.equals(this.runAt);
    }

    public boolean isDownloadUsed() {
        return this.methodsUsed.contains("GM_download") || this.methodsUsed.contains("GM_downloadAndMerge");
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    @Override // com.aspsine.multithreaddownload.core.ObjectCrudInfo
    public boolean isMatch(Pattern pattern) {
        Iterator<String> it = this.nameLocales.values().iterator();
        while (it.hasNext()) {
            if (pattern.matcher(it.next()).find()) {
                return true;
            }
        }
        Iterator<String> it2 = this.descriptionLocales.values().iterator();
        while (it2.hasNext()) {
            if (pattern.matcher(it2.next()).find()) {
                return true;
            }
        }
        return false;
    }

    public boolean isMenuOptional() {
        Boolean bool = this.menuOptional;
        if (bool == null) {
            bool = Boolean.FALSE;
            Iterator it = p13.m8052(this.content, "grant").iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (p13.f11464.matcher((String) it.next()).matches()) {
                    bool = Boolean.TRUE;
                    break;
                }
            }
            this.menuOptional = bool;
        }
        return bool.booleanValue();
    }

    public boolean isMenuUsed() {
        return this.methodsUsed.contains("GM_registerMenuCommand");
    }

    public boolean isNetworkUsed() {
        return this.methodsUsed.contains("GM_xmlhttpRequest");
    }

    public boolean isNoFrames() {
        return this.noFrames;
    }

    public boolean isRuntimeStateFromInstalled() {
        return this.runtimeStateFromInstalled;
    }

    public boolean isShowToastWhenDownloading() {
        return this.showToastWhenDownloading;
    }

    public boolean isSyntaxChecked() {
        return this.syntaxChecked;
    }

    public boolean isTopLevelAwait() {
        Boolean bool = this.topLevelAwait;
        if (bool == null) {
            bool = Boolean.valueOf(!p13.m8052(this.content, "top-level-await").isEmpty());
            this.topLevelAwait = bool;
        }
        return bool.booleanValue();
    }

    public boolean isUnreadable() {
        return this.unreadable;
    }

    public boolean matchesUrl(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        String trim = str.trim();
        int indexOf = trim.indexOf(35);
        if (indexOf >= 0) {
            trim = trim.substring(0, indexOf);
        }
        boolean z = trim.length() <= 2048;
        Boolean bool = z ? this.urlMatchCache.get(trim) : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean matchesUrlInternal = matchesUrlInternal(str);
        if (z) {
            if (this.urlMatchCache.size() >= 500) {
                this.urlMatchCache.clear();
            }
            this.urlMatchCache.put(trim, Boolean.valueOf(matchesUrlInternal));
        }
        return matchesUrlInternal;
    }

    public void prependWarnings(List<UserScriptLog> list) {
        if (list != null) {
            this.warnings.addAll(0, list);
        }
    }

    public void restoreSaveState(ey2 ey2Var) {
        this.id = ey2Var.f5273;
        this.updatedAt = ey2Var.f5272;
        this.tempResourceList.clear();
        this.tempResourceList.addAll(ey2Var.f5267);
        this.pendingResourceReplacement = ey2Var.f5274;
        this.previousConnectUrls = copyNullable(ey2Var.f5270);
        this.addedAccess = copyNullable(ey2Var.f5271);
        UserScript userScript = ey2Var.f5269;
        if (userScript != null) {
            copyUserSettingsFrom(userScript);
            setExecutionCount(userScript.getExecutionCount());
            setLastExecutedAt(userScript.getLastExecutedAt());
            setLastError(userScript.getLastError());
        }
        Iterator it = ey2Var.f5268.iterator();
        while (it.hasNext()) {
            dy2 dy2Var = (dy2) it.next();
            dy2Var.f4733.setId(dy2Var.f4732);
            dy2Var.f4733.setBinaryData(dy2Var.f4734);
        }
    }

    public boolean runsOnEverySite() {
        String m8045;
        return getMatches().isEmpty() && getIncludes().isEmpty() && ((m8045 = p13.m8045(getContent())) == null || !p13.f11465.matcher(m8045).find());
    }

    public void setAllowDownloadWithoutConfirmation(boolean z) {
        this.allowDownloadWithoutConfirmation = z;
    }

    public void setAllowedHosts(Collection<String> collection) {
        this.allowedHosts = toHostSet(collection);
    }

    public void setAntiFeatures(String str, Map<String, String> map) {
        if (str == null) {
            str = "";
        }
        this.antiFeaturesLocales.put(str, map);
    }

    public void setAntiFeatures(Map<String, String> map) {
        setAntiFeatures("", map);
    }

    public void setAntiFeaturesLocales(Map<String, Map<String, String>> map) {
        this.antiFeaturesLocales.clear();
        if (map != null) {
            this.antiFeaturesLocales.putAll(map);
        }
    }

    public void setAuthor(String str) {
        this.author = str;
        invalidateInfoCache();
    }

    public void setBlockedHosts(Collection<String> collection) {
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            Iterator<String> it = collection.iterator();
            while (it.hasNext()) {
                String m6908 = lt2.m6908(it.next());
                if (m6908 != null && !arrayList.contains(m6908) && arrayList.size() < 20) {
                    arrayList.add(m6908);
                }
            }
        }
        this.blockedHosts = Collections.unmodifiableList(arrayList);
    }

    public void setConnectUrls(List<String> list) {
        this.connectUrls.clear();
        if (list != null) {
            this.connectUrls.addAll(list);
        }
    }

    public void setContent(String str) {
        this.content = str;
        this.topLevelAwait = null;
        this.menuOptional = null;
        clearUrlMatchCache();
    }

    public void setCopyright(String str) {
        this.copyright = str;
    }

    public void setCreatedAt(long j) {
        this.createdAt = j;
    }

    public void setDeniedHosts(Collection<String> collection) {
        this.deniedHosts = toHostSet(collection);
    }

    public void setDescription(String str) {
        setDescription("", str);
    }

    public void setDescription(String str, String str2) {
        if (str == null) {
            str = "";
        }
        this.descriptionLocales.put(str, str2);
        invalidateInfoCache();
    }

    public void setDescriptionLocales(Map<String, String> map) {
        this.descriptionLocales.clear();
        if (map != null) {
            this.descriptionLocales.putAll(map);
        }
        invalidateInfoCache();
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
        invalidateInfoCache();
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void setExcludeMatches(List<String> list) {
        this.excludeMatches.clear();
        if (list != null) {
            this.excludeMatches.addAll(list);
        }
        clearUrlMatchCache();
    }

    public void setExcludes(List<String> list) {
        this.excludes.clear();
        if (list != null) {
            this.excludes.addAll(list);
        }
        clearUrlMatchCache();
        invalidateInfoCache();
    }

    public void setExecutionCount(int i2) {
        this.executionCount = i2;
    }

    public void setGrantedPermissions(Set<String> set) {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (set != null) {
            treeSet.addAll(set);
        }
        this.grantedPermissions = treeSet;
    }

    public void setGrants(Set<String> set) {
        this.grants.clear();
        if (set != null) {
            this.grants.addAll(set);
        }
        invalidateInfoCache();
    }

    public void setHomepage(String str) {
        this.homepage = str;
        invalidateInfoCache();
    }

    public void setIcon(String str) {
        this.icon = str;
        invalidateInfoCache();
    }

    public void setIcon64X64(String str) {
        this.icon64X64 = str;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setIncludes(List<String> list) {
        this.includes.clear();
        if (list != null) {
            this.includes.addAll(list);
        }
        clearUrlMatchCache();
        invalidateInfoCache();
    }

    public void setLastError(String str) {
        this.lastError = str;
    }

    public void setLastExecutedAt(long j) {
        this.lastExecutedAt = j;
    }

    public void setLicense(String str) {
        this.license = str;
    }

    public void setMatches(List<String> list) {
        this.matches.clear();
        if (list != null) {
            this.matches.addAll(list);
        }
        clearUrlMatchCache();
        invalidateInfoCache();
    }

    public void setMethodsUsed(Set<String> set) {
        this.methodsUsed.clear();
        if (set != null) {
            this.methodsUsed.addAll(set);
        }
    }

    public void setName(String str) {
        setName("", str);
    }

    public void setName(String str, String str2) {
        if (str == null) {
            str = "";
        }
        this.nameLocales.put(str, str2);
        invalidateInfoCache();
    }

    public void setNameLocales(Map<String, String> map) {
        this.nameLocales.clear();
        if (map != null) {
            this.nameLocales.putAll(map);
        }
        invalidateInfoCache();
    }

    public void setNamespace(String str) {
        this.namespace = str;
        invalidateInfoCache();
    }

    public void setNoFrames(boolean z) {
        this.noFrames = z;
    }

    public void setRequireIds(List<Long> list) {
        this.requireIds.clear();
        if (list != null) {
            this.requireIds.addAll(list);
        }
    }

    public void setRequires(List<String> list) {
        this.requires.clear();
        if (list != null) {
            this.requires.addAll(list);
        }
    }

    public void setResourceIds(List<Long> list) {
        this.resourceIds.clear();
        if (list != null) {
            this.resourceIds.addAll(list);
        }
    }

    public void setResources(Map<String, String> map) {
        this.resources.clear();
        if (map != null) {
            this.resources.putAll(map);
        }
        invalidateInfoCache();
    }

    public void setRunAt(String str) {
        this.runAt = str;
        invalidateInfoCache();
    }

    public void setRunIn(String str) {
        this.runIn = str;
        invalidateInfoCache();
    }

    public void setRuntimeStateFromInstalled(boolean z) {
        this.runtimeStateFromInstalled = z;
    }

    public void setScriptHash(String str) {
        this.scriptHash = str;
    }

    public void setScriptId(String str) {
        this.scriptId = str;
    }

    public void setScriptInfoIncognito(String str) {
        this.scriptInfoIncognito = str;
    }

    public void setShowToastWhenDownloading(boolean z) {
        this.showToastWhenDownloading = z;
    }

    public void setSourceContentHash(String str) {
        this.sourceContentHash = str;
    }

    public void setSourceUrl(String str) {
        this.sourceUrl = str;
    }

    public void setSupportUrl(String str) {
        this.supportUrl = str;
    }

    public void setSyntaxChecked(boolean z) {
        this.syntaxChecked = z;
    }

    public void setTags(List<String> list) {
        this.tags.clear();
        if (list != null) {
            this.tags.addAll(list);
        }
    }

    public void setTempResourceList(List<Resource> list) {
        this.pendingResourceReplacement = true;
        this.tempResourceList.clear();
        if (list != null) {
            this.tempResourceList.addAll(list);
        }
    }

    public void setUnreadable(boolean z) {
        this.unreadable = z;
    }

    public void setUpdateUrl(String str) {
        this.updateUrl = str;
        invalidateInfoCache();
    }

    public void setUpdatedAt(long j) {
        this.updatedAt = j;
    }

    public void setUsVersion(int i2) {
        this.usVersion = i2;
    }

    public void setVersion(String str) {
        this.version = str;
        invalidateInfoCache();
    }

    public boolean shouldSelect(Set<String> set, boolean z, boolean z2) {
        if (z && !this.enabled) {
            return false;
        }
        if (!TextUtils.isEmpty(this.runAt) && !d43.m4747(set) && !set.contains(this.runAt)) {
            return false;
        }
        boolean hasRunIn = hasRunIn("normal-tabs");
        boolean hasRunIn2 = hasRunIn("incognito-tabs");
        if (hasRunIn || hasRunIn2) {
            return z2 ? hasRunIn2 : hasRunIn;
        }
        return true;
    }

    public String toExportString() {
        return Base64.encodeToString(d43.f4186.m10100(this).getBytes(StandardCharsets.UTF_8), 2);
    }

    public String toHtml(Context context) {
        String htmlEncode;
        String str;
        String str2;
        String string;
        boolean z;
        String str3;
        String str4;
        String str5;
        UserScript userScript;
        StringBuilder sb = new StringBuilder();
        List<Resource> hashMismatchResources = getHashMismatchResources(context);
        boolean m4716 = d43.m4716(context);
        ox0 m4567 = d43.m4567(context);
        int color = context.getResources().getColor(m4716 ? R.color.background_dark : R.color.background);
        int parseColor = Color.parseColor(m4716 ? "#E0E0E0" : "#333333");
        int m10018 = y21.m10018(m4567.m7838(Integer.valueOf(color)).intValue());
        int m100182 = y21.m10018(m4567.m7879(Integer.valueOf(parseColor)).intValue());
        int m100183 = y21.m10018(m4567.m7844(m4567.m7855(Integer.valueOf(context.getResources().getColor(R.color.accent_color)))).intValue());
        int m100184 = y21.m10018(d43.m4483(context));
        int m100185 = y21.m10018(d43.m4485(context));
        boolean m4712 = d43.m4712(m10018, false);
        int m9985 = y21.m9985(m10018, m100182, m4712 ? 0.1f : 0.045f);
        int m99852 = y21.m9985(m10018, m100182, m4712 ? 0.7f : 0.62f);
        int m99853 = y21.m9985(m10018, m100182, m4712 ? 0.28f : 0.14f);
        int m99854 = y21.m9985(m10018, m100183, m4712 ? 0.24f : 0.12f);
        int m99855 = y21.m9985(m10018, m100184, m4712 ? 0.22f : 0.12f);
        int m99856 = y21.m9985(m10018, m100185, m4712 ? 0.22f : 0.12f);
        String m10009 = y21.m10009(m100183);
        String m100092 = y21.m10009(m10018);
        String m100093 = y21.m10009(m9985);
        String m100094 = y21.m10009(m100182);
        String m100095 = y21.m10009(m99852);
        String m100096 = y21.m10009(m99853);
        String m100097 = y21.m10009(m99854);
        String m100098 = y21.m10009(m100184);
        String m100099 = y21.m10009(m99855);
        String m1000910 = y21.m10009(m100185);
        String m1000911 = y21.m10009(m99856);
        sb.append("<!DOCTYPE html><html><head><meta charset='UTF-8'><meta name='viewport' content='width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no'><style>:root { --primary: ");
        sb.append(m10009);
        sb.append("; --bg: ");
        zw1.m10434(sb, m100092, "; --card-bg: ", m100093, "; --text: ");
        zw1.m10434(sb, m100094, "; --text-muted: ", m100095, "; --border: ");
        zw1.m10434(sb, m100096, "; --badge-bg: ", m100097, "; --danger: ");
        zw1.m10434(sb, m100098, "; --danger-bg: ", m100099, "; --success: ");
        zw1.m10434(sb, m1000910, "; --success-bg: ", m1000911, "; }body { font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Helvetica, Arial, sans-serif; padding: 12px; padding-bottom: 4px; margin: 0; background-color: var(--bg); color: var(--text); overflow-x: hidden; word-wrap: break-word; max-width: 100vw; }h2 { color: var(--text); margin: 0 0 4px 0; font-size: 1.4em; word-break: break-word; }.header-card { display: flex; align-items: center; background: var(--card-bg); padding: 16px; border-radius: 12px; box-shadow: 0 2px 8px rgba(0,0,0,0.05); margin-bottom: 16px; border: 1px solid var(--border); }.header-icon { max-width: 56px; max-height: 56px; border-radius: 8px; margin-right: 16px; flex-shrink: 0; }.header-content { flex: 1; min-width: 0; }.subtitle { color: var(--text-muted); font-size: 0.9em; margin-top: 4px; }.card { background: var(--card-bg); border-radius: 12px; padding: 16px; margin-bottom: 16px; box-shadow: 0 2px 8px rgba(0,0,0,0.05); border: 1px solid var(--border); }.card:last-child { margin-bottom: 12px; }.card-title { font-size: 1.1em; font-weight: 600; color: var(--primary); margin: 0 0 12px 0; padding-bottom: 8px; border-bottom: 1px solid var(--border); }.info-row { display: flex; flex-direction: column; margin-bottom: 12px; }.info-row:last-child { margin-bottom: 0; }.label { font-weight: 600; color: var(--text-muted); font-size: 0.85em; text-transform: uppercase; letter-spacing: 0.5px; margin-bottom: 4px; }.value { font-size: 0.95em; line-height: 1.4; word-break: break-word; }a { color: var(--primary); text-decoration: none !important; word-break: break-all; }a:hover, a:active, a:focus, a:visited { text-decoration: none !important; }.badge-container { display: flex; flex-wrap: wrap; gap: 6px; }.badge { display: inline-block; padding: 4px 10px; background: var(--badge-bg); color: var(--primary); border-radius: 16px; font-size: 0.85em; font-weight: 500; word-break: break-all; }.badge.danger { background: var(--danger-bg); color: var(--danger); }.badge.success { background: var(--success-bg); color: var(--success); }.list-item { margin-bottom: 6px; font-size: 0.9em; padding-left: 12px; position: relative; word-break: break-word; }.list-item::before { content: '•'; position: absolute; left: 0; color: var(--primary); }.card-title-row { display: flex; align-items: center; justify-content: space-between; }.manage-link { font-size: 0.8em; font-weight: 500; text-decoration: none !important; color: var(--primary); padding: 4px 8px; border: 1px solid var(--primary); border-radius: 12px; white-space: nowrap; }.manage-link:hover, .manage-link:active, .manage-link:focus { text-decoration: none !important; }</style></head><body><div class='header-card'>");
        String m4429 = d43.m4429(getIcon(), getIcon64X64());
        if (!TextUtils.isEmpty(m4429)) {
            sb.append("<img class='header-icon' src=\"");
            sb.append(TextUtils.htmlEncode(m4429));
            sb.append("\" alt='");
            sb.append(TextUtils.htmlEncode(context.getString(R.string.icon)));
            sb.append("'/>");
        }
        sb.append("<div class='header-content'><h2>");
        sb.append(TextUtils.htmlEncode(getName()));
        sb.append("</h2>");
        if (!TextUtils.isEmpty(getVersion())) {
            sb.append("<div class='subtitle'>v");
            sb.append(TextUtils.htmlEncode(getVersion()));
            sb.append(" • <span class='badge ");
            sb.append(isEnabled() ? "success" : "danger");
            sb.append("' style='padding: 2px 6px; font-size: 0.8em;'>");
            sb.append(context.getString(isEnabled() ? R.string.state_enabled : R.string.state_disabled));
            sb.append("</span></div>");
        }
        sb.append("</div></div>");
        if (getMethodsUsed().contains("GM_cookie")) {
            sb.append("<div class='card' style='border-left: 4px solid var(--danger); color: var(--danger);'>");
            sb.append(TextUtils.htmlEncode(context.getString(R.string.userscript_cookie_access_warning)));
            sb.append("</div>");
        }
        List<String> list = this.addedAccess;
        if (list != null && !list.isEmpty()) {
            sb.append("<div class='card' style='border-left: 4px solid #ff9800;'><h3 class='card-title' style='color: #ff9800;'>");
            sb.append(TextUtils.htmlEncode(context.getString(R.string.userscript_update_adds_access)));
            sb.append("</h3>");
            for (String str6 : list) {
                sb.append("<div class='list-item'>");
                sb.append(TextUtils.htmlEncode(str6));
                sb.append("</div>");
            }
            sb.append("</div>");
        }
        if (!TextUtils.isEmpty(getLastError()) || !this.warnings.isEmpty() || !hashMismatchResources.isEmpty()) {
            f30.m5289(sb, "<div class='card' style='border-left: 4px solid #f44336;'><h3 class='card-title' style='color: #f44336;'>", context, R.string.title_error, "</h3>");
            if (!TextUtils.isEmpty(getLastError())) {
                f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.last_error, "</div><div class='value' style='color: #f44336;'>");
                sb.append(TextUtils.htmlEncode(getLastError()));
                sb.append("</div></div>");
            }
            if (!this.warnings.isEmpty() || !hashMismatchResources.isEmpty()) {
                if (!TextUtils.isEmpty(getLastError())) {
                    sb.append("<div style='height:12px;'></div>");
                }
                f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.title_warning, "</div><div class='value'>");
                for (UserScriptLog userScriptLog : this.warnings) {
                    sb.append("<div class='list-item' style='color:#ff9800;'>");
                    if (!TextUtils.isEmpty(userScriptLog.getLevel())) {
                        sb.append("<strong>[");
                        sb.append(TextUtils.htmlEncode(userScriptLog.getLevel()));
                        sb.append("]</strong> ");
                    }
                    if (!TextUtils.isEmpty(userScriptLog.getMethod())) {
                        sb.append("<em>");
                        sb.append(TextUtils.htmlEncode(userScriptLog.getMethod()));
                        sb.append("</em>: ");
                    }
                    if (!TextUtils.isEmpty(userScriptLog.getMessage())) {
                        sb.append(TextUtils.htmlEncode(userScriptLog.getMessage()));
                    }
                    if (!TextUtils.isEmpty(userScriptLog.getUrl())) {
                        sb.append(" <span style='color: #999; font-size: 0.85em;'>(");
                        sb.append(TextUtils.htmlEncode(userScriptLog.getUrl()));
                        sb.append(")</span>");
                    }
                    if (!TextUtils.isEmpty(userScriptLog.getTempText())) {
                        sb.append(" ");
                        sb.append(userScriptLog.getTempText());
                    }
                    sb.append("</div>");
                }
                for (Resource resource : hashMismatchResources) {
                    sb.append("<div class='list-item' style='color:#ff9800;'><strong>[");
                    sb.append(TextUtils.htmlEncode(UserScriptLog.LEVEL_ERROR));
                    sb.append("]</strong> <em>");
                    sb.append(TextUtils.htmlEncode(context.getString(R.string.userscript_parse)));
                    sb.append("</em>: ");
                    sb.append(TextUtils.htmlEncode(context.getString(R.string.userscript_resource_hash_mismatch)));
                    String hashMismatchResourceName = getHashMismatchResourceName(resource);
                    if (!TextUtils.isEmpty(hashMismatchResourceName)) {
                        sb.append(": <strong>");
                        sb.append(TextUtils.htmlEncode(hashMismatchResourceName));
                        sb.append("</strong>");
                    }
                    if (!TextUtils.isEmpty(resource.getUrl())) {
                        sb.append(" <span style='color: #999; font-size: 0.85em;'>(");
                        sb.append(TextUtils.htmlEncode(resource.getUrl()));
                        sb.append(")</span>");
                    }
                    sb.append("</div>");
                }
                sb.append("</div></div>");
            }
            sb.append("</div>");
        }
        List<String> compatible = getCompatible();
        List<String> incompatible = getIncompatible();
        String contributionUrl = getContributionUrl();
        String contributionAmount = getContributionAmount();
        if (!TextUtils.isEmpty(getDescription()) || !TextUtils.isEmpty(getAuthor()) || !TextUtils.isEmpty(getCopyright()) || !TextUtils.isEmpty(getNamespace()) || !TextUtils.isEmpty(getLicense()) || !compatible.isEmpty() || !incompatible.isEmpty()) {
            f30.m5289(sb, "<div class='card'><h3 class='card-title'>", context, R.string.information, "</h3>");
            if (!TextUtils.isEmpty(getDescription())) {
                f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.description, "</div><div class='value'>");
                sb.append(TextUtils.htmlEncode(getDescription()));
                sb.append("</div></div>");
            }
            if (!TextUtils.isEmpty(getAuthor())) {
                f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.author, "</div><div class='value'>");
                sb.append(TextUtils.htmlEncode(getAuthor()));
                sb.append("</div></div>");
            }
            if (!TextUtils.isEmpty(getCopyright())) {
                sb.append("<div class='info-row'><div class='label'>");
                sb.append(TextUtils.htmlEncode(context.getString(R.string.copyright)));
                sb.append("</div><div class='value'>");
                sb.append(TextUtils.htmlEncode(getCopyright()));
                sb.append("</div></div>");
            }
            if (!TextUtils.isEmpty(getNamespace())) {
                f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.namespace, "</div><div class='value'>");
                sb.append(TextUtils.htmlEncode(getNamespace()));
                sb.append("</div></div>");
            }
            if (!TextUtils.isEmpty(getLicense())) {
                f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.license, "</div><div class='value'>");
                sb.append(TextUtils.htmlEncode(getLicense()));
                sb.append("</div></div>");
            }
            appendMetadataList(sb, context.getString(R.string.userscript_compatible), compatible);
            appendMetadataList(sb, context.getString(R.string.userscript_incompatible), incompatible);
            sb.append("</div>");
        }
        if (!TextUtils.isEmpty(getHomepage()) || !TextUtils.isEmpty(getSupportUrl()) || !TextUtils.isEmpty(getSourceUrl()) || !TextUtils.isEmpty(getUpdateUrl()) || !TextUtils.isEmpty(getDownloadUrl()) || !TextUtils.isEmpty(contributionUrl) || !TextUtils.isEmpty(contributionAmount)) {
            sb.append("<div class='card'>");
            sb.append("<h3 class='card-title'>");
            sb.append(TextUtils.htmlEncode(context.getString(R.string.urls)));
            sb.append("</h3>");
            if (!TextUtils.isEmpty(getHomepage())) {
                f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.home, "</div>");
                appendUrlValue(sb, getHomepage());
            }
            if (!TextUtils.isEmpty(getSupportUrl())) {
                f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.support_url, "</div>");
                appendUrlValue(sb, getSupportUrl());
            }
            if (!TextUtils.isEmpty(getSourceUrl())) {
                f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.source_url, "</div>");
                appendUrlValue(sb, getSourceUrl());
            }
            if (!TextUtils.isEmpty(getUpdateUrl())) {
                f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.update_url, "</div>");
                appendUrlValue(sb, getUpdateUrl());
            }
            if (!TextUtils.isEmpty(getDownloadUrl())) {
                f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.download_url, "</div>");
                appendUrlValue(sb, getDownloadUrl());
            }
            if (!TextUtils.isEmpty(contributionUrl) || !TextUtils.isEmpty(contributionAmount)) {
                sb.append("<div class='info-row'><div class='label'>");
                sb.append(TextUtils.htmlEncode(context.getString(R.string.userscript_contribution)));
                sb.append("</div><div class='value'>");
                if (!TextUtils.isEmpty(contributionUrl)) {
                    if (isWebUrl(contributionUrl)) {
                        sb.append("<a href='");
                        sb.append(TextUtils.htmlEncode(contributionUrl));
                        sb.append("'>");
                        sb.append(TextUtils.htmlEncode(contributionUrl));
                        htmlEncode = "</a>";
                    } else {
                        htmlEncode = TextUtils.htmlEncode(contributionUrl);
                    }
                    sb.append(htmlEncode);
                }
                if (!TextUtils.isEmpty(contributionAmount)) {
                    sb.append(TextUtils.isEmpty(contributionUrl) ? "" : " (");
                    sb.append(TextUtils.htmlEncode(contributionAmount));
                    sb.append(TextUtils.isEmpty(contributionUrl) ? "" : ")");
                }
                sb.append("</div></div>");
            }
            sb.append("</div>");
        }
        sb.append("<div class='card'>");
        sb.append("<h3 class='card-title'>");
        sb.append(context.getString(R.string.run_at));
        f30.m5289(sb, " & ", context, R.string.tags, "</h3>");
        if (!TextUtils.isEmpty(getRunAt()) || !TextUtils.isEmpty(getRunIn()) || isNoFrames()) {
            sb.append("<div class='badge-container' style='margin-bottom: 12px;'>");
            if (!TextUtils.isEmpty(getRunAt())) {
                sb.append("<span class='badge'>");
                sb.append(TextUtils.htmlEncode(getRunAt()));
                sb.append("</span>");
            }
            if (!TextUtils.isEmpty(getRunIn())) {
                sb.append("<span class='badge'>");
                sb.append(TextUtils.htmlEncode(getRunIn()));
                sb.append("</span>");
            }
            if (isNoFrames()) {
                f30.m5289(sb, "<span class='badge'>", context, R.string.no_frames, "</span>");
            }
            sb.append("</div>");
        }
        if (!getTags().isEmpty()) {
            f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.tags, "</div>");
            sb.append("<div class='badge-container'>");
            for (Iterator<String> it = getTags().iterator(); it.hasNext(); it = it) {
                String next = it.next();
                sb.append("<span class='badge'>");
                sb.append(TextUtils.htmlEncode(next));
                sb.append("</span>");
            }
            sb.append("</div></div>");
        }
        sb.append("<div style='display: flex; flex-wrap: wrap; gap: 16px; margin-top: 12px;'>");
        sb.append("<div style='flex: 1; min-width: 120px;'><div class='label'>");
        sb.append(context.getString(R.string.last_executed));
        sb.append("</div><div class='value'>");
        if (getLastExecutedAt() > 0) {
            str2 = "<span class='badge'>";
            str = "<div class='badge-container'>";
            string = d43.m4246(getLastExecutedAt(), false);
        } else {
            str = "<div class='badge-container'>";
            str2 = "<span class='badge'>";
            string = context.getString(R.string.never);
        }
        vs1.m9756(sb, string, "</div></div>", "<div style='flex: 1; min-width: 120px;'><div class='label'>");
        sb.append(context.getString(R.string.execution_count));
        sb.append("</div><div class='value'>");
        sb.append(getExecutionCount());
        sb.append("</div></div>");
        sb.append("</div>");
        if (getId() > 0) {
            sb.append("<div style='display: flex; flex-wrap: wrap; gap: 16px; margin-top: 12px;'>");
            sb.append("<div style='flex: 1; min-width: 120px;'><div class='label'>");
            sb.append(context.getString(R.string.created));
            sb.append("</div><div class='value'>");
            z = false;
            sb.append(d43.m4246(getCreatedAt(), false));
            sb.append("</div></div>");
            f30.m5289(sb, "<div style='flex: 1; min-width: 120px;'><div class='label'>", context, R.string.updated, "</div><div class='value'>");
            sb.append(d43.m4246(getUpdatedAt(), false));
            sb.append("</div></div>");
            sb.append("</div>");
        } else {
            z = false;
        }
        sb.append("</div>");
        boolean runsOnEverySite = runsOnEverySite();
        if (runsOnEverySite || !getMatches().isEmpty() || !getExcludes().isEmpty() || !getIncludes().isEmpty() || !getExcludeMatches().isEmpty()) {
            sb.append("<div class='card'>");
            sb.append("<h3 class='card-title'>");
            sb.append(context.getString(R.string.matches));
            f30.m5289(sb, " & ", context, R.string.excludes, "</h3>");
            if (runsOnEverySite) {
                sb.append("<div class='info-row'><div class='value' style='color: #f44336;'><strong>");
                sb.append(TextUtils.htmlEncode(context.getString(R.string.userscript_runs_on_every_site)));
                sb.append("</strong></div></div>");
            }
            if (!getMatches().isEmpty()) {
                f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.matches, "</div><div class='value'>");
                for (String str7 : getMatches()) {
                    sb.append("<div class='list-item'>");
                    sb.append(TextUtils.htmlEncode(str7));
                    sb.append("</div>");
                }
                sb.append("</div></div>");
            }
            if (!getIncludes().isEmpty()) {
                f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.includes, "</div><div class='value'>");
                for (String str8 : getIncludes()) {
                    sb.append("<div class='list-item'>");
                    sb.append(TextUtils.htmlEncode(str8));
                    sb.append("</div>");
                }
                sb.append("</div></div>");
            }
            if (!getExcludes().isEmpty()) {
                f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.excludes, "</div><div class='value'>");
                for (String str9 : getExcludes()) {
                    sb.append("<div class='list-item'>");
                    sb.append(TextUtils.htmlEncode(str9));
                    sb.append("</div>");
                }
                sb.append("</div></div>");
            }
            if (!getExcludeMatches().isEmpty()) {
                f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.exclude_matches, "</div><div class='value'>");
                for (String str10 : getExcludeMatches()) {
                    sb.append("<div class='list-item'>");
                    sb.append(TextUtils.htmlEncode(str10));
                    sb.append("</div>");
                }
                sb.append("</div></div>");
            }
            sb.append("</div>");
        }
        if (getMethodsUsed().isEmpty() && getGrants().isEmpty() && getGrantedPermissions().isEmpty() && getConnectUrls().isEmpty() && getAllowedHosts().isEmpty() && getDeniedHosts().isEmpty()) {
            userScript = this;
        } else {
            sb.append("<div class='card'>");
            sb.append("<div class='card-title-row' style='margin-bottom: 10px;'><h3 class='card-title' style='border-bottom:none; margin-bottom: 0; padding-bottom:0;'>");
            sb.append(context.getString(R.string.permissions));
            sb.append("</h3>");
            sb.append("<a class='manage-link' href='permissions://manage'>⚙ ");
            sb.append(context.getString(R.string.manage_permissions));
            sb.append("</a></div>");
            sb.append("<div style='border-bottom: 1px solid var(--border); margin-bottom: 12px;'></div>");
            if (getMethodsUsed().isEmpty()) {
                str3 = "</span>";
                str4 = str2;
                str5 = str;
            } else {
                f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.methods_used, "</div>");
                str5 = str;
                sb.append(str5);
                boolean z2 = (isMenuUsed() && isMenuOptional()) ? true : z;
                for (String str11 : getMethodsUsed()) {
                    if (z2 && "GM_registerMenuCommand".equalsIgnoreCase(str11)) {
                        str11 = context.getString(R.string.userscript_menu_command_optional);
                    }
                    String str12 = str2;
                    sb.append(str12);
                    sb.append(TextUtils.htmlEncode(str11));
                    sb.append("</span>");
                    str2 = str12;
                }
                str3 = "</span>";
                str4 = str2;
                sb.append("</div></div>");
            }
            if (!getGrants().isEmpty()) {
                f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.permissions_requested, "</div>");
                sb.append(str5);
                for (String str13 : getGrants()) {
                    sb.append(str4);
                    sb.append(TextUtils.htmlEncode(str13));
                    sb.append(str3);
                }
                sb.append("</div></div>");
            }
            if (!getGrantedPermissions().isEmpty()) {
                f30.m5289(sb, "<div class='info-row'><div class='label' style='color:#4caf50;'>", context, R.string.permissions_granted, "</div>");
                sb.append(str5);
                if (getGrantedPermissions().contains("*")) {
                    f30.m5289(sb, "<span class='badge success'>", context, R.string.all, str3);
                } else {
                    for (Iterator<String> it2 = getGrantedPermissions().iterator(); it2.hasNext(); it2 = it2) {
                        String next2 = it2.next();
                        sb.append("<span class='badge success'>");
                        sb.append(TextUtils.htmlEncode(next2));
                        sb.append(str3);
                    }
                }
                sb.append("</div></div>");
            }
            if (!getMethodsUsed().isEmpty() && !getGrantedPermissions().contains("*")) {
                ArrayList arrayList = new ArrayList();
                Iterator<String> it3 = getMethodsUsed().iterator();
                while (it3.hasNext()) {
                    String next3 = it3.next();
                    Iterator<String> it4 = it3;
                    if (!"GM_info".equals(next3) && !getGrantedPermissions().contains(next3)) {
                        arrayList.add(next3);
                    }
                    it3 = it4;
                }
                if (!arrayList.isEmpty()) {
                    f30.m5289(sb, "<div class='info-row'><div class='label' style='color:#f44336;'>", context, R.string.permissions_missing, "</div>");
                    sb.append(str5);
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        String str14 = (String) it5.next();
                        sb.append("<span class='badge danger'>");
                        sb.append(TextUtils.htmlEncode(str14));
                        sb.append(str3);
                    }
                    sb.append("</div></div>");
                }
            }
            userScript = this;
            userScript.appendNetworkHosts(context, sb);
            sb.append("</div>");
        }
        if (!userScript.getRequires().isEmpty() || !userScript.getResources().isEmpty() || !userScript.getAntiFeatures().isEmpty()) {
            sb.append("<div class='card'>");
            sb.append("<h3 class='card-title'>");
            sb.append(context.getString(R.string.resources));
            sb.append("</h3>");
            if (!userScript.getRequires().isEmpty()) {
                f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.requires, "</div><div class='value'>");
                for (String str15 : userScript.getRequires()) {
                    sb.append("<div class='list-item'>");
                    sb.append(TextUtils.htmlEncode(str15));
                    sb.append("</div>");
                }
                sb.append("</div></div>");
            }
            if (!userScript.getResources().isEmpty()) {
                f30.m5289(sb, "<div class='info-row'><div class='label'>", context, R.string.resources, "</div><div class='value'>");
                for (Map.Entry<String, String> entry : userScript.getResources().entrySet()) {
                    sb.append("<div class='list-item'><strong>");
                    sb.append(TextUtils.htmlEncode(entry.getKey()));
                    sb.append("</strong>: ");
                    sb.append(TextUtils.htmlEncode(entry.getValue()));
                    sb.append("</div>");
                }
                sb.append("</div></div>");
            }
            if (!userScript.getAntiFeatures().isEmpty()) {
                f30.m5289(sb, "<div class='info-row'><div class='label' style='color:#f44336;'>", context, R.string.anti_features, "</div><div class='value'>");
                for (Map.Entry<String, String> entry2 : userScript.getAntiFeatures().entrySet()) {
                    sb.append("<div class='list-item'><strong>");
                    sb.append(TextUtils.htmlEncode(entry2.getKey()));
                    sb.append("</strong>: ");
                    sb.append(TextUtils.htmlEncode(entry2.getValue()));
                    sb.append("</div>");
                }
                sb.append("</div></div>");
            }
            sb.append("</div>");
        }
        sb.append("</body></html>");
        return sb.toString();
    }

    public String toString() {
        return "UserScript{usVersion=" + this.usVersion + ", id=" + this.id + ", scriptId='" + this.scriptId + "', nameLocales=" + this.nameLocales + ", descriptionLocales=" + this.descriptionLocales + ", antiFeaturesLocales=" + this.antiFeaturesLocales + ", namespace='" + this.namespace + "', version='" + this.version + "', copyright='" + this.copyright + "', author='" + this.author + "', homepage='" + this.homepage + "', icon='" + this.icon + "', icon64X64='" + this.icon64X64 + "', updateUrl='" + this.updateUrl + "', downloadUrl='" + this.downloadUrl + "', supportUrl='" + this.supportUrl + "', runAt='" + this.runAt + "', runIn='" + this.runIn + "', sourceUrl='" + this.sourceUrl + "', content='" + this.content + "', enabled=" + this.enabled + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", lastExecutedAt=" + this.lastExecutedAt + ", matches=" + this.matches + ", excludes=" + this.excludes + ", includes=" + this.includes + ", excludeMatches=" + this.excludeMatches + ", grants=" + this.grants + ", resources=" + this.resources + ", requires=" + this.requires + ", connectUrls=" + this.connectUrls + ", resourceIds=" + this.resourceIds + ", requireIds=" + this.requireIds + ", sourceContentHash='" + this.sourceContentHash + "', scriptHash='" + this.scriptHash + "', license='" + this.license + "', executionCount=" + this.executionCount + ", lastError='" + this.lastError + "', tags=" + this.tags + ", noFrames=" + this.noFrames + ", warnings=" + this.warnings + ", methodsUsed=" + this.methodsUsed + ", grantedPermissions=" + this.grantedPermissions + '}';
    }
}

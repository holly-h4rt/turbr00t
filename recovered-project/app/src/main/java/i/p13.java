package i;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.aspsine.multithreaddownload.core.Pair;
import com.google.firebase.messaging.Constants;
import com.turbr00t.idm.R;
import i.ab2;
import idm.internet.download.manager.userscript.Resource;
import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.UserScriptLog;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.helper.HttpConnection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class p13 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final Pattern f11462;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final Pattern f11466;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final Pattern f11467;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final List f11468;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final Map f11469;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Pattern f11471 = Pattern.compile("(?m)//\\s*==UserScript==\\s*(?:\\r?\\n)?([\\s\\S]*?)(?:\\r?\\n)?//\\s*==/UserScript==", 2);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final Pattern f11470 = Pattern.compile("(?m)//\\s*==UserScript==\\s*(?:\\r?\\n)?([\\s\\S]*?)(?:\\r?\\n)?//\\s*==/?UserScript==", 2);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final Pattern f11472 = Pattern.compile("^[\\t ]*//[\\t ]*@([A-Za-z0-9_\\-]+)(?::([A-Za-z0-9_\\-]+))?(?:[\\t \\u00A0\\u1680\\u2000-\\u200A\\u202F\\u205F\\u3000]+([^\\r\\n]*))?\\r?$", 8);

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final Pattern f11465 = Pattern.compile("^[\\t ]*//[\\t ]*@(?:match|include)(?![A-Za-z0-9_\\-])", 10);

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final Pattern f11463 = Pattern.compile("\\s+");

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final Pattern f11464 = Pattern.compile("GM[_.]registerMenuCommand[\\t \\p{Zs}]+optional", 2);

    static {
        List<n13> asList = Arrays.asList(new n13("GM", "addElement"), new n13("GM", "addStyle"), new n13("GM", "download"), new n13("GM", "downloadAndMerge"), new n13("GM", "multiDownload"), new n13("GM", "getResourceText"), new n13("GM", "getResourceUrl"), new n13("GM", "log"), new n13("GM", "notification"), new n13("GM", "openInTab"), new n13("GM", "registerMenuCommand"), new n13("GM", "unregisterMenuCommand"), new n13("GM", "setClipboard"), new n13("GM", "getTab"), new n13("GM", "saveTab"), new n13("GM", "getTabs"), new n13("GM", "setValue"), new n13("GM", "getValue"), new n13("GM", "deleteValue"), new n13("GM", "listValues"), new n13("GM", "setValues"), new n13("GM", "getValues"), new n13("GM", "deleteValues"), new n13("GM", "addValueChangeListener"), new n13("GM", "removeValueChangeListener"), new n13("GM", "xmlhttpRequest"), new n13("GM", "webRequest"), new n13("GM", "cookie.list"), new n13("GM", "cookie.set"), new n13("GM", "cookie.delete"), new n13("GM", "audio.setMute"), new n13("GM", "audio.getState"), new n13("GM", "audio.addStateChangeListener"), new n13("GM", "audio.removeStateChangeListener"), new n13("window", "close"), new n13("window", "focus"), new n13("window", "addEventListener"), new n13("window", "removeEventListener"), new n13("unsafeWindow", "close"), new n13("unsafeWindow", "focus"), new n13("unsafeWindow", "addEventListener"), new n13("unsafeWindow", "removeEventListener"), new n13("", "addEventListener"), new n13("", "removeEventListener"));
        f11468 = asList;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (n13 n13Var : asList) {
            if ("GM".equals(n13Var.f9964)) {
                String str = n13Var.f9963.split("\\.")[0];
                if (!linkedHashMap.containsKey("GM_" + str)) {
                    linkedHashMap.put(f30.m5292("GM_", str), Pattern.compile(vs1.m9730("(?<![A-Za-z0-9_$])(?:GM_", str, "|GM\\s*\\.\\s*", str, ")(?![A-Za-z0-9_$])"), 2));
                }
            }
        }
        f11469 = Collections.unmodifiableMap(linkedHashMap);
        f11466 = Pattern.compile("\\b(?:GM_info|GM\\s*\\.\\s*info)\\b");
        f11467 = Pattern.compile("(?<![A-Za-z0-9_$.])(?:window|unsafeWindow)\\s*\\.\\s*(close|focus|addEventListener|removeEventListener)\\s*\\(");
        f11462 = Pattern.compile("(?<![A-Za-z0-9_$])(?:UserScriptAPI\\b|getiScriptToken\\b|GM_icheckPermission\\b|[A-Za-z_$][A-Za-z0-9_$]*\\s*\\[\\s*(['\"])(?:UserScriptAPI|getiScriptToken|GM_icheckPermission)\\1\\s*])");
    }

    public static String O(String str) {
        char charAt;
        int length = str.length();
        int i2 = 0;
        while (i2 < length && (((charAt = str.charAt(i2)) >= '\t' && charAt <= '\r') || Character.isSpaceChar(charAt) || charAt == 65279)) {
            i2++;
        }
        while (length > i2) {
            int i3 = length - 1;
            char charAt2 = str.charAt(i3);
            if ((charAt2 < '\t' || charAt2 > '\r') && !Character.isSpaceChar(charAt2) && charAt2 != 65279) {
                break;
            }
            length = i3;
        }
        return str.substring(i2, length);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static boolean m8032(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.matches("^https?://.*") && (!m8036(str) || str.indexOf(44, 5) < 5)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        return (str.toLowerCase(locale).startsWith("file:") || str.toLowerCase(locale).startsWith("javascript:")) ? false : true;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static fd1 m8033(String str) {
        int indexOf = str.indexOf(44);
        if (indexOf < 0) {
            mw.m7326("Malformed data URL");
            return null;
        }
        String substring = str.substring(5, indexOf);
        String substring2 = str.substring(indexOf + 1);
        String[] split = substring.split(";", -1);
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        String str2 = "";
        boolean z2 = false;
        for (int i2 = 0; i2 < split.length; i2++) {
            String str3 = split[i2];
            if ("base64".equalsIgnoreCase(str3)) {
                z2 = true;
            } else if (i2 == 0) {
                str2 = str3;
            } else if (!str3.isEmpty()) {
                arrayList.add(str3);
            }
        }
        StringBuilder sb = new StringBuilder();
        if (str2.isEmpty()) {
            sb.append("text/plain");
            if (arrayList.isEmpty()) {
                arrayList.add("charset=US-ASCII");
            }
        } else {
            sb.append(str2);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str4 = (String) it.next();
            sb.append(';');
            sb.append(str4);
        }
        return new fd1(sb.toString(), z2 ? Base64.decode(new String(m8058(substring2), StandardCharsets.US_ASCII), 0) : m8058(substring2), z, 21);
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x057c  */
    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static UserScript m8034(Context context, String str, String str2, xw0 xw0Var, AtomicReference atomicReference, UserScript userScript, du2 du2Var) {
        String uuid;
        String sb;
        xw0 xw0Var2;
        UserScript userScript2;
        boolean z;
        Object obj;
        if (!xw0Var.isCancelled()) {
            String trim = str != null ? str.trim() : str;
            if (TextUtils.isEmpty(trim)) {
                throw new Exception("Script content is empty");
            }
            UserScript userScript3 = new UserScript();
            userScript3.setSourceUrl(str2);
            String m8045 = m8045(trim);
            if (m8045 == null) {
                throw new Exception("No userscript metadata block found. Scripts must start with:\n// ==UserScript==\n// @name Script Name\n// @match *://*/*\n// ==/UserScript==");
            }
            m8057(userScript3, m8045, str2);
            if (TextUtils.isEmpty(userScript3.getNameLocales().get(""))) {
                throw new Exception("Script name (@name) is required");
            }
            if (TextUtils.isEmpty(userScript3.getNamespace())) {
                userScript3.setNamespace("default");
            }
            if (TextUtils.isEmpty(userScript3.getVersion())) {
                userScript3.setVersion("1.0");
            }
            if (!TextUtils.isEmpty(userScript3.getRunAt())) {
                String lowerCase = userScript3.getRunAt().toLowerCase(Locale.ROOT);
                String[] strArr = {"document-start", "document-body", "document-end", "document-idle", UserScript.RUN_AT_CONTEXT_MENU};
                for (int i2 = 0; i2 < 5; i2++) {
                    if (lowerCase.equals(strArr[i2])) {
                        userScript3.setRunAt(lowerCase);
                        break;
                    }
                }
                userScript3.addWarning(UserScriptLog.LEVEL_INFO, "parse", "Invalid @run-at value: " + userScript3.getRunAt() + ", using document-idle", "");
                userScript3.getRunAt();
            }
            userScript3.setRunAt("document-idle");
            if (userScript != null) {
                uuid = userScript.getScriptId();
            } else {
                String namespace = userScript3.getNamespace();
                String str3 = userScript3.getNameLocales().get("");
                uuid = ((TextUtils.isEmpty(namespace) || "default".equalsIgnoreCase(namespace) || TextUtils.isEmpty(str3)) ? UUID.nameUUIDFromBytes(trim.getBytes(StandardCharsets.UTF_8)) : UUID.nameUUIDFromBytes(f30.m5296(namespace, ":", str3).getBytes(StandardCharsets.UTF_8))).toString();
            }
            userScript3.setScriptId(uuid);
            ArrayList m8038 = m8038(trim);
            Set<String> methodsUsed = userScript3.getMethodsUsed();
            if (TextUtils.isEmpty(trim)) {
                sb = trim;
            } else {
                m8043(trim, m8038, methodsUsed);
                Matcher matcher = f11467.matcher(trim);
                StringBuilder sb2 = new StringBuilder();
                int i3 = 0;
                while (matcher.find()) {
                    if (!m8039(matcher.start(), m8038)) {
                        String group = matcher.group(1);
                        if ("close".equals(group) || "focus".equals(group)) {
                            methodsUsed.add("window." + group);
                        }
                        sb2.append((CharSequence) trim, i3, matcher.start());
                        sb2.append(group);
                        sb2.append("x(");
                        i3 = matcher.end();
                    }
                }
                sb2.append((CharSequence) trim, i3, trim.length());
                sb = sb2.toString();
            }
            userScript3.setContent(sb);
            userScript3.setSourceContentHash(d43.m4359(trim));
            userScript3.setScriptHash(d43.m4359(userScript3.getContent()));
            if (du2Var != null) {
                Object obj2 = du2Var.f4618;
                if (obj2 != null && !((Set) obj2).add(userScript3.getScriptId())) {
                    throw new Exception(context.getString(R.string.userscript_already_exists));
                }
                Object obj3 = du2Var.f4619;
                if (obj3 != null && !((Set) obj3).add(userScript3.getSourceContentHash())) {
                    throw new Exception(context.getString(R.string.userscript_already_exists));
                }
            }
            userScript3.setCreatedAt(System.currentTimeMillis());
            userScript3.setUpdatedAt(userScript3.getCreatedAt());
            userScript3.getMethodsUsed().addAll(userScript3.getGrants());
            userScript3.getMethodsUsed().remove("none");
            userScript3.getMethodsUsed().remove("unsafeWindow");
            for (String str4 : userScript3.getGrants()) {
                if (userScript3.getMethodsUsed().contains(str4)) {
                    userScript3.getGrantedPermissions().add(str4);
                }
            }
            String name = userScript3.getName();
            ArrayList arrayList = new ArrayList();
            for (String str5 : userScript3.getMethodsUsed()) {
                if (!"GM_info".equals(str5) && !userScript3.getGrants().contains(str5)) {
                    arrayList.add(new UserScriptLog(userScript3.getScriptId(), name, UserScriptLog.LEVEL_ERROR, "parse", context.getString(R.string.userscript_method_used_without_grant, str5), "").setTempText("<a href='permissions://manage'>" + TextUtils.htmlEncode(context.getString(R.string.userscript_fix_it)) + "</a>"));
                }
            }
            for (String str6 : userScript3.getConnectUrls()) {
                int m6884 = lt2.m6884(str6);
                if (m6884 != 0) {
                    arrayList.add(new UserScriptLog(userScript3.getScriptId(), name, UserScriptLog.LEVEL_ERROR, "parse", context.getString(R.string.userscript_connect_ignored, str6, context.getString(m6884 == 2 ? R.string.userscript_host_reason_tld : R.string.userscript_host_reason_invalid)), ""));
                }
            }
            if (userScript3.isNetworkUsed()) {
                List<String> connectUrls = userScript3.getConnectUrls();
                if (connectUrls != null) {
                    Iterator<String> it = connectUrls.iterator();
                    while (it.hasNext()) {
                        if (lt2.m6908(it.next()) != null) {
                            break;
                        }
                    }
                }
                arrayList.add(new UserScriptLog(userScript3.getScriptId(), name, UserScriptLog.LEVEL_ERROR, "parse", context.getString(R.string.userscript_network_without_hosts), "").setTempText("<a href='permissions://manage'>" + TextUtils.htmlEncode(context.getString(R.string.userscript_fix_it)) + "</a>"));
            }
            if (!arrayList.isEmpty()) {
                userScript3.prependWarnings(arrayList);
            }
            m8049(userScript3, trim, m8038, str2);
            userScript3.setTempResourceList(Collections.EMPTY_LIST);
            int size = userScript3.getResources().size() + userScript3.getRequires().size();
            List<Resource> synchronizedList = Collections.synchronizedList(new ArrayList(size));
            if (!xw0Var.isCancelled()) {
                if (size <= 0) {
                    xw0Var2 = xw0Var;
                    userScript2 = userScript3;
                } else {
                    if (userScript != null && ((userScript3.getSourceContentHash() != null && userScript3.getSourceContentHash().equals(userScript.getSourceContentHash())) || (userScript3.getScriptHash() != null && userScript3.getScriptHash().equals(userScript.getScriptHash())))) {
                        userScript3.setId(userScript.getId());
                        userScript3.setContent(userScript.getContent());
                        userScript3.setScriptHash(userScript.getScriptHash());
                        userScript3.clearPendingResources();
                        userScript3.getMethodsUsed().addAll(userScript.getMethodsUsed());
                        return userScript3;
                    }
                    Iterator<String> it2 = userScript3.getRequires().iterator();
                    int i4 = 0;
                    while (it2.hasNext()) {
                        List<Resource> list = synchronizedList;
                        UserScript userScript4 = userScript3;
                        m8041(userScript4, list, null, it2.next(), UserScript.RESOURCE_TYPE_REQUIRE, i4, 3, xw0Var, atomicReference);
                        userScript3 = userScript4;
                        synchronizedList = list;
                        i4++;
                    }
                    List<Resource> list2 = synchronizedList;
                    userScript2 = userScript3;
                    for (Map.Entry<String, String> entry : userScript2.getResources().entrySet()) {
                        m8041(userScript2, list2, entry.getKey(), entry.getValue(), UserScript.RESOURCE_TYPE_RESOURCE, -1, 3, xw0Var, atomicReference);
                    }
                    xw0Var2 = xw0Var;
                    m8050(xw0Var2);
                    userScript2.setTempResourceList(list2);
                    for (Resource resource : list2) {
                        if (UserScript.RESOURCE_TYPE_REQUIRE.equals(resource.getType()) && !resource.isHashMismatch() && !TextUtils.isEmpty(resource.getContent())) {
                            ArrayList m80382 = m8038(resource.getContent());
                            m8043(resource.getContent(), m80382, userScript2.getMethodsUsed());
                            m8049(userScript2, resource.getContent(), m80382, resource.getUrl());
                        }
                    }
                }
                m8050(xw0Var2);
                ArrayList arrayList2 = new ArrayList();
                for (Resource resource2 : userScript2.getTempResourceList()) {
                    if (UserScript.RESOURCE_TYPE_REQUIRE.equals(resource2.getType()) && !resource2.isHashMismatch() && !TextUtils.isEmpty(resource2.getContent())) {
                        arrayList2.add(resource2);
                    }
                }
                arrayList2.sort(new t42(8));
                ArrayList arrayList3 = new ArrayList(arrayList2.size());
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((Resource) it3.next()).getContent());
                }
                String m6386 = k13.m6386(userScript2.getRunAt(), arrayList3, userScript2.getContent(), userScript2.isTopLevelAwait());
                String content = userScript2.getContent();
                boolean isTopLevelAwait = userScript2.isTopLevelAwait();
                StringBuilder sb3 = new StringBuilder();
                if (isTopLevelAwait) {
                    vs1.m9756(sb3, "__idmScriptContext.__idmWatchAsync((async function() {\n", content, "\n})());\n");
                } else {
                    vs1.m9756(sb3, "(function() {\n", content, "\n})();\n");
                }
                n22 m3747 = bd3.m3747(context, m6386, sb3.toString(), xw0Var2);
                if (m3747 != null && !m3747.f9969.isEmpty() && !userScript2.isTopLevelAwait()) {
                    m8050(xw0Var2);
                    Matcher m8037 = m8037(userScript2.getContent());
                    if (m8037 != null) {
                        z = false;
                        String str7 = userScript2.getContent().substring(0, m8037.start(1)) + "// @top-level-await" + (userScript2.getContent().contains("\r\n") ? "\r\n" : "\n") + userScript2.getContent().substring(m8037.start(1));
                        n22 m37472 = bd3.m3747(context, k13.m6386(userScript2.getRunAt(), arrayList3, str7, true), f30.m5296("__idmScriptContext.__idmWatchAsync((async function() {\n", str7, "\n})());\n"), xw0Var2);
                        m8050(xw0Var2);
                        if (m37472 != null && m37472.f9970.isEmpty()) {
                            userScript2.setContent(str7);
                            userScript2.setScriptHash(d43.m4359(str7));
                            m3747 = m37472;
                        }
                        userScript2.setSyntaxChecked(m3747 == null ? true : z);
                        if (m3747 != null) {
                            String str8 = m3747.f9970;
                            String str9 = m3747.f9969;
                            if (!str8.isEmpty()) {
                                throw new Exception(str9.isEmpty() ? context.getString(R.string.userscript_require_syntax_error, str8) : context.getString(R.string.userscript_syntax_error, str9));
                            }
                        }
                        m8050(xw0Var2);
                        if (du2Var != null || (obj = du2Var.f4617) == null || ((Set) obj).add(userScript2.getScriptHash())) {
                            return userScript2;
                        }
                        throw new Exception(context.getString(R.string.userscript_already_exists));
                    }
                }
                z = false;
                userScript2.setSyntaxChecked(m3747 == null ? true : z);
                if (m3747 != null) {
                }
                m8050(xw0Var2);
                if (du2Var != null) {
                }
                return userScript2;
            }
        }
        return null;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static String m8035(String str, byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                return j$.util.Base64.getEncoder().encodeToString(MessageDigest.getInstance(str).digest(bArr));
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static boolean m8036(String str) {
        return str != null && str.regionMatches(true, 0, "data:", 0, 5);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static Matcher m8037(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = f11471.matcher(str);
        if (matcher.find()) {
            return matcher;
        }
        Matcher matcher2 = f11470.matcher(str);
        if (matcher2.find()) {
            return matcher2;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:97:0x0162, code lost:
    
        if (r8.equals("in") == false) goto L132;
     */
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m8038(String str) {
        int i2;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i6 = 0;
        while (i6 < length) {
            char charAt = str.charAt(i6);
            if (charAt == '\"' || charAt == '\'') {
                int i7 = i6 + 1;
                while (true) {
                    if (i7 < length) {
                        if (str.charAt(i7) == charAt) {
                            i7++;
                            break;
                        }
                        if (str.charAt(i7) == '\\' && (i2 = i7 + 1) < length) {
                            i7 = i2;
                        }
                        i7++;
                    } else {
                        break;
                    }
                }
                arrayList.add(new int[]{i6, i7});
                i6 = i7;
            } else {
                if (charAt == '`') {
                    i3 = i6 + 1;
                    while (true) {
                        if (i3 < length) {
                            if (str.charAt(i3) == '`') {
                                i3++;
                                break;
                            }
                            if (str.charAt(i3) == '\\' && i3 + 1 < length) {
                                i3 += 2;
                            } else if (str.charAt(i3) == '$' && (i4 = i3 + 1) < length && str.charAt(i4) == '{') {
                                arrayList.add(new int[]{i6, i3});
                                i3 += 2;
                                int i8 = 1;
                                while (true) {
                                    if (i3 < length) {
                                        if (i8 <= 0) {
                                            i3++;
                                            break;
                                        }
                                        char charAt2 = str.charAt(i3);
                                        if (charAt2 == '{') {
                                            i8++;
                                        } else if (charAt2 == '}') {
                                            i8--;
                                        }
                                        if (i8 > 0) {
                                            if (charAt2 == '\"' || charAt2 == '\'') {
                                                int i9 = i3 + 1;
                                                while (i9 < length && str.charAt(i9) != charAt2) {
                                                    if (str.charAt(i9) == '\\' && (i5 = i9 + 1) < length) {
                                                        i9 = i5;
                                                    }
                                                    i9++;
                                                }
                                                arrayList.add(new int[]{i3, Math.min(i9 + 1, length)});
                                                i3 = i9;
                                            }
                                            i3++;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                                i6 = i3;
                            } else {
                                i3++;
                            }
                        } else {
                            break;
                        }
                    }
                    arrayList.add(new int[]{i6, i3});
                } else if (charAt != '/' || (i3 = i6 + 1) >= length) {
                    i6++;
                } else if (str.charAt(i3) == '/') {
                    i3 = i6;
                    while (i3 < length && str.charAt(i3) != '\n') {
                        i3++;
                    }
                    arrayList.add(new int[]{i6, i3});
                } else if (str.charAt(i3) == '*') {
                    i3 = i6 + 2;
                    while (true) {
                        int i10 = i3 + 1;
                        if (i10 < length) {
                            if (str.charAt(i3) == '*' && str.charAt(i10) == '/') {
                                i3 += 2;
                                break;
                            }
                            i3 = i10;
                        } else {
                            break;
                        }
                    }
                    arrayList.add(new int[]{i6, i3});
                } else {
                    int i11 = i6 - 1;
                    while (i11 >= 0 && Character.isWhitespace(str.charAt(i11))) {
                        i11--;
                    }
                    if (i11 >= 0) {
                        char charAt3 = str.charAt(i11);
                        if (Character.isLetterOrDigit(charAt3) || charAt3 == ')' || charAt3 == ']' || charAt3 == '}') {
                            int i12 = i11;
                            while (i12 >= 0 && Character.isLetterOrDigit(str.charAt(i12))) {
                                i12--;
                            }
                            String substring = str.substring(i12 + 1, i11 + 1);
                            if (!substring.equals("return")) {
                                if (!substring.equals("typeof")) {
                                    if (!substring.equals("case")) {
                                        if (!substring.equals("yield")) {
                                            if (!substring.equals("throw")) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    while (true) {
                        boolean z = false;
                        while (true) {
                            if (i3 >= length) {
                                break;
                            }
                            char charAt4 = str.charAt(i3);
                            if (charAt4 == '\\' && i3 + 1 < length) {
                                i3 += 2;
                            } else if (charAt4 != '[') {
                                if (charAt4 != ']') {
                                    if (charAt4 == '/' && !z) {
                                        do {
                                            i3++;
                                            if (i3 >= length) {
                                                break;
                                            }
                                        } while (Character.isLetter(str.charAt(i3)));
                                    } else {
                                        if (charAt4 == '\n') {
                                            break;
                                        }
                                        i3++;
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                i3++;
                                z = true;
                            }
                        }
                        i3++;
                    }
                    arrayList.add(new int[]{i6, i3});
                }
                i6 = i3;
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static boolean m8039(int i2, ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i3 = -1;
        int i4 = 0;
        while (i4 <= size) {
            int i5 = (i4 + size) >>> 1;
            if (((int[]) arrayList.get(i5))[0] <= i2) {
                i4 = i5 + 1;
                i3 = i5;
            } else {
                size = i5 - 1;
            }
        }
        return i3 >= 0 && i2 < ((int[]) arrayList.get(i3))[1];
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static boolean m8040(String str) {
        return !TextUtils.isEmpty(str) && str.matches("^https?://.*");
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m8041(UserScript userScript, List list, String str, String str2, String str3, int i2, int i3, xw0 xw0Var, AtomicReference atomicReference) {
        String str4;
        w52 w52Var;
        long m4484;
        try {
            try {
                m8050(xw0Var);
                int indexOf = str2.indexOf(35);
                ak0 m8047 = indexOf >= 0 ? m8047(str2.substring(indexOf + 1)) : null;
                String substring = (indexOf < 0 || (!m8036(str2) && m8047 == null)) ? str2 : str2.substring(0, indexOf);
                if (m8036(substring)) {
                    fd1 m8033 = m8033(substring);
                    m8050(xw0Var);
                    String str5 = (String) m8033.f5530;
                    m8048(list, str, substring, str3, i2, str5, (byte[]) m8033.f5531, m8046(str5), m8047);
                    return;
                }
                try {
                    URL url = new URL(substring);
                    z42 z42Var = new z42();
                    z42Var.m10302(url);
                    d43.m4308(url, z42Var, d43.m4525(d43.f4112));
                    xm mo8060 = d43.m4589(d43.m4567(d43.f4112).m7973()).mo8060(z42Var.m10313());
                    atomicReference.set(mo8060);
                    try {
                        m8050(xw0Var);
                        w52Var = mo8060.execute();
                        try {
                            m8050(xw0Var);
                            try {
                                if (!w52Var.mo8329()) {
                                    throw new Exception("HTTP " + w52Var.mo8313());
                                }
                                byte[] m8055 = m8055(w52Var, xw0Var);
                                m8050(xw0Var);
                                if (m8055 != null) {
                                    m4484 = m8055.length;
                                } else {
                                    m4484 = d43.m4484(w52Var, w52Var.mo8313() == 206);
                                }
                                m8048(list, str, substring, str3, i2, d43.m4471(substring, w52Var, m4484, 0), m8055, m8046(w52Var.header(HttpConnection.CONTENT_TYPE)), m8047);
                                d43.m4387(w52Var);
                                while (!atomicReference.compareAndSet(mo8060, null) && atomicReference.get() == mo8060) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                d43.m4387(w52Var);
                                while (!atomicReference.compareAndSet(mo8060, null) && atomicReference.get() == mo8060) {
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        w52Var = null;
                    }
                } catch (Exception unused) {
                    m8050(xw0Var);
                    if (m8036(str2) || i3 <= 0) {
                        str4 = "Failed to download resource";
                        userScript.addWarning(UserScriptLog.LEVEL_ERROR, "parse", str4, str2);
                    } else {
                        try {
                            Thread.sleep(3333L);
                            m8041(userScript, list, str, str2, str3, i2, i3 - 1, xw0Var, atomicReference);
                        } catch (InterruptedException unused2) {
                            Thread.currentThread().interrupt();
                            throw new CancellationException("Userscript operation cancelled");
                        }
                    }
                }
            } catch (Exception unused3) {
            }
        } catch (m13 unused4) {
            str4 = "Resource is larger than 10 MB and was not downloaded";
            userScript.addWarning(UserScriptLog.LEVEL_ERROR, "parse", str4, str2);
        } catch (CancellationException e) {
            throw e;
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static String m8042(String str, boolean z) {
        int length = (!z || str.indexOf(35) < 0) ? str.length() : str.indexOf(35);
        String substring = str.substring(0, length);
        if (substring.indexOf(32) < 0 && substring.indexOf(9) < 0) {
            return str;
        }
        return f11463.matcher(substring).replaceAll("%20") + str.substring(length);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m8043(String str, ArrayList arrayList, Set set) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (Map.Entry entry : f11469.entrySet()) {
            Matcher matcher = ((Pattern) entry.getValue()).matcher(str);
            while (true) {
                if (matcher.find()) {
                    if (!m8039(matcher.start(), arrayList)) {
                        set.add((String) entry.getKey());
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        Matcher matcher2 = f11466.matcher(str);
        while (true) {
            if (matcher2.find()) {
                if (!m8039(matcher2.start(), arrayList)) {
                    set.add("GM_info");
                    break;
                }
            } else {
                break;
            }
        }
        if (str.contains("window.onurlchange") || str.contains("unsafeWindow.onurlchange")) {
            set.add("window.onurlchange");
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static String m8044(AtomicReference atomicReference, String str) {
        Throwable th;
        w52 w52Var;
        Charset charset;
        try {
            URL url = new URL(str);
            z42 z42Var = new z42();
            z42Var.f17139 = url;
            String valueOf = String.valueOf(45000);
            z42Var.m10306("CONNECT_TIMEOUT", valueOf);
            z42Var.m10306("READ_TIMEOUT", valueOf);
            d43.m4308(url, z42Var, d43.m4525(d43.f4112));
            xm mo8060 = d43.m4589(d43.m4567(d43.f4112).m7973()).mo8060(z42Var.m10313());
            atomicReference.set(mo8060);
            w52Var = mo8060.execute();
        } catch (Throwable th2) {
            th = th2;
            w52Var = null;
        }
        try {
            if (!w52Var.mo8329()) {
                w52Var.mo8322(d43.f4112);
                throw null;
            }
            try {
                byte[] m8055 = m8055(w52Var, new ab2(25));
                String m8046 = m8046(w52Var.header(HttpConnection.CONTENT_TYPE));
                try {
                    charset = !TextUtils.isEmpty(m8046) ? Charset.forName(m8046) : StandardCharsets.UTF_8;
                } catch (IllegalArgumentException unused) {
                    charset = StandardCharsets.UTF_8;
                }
                return new String(m8055, charset);
            } catch (m13 unused2) {
                throw new Exception(d43.f4112.getString(R.string.file_too_big));
            }
        } catch (Throwable th3) {
            th = th3;
            if (w52Var != null) {
                try {
                    if (w52Var.isCanceled()) {
                        return null;
                    }
                } finally {
                    d43.m4387(w52Var);
                }
            }
            throw th;
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static String m8045(String str) {
        Matcher m8037 = m8037(str);
        if (m8037 == null) {
            return null;
        }
        return m8037.group(1);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static String m8046(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split(";");
        for (int i2 = 1; i2 < split.length; i2++) {
            String trim = split[i2].trim();
            int indexOf = trim.indexOf(61);
            if (indexOf > 0 && trim.substring(0, indexOf).trim().equalsIgnoreCase("charset")) {
                String trim2 = trim.substring(indexOf + 1).trim();
                return ((trim2.startsWith("\"") && trim2.endsWith("\"")) || (trim2.startsWith("'") && trim2.endsWith("'"))) ? trim2.substring(1, trim2.length() - 1).trim() : trim2;
            }
        }
        return null;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static ak0 m8047(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        boolean z = false;
        ak0 ak0Var = null;
        for (String str2 : str.split("[,;]")) {
            String trim = str2.trim();
            int indexOf = trim.indexOf(61);
            int indexOf2 = trim.indexOf(45);
            if (indexOf < 0) {
                indexOf = indexOf2;
            } else if (indexOf2 >= 0) {
                indexOf = Math.min(indexOf, indexOf2);
            }
            if (indexOf > 0 && indexOf < trim.length() - 1) {
                String trim2 = trim.substring(0, indexOf).trim();
                String str3 = "md5".equalsIgnoreCase(trim2) ? "MD5" : "sha1".equalsIgnoreCase(trim2) ? "SHA-1" : "sha256".equalsIgnoreCase(trim2) ? "SHA-256" : "sha384".equalsIgnoreCase(trim2) ? "SHA-384" : "sha512".equalsIgnoreCase(trim2) ? "SHA-512" : null;
                if (str3 != null) {
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (!TextUtils.isEmpty(trim3)) {
                        ak0Var = new ak0(str3, trim3, trim, z);
                    }
                }
            }
        }
        return ak0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d1  */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m8048(List list, String str, String str2, String str3, int i2, String str4, byte[] bArr, String str5, ak0 ak0Var) {
        Charset charset;
        String str6;
        boolean z;
        String str7;
        boolean z2;
        boolean z3;
        boolean equals;
        String str8 = str3;
        if ((bArr != null && bArr.length != 0) || !UserScript.RESOURCE_TYPE_REQUIRE.equals(str8)) {
            String str9 = (TextUtils.isEmpty(str4) && UserScript.RESOURCE_TYPE_REQUIRE.equals(str8)) ? "text/javascript" : str4;
            String m8035 = m8035("MD5", bArr);
            String m80352 = m8035("SHA-1", bArr);
            String m80353 = m8035("SHA-256", bArr);
            String m80354 = m8035("SHA-384", bArr);
            String m80355 = m8035("SHA-512", bArr);
            Resource resource = new Resource();
            resource.setContentType(str9);
            if (!(UserScript.RESOURCE_TYPE_REQUIRE.equals(str8) || resource.isTextContent()) || bArr == null || bArr.length == 0) {
                str6 = null;
            } else {
                try {
                    charset = !TextUtils.isEmpty(str5) ? Charset.forName(str5) : StandardCharsets.UTF_8;
                } catch (IllegalArgumentException unused) {
                    charset = StandardCharsets.UTF_8;
                }
                str6 = new String(bArr, charset);
            }
            String str10 = str6;
            if (ak0Var != null) {
                byte[] digest = MessageDigest.getInstance(ak0Var.f2764).digest(bArr == null ? new byte[0] : bArr);
                String trim = ak0Var.f2763.trim();
                if (trim.length() == (digest.length << 1)) {
                    for (int i3 = 0; i3 < trim.length(); i3++) {
                        if (Character.digit(trim.charAt(i3), 16) >= 0) {
                        }
                    }
                    equals = trim.equalsIgnoreCase(m8054(digest));
                    if (!equals) {
                        z = true;
                        String str11 = ak0Var != null ? "" : ak0Var.f2765;
                        if (UserScript.RESOURCE_TYPE_REQUIRE.equals(str8) || !TextUtils.isEmpty(str10)) {
                            synchronized (list) {
                                try {
                                    try {
                                        Resource m6423 = k13.m6389(d43.f4112).m6423(list, str2, m8035, m80353, str11, new AtomicBoolean());
                                        if (m6423 == null) {
                                            str7 = str10;
                                            z2 = true;
                                            z3 = z;
                                            m6423 = new Resource(-1L, str8, str, str2, str7, str9, m80353, m8035, m80352, m80354, m80355, z3, str11);
                                            str8 = str8;
                                            str11 = str11;
                                        } else {
                                            str7 = str10;
                                            z2 = true;
                                            z3 = z;
                                            m6423.setUrl(str2);
                                            m6423.setContent(str7);
                                            m6423.setContentType(str9);
                                            m6423.setMd5Hash(m8035);
                                            m6423.setSha1Hash(m80352);
                                            m6423.setSha384Hash(m80354);
                                            m6423.setSha512Hash(m80355);
                                        }
                                        m6423.setFromDownload(z2);
                                        m6423.setType(str8);
                                        m6423.setName(str);
                                        m6423.setOrder(i2);
                                        m6423.setHashRequirement(str11);
                                        m6423.setHashMismatch(z3);
                                        if (str7 == null && UserScript.RESOURCE_TYPE_RESOURCE.equals(str8) && !z3) {
                                            m6423.setBinaryData(Base64.encodeToString(bArr, 2));
                                        }
                                        list.add(m6423);
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                        }
                    }
                }
                equals = trim.equals(j$.util.Base64.getEncoder().encodeToString(digest));
                if (!equals) {
                }
            }
            z = false;
            String str112 = ak0Var != null ? "" : ak0Var.f2765;
            if (UserScript.RESOURCE_TYPE_REQUIRE.equals(str8)) {
            }
            synchronized (list) {
            }
        }
        mw.m7326("Empty require content");
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m8049(UserScript userScript, String str, ArrayList arrayList, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Matcher matcher = f11462.matcher(str);
        while (matcher.find()) {
            if (!m8039(matcher.start(), arrayList)) {
                userScript.addWarning(UserScriptLog.LEVEL_ERROR, "parse", "This script accesses the protected userscript bridge, token lookup, or permission check and may try to bypass its own permissions. Only install or enable it if you trust its source.", str2);
                return;
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m8050(xw0 xw0Var) {
        if (xw0Var.isCancelled() || Thread.currentThread().isInterrupted()) {
            throw new CancellationException("Userscript operation cancelled");
        }
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static String m8051(String str) {
        String m8045 = m8045(str);
        String str2 = null;
        if (m8045 != null) {
            Matcher matcher = f11472.matcher(m8045);
            while (matcher.find()) {
                if (matcher.group(2) == null && matcher.group(3) != null && "version".equalsIgnoreCase(matcher.group(1))) {
                    String O = O(matcher.group(3));
                    if (!O.isEmpty()) {
                        str2 = O;
                    }
                }
            }
        }
        return str2;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static ArrayList m8052(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        String m8045 = m8045(str);
        if (m8045 != null) {
            Matcher matcher = f11472.matcher(m8045);
            while (matcher.find()) {
                if (matcher.group(2) == null && str2.equalsIgnoreCase(matcher.group(1))) {
                    arrayList.add(matcher.group(3) == null ? "" : O(matcher.group(3)));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x01dc, code lost:
    
        if (i.qe3.m8486(r5.substring(1, r5.length() - 1), true) == null) goto L128;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x01a5. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01ef  */
    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m8053(UserScript userScript, String str, String str2, String str3) {
        char c;
        List<String> excludeMatches;
        List<String> connectUrls;
        String m8042;
        String m5292;
        String str4;
        str.getClass();
        boolean z = true;
        switch (str.hashCode()) {
            case -1949176826:
                if (str.equals("updateurl")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1724546052:
                if (str.equals("description")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1430190824:
                if (str.equals("icon64url")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1406328437:
                if (str.equals("author")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1343253461:
                if (str.equals("excludematch")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1326197564:
                if (str.equals("domain")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -1321148966:
                if (str.equals("exclude")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -1211117593:
                if (str.equals("downloadurl")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -1194063625:
                if (str.equals("icon64")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -919868747:
                if (str.equals("run-at")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -919868505:
                if (str.equals("run-in")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case -896505829:
                if (str.equals(Constants.ScionAnalytics.PARAM_SOURCE)) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case -613875904:
                if (str.equals("supporturl")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case -512917486:
                if (str.equals("exclude-match")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case -485371922:
                if (str.equals("homepage")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case -436336070:
                if (str.equals("defaulticon")) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case -231307948:
                if (str.equals("antifeature")) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 114586:
                if (str.equals("tag")) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 3226745:
                if (str.equals("icon")) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 3373707:
                if (str.equals("name")) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 98615580:
                if (str.equals("grant")) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 103668165:
                if (str.equals("match")) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 108875774:
                if (str.equals("runat")) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case 108876016:
                if (str.equals("runin")) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case 166757441:
                if (str.equals("license")) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            case 351608024:
                if (str.equals("version")) {
                    c = 25;
                    break;
                }
                c = 65535;
                break;
            case 900462068:
                if (str.equals("installurl")) {
                    c = 26;
                    break;
                }
                c = 65535;
                break;
            case 951351530:
                if (str.equals("connect")) {
                    c = 27;
                    break;
                }
                c = 65535;
                break;
            case 1192721831:
                if (str.equals("noframes")) {
                    c = 28;
                    break;
                }
                c = 65535;
                break;
            case 1224335515:
                if (str.equals("website")) {
                    c = 29;
                    break;
                }
                c = 65535;
                break;
            case 1252218203:
                if (str.equals("namespace")) {
                    c = 30;
                    break;
                }
                c = 65535;
                break;
            case 1440073409:
                if (str.equals("homepageurl")) {
                    c = 31;
                    break;
                }
                c = 65535;
                break;
            case 1522889671:
                if (str.equals("copyright")) {
                    c = ' ';
                    break;
                }
                c = 65535;
                break;
            case 1638795862:
                if (str.equals("iconurl")) {
                    c = '!';
                    break;
                }
                c = 65535;
                break;
            case 1942574248:
                if (str.equals("include")) {
                    c = '\"';
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                userScript.setUpdateUrl(str3);
                return;
            case 1:
                userScript.setDescription(str2, str3);
                return;
            case 2:
            case '\b':
                userScript.setIcon64X64(str3);
                return;
            case 3:
                userScript.setAuthor(str3);
                return;
            case 4:
            case '\r':
                excludeMatches = userScript.getExcludeMatches();
                m8042 = m8042(str3, false);
                excludeMatches.add(m8042);
                return;
            case 5:
            case 27:
                connectUrls = userScript.getConnectUrls();
                connectUrls.add(str3);
                return;
            case 6:
                excludeMatches = userScript.getExcludes();
                m8042 = m8042(str3, false);
                excludeMatches.add(m8042);
                return;
            case 7:
            case 26:
                userScript.setDownloadUrl(str3);
                return;
            case '\t':
            case 22:
                userScript.setRunAt(str3);
                return;
            case '\n':
            case 23:
                userScript.addRunIn(str3);
                return;
            case 11:
            case 14:
            case 29:
            case 31:
                userScript.setHomepage(str3);
                return;
            case '\f':
                userScript.setSupportUrl(str3);
                return;
            case 15:
            case 18:
            case '!':
                userScript.setIcon(str3);
                return;
            case 16:
                String[] split = str3.split("\\s+", 2);
                userScript.addAntiFeature(str2, split[0], split.length == 2 ? split[1] : "");
                return;
            case 17:
                connectUrls = userScript.getTags();
                connectUrls.add(str3);
                return;
            case 19:
                userScript.setName(str2, str3);
                return;
            case 20:
                String replaceFirst = f11464.matcher(str3).matches() ? "GM_registerMenuCommand" : str3.replaceFirst("GM\\.", "GM_");
                if ("GM_xmlHttpRequest".equals(replaceFirst)) {
                    replaceFirst = "GM_xmlhttpRequest";
                }
                if ("none".equalsIgnoreCase(replaceFirst)) {
                    return;
                }
                if (TextUtils.isEmpty(replaceFirst) ? false : replaceFirst.matches("^(GM\\.[a-zA-Z][a-zA-Z0-9_.]*|GM_[a-zA-Z][a-zA-Z0-9_]*|window\\.(close|focus|onurlchange)|unsafeWindow)$")) {
                    userScript.getGrants().add(replaceFirst);
                    return;
                } else {
                    m5292 = f30.m5292("Invalid @grant value ignored: ", replaceFirst);
                    userScript.addWarning(UserScriptLog.LEVEL_INFO, "parse", m5292, "");
                    return;
                }
            case 21:
                m8042 = m8042(str3, false);
                userScript.getMatches().add(m8042);
                if (TextUtils.isEmpty(m8042) || !(m8042.matches("^(\\*|https?|http\\*|file|ftp|<all_urls>)(://|$).*") || m8042.equals("<all_urls>"))) {
                    str4 = "Invalid @match pattern ignored: ";
                    m5292 = str4.concat(m8042);
                    userScript.addWarning(UserScriptLog.LEVEL_INFO, "parse", m5292, "");
                    return;
                }
                return;
            case 24:
                userScript.setLicense(str3);
                return;
            case 25:
                userScript.setVersion(str3);
                return;
            case 28:
                userScript.setNoFrames(true);
                return;
            case 30:
                userScript.setNamespace(str3);
                return;
            case ' ':
                userScript.setCopyright(str3);
                return;
            case '\"':
                m8042 = m8042(str3, false);
                if (!TextUtils.isEmpty(m8042)) {
                    if (!m8042.equals("*")) {
                        if (m8042.startsWith("/") && m8042.endsWith("/") && m8042.length() > 2) {
                            break;
                        } else {
                            z = m8042.matches("^(\\*|https?|file|ftp).*");
                        }
                    }
                    if (!z) {
                        excludeMatches = userScript.getIncludes();
                        excludeMatches.add(m8042);
                        return;
                    } else {
                        str4 = "Invalid @include pattern ignored: ";
                        m5292 = str4.concat(m8042);
                        userScript.addWarning(UserScriptLog.LEVEL_INFO, "parse", m5292, "");
                        return;
                    }
                }
                z = false;
                if (!z) {
                }
                break;
            default:
                return;
        }
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static String m8054(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length << 1];
        char[] cArr2 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        for (int i2 = 0; i2 < length; i2++) {
            byte b = bArr[i2];
            int i3 = i2 << 1;
            cArr[i3] = cArr2[(b & 255) >>> 4];
            cArr[i3 + 1] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static byte[] m8055(w52 w52Var, xw0 xw0Var) {
        long m4484 = d43.m4484(w52Var, false);
        if (m4484 > 10485760) {
            throw new Exception();
        }
        InputStream mo8306 = w52Var.mo8306();
        if (mo8306 == null) {
            return new byte[0];
        }
        long j = 0;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(m4484 > 0 ? (int) m4484 : 8192);
        byte[] bArr = new byte[8192];
        while (true) {
            int read = mo8306.read(bArr);
            if (read == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            j += read;
            if (j > 10485760) {
                throw new Exception();
            }
            byteArrayOutputStream.write(bArr, 0, read);
            m8050(xw0Var);
        }
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static String m8056(String str, String str2) {
        return (TextUtils.isEmpty(str2) || m8036(str2) || str2.matches("^https?://.*") || !m8040(str)) ? str2 : e10.m5035(str, str2);
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static void m8057(UserScript userScript, String str, String str2) {
        Matcher matcher;
        String str3;
        String str4;
        String str5 = str2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z = false;
        for (Matcher matcher2 = f11472.matcher(str); matcher2.find(); matcher2 = matcher) {
            String lowerCase = matcher2.group(1).toLowerCase(Locale.ROOT);
            String group = matcher2.group(2);
            String O = matcher2.group(3) == null ? "" : O(matcher2.group(3));
            if (group == null || "name".equals(lowerCase) || "description".equals(lowerCase) || "antifeature".equals(lowerCase)) {
                try {
                } catch (Exception unused) {
                    matcher = matcher2;
                }
                if (UserScript.RESOURCE_TYPE_REQUIRE.equals(lowerCase)) {
                    arrayList.add(m8036(O) ? O : m8042(O, true));
                } else {
                    if (UserScript.RESOURCE_TYPE_RESOURCE.equals(lowerCase)) {
                        String[] split = O.split("\\s+", 2);
                        if (split.length == 2) {
                            String str6 = split[0];
                            if (m8036(split[1])) {
                                str3 = split[1];
                                matcher = matcher2;
                            } else {
                                str3 = split[1];
                                int indexOf = str3.indexOf(35);
                                Pattern pattern = f11463;
                                if (indexOf >= 0) {
                                    matcher = matcher2;
                                    try {
                                        str4 = str3.substring(0, indexOf);
                                    } catch (Exception unused2) {
                                        userScript.addWarning(UserScriptLog.LEVEL_ERROR, "parse", ab2.AnonymousClass0.m("Error processing metadata field: ", lowerCase, " = ", O), "");
                                    }
                                } else {
                                    matcher = matcher2;
                                    str4 = str3;
                                }
                                Matcher matcher3 = pattern.matcher(str4);
                                if (matcher3.find()) {
                                    str3 = str3.substring(0, matcher3.start());
                                }
                            }
                            arrayList2.add(new Pair(str6, str3));
                        } else {
                            matcher = matcher2;
                            userScript.addWarning(UserScriptLog.LEVEL_ERROR, "parse", "Invalid @resource declaration rejected", O);
                        }
                    } else {
                        matcher = matcher2;
                        if (!O.isEmpty() || "noframes".equals(lowerCase)) {
                            if ("grant".equals(lowerCase) && "none".equalsIgnoreCase(O)) {
                                z = true;
                            }
                            if (group == null) {
                                group = "";
                            }
                            m8053(userScript, lowerCase, group, O);
                        }
                    }
                }
            }
            matcher = matcher2;
        }
        if (z) {
            userScript.getGrants().clear();
        }
        if (TextUtils.isEmpty(userScript.getHomepage()) && m8040(userScript.getNamespace())) {
            userScript.setHomepage(userScript.getNamespace());
        }
        if (!TextUtils.isEmpty(str5)) {
            if (!TextUtils.isEmpty(userScript.getUpdateUrl()) && !"none".equalsIgnoreCase(userScript.getUpdateUrl())) {
                userScript.setUpdateUrl(m8056(str5, userScript.getUpdateUrl()));
            }
            if (!TextUtils.isEmpty(userScript.getDownloadUrl()) && !"none".equalsIgnoreCase(userScript.getDownloadUrl())) {
                userScript.setDownloadUrl(m8056(str5, userScript.getDownloadUrl()));
            }
        }
        if (!m8040(str5)) {
            if (m8040(userScript.getDownloadUrl())) {
                str5 = userScript.getDownloadUrl();
            } else if (m8040(userScript.getUpdateUrl())) {
                str5 = userScript.getUpdateUrl();
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String m8056 = m8056(str5, (String) it.next());
            if (m8032(m8056)) {
                userScript.getRequires().add(m8056);
            } else {
                userScript.addWarning(UserScriptLog.LEVEL_ERROR, "parse", "Invalid @require URL rejected", m8056);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            String m80562 = m8056(str5, (String) pair.getValue());
            if (m8032(m80562)) {
                userScript.getResources().put((String) pair.getKey(), m80562);
            } else {
                userScript.addWarning(UserScriptLog.LEVEL_ERROR, "parse", "Invalid @resource URL rejected", m80562);
            }
        }
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static byte[] m8058(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length());
        int i2 = 0;
        while (i2 < str.length()) {
            if (str.charAt(i2) == '%') {
                int i3 = i2 + 2;
                if (i3 < str.length()) {
                    int digit = Character.digit(str.charAt(i2 + 1), 16);
                    int digit2 = Character.digit(str.charAt(i3), 16);
                    if (digit >= 0 && digit2 >= 0) {
                        byteArrayOutputStream.write((digit << 4) + digit2);
                        i2 += 3;
                    }
                }
                mw.m7326("Malformed data URL escape");
                return null;
            }
            int codePointAt = str.codePointAt(i2);
            byte[] bytes = new String(Character.toChars(codePointAt)).getBytes(StandardCharsets.UTF_8);
            byteArrayOutputStream.write(bytes, 0, bytes.length);
            i2 = Character.charCount(codePointAt) + i2;
        }
        return byteArrayOutputStream.toByteArray();
    }
}

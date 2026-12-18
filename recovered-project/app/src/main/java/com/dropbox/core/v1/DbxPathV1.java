package com.dropbox.core.v1;

import com.dropbox.core.util.StringUtil;
import i.f30;
import i.jk;
import i.zw1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxPathV1 {
    public static void checkArg(String str, String str2) {
        if (str2 == null) {
            jk.m6316(f30.m5288("'", str, "' should not be null"));
            return;
        }
        String findError = findError(str2);
        if (findError != null) {
            StringBuilder m10437 = zw1.m10437("'", str, "': bad path: ", findError, ": ");
            m10437.append(StringUtil.jq(str2));
            throw new IllegalArgumentException(m10437.toString());
        }
    }

    public static void checkArgNonRoot(String str, String str2) {
        if ("/".equals(str2)) {
            jk.m6316(f30.m5288("'", str, "' should not be the root path (\"/\")"));
        } else {
            checkArg(str, str2);
        }
    }

    public static String findError(String str) {
        if (!str.startsWith("/")) {
            return "must start with \"/\"";
        }
        if (str.length() == 1 || !str.endsWith("/")) {
            return null;
        }
        return "must not end with \"/\"";
    }

    public static String getName(String str) {
        String str2;
        String str3;
        if (str != null) {
            if (!str.startsWith("/")) {
                str3 = "Not a valid path.  Doesn't start with a \"/\": \"";
            } else {
                if (str.length() <= 1 || !str.endsWith("/")) {
                    int length = str.length() - 1;
                    while (str.charAt(length) != '/') {
                        length--;
                    }
                    return str.substring(length + 1);
                }
                str3 = "Not a valid path.  Ends with a \"/\": \"";
            }
            str2 = f30.m5288(str3, str, "\"");
        } else {
            str2 = "'path' can't be null";
        }
        jk.m6316(str2);
        return null;
    }

    public static String getParent(String str) {
        String str2;
        String str3;
        if (str != null) {
            if (!str.startsWith("/")) {
                str3 = "Not a valid path.  Doesn't start with a \"/\": \"";
            } else {
                if (str.length() <= 1 || !str.endsWith("/")) {
                    int lastIndexOf = str.lastIndexOf("/");
                    if (str.length() != 1) {
                        return lastIndexOf == 0 ? "/" : str.substring(0, lastIndexOf);
                    }
                    return null;
                }
                str3 = "Not a valid path.  Ends with a \"/\": \"";
            }
            str2 = f30.m5288(str3, str, "\"");
        } else {
            str2 = "'path' can't be null";
        }
        jk.m6316(str2);
        return null;
    }

    public static boolean isValid(String str) {
        return findError(str) == null;
    }

    public static String[] split(String str) {
        String str2;
        String str3;
        if (str != null) {
            if (!str.startsWith("/")) {
                str3 = "Not a valid path.  Doesn't start with a \"/\": \"";
            } else {
                if (str.length() <= 1 || !str.endsWith("/")) {
                    return str.length() == 1 ? new String[0] : str.substring(1).split("/");
                }
                str3 = "Not a valid path.  Ends with a \"/\": \"";
            }
            str2 = f30.m5288(str3, str, "\"");
        } else {
            str2 = "'path' can't be null";
        }
        jk.m6316(str2);
        return null;
    }
}

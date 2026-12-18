package com.dropbox.core.v2;

import i.f30;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxPathV2 {
    public static String findError(String str) {
        if (str.length() == 0) {
            return null;
        }
        if (!str.startsWith("/")) {
            return "expecting first character to be \"/\"";
        }
        if (str.endsWith("/")) {
            return "must not end with \"/\"";
        }
        return null;
    }

    public static String getName(String str) {
        String str2;
        String str3;
        if (str == null) {
            str2 = "'path' can't be null";
        } else {
            if (str.length() == 0) {
                return null;
            }
            if (!str.startsWith("/")) {
                str3 = "Not a valid path.  Doesn't start with a \"/\": \"";
            } else {
                if (!str.endsWith("/")) {
                    int length = str.length();
                    do {
                        length--;
                    } while (str.charAt(length) != '/');
                    return str.substring(length + 1);
                }
                str3 = "Not a valid path.  Ends with a \"/\": \"";
            }
            str2 = f30.m5288(str3, str, "\"");
        }
        jk.m6316(str2);
        return null;
    }

    public static String getParent(String str) {
        String str2;
        String str3;
        if (str == null) {
            str2 = "'path' can't be null";
        } else {
            if (str.length() == 0) {
                return null;
            }
            if (!str.startsWith("/")) {
                str3 = "Not a valid path.  Doesn't start with a \"/\": \"";
            } else {
                if (!str.endsWith("/")) {
                    return str.substring(0, str.lastIndexOf("/"));
                }
                str3 = "Not a valid path.  Ends with a \"/\": \"";
            }
            str2 = f30.m5288(str3, str, "\"");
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
        if (str == null) {
            str2 = "'path' can't be null";
        } else {
            if (str.length() == 0) {
                return new String[0];
            }
            if (!str.startsWith("/")) {
                str3 = "Not a valid path.  Doesn't start with a \"/\": \"";
            } else {
                if (!str.endsWith("/")) {
                    return str.substring(1).split("/");
                }
                str3 = "Not a valid path.  Ends with a \"/\": \"";
            }
            str2 = f30.m5288(str3, str, "\"");
        }
        jk.m6316(str2);
        return null;
    }
}

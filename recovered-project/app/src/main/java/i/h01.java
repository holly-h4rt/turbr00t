package i;

import android.util.Log;
import com.frostwire.jlibtorrent.swig.address;
import com.frostwire.jlibtorrent.swig.error_code;
import com.frostwire.jlibtorrent.swig.ip_filter;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class h01 {
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static ArrayList m5708(String str, String str2) {
        String[] split = str.split(str2);
        ArrayList arrayList = new ArrayList(split.length);
        for (String str3 : split) {
            arrayList.add(str3.trim());
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [int, boolean] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m5709(String str, ip_filter ip_filterVar) {
        BufferedReader bufferedReader;
        long j;
        Object obj;
        if (str == null || ip_filterVar == null) {
            return false;
        }
        try {
            lx0 lx0Var = new lx0(str);
            if (!lx0Var.m7014()) {
                return false;
            }
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(lx0Var.m7012(), "UTF-8"));
            } catch (Exception e) {
                Log.getStackTraceString(e);
                bufferedReader = null;
            }
            BufferedReader bufferedReader2 = bufferedReader;
            if (bufferedReader2 == null) {
                return false;
            }
            long j2 = 0;
            long j3 = 0;
            while (true) {
                try {
                    String readLine = bufferedReader2.readLine();
                    if (readLine != null) {
                        j2++;
                        String trim = readLine.trim();
                        if (!trim.isEmpty() && !trim.startsWith("#") && !trim.startsWith("//")) {
                            ArrayList m5708 = m5708(trim, ",");
                            long size = m5708.size();
                            ArrayList m57082 = m5708((String) m5708.get(0), "-");
                            if (m57082.size() == 2) {
                                String m5710 = m5710((String) m57082.get(0));
                                if (m5710 == null || m5710.isEmpty()) {
                                    j = 1;
                                    obj = m57082.get(0);
                                } else {
                                    error_code error_codeVar = new error_code();
                                    address from_string = address.from_string(m5710, error_codeVar);
                                    if (error_codeVar.value() > 0) {
                                    } else {
                                        j = 1;
                                        String m57102 = m5710((String) m57082.get(1));
                                        if (m57102 != null && !m57102.isEmpty()) {
                                            address from_string2 = address.from_string(m57102, error_codeVar);
                                            if (error_codeVar.value() <= 0) {
                                                if (from_string.is_v4() == from_string2.is_v4()) {
                                                    if ((size > 1 ? Integer.parseInt((String) m5708.get(1)) : 0) <= 127) {
                                                        try {
                                                            ip_filterVar.add_rule(from_string, from_string2, ip_filter.access_flags.blocked.swigValue());
                                                        } catch (Exception unused) {
                                                        }
                                                    }
                                                }
                                                j3 += j;
                                            }
                                        }
                                        obj = m57082.get(1);
                                    }
                                }
                                j3 += j;
                            }
                            j = 1;
                            j3 += j;
                        }
                    } else {
                        try {
                            break;
                        } catch (Exception unused2) {
                        }
                    }
                } finally {
                    try {
                        bufferedReader2.close();
                    } catch (Exception unused3) {
                    }
                }
            }
            return (j3 > j2 ? 1 : (j3 == j2 ? 0 : -1)) >>> 31;
        } catch (Throwable unused4) {
            return false;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String m5710(String str) {
        if (str != null) {
            try {
                return InetAddress.getByName(str).getHostAddress();
            } catch (Exception e) {
                Log.getStackTraceString(e);
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [int, boolean] */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static boolean m5711(String str, ip_filter ip_filterVar) {
        BufferedReader bufferedReader;
        Object obj;
        if (str == null || ip_filterVar == null) {
            return false;
        }
        try {
            lx0 lx0Var = new lx0(str);
            if (!lx0Var.m7014()) {
                return false;
            }
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(lx0Var.m7012(), "UTF-8"));
            } catch (Exception e) {
                Log.getStackTraceString(e);
                bufferedReader = null;
            }
            if (bufferedReader == null) {
                return false;
            }
            long j = 0;
            long j2 = 0;
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        j++;
                        String trim = readLine.trim();
                        if (!trim.isEmpty() && !trim.startsWith("#") && !trim.startsWith("//")) {
                            ArrayList m5708 = m5708(trim, ":");
                            if (m5708.size() >= 2) {
                                ArrayList m57082 = m5708((String) m5708.get(1), "-");
                                if (m57082.size() == 2) {
                                    String m5710 = m5710((String) m57082.get(0));
                                    if (m5710 != null && !m5710.isEmpty()) {
                                        error_code error_codeVar = new error_code();
                                        address from_string = address.from_string(m5710, error_codeVar);
                                        if (error_codeVar.value() <= 0) {
                                            String m57102 = m5710((String) m57082.get(1));
                                            if (m57102 != null && !m57102.isEmpty()) {
                                                address from_string2 = address.from_string(m57102, error_codeVar);
                                                if (error_codeVar.value() <= 0) {
                                                    if (from_string.is_v4() == from_string2.is_v4()) {
                                                        try {
                                                            ip_filterVar.add_rule(from_string, from_string2, ip_filter.access_flags.blocked.swigValue());
                                                        } catch (Exception unused) {
                                                        }
                                                    }
                                                }
                                            }
                                            obj = m57082.get(1);
                                        }
                                    }
                                    obj = m57082.get(0);
                                }
                            }
                            j2++;
                        }
                    } else {
                        try {
                            break;
                        } catch (Exception unused2) {
                        }
                    }
                } finally {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                }
            }
            return (j2 > j ? 1 : (j2 == j ? 0 : -1)) >>> 31;
        } catch (Throwable unused4) {
            return false;
        }
    }
}

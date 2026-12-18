package i;

import com.google.firebase.messaging.Constants;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class pu0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final Map f11856;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final bt0[] f11857;

    static {
        bt0 bt0Var = new bt0(bt0.f3413, "");
        xl xlVar = bt0.f3411;
        bt0 bt0Var2 = new bt0(xlVar, "GET");
        bt0 bt0Var3 = new bt0(xlVar, "POST");
        xl xlVar2 = bt0.f3414;
        bt0 bt0Var4 = new bt0(xlVar2, "/");
        bt0 bt0Var5 = new bt0(xlVar2, "/index.html");
        xl xlVar3 = bt0.f3415;
        bt0 bt0Var6 = new bt0(xlVar3, "http");
        bt0 bt0Var7 = new bt0(xlVar3, "https");
        xl xlVar4 = bt0.f3410;
        bt0[] bt0VarArr = {bt0Var, bt0Var2, bt0Var3, bt0Var4, bt0Var5, bt0Var6, bt0Var7, new bt0(xlVar4, "200"), new bt0(xlVar4, "204"), new bt0(xlVar4, "206"), new bt0(xlVar4, "304"), new bt0(xlVar4, "400"), new bt0(xlVar4, "404"), new bt0(xlVar4, "500"), new bt0("accept-charset", ""), new bt0("accept-encoding", "gzip, deflate"), new bt0("accept-language", ""), new bt0("accept-ranges", ""), new bt0("accept", ""), new bt0("access-control-allow-origin", ""), new bt0("age", ""), new bt0("allow", ""), new bt0("authorization", ""), new bt0("cache-control", ""), new bt0("content-disposition", ""), new bt0("content-encoding", ""), new bt0("content-language", ""), new bt0("content-length", ""), new bt0("content-location", ""), new bt0("content-range", ""), new bt0("content-type", ""), new bt0("cookie", ""), new bt0("date", ""), new bt0("etag", ""), new bt0("expect", ""), new bt0("expires", ""), new bt0(Constants.MessagePayloadKeys.FROM, ""), new bt0("host", ""), new bt0("if-match", ""), new bt0("if-modified-since", ""), new bt0("if-none-match", ""), new bt0("if-range", ""), new bt0("if-unmodified-since", ""), new bt0("last-modified", ""), new bt0("link", ""), new bt0("location", ""), new bt0("max-forwards", ""), new bt0("proxy-authenticate", ""), new bt0("proxy-authorization", ""), new bt0("range", ""), new bt0("referer", ""), new bt0("refresh", ""), new bt0("retry-after", ""), new bt0("server", ""), new bt0("set-cookie", ""), new bt0("strict-transport-security", ""), new bt0("transfer-encoding", ""), new bt0("user-agent", ""), new bt0("vary", ""), new bt0("via", ""), new bt0("www-authenticate", "")};
        f11857 = bt0VarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61, 1.0f);
        for (int i2 = 0; i2 < 61; i2++) {
            if (!linkedHashMap.containsKey(bt0VarArr[i2].f3417)) {
                linkedHashMap.put(bt0VarArr[i2].f3417, Integer.valueOf(i2));
            }
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        f11856 = unmodifiableMap;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m8260(xl xlVar) {
        xlVar.getClass();
        int mo9134 = xlVar.mo9134();
        for (int i2 = 0; i2 < mo9134; i2++) {
            byte mo9135 = xlVar.mo9135(i2);
            if (65 <= mo9135 && mo9135 < 91) {
                vk0.m9708("PROTOCOL_ERROR response malformed: mixed case name: ".concat(xlVar.m9928()));
                return;
            }
        }
    }
}

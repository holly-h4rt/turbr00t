package idm.internet.download.manager.adblocker;

import android.text.TextUtils;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import i.j51;
import i.ku2;
import i.md2;
import i.xh0;
import java.util.Locale;

/* compiled from: RBMods */
@j51(a.class)
/* loaded from: classes3.dex */
public class HideElementInfo {

    @md2("b")
    @xh0
    private String domain;

    @md2("d")
    @xh0
    private boolean enabled = true;

    @md2("a")
    @xh0
    private int id;

    @md2("c")
    @xh0
    private String selector;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class a extends ku2 {
        /* JADX WARN: Failed to find 'out' block for switch in B:8:0x003f. Please report as an issue. */
        @Override // i.ku2
        /* renamed from: ۦۖۨ */
        public final Object mo3551(JsonReader jsonReader) {
            HideElementInfo hideElementInfo = new HideElementInfo();
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    if ("b".equals(nextName)) {
                        hideElementInfo.setDomain(null);
                    } else if ("c".equals(nextName)) {
                        hideElementInfo.setSelector(null);
                    }
                } else {
                    nextName.getClass();
                    char c = 65535;
                    switch (nextName.hashCode()) {
                        case 97:
                            if (nextName.equals("a")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 98:
                            if (nextName.equals("b")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 99:
                            if (nextName.equals("c")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 100:
                            if (nextName.equals("d")) {
                                c = 3;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            hideElementInfo.setId(jsonReader.nextInt());
                            continue;
                        case 1:
                            hideElementInfo.setDomain(jsonReader.nextString());
                            continue;
                        case 2:
                            hideElementInfo.setSelector(jsonReader.nextString());
                            continue;
                        case 3:
                            if (jsonReader.peek() != JsonToken.BOOLEAN) {
                                break;
                            } else {
                                hideElementInfo.setEnabled(jsonReader.nextBoolean());
                                break;
                            }
                    }
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            return hideElementInfo;
        }

        @Override // i.ku2
        /* renamed from: ۦۖ۬ */
        public final void mo3552(JsonWriter jsonWriter, Object obj) {
            HideElementInfo hideElementInfo = (HideElementInfo) obj;
            jsonWriter.beginObject();
            jsonWriter.name("a").value(hideElementInfo.id);
            jsonWriter.name("b").value(hideElementInfo.domain);
            jsonWriter.name("c").value(hideElementInfo.selector);
            if (!hideElementInfo.enabled) {
                jsonWriter.name("d").value(false);
            }
            jsonWriter.endObject();
        }
    }

    public HideElementInfo() {
    }

    public HideElementInfo(int i2, String str, String str2) {
        this.id = i2;
        setDomain(str);
        setSelector(str2);
    }

    public static String normalizeDomain(String str) {
        if (str == null) {
            return null;
        }
        String lowerCase = str.trim().toLowerCase(Locale.ROOT);
        while (lowerCase.startsWith("www.")) {
            lowerCase = lowerCase.substring(4);
        }
        return lowerCase;
    }

    public String getDomain() {
        return this.domain;
    }

    public String getFilter() {
        if (TextUtils.isEmpty(this.domain) || TextUtils.isEmpty(this.selector)) {
            return null;
        }
        return this.domain + "##" + this.selector;
    }

    public int getId() {
        return this.id;
    }

    public String getSelector() {
        return this.selector;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void setDomain(String str) {
        this.domain = normalizeDomain(str);
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setSelector(String str) {
        this.selector = str == null ? null : str.trim();
    }
}

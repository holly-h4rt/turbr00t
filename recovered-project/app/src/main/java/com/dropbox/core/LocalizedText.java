package com.dropbox.core;

import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import i.cu1;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class LocalizedText {
    static final StoneSerializer<LocalizedText> STONE_SERIALIZER = new StoneSerializer<LocalizedText>() { // from class: com.dropbox.core.LocalizedText.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StoneSerializer
        public LocalizedText deserialize(f61 f61Var) {
            String str;
            StoneSerializer.expectStartObject(f61Var);
            String str2 = null;
            String str3 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("text".equals(mo4081)) {
                    str2 = StoneSerializers.string().deserialize(f61Var);
                } else if ("locale".equals(mo4081)) {
                    str3 = StoneSerializers.string().deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            if (str2 == null) {
                str = "Required field \"text\" missing.";
            } else {
                if (str3 != null) {
                    LocalizedText localizedText = new LocalizedText(str2, str3);
                    StoneSerializer.expectEndObject(f61Var);
                    return localizedText;
                }
                str = "Required field \"locale\" missing.";
            }
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(LocalizedText localizedText, w51 w51Var) {
            throw new UnsupportedOperationException("Error wrapper serialization not supported.");
        }
    };
    private final String locale;
    private final String text;

    public LocalizedText(String str, String str2) {
        if (str == null) {
            jk.m6313("text");
            throw null;
        }
        if (str2 == null) {
            jk.m6313("locale");
            throw null;
        }
        this.text = str;
        this.locale = str2;
    }

    public String getLocale() {
        return this.locale;
    }

    public String getText() {
        return this.text;
    }

    public String toString() {
        return this.text;
    }
}

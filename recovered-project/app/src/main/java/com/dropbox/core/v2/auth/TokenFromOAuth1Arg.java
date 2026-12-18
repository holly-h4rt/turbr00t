package com.dropbox.core.v2.auth;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TokenFromOAuth1Arg {
    protected final String oauth1Token;
    protected final String oauth1TokenSecret;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<TokenFromOAuth1Arg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TokenFromOAuth1Arg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TokenFromOAuth1Arg tokenFromOAuth1Arg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("oauth1_token".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("oauth1_token_secret".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"oauth1_token\" missing.";
                } else {
                    if (str3 != null) {
                        tokenFromOAuth1Arg = new TokenFromOAuth1Arg(str2, str3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(tokenFromOAuth1Arg, tokenFromOAuth1Arg.toStringMultiline());
                        return tokenFromOAuth1Arg;
                    }
                    m5288 = "Required field \"oauth1_token_secret\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return tokenFromOAuth1Arg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TokenFromOAuth1Arg tokenFromOAuth1Arg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("oauth1_token");
            zw1.m10459(StoneSerializers.string(), tokenFromOAuth1Arg.oauth1Token, w51Var, "oauth1_token_secret").serialize((StoneSerializer) tokenFromOAuth1Arg.oauth1TokenSecret, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TokenFromOAuth1Arg(String str, String str2) {
        if (str == null) {
            jk.m6316("Required value for 'oauth1Token' is null");
            throw null;
        }
        if (str.length() < 1) {
            jk.m6316("String 'oauth1Token' is shorter than 1");
            throw null;
        }
        this.oauth1Token = str;
        if (str2 == null) {
            jk.m6316("Required value for 'oauth1TokenSecret' is null");
            throw null;
        }
        if (str2.length() >= 1) {
            this.oauth1TokenSecret = str2;
        } else {
            jk.m6316("String 'oauth1TokenSecret' is shorter than 1");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TokenFromOAuth1Arg tokenFromOAuth1Arg;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.oauth1Token) == (str2 = (tokenFromOAuth1Arg = (TokenFromOAuth1Arg) obj).oauth1Token) || str.equals(str2)) && ((str3 = this.oauth1TokenSecret) == (str4 = tokenFromOAuth1Arg.oauth1TokenSecret) || str3.equals(str4));
        }
        return true;
    }

    public String getOauth1Token() {
        return this.oauth1Token;
    }

    public String getOauth1TokenSecret() {
        return this.oauth1TokenSecret;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.oauth1Token, this.oauth1TokenSecret});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}

package com.dropbox.core.stone;

import i.ab2;
import i.cu1;
import i.d20;
import i.d61;
import i.f61;
import i.g01;
import i.hb1;
import i.nw2;
import i.o61;
import i.ri2;
import i.t51;
import i.tl;
import i.u12;
import i.u51;
import i.vs1;
import i.w51;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class StoneSerializer<T> {
    private static final Charset UTF8 = Charset.forName("UTF-8");

    public static void expectEndArray(f61 f61Var) {
        if (((cu1) f61Var).f3865 == o61.f10574) {
            f61Var.mo5318();
        } else {
            hb1.m5791("expected end of array value.", f61Var);
        }
    }

    public static void expectEndObject(f61 f61Var) {
        if (((cu1) f61Var).f3865 == o61.f10575) {
            f61Var.mo5318();
        } else {
            hb1.m5791("expected end of object value.", f61Var);
        }
    }

    public static void expectField(String str, f61 f61Var) {
        o61 o61Var = ((cu1) f61Var).f3865;
        if (o61Var != o61.f10578) {
            ab2.m3408(f61Var, "expected field name, but was: ", o61Var);
        } else {
            if (str.equals(f61Var.mo4081())) {
                f61Var.mo5318();
                return;
            }
            StringBuilder m9758 = vs1.m9758("expected field '", str, "', but was: '");
            m9758.append(f61Var.mo4081());
            m9758.append("'");
            throw new ri2(m9758.toString(), f61Var);
        }
    }

    public static void expectStartArray(f61 f61Var) {
        if (((cu1) f61Var).f3865 == o61.f10573) {
            f61Var.mo5318();
        } else {
            hb1.m5791("expected array value.", f61Var);
        }
    }

    public static void expectStartObject(f61 f61Var) {
        if (((cu1) f61Var).f3865 == o61.f10581) {
            f61Var.mo5318();
        } else {
            hb1.m5791("expected object value.", f61Var);
        }
    }

    public static String getStringValue(f61 f61Var) {
        o61 o61Var = ((cu1) f61Var).f3865;
        if (o61Var == o61.f10576) {
            return f61Var.mo5314();
        }
        ab2.m3408(f61Var, "expected string value, but was ", o61Var);
        return null;
    }

    public static void skipFields(f61 f61Var) {
        while (true) {
            o61 o61Var = ((cu1) f61Var).f3865;
            if (o61Var == null || o61Var.f10583) {
                return;
            }
            if (o61Var.f10582) {
                f61Var.mo4095();
            } else if (o61Var != o61.f10578 && !o61Var.f10584) {
                ab2.m3408(f61Var, "Can't skip token: ", o61Var);
                return;
            }
            f61Var.mo5318();
        }
    }

    public static void skipValue(f61 f61Var) {
        o61 o61Var = ((cu1) f61Var).f3865;
        if (o61Var.f10582) {
            f61Var.mo4095();
        } else if (!o61Var.f10584) {
            ab2.m3408(f61Var, "Can't skip JSON value token: ", o61Var);
            return;
        }
        f61Var.mo5318();
    }

    public abstract T deserialize(f61 f61Var);

    public T deserialize(InputStream inputStream) {
        t51 t51Var = Util.JSON;
        g01 m9229 = t51Var.m9229(t51.m9226(inputStream), false);
        try {
            cu1 m9346 = new tl(m9229, inputStream).m9346(t51Var.f13823, t51Var.f13822, t51Var.f13821, t51Var.f13824);
            m9346.mo5318();
            return deserialize(m9346);
        } catch (IOException | RuntimeException e) {
            if (m9229.f5849) {
                try {
                    inputStream.close();
                } catch (Exception e2) {
                    e.addSuppressed(e2);
                }
            }
            throw e;
        }
    }

    public T deserialize(String str) {
        try {
            u12 m9227 = Util.JSON.m9227(str);
            m9227.mo5318();
            return deserialize(m9227);
        } catch (d61 e) {
            throw e;
        } catch (IOException e2) {
            ab2.m3400("Impossible I/O exception", e2);
            return null;
        }
    }

    public String serialize(T t) {
        return serialize((StoneSerializer<T>) t, false);
    }

    public String serialize(T t, boolean z) {
        String str;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            serialize(t, byteArrayOutputStream, z);
            return new String(byteArrayOutputStream.toByteArray(), UTF8);
        } catch (u51 e) {
            e = e;
            str = "Impossible JSON exception";
            ab2.m3400(str, e);
            return null;
        } catch (IOException e2) {
            e = e2;
            str = "Impossible I/O exception";
            ab2.m3400(str, e);
            return null;
        }
    }

    public abstract void serialize(T t, w51 w51Var);

    public void serialize(T t, OutputStream outputStream) {
        serialize(t, outputStream, false);
    }

    public void serialize(T t, OutputStream outputStream, boolean z) {
        nw2 m9230 = Util.JSON.m9230(outputStream);
        if (z && m9230.f15573 == null) {
            m9230.f15573 = new d20();
        }
        try {
            serialize((StoneSerializer<T>) t, m9230);
            m9230.flush();
        } catch (u51 e) {
            ab2.m3400("Impossible JSON generation exception", e);
        }
    }
}

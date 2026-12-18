package com.google.gson.stream;

import i.bo0;
import i.jk;
import i.jw0;
import i.mw;
import i.vk0;
import i.yi2;
import java.io.Closeable;
import java.io.Flushable;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class JsonWriter implements Closeable, Flushable {
    private static final String[] HTML_SAFE_REPLACEMENT_CHARS;
    private String deferredName;
    private String formattedColon;
    private String formattedComma;
    private bo0 formattingStyle;
    private boolean htmlSafe;
    private final Writer out;
    private boolean serializeNulls;
    private int[] stack = new int[32];
    private int stackSize = 0;
    private yi2 strictness;
    private boolean usesEmptyNewlineAndIndent;
    private static final Pattern VALID_JSON_NUMBER_PATTERN = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    private static final String[] REPLACEMENT_CHARS = new String[128];

    static {
        int i2 = 0;
        while (true) {
            String[] strArr = REPLACEMENT_CHARS;
            if (i2 > 31) {
                strArr[34] = "\\\"";
                strArr[92] = "\\\\";
                strArr[9] = "\\t";
                strArr[8] = "\\b";
                strArr[10] = "\\n";
                strArr[13] = "\\r";
                strArr[12] = "\\f";
                String[] strArr2 = (String[]) strArr.clone();
                HTML_SAFE_REPLACEMENT_CHARS = strArr2;
                strArr2[60] = "\\u003c";
                strArr2[62] = "\\u003e";
                strArr2[38] = "\\u0026";
                strArr2[61] = "\\u003d";
                strArr2[39] = "\\u0027";
                return;
            }
            strArr[i2] = String.format("\\u%04x", Integer.valueOf(i2));
            i2++;
        }
    }

    public JsonWriter(Writer writer) {
        push(6);
        this.strictness = yi2.f16771;
        this.serializeNulls = true;
        Objects.requireNonNull(writer, "out == null");
        this.out = writer;
        setFormattingStyle(bo0.f3337);
    }

    private static boolean alwaysCreatesValidJsonNumber(Class<? extends Number> cls) {
        return cls == Integer.class || cls == Long.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class;
    }

    private void beforeName() {
        int peek = peek();
        if (peek == 5) {
            this.out.write(this.formattedComma);
        } else if (peek != 3) {
            jk.m6318("Nesting problem.");
            return;
        }
        newline();
        replaceTop(4);
    }

    private void beforeValue() {
        String str;
        int peek = peek();
        if (peek == 1) {
            replaceTop(2);
        } else {
            if (peek != 2) {
                if (peek == 4) {
                    this.out.append((CharSequence) this.formattedColon);
                    replaceTop(5);
                    return;
                }
                if (peek != 6) {
                    if (peek == 7) {
                        str = this.strictness != yi2.f16770 ? "JSON must have only one top-level value." : "Nesting problem.";
                    }
                    jk.m6318(str);
                    return;
                }
                replaceTop(7);
                return;
            }
            this.out.append((CharSequence) this.formattedComma);
        }
        newline();
    }

    private JsonWriter closeScope(int i2, int i3, char c) {
        int peek = peek();
        if (peek == i3 || peek == i2) {
            String str = this.deferredName;
            if (str == null) {
                this.stackSize--;
                if (peek == i3) {
                    newline();
                }
                this.out.write(c);
                return this;
            }
            jw0.m6357(str, "Dangling name: ");
        } else {
            jk.m6318("Nesting problem.");
        }
        return null;
    }

    private void newline() {
        if (this.usesEmptyNewlineAndIndent) {
            return;
        }
        this.out.write(this.formattingStyle.f3339);
        int i2 = this.stackSize;
        for (int i3 = 1; i3 < i2; i3++) {
            this.out.write(this.formattingStyle.f3338);
        }
    }

    private JsonWriter openScope(int i2, char c) {
        beforeValue();
        push(i2);
        this.out.write(c);
        return this;
    }

    private int peek() {
        int i2 = this.stackSize;
        if (i2 != 0) {
            return this.stack[i2 - 1];
        }
        jk.m6318("JsonWriter is closed.");
        return 0;
    }

    private void push(int i2) {
        int i3 = this.stackSize;
        int[] iArr = this.stack;
        if (i3 == iArr.length) {
            iArr = Arrays.copyOf(iArr, i3 << 1);
            this.stack = iArr;
        }
        int i4 = this.stackSize;
        this.stackSize = i4 + 1;
        iArr[i4] = i2;
    }

    private void replaceTop(int i2) {
        this.stack[this.stackSize - 1] = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void string(String str) {
        int i2;
        String str2;
        String[] strArr = this.htmlSafe ? HTML_SAFE_REPLACEMENT_CHARS : REPLACEMENT_CHARS;
        this.out.write(34);
        int length = str.length();
        int i3 = 0;
        while (i2 < length) {
            char charAt = str.charAt(i2);
            if (charAt < 128) {
                str2 = strArr[charAt];
                i2 = str2 == null ? i2 + 1 : 0;
                if (i3 < i2) {
                    this.out.write(str, i3, i2 - i3);
                }
                this.out.write(str2);
                i3 = i2 + 1;
            } else {
                if (charAt == 8232) {
                    str2 = "\\u2028";
                } else if (charAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i3 < i2) {
                }
                this.out.write(str2);
                i3 = i2 + 1;
            }
        }
        if (i3 < length) {
            this.out.write(str, i3, length - i3);
        }
        this.out.write(34);
    }

    private void writeDeferredName() {
        if (this.deferredName != null) {
            beforeName();
            string(this.deferredName);
            this.deferredName = null;
        }
    }

    public JsonWriter beginArray() {
        writeDeferredName();
        return openScope(1, '[');
    }

    public JsonWriter beginObject() {
        writeDeferredName();
        return openScope(3, '{');
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.out.close();
        int i2 = this.stackSize;
        if (i2 > 1 || (i2 == 1 && this.stack[i2 - 1] != 7)) {
            vk0.m9708("Incomplete document");
        } else {
            this.stackSize = 0;
        }
    }

    public JsonWriter endArray() {
        return closeScope(1, 2, ']');
    }

    public JsonWriter endObject() {
        return closeScope(3, 5, '}');
    }

    @Override // java.io.Flushable
    public void flush() {
        if (this.stackSize != 0) {
            this.out.flush();
        } else {
            jk.m6318("JsonWriter is closed.");
        }
    }

    public final bo0 getFormattingStyle() {
        return this.formattingStyle;
    }

    public final boolean getSerializeNulls() {
        return this.serializeNulls;
    }

    public final yi2 getStrictness() {
        return this.strictness;
    }

    public final boolean isHtmlSafe() {
        return this.htmlSafe;
    }

    public boolean isLenient() {
        return this.strictness == yi2.f16770;
    }

    public JsonWriter jsonValue(String str) {
        if (str == null) {
            return nullValue();
        }
        writeDeferredName();
        beforeValue();
        this.out.append((CharSequence) str);
        return this;
    }

    public JsonWriter name(String str) {
        String str2;
        Objects.requireNonNull(str, "name == null");
        if (this.deferredName == null) {
            int peek = peek();
            if (peek == 3 || peek == 5) {
                this.deferredName = str;
                return this;
            }
            str2 = "Please begin an object before writing a name.";
        } else {
            str2 = "Already wrote a name, expecting a value.";
        }
        jk.m6318(str2);
        return null;
    }

    public JsonWriter nullValue() {
        if (this.deferredName != null) {
            if (!this.serializeNulls) {
                this.deferredName = null;
                return this;
            }
            writeDeferredName();
        }
        beforeValue();
        this.out.write("null");
        return this;
    }

    public final void setFormattingStyle(bo0 bo0Var) {
        Objects.requireNonNull(bo0Var);
        this.formattingStyle = bo0Var;
        this.formattedComma = ",";
        if (bo0Var.f3340) {
            this.formattedColon = ": ";
            if (bo0Var.f3339.isEmpty()) {
                this.formattedComma = ", ";
            }
        } else {
            this.formattedColon = ":";
        }
        this.usesEmptyNewlineAndIndent = this.formattingStyle.f3339.isEmpty() && this.formattingStyle.f3338.isEmpty();
    }

    public final void setHtmlSafe(boolean z) {
        this.htmlSafe = z;
    }

    public final void setIndent(String str) {
        if (str.isEmpty()) {
            setFormattingStyle(bo0.f3337);
        } else {
            bo0 bo0Var = bo0.f3336;
            setFormattingStyle(new bo0(bo0Var.f3339, str, bo0Var.f3340));
        }
    }

    public final void setLenient(boolean z) {
        setStrictness(z ? yi2.f16770 : yi2.f16771);
    }

    public final void setSerializeNulls(boolean z) {
        this.serializeNulls = z;
    }

    public final void setStrictness(yi2 yi2Var) {
        Objects.requireNonNull(yi2Var);
        this.strictness = yi2Var;
    }

    public JsonWriter value(double d) {
        writeDeferredName();
        if (this.strictness == yi2.f16770 || !(Double.isNaN(d) || Double.isInfinite(d))) {
            beforeValue();
            this.out.append((CharSequence) Double.toString(d));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
    }

    public JsonWriter value(float f) {
        writeDeferredName();
        if (this.strictness == yi2.f16770 || !(Float.isNaN(f) || Float.isInfinite(f))) {
            beforeValue();
            this.out.append((CharSequence) Float.toString(f));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + f);
    }

    public JsonWriter value(long j) {
        writeDeferredName();
        beforeValue();
        this.out.write(Long.toString(j));
        return this;
    }

    public JsonWriter value(Boolean bool) {
        if (bool == null) {
            return nullValue();
        }
        writeDeferredName();
        beforeValue();
        this.out.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public JsonWriter value(Number number) {
        if (number == null) {
            return nullValue();
        }
        writeDeferredName();
        String obj = number.toString();
        Class<?> cls = number.getClass();
        if (!alwaysCreatesValidJsonNumber(cls)) {
            if (obj.equals("-Infinity") || obj.equals("Infinity") || obj.equals("NaN")) {
                if (this.strictness != yi2.f16770) {
                    jk.m6316("Numeric values must be finite, but was ".concat(obj));
                    return null;
                }
            } else if (cls != Float.class && cls != Double.class && !VALID_JSON_NUMBER_PATTERN.matcher(obj).matches()) {
                mw.m7328("String created by ", cls, " is not a valid JSON number: ", obj);
                return null;
            }
        }
        beforeValue();
        this.out.append((CharSequence) obj);
        return this;
    }

    public JsonWriter value(String str) {
        if (str == null) {
            return nullValue();
        }
        writeDeferredName();
        beforeValue();
        string(str);
        return this;
    }

    public JsonWriter value(boolean z) {
        writeDeferredName();
        beforeValue();
        this.out.write(z ? "true" : "false");
        return this;
    }
}

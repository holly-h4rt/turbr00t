package com.dropbox.core.util;

import com.dropbox.core.json.JsonDateReader;
import i.jk;
import i.zw1;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class DumpWriter {

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Multiline extends DumpWriter {
        private final StringBuilder buf;
        private int currentIndent;
        private final int indentAmount;
        boolean nl;

        public Multiline(StringBuilder sb, int i2, int i3, boolean z) {
            this.nl = true;
            if (sb == null) {
                jk.m6316("'buf' must not be null");
                throw null;
            }
            if (i2 < 0) {
                jk.m6316("'indentAmount' must be non-negative");
                throw null;
            }
            if (i3 < 0) {
                jk.m6316("'currentIndent' must be non-negative");
                throw null;
            }
            this.buf = sb;
            this.indentAmount = i2;
            this.currentIndent = i3;
            this.nl = z;
        }

        public Multiline(StringBuilder sb, int i2, boolean z) {
            this(sb, i2, 0, z);
        }

        private void indentLess() {
            int i2 = this.indentAmount;
            int i3 = this.currentIndent;
            if (i2 <= i3) {
                this.currentIndent = i3 - i2;
            } else {
                jk.m6318("indent went negative");
            }
        }

        private void indentMore() {
            this.currentIndent += this.indentAmount;
        }

        private void prefix() {
            if (this.nl) {
                int i2 = this.currentIndent;
                for (int i3 = 0; i3 < i2; i3++) {
                    this.buf.append(' ');
                }
            }
        }

        @Override // com.dropbox.core.util.DumpWriter
        public DumpWriter f(String str) {
            if (!this.nl) {
                jk.m6315("called fieldStart() in a bad state");
                return null;
            }
            prefix();
            StringBuilder sb = this.buf;
            sb.append(str);
            sb.append(" = ");
            this.nl = false;
            return this;
        }

        @Override // com.dropbox.core.util.DumpWriter
        public DumpWriter listEnd() {
            if (!this.nl) {
                jk.m6315("called listEnd() in a bad state");
                return null;
            }
            indentLess();
            prefix();
            this.buf.append("]\n");
            this.nl = true;
            return this;
        }

        @Override // com.dropbox.core.util.DumpWriter
        public DumpWriter listStart() {
            prefix();
            this.buf.append("[\n");
            this.nl = true;
            indentMore();
            return this;
        }

        @Override // com.dropbox.core.util.DumpWriter
        public DumpWriter recordEnd() {
            if (!this.nl) {
                jk.m6315("called recordEnd() in a bad state");
                return null;
            }
            indentLess();
            prefix();
            this.buf.append("}\n");
            this.nl = true;
            return this;
        }

        @Override // com.dropbox.core.util.DumpWriter
        public DumpWriter recordStart(String str) {
            prefix();
            if (str != null) {
                StringBuilder sb = this.buf;
                sb.append(str);
                sb.append(" ");
            }
            this.buf.append("{\n");
            this.nl = true;
            indentMore();
            return this;
        }

        @Override // com.dropbox.core.util.DumpWriter
        public DumpWriter verbatim(String str) {
            prefix();
            this.buf.append(str);
            this.buf.append('\n');
            this.nl = true;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Plain extends DumpWriter {
        private StringBuilder buf;
        private boolean needSep = false;

        public Plain(StringBuilder sb) {
            this.buf = sb;
        }

        private void sep() {
            if (this.needSep) {
                this.buf.append(", ");
            } else {
                this.needSep = true;
            }
        }

        @Override // com.dropbox.core.util.DumpWriter
        public DumpWriter f(String str) {
            sep();
            StringBuilder sb = this.buf;
            sb.append(str);
            sb.append('=');
            this.needSep = false;
            return this;
        }

        @Override // com.dropbox.core.util.DumpWriter
        public DumpWriter listEnd() {
            this.buf.append("]");
            this.needSep = true;
            return this;
        }

        @Override // com.dropbox.core.util.DumpWriter
        public DumpWriter listStart() {
            sep();
            this.buf.append("[");
            this.needSep = false;
            return this;
        }

        @Override // com.dropbox.core.util.DumpWriter
        public DumpWriter recordEnd() {
            this.buf.append(")");
            this.needSep = true;
            return this;
        }

        @Override // com.dropbox.core.util.DumpWriter
        public DumpWriter recordStart(String str) {
            if (str != null) {
                this.buf.append(str);
            }
            this.buf.append("(");
            this.needSep = false;
            return this;
        }

        @Override // com.dropbox.core.util.DumpWriter
        public DumpWriter verbatim(String str) {
            sep();
            this.buf.append(str);
            return this;
        }
    }

    public static String toStringDate(Date date) {
        if (date == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder("\"");
        GregorianCalendar gregorianCalendar = new GregorianCalendar(JsonDateReader.UTC);
        gregorianCalendar.setTime(date);
        String num = Integer.toString(gregorianCalendar.get(1));
        String zeroPad = zeroPad(Integer.toString(gregorianCalendar.get(2) + 1), 2);
        String zeroPad2 = zeroPad(Integer.toString(gregorianCalendar.get(5)), 2);
        String zeroPad3 = zeroPad(Integer.toString(gregorianCalendar.get(11)), 2);
        String zeroPad4 = zeroPad(Integer.toString(gregorianCalendar.get(12)), 2);
        String zeroPad5 = zeroPad(Integer.toString(gregorianCalendar.get(13)), 2);
        zw1.m10434(sb, num, "/", zeroPad, "/");
        zw1.m10434(sb, zeroPad2, " ", zeroPad3, ":");
        sb.append(zeroPad4);
        sb.append(":");
        sb.append(zeroPad5);
        sb.append(" UTC\"");
        return sb.toString();
    }

    private static String zeroPad(String str, int i2) {
        while (str.length() < i2) {
            str = "0".concat(str);
        }
        return str;
    }

    public abstract DumpWriter f(String str);

    public DumpWriter fieldVerbatim(String str, String str2) {
        return f(str).verbatim(str2);
    }

    public abstract DumpWriter listEnd();

    public abstract DumpWriter listStart();

    public abstract DumpWriter recordEnd();

    public abstract DumpWriter recordStart(String str);

    public DumpWriter v(double d) {
        return verbatim(Double.toString(d));
    }

    public DumpWriter v(float f) {
        return verbatim(Float.toString(f));
    }

    public DumpWriter v(int i2) {
        return verbatim(Integer.toString(i2));
    }

    public DumpWriter v(long j) {
        return verbatim(Long.toString(j));
    }

    public DumpWriter v(Dumpable dumpable) {
        if (dumpable == null) {
            verbatim("null");
        } else {
            recordStart(dumpable.getTypeName());
            dumpable.dumpFields(this);
            recordEnd();
        }
        return this;
    }

    public DumpWriter v(Iterable<? extends Dumpable> iterable) {
        if (iterable == null) {
            verbatim("null");
        } else {
            listStart();
            Iterator<? extends Dumpable> it = iterable.iterator();
            while (it.hasNext()) {
                v(it.next());
            }
            listEnd();
        }
        return this;
    }

    public DumpWriter v(Long l) {
        return verbatim(l == null ? "null" : Long.toString(l.longValue()));
    }

    public DumpWriter v(String str) {
        verbatim(str == null ? "null" : StringUtil.jq(str));
        return this;
    }

    public DumpWriter v(Date date) {
        return verbatim(toStringDate(date));
    }

    public DumpWriter v(boolean z) {
        return verbatim(Boolean.toString(z));
    }

    public abstract DumpWriter verbatim(String str);
}

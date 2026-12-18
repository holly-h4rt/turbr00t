package com.google.android.gms.common.server.response;

import acr.browser.lightning.view.Barcode;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import i.vs1;
import i.zw1;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class FastParser<T extends FastJsonResponse> {
    private static final char[] zaf = {'u', 'l', 'l'};
    private static final char[] zag = {'r', 'u', 'e'};
    private static final char[] zah = {'r', 'u', 'e', '\"'};
    private static final char[] zai = {'a', 'l', 's', 'e'};
    private static final char[] zaj = {'a', 'l', 's', 'e', '\"'};
    private static final char[] zak = {'\n'};
    private static final zai zam = new zaa();
    private static final zai zan = new zab();
    private static final zai zao = new zac();
    private static final zai zap = new zad();
    private static final zai zaq = new zae();
    private static final zai zar = new zaf();
    private static final zai zas = new zag();
    private static final zai zat = new zah();
    private final char[] zaa = new char[1];
    private final char[] zab = new char[32];
    private final char[] zac = new char[Barcode.UPC_E];
    private final StringBuilder zad = new StringBuilder(32);
    private final StringBuilder zae = new StringBuilder(Barcode.UPC_E);
    private final Stack zal = new Stack();

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class ParseException extends Exception {
        public ParseException(String str) {
            super(str);
        }

        public ParseException(String str, Throwable th) {
            super(str, th);
        }

        public ParseException(Throwable th) {
            super(th);
        }
    }

    private static final String zaA(BufferedReader bufferedReader, char[] cArr, StringBuilder sb, char[] cArr2) {
        sb.setLength(0);
        int length = cArr.length;
        bufferedReader.mark(length);
        boolean z = false;
        boolean z2 = false;
        loop0: while (true) {
            int read = bufferedReader.read(cArr);
            if (read == -1) {
                throw new ParseException("Unexpected EOF while parsing string");
            }
            int i2 = 0;
            while (i2 < read) {
                char c = cArr[i2];
                if (!Character.isISOControl(c) || (cArr2 != null && cArr2[0] == c)) {
                    int i3 = i2 + 1;
                    if (c == '\"') {
                        if (!z) {
                            sb.append(cArr, 0, i2);
                            bufferedReader.reset();
                            bufferedReader.skip(i3);
                            String sb2 = sb.toString();
                            return z2 ? JsonUtils.unescapeString(sb2) : sb2;
                        }
                    } else if (c == '\\') {
                        z = !z;
                        z2 = true;
                        i2 = i3;
                    }
                    z = false;
                    i2 = i3;
                }
            }
            sb.append(cArr, 0, read);
            bufferedReader.mark(length);
        }
        throw new ParseException("Unexpected control character while reading string");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean zai(BufferedReader bufferedReader, FastJsonResponse fastJsonResponse) {
        boolean z;
        HashMap hashMap;
        int i2 = 1;
        Map<String, FastJsonResponse.Field<?, ?>> fieldMappings = fastJsonResponse.getFieldMappings();
        String zaj2 = zaj(bufferedReader);
        if (zaj2 != null) {
            while (zaj2 != null) {
                FastJsonResponse.Field<?, ?> field = fieldMappings.get(zaj2);
                if (field == null) {
                    zaj2 = zak(bufferedReader);
                } else {
                    Stack stack = this.zal;
                    stack.push(4);
                    int i3 = field.zaa;
                    char c = '}';
                    String str = null;
                    switch (i3) {
                        case 0:
                            if (!field.zab) {
                                fastJsonResponse.zaa(field, zab(bufferedReader));
                                break;
                            } else {
                                fastJsonResponse.zab(field, zam(bufferedReader, zam));
                                break;
                            }
                        case 1:
                            if (!field.zab) {
                                fastJsonResponse.zac(field, zad(bufferedReader));
                                break;
                            } else {
                                fastJsonResponse.zad(field, zam(bufferedReader, zas));
                                break;
                            }
                        case 2:
                            if (!field.zab) {
                                fastJsonResponse.zae(field, zac(bufferedReader));
                                break;
                            } else {
                                fastJsonResponse.zaf(field, zam(bufferedReader, zan));
                                break;
                            }
                        case 3:
                            if (!field.zab) {
                                fastJsonResponse.zag(field, zaf(bufferedReader));
                                break;
                            } else {
                                fastJsonResponse.zah(field, zam(bufferedReader, zao));
                                break;
                            }
                        case 4:
                            if (!field.zab) {
                                fastJsonResponse.zai(field, zag(bufferedReader));
                                break;
                            } else {
                                fastJsonResponse.zaj(field, zam(bufferedReader, zap));
                                break;
                            }
                        case 5:
                            if (!field.zab) {
                                fastJsonResponse.zak(field, zah(bufferedReader));
                                break;
                            } else {
                                fastJsonResponse.zal(field, zam(bufferedReader, zat));
                                break;
                            }
                        case 6:
                            if (!field.zab) {
                                fastJsonResponse.zam(field, zar(bufferedReader, false));
                                break;
                            } else {
                                fastJsonResponse.zan(field, zam(bufferedReader, zaq));
                                break;
                            }
                        case 7:
                            if (!field.zab) {
                                fastJsonResponse.zao(field, zaa(bufferedReader));
                                break;
                            } else {
                                fastJsonResponse.zap(field, zam(bufferedReader, zar));
                                break;
                            }
                        case 8:
                            fastJsonResponse.zaq(field, Base64Utils.decode(zan(bufferedReader, this.zac, this.zae, zak)));
                            break;
                        case 9:
                            fastJsonResponse.zaq(field, Base64Utils.decodeUrlSafe(zan(bufferedReader, this.zac, this.zae, zak)));
                            break;
                        case 10:
                            char zaw = zaw(bufferedReader);
                            if (zaw == 'n') {
                                zay(bufferedReader, zaf);
                                hashMap = null;
                            } else {
                                if (zaw != '{') {
                                    throw new ParseException("Expected start of a map object");
                                }
                                stack.push(1);
                                hashMap = new HashMap();
                                while (true) {
                                    char zaw2 = zaw(bufferedReader);
                                    if (zaw2 == 0) {
                                        throw new ParseException("Unexpected EOF");
                                    }
                                    if (zaw2 == '\"') {
                                        char[] cArr = this.zab;
                                        StringBuilder sb = this.zad;
                                        String zaA = zaA(bufferedReader, cArr, sb, null);
                                        if (zaw(bufferedReader) != ':') {
                                            throw new ParseException("No map value found for key ".concat(String.valueOf(zaA)));
                                        }
                                        if (zaw(bufferedReader) != '\"') {
                                            throw new ParseException("Expected String value for key ".concat(String.valueOf(zaA)));
                                        }
                                        hashMap.put(zaA, zaA(bufferedReader, cArr, sb, null));
                                        char zaw3 = zaw(bufferedReader);
                                        if (zaw3 == ',') {
                                            i2 = 1;
                                            c = '}';
                                        } else {
                                            if (zaw3 != '}') {
                                                throw new ParseException(zw1.m10446(new StringBuilder(String.valueOf(zaw3).length() + 47), "Unexpected character while parsing string map: ", zaw3));
                                            }
                                            zaz(1);
                                        }
                                    } else if (zaw2 == c) {
                                        zaz(i2);
                                    } else {
                                        i2 = 1;
                                        c = '}';
                                    }
                                }
                            }
                            fastJsonResponse.zar(field, hashMap);
                            break;
                        case 11:
                            if (field.zab) {
                                char zaw4 = zaw(bufferedReader);
                                if (zaw4 == 'n') {
                                    zay(bufferedReader, zaf);
                                    fastJsonResponse.addConcreteTypeArrayInternal(field, field.zae, null);
                                    break;
                                } else {
                                    stack.push(5);
                                    if (zaw4 != '[') {
                                        throw new ParseException("Expected array start");
                                    }
                                    fastJsonResponse.addConcreteTypeArrayInternal(field, field.zae, zav(bufferedReader, field));
                                    break;
                                }
                            } else {
                                char zaw5 = zaw(bufferedReader);
                                if (zaw5 == 'n') {
                                    zay(bufferedReader, zaf);
                                    fastJsonResponse.addConcreteTypeInternal(field, field.zae, null);
                                    break;
                                } else {
                                    stack.push(1);
                                    if (zaw5 != '{') {
                                        throw new ParseException("Expected start of object");
                                    }
                                    try {
                                        FastJsonResponse zaf2 = field.zaf();
                                        zai(bufferedReader, zaf2);
                                        fastJsonResponse.addConcreteTypeInternal(field, field.zae, zaf2);
                                        break;
                                    } catch (IllegalAccessException e) {
                                        throw new ParseException("Error instantiating inner object", e);
                                    } catch (InstantiationException e2) {
                                        throw new ParseException("Error instantiating inner object", e2);
                                    }
                                }
                            }
                        default:
                            throw new ParseException(vs1.m9732(new StringBuilder(String.valueOf(i3).length() + 19), "Invalid field type ", i3));
                    }
                    zaz(4);
                    zaz(2);
                    char zaw6 = zaw(bufferedReader);
                    if (zaw6 == ',') {
                        str = zaj(bufferedReader);
                    } else if (zaw6 != '}') {
                        throw new ParseException(zw1.m10446(new StringBuilder(String.valueOf(zaw6).length() + 54), "Expected end of object or field separator, but found: ", zaw6));
                    }
                    zaj2 = str;
                }
                i2 = 1;
            }
            z = true;
        } else {
            z = false;
        }
        zaz(1);
        return z;
    }

    private final String zaj(BufferedReader bufferedReader) {
        Stack stack = this.zal;
        stack.push(2);
        char zaw = zaw(bufferedReader);
        String str = null;
        if (zaw == '\"') {
            stack.push(3);
            str = zaA(bufferedReader, this.zab, this.zad, null);
            zaz(3);
            if (zaw(bufferedReader) != ':') {
                throw new ParseException("Expected key/value separator");
            }
        } else if (zaw == ']') {
            zaz(2);
            zaz(1);
            zaz(5);
        } else {
            if (zaw != '}') {
                throw new ParseException(zw1.m10446(new StringBuilder(String.valueOf(zaw).length() + 18), "Unexpected token: ", zaw));
            }
            zaz(2);
        }
        return str;
    }

    private final String zak(BufferedReader bufferedReader) {
        bufferedReader.mark(Barcode.UPC_E);
        char zaw = zaw(bufferedReader);
        int i2 = 1;
        if (zaw == '\"') {
            char[] cArr = this.zaa;
            if (bufferedReader.read(cArr) == -1) {
                throw new ParseException("Unexpected EOF while parsing string");
            }
            char c = cArr[0];
            boolean z = false;
            do {
                if (c == '\"') {
                    if (z) {
                        z = true;
                        c = '\"';
                    }
                }
                z = c == '\\' ? !z : false;
                if (bufferedReader.read(cArr) == -1) {
                    throw new ParseException("Unexpected EOF while parsing string");
                }
                c = cArr[0];
            } while (!Character.isISOControl(c));
            throw new ParseException("Unexpected control character while reading string");
        }
        if (zaw == ',') {
            throw new ParseException("Missing value");
        }
        if (zaw == '[') {
            this.zal.push(5);
            bufferedReader.mark(32);
            if (zaw(bufferedReader) != ']') {
                bufferedReader.reset();
                boolean z2 = false;
                boolean z3 = false;
                while (i2 > 0) {
                    char zaw2 = zaw(bufferedReader);
                    if (zaw2 == 0) {
                        throw new ParseException("Unexpected EOF while parsing array");
                    }
                    if (Character.isISOControl(zaw2)) {
                        throw new ParseException("Unexpected control character while reading array");
                    }
                    if (zaw2 == '\"') {
                        if (!z2) {
                            z3 = !z3;
                        }
                        zaw2 = '\"';
                    }
                    if (zaw2 == '[') {
                        if (!z3) {
                            i2++;
                        }
                        zaw2 = '[';
                    }
                    if (zaw2 == ']' && !z3) {
                        i2--;
                    }
                    z2 = (zaw2 == '\\' && z3) ? !z2 : false;
                }
            }
            zaz(5);
        } else if (zaw != '{') {
            bufferedReader.reset();
            zax(bufferedReader, this.zac);
        } else {
            this.zal.push(1);
            bufferedReader.mark(32);
            char zaw3 = zaw(bufferedReader);
            if (zaw3 != '}') {
                if (zaw3 != '\"') {
                    StringBuilder sb = new StringBuilder(String.valueOf(zaw3).length() + 17);
                    sb.append("Unexpected token ");
                    sb.append(zaw3);
                    throw new ParseException(sb.toString());
                }
                bufferedReader.reset();
                zaj(bufferedReader);
                do {
                } while (zak(bufferedReader) != null);
            }
            zaz(1);
        }
        char zaw4 = zaw(bufferedReader);
        if (zaw4 == ',') {
            zaz(2);
            return zaj(bufferedReader);
        }
        if (zaw4 == '}') {
            zaz(2);
            return null;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(zaw4).length() + 17);
        sb2.append("Unexpected token ");
        sb2.append(zaw4);
        throw new ParseException(sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zal, reason: merged with bridge method [inline-methods] */
    public final String zaa(BufferedReader bufferedReader) {
        return zan(bufferedReader, this.zab, this.zad, null);
    }

    private final ArrayList zam(BufferedReader bufferedReader, zai zaiVar) {
        char zaw = zaw(bufferedReader);
        if (zaw == 'n') {
            zay(bufferedReader, zaf);
            return null;
        }
        if (zaw != '[') {
            throw new ParseException("Expected start of array");
        }
        this.zal.push(5);
        ArrayList arrayList = new ArrayList();
        while (true) {
            bufferedReader.mark(Barcode.UPC_E);
            char zaw2 = zaw(bufferedReader);
            if (zaw2 == 0) {
                throw new ParseException("Unexpected EOF");
            }
            if (zaw2 != ',') {
                if (zaw2 == ']') {
                    zaz(5);
                    return arrayList;
                }
                bufferedReader.reset();
                arrayList.add(zaiVar.zaa(this, bufferedReader));
            }
        }
    }

    private final String zan(BufferedReader bufferedReader, char[] cArr, StringBuilder sb, char[] cArr2) {
        char zaw = zaw(bufferedReader);
        if (zaw == '\"') {
            return zaA(bufferedReader, cArr, sb, cArr2);
        }
        if (zaw != 'n') {
            throw new ParseException("Expected string");
        }
        zay(bufferedReader, zaf);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zao, reason: merged with bridge method [inline-methods] */
    public final int zab(BufferedReader bufferedReader) {
        int i2;
        int i3;
        char[] cArr = this.zac;
        int zax = zax(bufferedReader, cArr);
        if (zax == 0) {
            return 0;
        }
        if (zax <= 0) {
            throw new ParseException("No number to parse");
        }
        char c = cArr[0];
        int i4 = c == '-' ? Integer.MIN_VALUE : -2147483647;
        int i5 = c == '-' ? 1 : 0;
        if (i5 < zax) {
            i3 = i5 + 1;
            int digit = Character.digit(cArr[i5], 10);
            if (digit < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            i2 = -digit;
        } else {
            i2 = 0;
            i3 = i5;
        }
        while (i3 < zax) {
            int i6 = i3 + 1;
            int digit2 = Character.digit(cArr[i3], 10);
            if (digit2 < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            if (i2 < -214748364) {
                throw new ParseException("Number too large");
            }
            int i7 = i2 * 10;
            if (i7 < i4 + digit2) {
                throw new ParseException("Number too large");
            }
            i2 = i7 - digit2;
            i3 = i6;
        }
        if (i5 == 0) {
            return -i2;
        }
        if (i3 > 1) {
            return i2;
        }
        throw new ParseException("No digits to parse");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zap, reason: merged with bridge method [inline-methods] */
    public final long zac(BufferedReader bufferedReader) {
        long j;
        int i2;
        char[] cArr = this.zac;
        int zax = zax(bufferedReader, cArr);
        if (zax == 0) {
            return 0L;
        }
        if (zax <= 0) {
            throw new ParseException("No number to parse");
        }
        char c = cArr[0];
        long j2 = c == '-' ? Long.MIN_VALUE : -9223372036854775807L;
        int i3 = c == '-' ? 1 : 0;
        if (i3 < zax) {
            i2 = i3 + 1;
            int digit = Character.digit(cArr[i3], 10);
            if (digit < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            j = -digit;
        } else {
            j = 0;
            i2 = i3;
        }
        while (i2 < zax) {
            int i4 = i2 + 1;
            int digit2 = Character.digit(cArr[i2], 10);
            if (digit2 < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            if (j < -922337203685477580L) {
                throw new ParseException("Number too large");
            }
            long j3 = j * 10;
            long j4 = digit2;
            if (j3 < j2 + j4) {
                throw new ParseException("Number too large");
            }
            j = j3 - j4;
            i2 = i4;
        }
        if (i3 == 0) {
            return -j;
        }
        if (i2 > 1) {
            return j;
        }
        throw new ParseException("No digits to parse");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zaq, reason: merged with bridge method [inline-methods] */
    public final BigInteger zad(BufferedReader bufferedReader) {
        char[] cArr = this.zac;
        int zax = zax(bufferedReader, cArr);
        if (zax == 0) {
            return null;
        }
        return new BigInteger(new String(cArr, 0, zax));
    }

    private final boolean zar(BufferedReader bufferedReader, boolean z) {
        char zaw = zaw(bufferedReader);
        if (zaw == '\"') {
            if (z) {
                throw new ParseException("No boolean value found in string");
            }
            return zar(bufferedReader, true);
        }
        if (zaw == 'f') {
            zay(bufferedReader, z ? zaj : zai);
        } else {
            if (zaw != 'n') {
                if (zaw != 't') {
                    throw new ParseException(zw1.m10446(new StringBuilder(String.valueOf(zaw).length() + 18), "Unexpected token: ", zaw));
                }
                zay(bufferedReader, z ? zah : zag);
                return true;
            }
            zay(bufferedReader, zaf);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zas, reason: merged with bridge method [inline-methods] */
    public final float zaf(BufferedReader bufferedReader) {
        char[] cArr = this.zac;
        int zax = zax(bufferedReader, cArr);
        if (zax == 0) {
            return 0.0f;
        }
        return Float.parseFloat(new String(cArr, 0, zax));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zat, reason: merged with bridge method [inline-methods] */
    public final double zag(BufferedReader bufferedReader) {
        char[] cArr = this.zac;
        int zax = zax(bufferedReader, cArr);
        if (zax == 0) {
            return 0.0d;
        }
        return Double.parseDouble(new String(cArr, 0, zax));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zau, reason: merged with bridge method [inline-methods] */
    public final BigDecimal zah(BufferedReader bufferedReader) {
        char[] cArr = this.zac;
        int zax = zax(bufferedReader, cArr);
        if (zax == 0) {
            return null;
        }
        return new BigDecimal(new String(cArr, 0, zax));
    }

    private final ArrayList zav(BufferedReader bufferedReader, FastJsonResponse.Field field) {
        ArrayList arrayList = new ArrayList();
        char zaw = zaw(bufferedReader);
        if (zaw != ']') {
            if (zaw == 'n') {
                zay(bufferedReader, zaf);
                zaz(5);
                return null;
            }
            if (zaw != '{') {
                StringBuilder sb = new StringBuilder(String.valueOf(zaw).length() + 18);
                sb.append("Unexpected token: ");
                sb.append(zaw);
                throw new ParseException(sb.toString());
            }
            Stack stack = this.zal;
            stack.push(1);
            while (true) {
                try {
                    FastJsonResponse zaf2 = field.zaf();
                    if (!zai(bufferedReader, zaf2)) {
                        return arrayList;
                    }
                    arrayList.add(zaf2);
                    char zaw2 = zaw(bufferedReader);
                    if (zaw2 != ',') {
                        if (zaw2 != ']') {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(zaw2).length() + 18);
                            sb2.append("Unexpected token: ");
                            sb2.append(zaw2);
                            throw new ParseException(sb2.toString());
                        }
                    } else {
                        if (zaw(bufferedReader) != '{') {
                            throw new ParseException("Expected start of next object in array");
                        }
                        stack.push(1);
                    }
                } catch (IllegalAccessException e) {
                    throw new ParseException("Error instantiating inner object", e);
                } catch (InstantiationException e2) {
                    throw new ParseException("Error instantiating inner object", e2);
                }
            }
        }
        zaz(5);
        return arrayList;
    }

    private final char zaw(BufferedReader bufferedReader) {
        char[] cArr = this.zaa;
        if (bufferedReader.read(cArr) == -1) {
            return (char) 0;
        }
        while (Character.isWhitespace(cArr[0])) {
            if (bufferedReader.read(cArr) == -1) {
                return (char) 0;
            }
        }
        return cArr[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zax(BufferedReader bufferedReader, char[] cArr) {
        int i2;
        char zaw = zaw(bufferedReader);
        if (zaw == 0) {
            throw new ParseException("Unexpected EOF");
        }
        if (zaw == ',') {
            throw new ParseException("Missing value");
        }
        if (zaw == 'n') {
            zay(bufferedReader, zaf);
            return 0;
        }
        bufferedReader.mark(Barcode.UPC_E);
        if (zaw == '\"') {
            i2 = 0;
            boolean z = false;
            while (i2 < 1024 && bufferedReader.read(cArr, i2, 1) != -1) {
                char c = cArr[i2];
                if (Character.isISOControl(c)) {
                    throw new ParseException("Unexpected control character while reading string");
                }
                int i3 = i2 + 1;
                if (c == '\"') {
                    if (!z) {
                        bufferedReader.reset();
                        bufferedReader.skip(i3);
                        return i2;
                    }
                } else if (c == '\\') {
                    z = !z;
                    i2 = i3;
                }
                z = false;
                i2 = i3;
            }
            if (i2 != 1024) {
                throw new ParseException("Absurdly long value");
            }
            throw new ParseException("Unexpected EOF");
        }
        cArr[0] = zaw;
        i2 = 1;
        while (i2 < 1024 && bufferedReader.read(cArr, i2, 1) != -1) {
            char c2 = cArr[i2];
            if (c2 == '}' || c2 == ',' || Character.isWhitespace(c2) || cArr[i2] == ']') {
                bufferedReader.reset();
                bufferedReader.skip(i2 - 1);
                cArr[i2] = 0;
                return i2;
            }
            i2++;
        }
        if (i2 != 1024) {
        }
    }

    private final void zay(BufferedReader bufferedReader, char[] cArr) {
        int i2 = 0;
        while (true) {
            int length = cArr.length;
            if (i2 >= length) {
                return;
            }
            char[] cArr2 = this.zab;
            int read = bufferedReader.read(cArr2, 0, length - i2);
            if (read == -1) {
                throw new ParseException("Unexpected EOF");
            }
            for (int i3 = 0; i3 < read; i3++) {
                if (cArr[i3 + i2] != cArr2[i3]) {
                    throw new ParseException("Unexpected character");
                }
            }
            i2 += read;
        }
    }

    private final void zaz(int i2) {
        Stack stack = this.zal;
        if (stack.isEmpty()) {
            StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 35);
            sb.append("Expected state ");
            sb.append(i2);
            sb.append(" but had empty stack");
            throw new ParseException(sb.toString());
        }
        int intValue = ((Integer) stack.pop()).intValue();
        if (intValue == i2) {
            return;
        }
        int length = String.valueOf(i2).length();
        StringBuilder sb2 = new StringBuilder(String.valueOf(intValue).length() + length + 24);
        sb2.append("Expected state ");
        sb2.append(i2);
        sb2.append(" but had ");
        sb2.append(intValue);
        throw new ParseException(sb2.toString());
    }

    public void parse(InputStream inputStream, T t) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream), Barcode.UPC_E);
        try {
            try {
                Stack stack = this.zal;
                stack.push(0);
                char zaw = zaw(bufferedReader);
                if (zaw == 0) {
                    throw new ParseException("No data to parse");
                }
                if (zaw == '[') {
                    stack.push(5);
                    Map<String, FastJsonResponse.Field<?, ?>> fieldMappings = t.getFieldMappings();
                    if (fieldMappings.size() != 1) {
                        throw new ParseException("Object array response class must have a single Field");
                    }
                    FastJsonResponse.Field<?, ?> value = fieldMappings.entrySet().iterator().next().getValue();
                    t.addConcreteTypeArrayInternal(value, value.zae, zav(bufferedReader, value));
                } else {
                    if (zaw != '{') {
                        StringBuilder sb = new StringBuilder(String.valueOf(zaw).length() + 18);
                        sb.append("Unexpected token: ");
                        sb.append(zaw);
                        throw new ParseException(sb.toString());
                    }
                    stack.push(1);
                    zai(bufferedReader, t);
                }
                zaz(0);
            } catch (IOException e) {
                throw new ParseException(e);
            }
        } finally {
            try {
                bufferedReader.close();
            } catch (IOException unused) {
            }
        }
    }

    public final /* synthetic */ boolean zae(BufferedReader bufferedReader, boolean z) {
        return zar(bufferedReader, false);
    }
}

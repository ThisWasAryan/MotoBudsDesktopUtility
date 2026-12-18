package kotlin.text;

import defpackage.e3;
import defpackage.j;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1;
import kotlin.sequences.TransformingSequence;
import kotlin.text.DelimitedRangesSequence.AnonymousClass1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"kotlin/text/StringsKt__AppendableKt", "kotlin/text/StringsKt__IndentKt", "kotlin/text/StringsKt__RegexExtensionsJVMKt", "kotlin/text/StringsKt__RegexExtensionsKt", "kotlin/text/StringsKt__StringBuilderJVMKt", "kotlin/text/StringsKt__StringBuilderKt", "kotlin/text/StringsKt__StringNumberConversionsJVMKt", "kotlin/text/StringsKt__StringNumberConversionsKt", "kotlin/text/StringsKt__StringsJVMKt", "kotlin/text/StringsKt__StringsKt", "kotlin/text/StringsKt___StringsJvmKt", "kotlin/text/StringsKt___StringsKt"}, k = 4, mv = {2, 3, 0}, xi = 49)
public final class StringsKt extends StringsKt___StringsKt {
    public static boolean B(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!CharsKt.c(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static char C(CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() != 0) {
            return charSequence.charAt(charSequence.length() - 1);
        }
        j.z("Char sequence is empty.");
        return (char) 0;
    }

    public static int D(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = x(charSequence);
        }
        charSequence.getClass();
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c, i);
        }
        char[] cArr = {c};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(ArraysKt.P(cArr), i);
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            i = length;
        }
        while (-1 < i) {
            if (CharsKt__CharKt.a(cArr[0], charSequence.charAt(i), false)) {
                return i;
            }
            i--;
        }
        return -1;
    }

    public static int E(String str, int i, String str2) {
        int iX = (i & 2) != 0 ? x(str) : 0;
        str.getClass();
        str2.getClass();
        return str.lastIndexOf(str2, iX);
    }

    public static String F(int i, String str) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i < 0) {
            j.x(e3.j("Desired length ", i, " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static String G(String str) {
        return SequencesKt.i(new TransformingSequence(new StringsKt__StringsKt$lineSequence$$inlined$Sequence$1(str), new v2("    ", 17)), "\n");
    }

    public static boolean H(int i, int i2, int i3, String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static String I(String str, String str2) {
        str.getClass();
        return Q(str, str2, false) ? str.substring(str2.length()) : str;
    }

    public static String J(String str, String str2) {
        return v(str2, str) ? str.substring(0, str.length() - str2.length()) : str;
    }

    public static String K(String str) {
        str.getClass();
        return (str.length() >= 2 && Q(str, "\"", false) && v("\"", str)) ? str.substring(1, str.length() - 1) : str;
    }

    public static String L(int i, String str) {
        str.getClass();
        if (i < 0) {
            j.v(e3.i("Count 'n' must be non-negative, but was ", i, '.'));
            return null;
        }
        if (i == 0) {
            return "";
        }
        int i2 = 1;
        if (i == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length != 1) {
            StringBuilder sb = new StringBuilder(str.length() * i);
            if (1 <= i) {
                while (true) {
                    sb.append((CharSequence) str);
                    if (i2 == i) {
                        break;
                    }
                    i2++;
                }
            }
            return sb.toString();
        }
        char cCharAt = str.charAt(0);
        char[] cArr = new char[i];
        for (int i3 = 0; i3 < i; i3++) {
            cArr[i3] = cCharAt;
        }
        return new String(cArr);
    }

    public static String M(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        int iC = StringsKt__StringsKt.c(str, str2, 0, false);
        if (iC < 0) {
            return str;
        }
        int length = str2.length();
        int i = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i2 = 0;
        do {
            sb.append((CharSequence) str, i2, iC);
            sb.append(str3);
            i2 = iC + length;
            if (iC >= str.length()) {
                break;
            }
            iC = StringsKt__StringsKt.c(str, str2, iC + i, false);
        } while (iC > 0);
        sb.append((CharSequence) str, i2, str.length());
        return sb.toString();
    }

    public static List N(CharSequence charSequence, String[] strArr, int i) {
        int i2 = (i & 4) != 0 ? 0 : 2;
        charSequence.getClass();
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return StringsKt__StringsKt.i(str, charSequence, i2);
            }
        }
        Sequence sequenceF = StringsKt__StringsKt.f(charSequence, strArr, i2);
        ArrayList arrayList = new ArrayList(CollectionsKt.o(new SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1(sequenceF), 10));
        DelimitedRangesSequence.AnonymousClass1 anonymousClass1 = ((DelimitedRangesSequence) sequenceF).new AnonymousClass1();
        while (anonymousClass1.hasNext()) {
            arrayList.add(StringsKt__StringsKt.j(charSequence, (IntRange) anonymousClass1.next()));
        }
        return arrayList;
    }

    public static List O(String str, char[] cArr) {
        str.getClass();
        int i = 0;
        if (cArr.length == 1) {
            return StringsKt__StringsKt.i(String.valueOf(cArr[0]), str, 0);
        }
        StringsKt__StringsKt.h(0);
        DelimitedRangesSequence delimitedRangesSequence = new DelimitedRangesSequence(str, 0, new b(i, cArr));
        ArrayList arrayList = new ArrayList(CollectionsKt.o(new SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1(delimitedRangesSequence), 10));
        DelimitedRangesSequence.AnonymousClass1 anonymousClass1 = delimitedRangesSequence.new AnonymousClass1();
        while (anonymousClass1.hasNext()) {
            arrayList.add(StringsKt__StringsKt.j(str, (IntRange) anonymousClass1.next()));
        }
        return arrayList;
    }

    public static TransformingSequence P(final String str, String[] strArr) {
        str.getClass();
        return new TransformingSequence(StringsKt__StringsKt.f(str, strArr, 0), new Function1() { // from class: kotlin.text.c
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                IntRange intRange = (IntRange) obj;
                intRange.getClass();
                return StringsKt__StringsKt.j(str, intRange);
            }
        });
    }

    public static boolean Q(CharSequence charSequence, String str, boolean z) {
        charSequence.getClass();
        return (z || !(charSequence instanceof String)) ? StringsKt__StringsKt.g(charSequence, 0, str, 0, str.length(), z) : S((String) charSequence, str, false);
    }

    public static boolean R(String str, int i, String str2, boolean z) {
        str2.getClass();
        return !z ? T(str, i, str2, false) : StringsKt__StringsKt.g(str, i, str2, 0, str2.length(), z);
    }

    public static boolean S(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.startsWith(str2) : H(0, 0, str2.length(), str, str2, z);
    }

    public static boolean T(String str, int i, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.startsWith(str2, i) : H(i, 0, str2.length(), str, str2, z);
    }

    public static boolean U(String str, char c) {
        str.getClass();
        return str.length() > 0 && CharsKt__CharKt.a(str.charAt(0), c, false);
    }

    public static String V(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        int iZ = z(str, str2, 0, false, 6);
        return iZ == -1 ? str3 : str.substring(str2.length() + iZ, str.length());
    }

    public static String W(char c, String str, String str2) {
        str.getClass();
        str2.getClass();
        int iD = D(str, c, 0, 6);
        return iD == -1 ? str2 : str.substring(iD + 1, str.length());
    }

    public static String X(String str, char c) {
        str.getClass();
        str.getClass();
        int iY = y(str, c, 0, 6);
        return iY == -1 ? str : str.substring(0, iY);
    }

    public static String Y(String str, String str2) {
        int iZ = z(str, str2, 0, false, 6);
        return iZ == -1 ? str : str.substring(0, iZ);
    }

    public static String Z(String str, char c) {
        str.getClass();
        str.getClass();
        int iD = D(str, c, 0, 6);
        return iD == -1 ? str : str.substring(0, iD);
    }

    public static String a0(int i, String str) {
        str.getClass();
        if (i < 0) {
            j.v(e3.j("Requested character count ", i, " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static Double b0(String str) {
        str.getClass();
        try {
            if (StringsKt__StringNumberConversionsJVMKt.a(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Float c0(String str) {
        str.getClass();
        try {
            if (StringsKt__StringNumberConversionsJVMKt.a(str)) {
                return Float.valueOf(Float.parseFloat(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Integer d0(String str) {
        boolean z;
        int i;
        int i2;
        str.getClass();
        CharsKt.b(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        int i4 = -2147483647;
        if (Intrinsics.b(cCharAt, 48) < 0) {
            i = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i4 = Integer.MIN_VALUE;
                z = true;
            }
        } else {
            z = false;
            i = 0;
        }
        int i5 = -59652323;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if ((i3 < i5 && (i5 != -59652323 || i3 < (i5 = i4 / 10))) || (i2 = i3 * 10) < i4 + iDigit) {
                return null;
            }
            i3 = i2 - iDigit;
            i++;
        }
        return z ? Integer.valueOf(i3) : Integer.valueOf(-i3);
    }

    public static Long e0(String str) {
        boolean z;
        str.getClass();
        CharsKt.b(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i = 0;
        char cCharAt = str.charAt(0);
        long j = -9223372036854775807L;
        if (Intrinsics.b(cCharAt, 48) < 0) {
            z = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z = false;
                i = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j = Long.MIN_VALUE;
                i = 1;
            }
        } else {
            z = false;
        }
        long j2 = 0;
        long j3 = -256204778801521550L;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (j2 < j3) {
                if (j3 != -256204778801521550L) {
                    return null;
                }
                j3 = j / 10;
                if (j2 < j3) {
                    return null;
                }
            }
            long j4 = j2 * 10;
            long j5 = iDigit;
            if (j4 < j + j5) {
                return null;
            }
            j2 = j4 - j5;
            i++;
        }
        return z ? Long.valueOf(j2) : Long.valueOf(-j2);
    }

    public static CharSequence f0(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zC = CharsKt.c(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static String g0(String str, char... cArr) {
        str.getClass();
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zE = ArraysKt.e(cArr, str.charAt(!z ? i : length));
            if (z) {
                if (!zE) {
                    break;
                }
                length--;
            } else if (zE) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    public static String h0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i = length - 1;
            if (!ArraysKt.e(cArr, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i;
        }
        return charSequenceSubSequence.toString();
    }

    public static String i0(String str) {
        List listL = SequencesKt.l(new StringsKt__StringsKt$lineSequence$$inlined$Sequence$1(str));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL) {
            if (!B((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.o(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str2 = (String) obj2;
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (!CharsKt.c(str2.charAt(length2))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList2.add(Integer.valueOf(length2));
        }
        Integer num = (Integer) CollectionsKt.K(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listL.size();
        int size2 = listL.size() - 1;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = listL.iterator();
        while (true) {
            if (!it.hasNext()) {
                StringBuilder sb = new StringBuilder(length3);
                CollectionsKt.C(arrayList3, sb, "\n", null, 124);
                return sb.toString();
            }
            Object next = it.next();
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.e0();
                throw null;
            }
            String str3 = (String) next;
            String strR = ((i == 0 || i == size2) && B(str3)) ? null : r(iIntValue, str3);
            if (strR != null) {
                arrayList3.add(strR);
            }
            i = i3;
        }
    }

    public static String j0(String str) {
        if (B("|")) {
            j.x("marginPrefix must be non-blank string.");
            return null;
        }
        List listL = SequencesKt.l(new StringsKt__StringsKt$lineSequence$$inlined$Sequence$1(str));
        int length = str.length();
        listL.size();
        int size = listL.size() - 1;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listL) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.e0();
                throw null;
            }
            String str2 = (String) obj;
            if ((i == 0 || i == size) && B(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!CharsKt.c(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                String strSubstring = (i3 != -1 && T(str2, i3, "|", false)) ? str2.substring("|".length() + i3) : null;
                if (strSubstring != null) {
                    str2 = strSubstring;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        CollectionsKt.C(arrayList, sb, "\n", null, 124);
        return sb.toString();
    }

    public static void k(StringBuilder sb, Object obj, Function1 function1) {
        if (function1 != null) {
            sb.append((CharSequence) function1.i(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }

    public static String l(char[] cArr, int i, int i2) {
        AbstractList.Companion.a(i, i2, cArr.length);
        return new String(cArr, i, i2 - i);
    }

    public static boolean m(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (charSequence2 instanceof String) {
            if (z(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (StringsKt__StringsKt.d(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean n(CharSequence charSequence, char c) {
        charSequence.getClass();
        return y(charSequence, c, 0, 2) >= 0;
    }

    public static boolean o(CharSequence charSequence, CharSequence charSequence2) {
        boolean z = charSequence instanceof String;
        if (z && charSequence2 != null) {
            return ((String) charSequence).contentEquals(charSequence2);
        }
        if (z && (charSequence2 instanceof String)) {
            return charSequence.equals(charSequence2);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence != null && charSequence2 != null && charSequence.length() == charSequence2.length()) {
            int length = charSequence.length();
            for (int i = 0; i < length; i++) {
                if (charSequence.charAt(i) == charSequence2.charAt(i)) {
                }
            }
            return true;
        }
        return false;
    }

    public static String p(byte[] bArr) {
        bArr.getClass();
        return new String(bArr, Charsets.a);
    }

    public static String q(byte[] bArr, int i, int i2) {
        bArr.getClass();
        AbstractList.Companion.a(0, i, bArr.length);
        return new String(bArr, 0, i, Charsets.a);
    }

    public static String r(int i, String str) {
        str.getClass();
        if (i < 0) {
            j.v(e3.j("Requested character count ", i, " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(i);
    }

    public static byte[] s(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(Charsets.a);
        bytes.getClass();
        return bytes;
    }

    public static boolean t(String str, String str2, boolean z) {
        str.getClass();
        return !z ? str.endsWith(str2) : str.regionMatches(true, str.length() - str2.length(), str2, 0, str2.length());
    }

    public static boolean u(CharSequence charSequence, char c) {
        charSequence.getClass();
        return charSequence.length() > 0 && CharsKt__CharKt.a(charSequence.charAt(charSequence.length() - 1), c, false);
    }

    public static boolean v(String str, CharSequence charSequence) {
        charSequence.getClass();
        return charSequence instanceof String ? t((String) charSequence, str, false) : StringsKt__StringsKt.g(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static boolean w(String str, String str2, boolean z) {
        if (str == null) {
            return str2 == null;
        }
        return !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static int x(CharSequence charSequence) {
        charSequence.getClass();
        return charSequence.length() - 1;
    }

    public static int y(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? StringsKt__StringsKt.e(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int z(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return StringsKt__StringsKt.c(charSequence, str, i, z);
    }
}

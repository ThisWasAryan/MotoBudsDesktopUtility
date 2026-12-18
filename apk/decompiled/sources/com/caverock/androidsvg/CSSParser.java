package com.caverock.androidsvg;

import android.util.Log;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import defpackage.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class CSSParser {
    public final Source b;
    public boolean c = false;
    public final MediaType a = MediaType.g;

    /* JADX INFO: renamed from: com.caverock.androidsvg.CSSParser$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[PseudoClassIdents.values().length];
            b = iArr;
            try {
                PseudoClassIdents pseudoClassIdents = PseudoClassIdents.f;
                iArr[6] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                int[] iArr2 = b;
                PseudoClassIdents pseudoClassIdents2 = PseudoClassIdents.f;
                iArr2[7] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                int[] iArr3 = b;
                PseudoClassIdents pseudoClassIdents3 = PseudoClassIdents.f;
                iArr3[10] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                int[] iArr4 = b;
                PseudoClassIdents pseudoClassIdents4 = PseudoClassIdents.f;
                iArr4[8] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                int[] iArr5 = b;
                PseudoClassIdents pseudoClassIdents5 = PseudoClassIdents.f;
                iArr5[9] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                int[] iArr6 = b;
                PseudoClassIdents pseudoClassIdents6 = PseudoClassIdents.f;
                iArr6[11] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                int[] iArr7 = b;
                PseudoClassIdents pseudoClassIdents7 = PseudoClassIdents.f;
                iArr7[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                int[] iArr8 = b;
                PseudoClassIdents pseudoClassIdents8 = PseudoClassIdents.f;
                iArr8[12] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                int[] iArr9 = b;
                PseudoClassIdents pseudoClassIdents9 = PseudoClassIdents.f;
                iArr9[2] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                int[] iArr10 = b;
                PseudoClassIdents pseudoClassIdents10 = PseudoClassIdents.f;
                iArr10[3] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                int[] iArr11 = b;
                PseudoClassIdents pseudoClassIdents11 = PseudoClassIdents.f;
                iArr11[4] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                int[] iArr12 = b;
                PseudoClassIdents pseudoClassIdents12 = PseudoClassIdents.f;
                iArr12[5] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                int[] iArr13 = b;
                PseudoClassIdents pseudoClassIdents13 = PseudoClassIdents.f;
                iArr13[13] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                int[] iArr14 = b;
                PseudoClassIdents pseudoClassIdents14 = PseudoClassIdents.f;
                iArr14[0] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                int[] iArr15 = b;
                PseudoClassIdents pseudoClassIdents15 = PseudoClassIdents.f;
                iArr15[14] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                int[] iArr16 = b;
                PseudoClassIdents pseudoClassIdents16 = PseudoClassIdents.f;
                iArr16[15] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                int[] iArr17 = b;
                PseudoClassIdents pseudoClassIdents17 = PseudoClassIdents.f;
                iArr17[16] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                int[] iArr18 = b;
                PseudoClassIdents pseudoClassIdents18 = PseudoClassIdents.f;
                iArr18[17] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                int[] iArr19 = b;
                PseudoClassIdents pseudoClassIdents19 = PseudoClassIdents.f;
                iArr19[18] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                int[] iArr20 = b;
                PseudoClassIdents pseudoClassIdents20 = PseudoClassIdents.f;
                iArr20[19] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                int[] iArr21 = b;
                PseudoClassIdents pseudoClassIdents21 = PseudoClassIdents.f;
                iArr21[20] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                int[] iArr22 = b;
                PseudoClassIdents pseudoClassIdents22 = PseudoClassIdents.f;
                iArr22[21] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                int[] iArr23 = b;
                PseudoClassIdents pseudoClassIdents23 = PseudoClassIdents.f;
                iArr23[22] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                int[] iArr24 = b;
                PseudoClassIdents pseudoClassIdents24 = PseudoClassIdents.f;
                iArr24[23] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            int[] iArr25 = new int[AttribOp.values().length];
            a = iArr25;
            try {
                iArr25[1] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[2] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                a[3] = 3;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Attrib {
        public final String a;
        public final AttribOp b;
        public final String c;

        public Attrib(String str, AttribOp attribOp, String str2) {
            this.a = str;
            this.b = attribOp;
            this.c = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class AttribOp {
        public static final AttribOp f;
        public static final AttribOp g;
        public static final AttribOp h;
        public static final AttribOp i;
        public static final /* synthetic */ AttribOp[] j;

        static {
            AttribOp attribOp = new AttribOp("EXISTS", 0);
            f = attribOp;
            AttribOp attribOp2 = new AttribOp("EQUALS", 1);
            g = attribOp2;
            AttribOp attribOp3 = new AttribOp("INCLUDES", 2);
            h = attribOp3;
            AttribOp attribOp4 = new AttribOp("DASHMATCH", 3);
            i = attribOp4;
            j = new AttribOp[]{attribOp, attribOp2, attribOp3, attribOp4};
        }

        public static AttribOp valueOf(String str) {
            return (AttribOp) Enum.valueOf(AttribOp.class, str);
        }

        public static AttribOp[] values() {
            return (AttribOp[]) j.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class CSSTextScanner extends SVGParser.TextScanner {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class AnPlusB {
            public final int a;
            public final int b;

            public AnPlusB(int i, int i2) {
                this.a = i;
                this.b = i2;
            }
        }

        public CSSTextScanner(String str) {
            super(str.replaceAll("(?s)/\\*.*?\\*/", ""));
        }

        public static int r(int i) {
            if (i >= 48 && i <= 57) {
                return i - 48;
            }
            if (i >= 65 && i <= 70) {
                return i - 55;
            }
            if (i < 97 || i > 102) {
                return -1;
            }
            return i - 87;
        }

        public final String s() {
            int iR;
            if (f()) {
                return null;
            }
            char cCharAt = this.a.charAt(this.b);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            this.b++;
            int iIntValue = h().intValue();
            while (iIntValue != -1 && iIntValue != cCharAt) {
                if (iIntValue == 92) {
                    iIntValue = h().intValue();
                    if (iIntValue != -1) {
                        if (iIntValue == 10 || iIntValue == 13 || iIntValue == 12) {
                            iIntValue = h().intValue();
                        } else {
                            int iR2 = r(iIntValue);
                            if (iR2 != -1) {
                                for (int i = 1; i <= 5 && (iR = r((iIntValue = h().intValue()))) != -1; i++) {
                                    iR2 = (iR2 * 16) + iR;
                                }
                                sb.append((char) iR2);
                            }
                        }
                    }
                }
                sb.append((char) iIntValue);
                iIntValue = h().intValue();
            }
            return sb.toString();
        }

        public final String t() {
            int i;
            boolean zF = f();
            int i2 = this.b;
            String str = this.a;
            if (!zF) {
                int iCharAt = str.charAt(i2);
                if (iCharAt == 45) {
                    iCharAt = a();
                }
                if ((iCharAt < 65 || iCharAt > 90) && ((iCharAt < 97 || iCharAt > 122) && iCharAt != 95)) {
                    i = i2;
                } else {
                    int iA = a();
                    while (true) {
                        if ((iA < 65 || iA > 90) && ((iA < 97 || iA > 122) && !((iA >= 48 && iA <= 57) || iA == 45 || iA == 95))) {
                            break;
                        }
                        iA = a();
                    }
                    i = this.b;
                }
                this.b = i2;
                i2 = i;
            }
            int i3 = this.b;
            if (i2 == i3) {
                return null;
            }
            String strSubstring = str.substring(i3, i2);
            this.b = i2;
            return strSubstring;
        }

        /* JADX WARN: Code duplicated, block: B:125:0x01d7  */
        /* JADX WARN: Code duplicated, block: B:187:0x0308  */
        /* JADX WARN: Code duplicated, block: B:22:0x004c  */
        /* JADX WARN: Code duplicated, block: B:241:0x03d8  */
        /* JADX WARN: Code duplicated, block: B:250:0x0415  */
        /* JADX WARN: Code duplicated, block: B:255:0x0430  */
        /* JADX WARN: Code duplicated, block: B:257:0x0434  */
        /* JADX WARN: Code duplicated, block: B:261:0x044a  */
        /* JADX WARN: Code duplicated, block: B:265:0x0459  */
        /* JADX WARN: Code duplicated, block: B:281:0x0453 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:282:0x0446 A[SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v3, types: [com.caverock.androidsvg.CSSParser$AttribOp] */
        /* JADX WARN: Type inference failed for: r10v60 */
        /* JADX WARN: Type inference failed for: r10v61 */
        /* JADX WARN: Type inference failed for: r11v17 */
        /* JADX WARN: Type inference failed for: r11v18 */
        /* JADX WARN: Type inference failed for: r11v19, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r11v22 */
        /* JADX WARN: Type inference failed for: r11v23 */
        /* JADX WARN: Type inference failed for: r6v1 */
        /* JADX WARN: Type inference failed for: r6v10 */
        /* JADX WARN: Type inference failed for: r6v2, types: [com.caverock.androidsvg.CSSParser$Combinator] */
        /* JADX WARN: Type inference failed for: r6v9 */
        /* JADX WARN: Type inference failed for: r7v20 */
        /* JADX WARN: Type inference failed for: r7v24, types: [com.caverock.androidsvg.CSSParser$CSSTextScanner$AnPlusB] */
        /* JADX WARN: Type inference failed for: r7v26 */
        /* JADX WARN: Type inference failed for: r7v33 */
        /* JADX WARN: Type inference failed for: r8v10, types: [com.caverock.androidsvg.CSSParser$SimpleSelector] */
        /* JADX WARN: Type inference failed for: r8v11 */
        /* JADX WARN: Type inference failed for: r8v12, types: [com.caverock.androidsvg.CSSParser$SimpleSelector] */
        /* JADX WARN: Type inference failed for: r8v13, types: [com.caverock.androidsvg.CSSParser$SimpleSelector] */
        /* JADX WARN: Type inference failed for: r8v14, types: [com.caverock.androidsvg.CSSParser$SimpleSelector] */
        /* JADX WARN: Type inference failed for: r8v15, types: [com.caverock.androidsvg.CSSParser$SimpleSelector] */
        /* JADX WARN: Type inference failed for: r8v16, types: [com.caverock.androidsvg.CSSParser$SimpleSelector] */
        /* JADX WARN: Type inference failed for: r8v19 */
        /* JADX WARN: Type inference failed for: r8v20 */
        /* JADX WARN: Type inference failed for: r8v21 */
        /* JADX WARN: Type inference failed for: r8v3 */
        /* JADX WARN: Type inference failed for: r8v6 */
        /* JADX WARN: Type inference failed for: r8v7 */
        /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r8v9, types: [com.caverock.androidsvg.CSSParser$SimpleSelector] */
        public final ArrayList u() throws CSSParseException {
            ArrayList arrayList;
            ?? r6;
            ?? simpleSelector;
            String strK;
            char c;
            int i;
            IntegerParser integerParserA;
            AnPlusB anPlusB;
            ?? r7;
            AnPlusB anPlusB2;
            Object obj;
            PseudoClassAnPlusB pseudoClassAnPlusB;
            Object obj2;
            ArrayList arrayListU;
            PseudoClassNotSupported pseudoClassNotSupported;
            String str = null;
            if (f()) {
                return null;
            }
            int i2 = 1;
            ArrayList arrayList2 = new ArrayList(1);
            Selector selector = new Selector();
            while (!f() && !f()) {
                int i3 = this.b;
                ArrayList arrayList3 = selector.a;
                char c2 = '+';
                if (arrayList3 == null || arrayList3.isEmpty()) {
                    r6 = str;
                } else if (d('>')) {
                    q();
                    r6 = Combinator.g;
                } else if (d('+')) {
                    q();
                    r6 = Combinator.h;
                } else {
                    r6 = str;
                }
                if (d('*')) {
                    simpleSelector = new SimpleSelector(r6, str);
                } else {
                    String strT = t();
                    if (strT != null) {
                        SimpleSelector simpleSelector2 = new SimpleSelector(r6, strT);
                        selector.b += i2;
                        simpleSelector = simpleSelector2;
                    } else {
                        simpleSelector = str;
                    }
                }
                while (!f()) {
                    boolean zD = d('.');
                    AttribOp attribOp = AttribOp.g;
                    if (zD) {
                        if (simpleSelector == 0) {
                            simpleSelector = new SimpleSelector(r6, str);
                        }
                        String strT2 = t();
                        if (strT2 == null) {
                            throw new CSSParseException("Invalid \".class\" simpleSelectors");
                        }
                        simpleSelector.a("class", attribOp, strT2);
                        selector.a();
                    } else if (d('#')) {
                        if (simpleSelector == 0) {
                            simpleSelector = new SimpleSelector(r6, str);
                        }
                        String strT3 = t();
                        if (strT3 == null) {
                            throw new CSSParseException("Invalid \"#id\" simpleSelectors");
                        }
                        simpleSelector.a("id", attribOp, strT3);
                        selector.b += 1000000;
                    } else if (d('[')) {
                        if (simpleSelector == 0) {
                            simpleSelector = new SimpleSelector(r6, str);
                        }
                        q();
                        String strT4 = t();
                        if (strT4 == null) {
                            throw new CSSParseException("Invalid attribute simpleSelectors");
                        }
                        q();
                        Object obj3 = attribOp;
                        if (!d('=')) {
                            if (e("~=")) {
                                obj3 = AttribOp.h;
                            } else {
                                obj3 = e("|=") ? AttribOp.i : str;
                            }
                        }
                        if (obj3 != null) {
                            q();
                            if (f()) {
                                strK = str;
                            } else {
                                strK = k();
                                if (strK == null) {
                                    strK = t();
                                }
                            }
                            if (strK == null) {
                                throw new CSSParseException("Invalid attribute simpleSelectors");
                            }
                            q();
                        } else {
                            strK = str;
                        }
                        ?? r10 = obj3;
                        if (!d(']')) {
                            throw new CSSParseException("Invalid attribute simpleSelectors");
                        }
                        if (obj3 == null) {
                            r10 = AttribOp.f;
                        }
                        simpleSelector.a(strT4, r10, strK);
                        selector.a();
                    } else {
                        simpleSelector = simpleSelector;
                        if (d(':')) {
                            if (simpleSelector == 0) {
                                simpleSelector = new SimpleSelector(r6, str);
                            }
                            String strT5 = t();
                            if (strT5 == null) {
                                throw new CSSParseException("Invalid pseudo class");
                            }
                            PseudoClassIdents pseudoClassIdents = (PseudoClassIdents) PseudoClassIdents.j.get(strT5);
                            if (pseudoClassIdents == null) {
                                pseudoClassIdents = PseudoClassIdents.i;
                            }
                            switch (pseudoClassIdents.ordinal()) {
                                case 0:
                                    c = c2;
                                    PseudoClassTarget pseudoClassTarget = new PseudoClassTarget();
                                    selector.a();
                                    obj = pseudoClassTarget;
                                    if (simpleSelector.d == null) {
                                        simpleSelector.d = new ArrayList();
                                    }
                                    simpleSelector.d.add(obj);
                                    c2 = c;
                                    str = null;
                                    break;
                                case 1:
                                    c = c2;
                                    PseudoClassRoot pseudoClassRoot = new PseudoClassRoot();
                                    selector.a();
                                    obj = pseudoClassRoot;
                                    if (simpleSelector.d == null) {
                                        simpleSelector.d = new ArrayList();
                                    }
                                    simpleSelector.d.add(obj);
                                    c2 = c;
                                    str = null;
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    String str2 = str;
                                    boolean z = pseudoClassIdents == PseudoClassIdents.f || pseudoClassIdents == PseudoClassIdents.g;
                                    boolean z2 = pseudoClassIdents == PseudoClassIdents.g || pseudoClassIdents == PseudoClassIdents.h;
                                    if (f()) {
                                        r7 = str2;
                                        c = '+';
                                    } else {
                                        int i4 = this.b;
                                        if (d('(')) {
                                            q();
                                            if (e("odd")) {
                                                anPlusB2 = new AnPlusB(2, 1);
                                            } else {
                                                if (e("even")) {
                                                    anPlusB2 = new AnPlusB(2, 0);
                                                } else {
                                                    int i5 = (!d('+') && d('-')) ? -1 : 1;
                                                    int i6 = this.b;
                                                    String str3 = this.a;
                                                    int i7 = this.c;
                                                    IntegerParser integerParserA2 = IntegerParser.a(str3, i6, i7);
                                                    if (integerParserA2 != null) {
                                                        this.b = integerParserA2.a;
                                                    }
                                                    if (d('n') || d('N')) {
                                                        if (integerParserA2 == null) {
                                                            integerParserA2 = new IntegerParser(1L, this.b);
                                                        }
                                                        q();
                                                        c = '+';
                                                        boolean zD2 = d('+');
                                                        i = (zD2 || !(zD2 = d('-'))) ? 1 : -1;
                                                        if (zD2) {
                                                            q();
                                                            integerParserA = IntegerParser.a(str3, this.b, i7);
                                                            if (integerParserA != null) {
                                                                this.b = integerParserA.a;
                                                            } else {
                                                                this.b = i4;
                                                            }
                                                        } else {
                                                            integerParserA = null;
                                                        }
                                                    } else {
                                                        integerParserA = integerParserA2;
                                                        i = i5;
                                                        integerParserA2 = null;
                                                        i5 = 1;
                                                        c = '+';
                                                    }
                                                    anPlusB = new AnPlusB(integerParserA2 == null ? 0 : ((int) integerParserA2.b) * i5, integerParserA == null ? 0 : ((int) integerParserA.b) * i);
                                                    q();
                                                    r7 = anPlusB;
                                                    if (!d(')')) {
                                                        this.b = i4;
                                                    }
                                                }
                                                r7 = 0;
                                            }
                                            c = '+';
                                            anPlusB = anPlusB2;
                                            q();
                                            r7 = anPlusB;
                                            if (!d(')')) {
                                                this.b = i4;
                                                r7 = 0;
                                            }
                                        } else {
                                            r7 = str2;
                                            c = '+';
                                        }
                                    }
                                    if (r7 == 0) {
                                        throw new CSSParseException("Invalid or missing parameter section for pseudo class: ".concat(strT5));
                                    }
                                    PseudoClassAnPlusB pseudoClassAnPlusB2 = new PseudoClassAnPlusB(r7.a, r7.b, z, z2, simpleSelector.b);
                                    selector.a();
                                    obj = pseudoClassAnPlusB2;
                                    if (simpleSelector.d == null) {
                                        simpleSelector.d = new ArrayList();
                                    }
                                    simpleSelector.d.add(obj);
                                    c2 = c;
                                    str = null;
                                    break;
                                    break;
                                case 6:
                                    pseudoClassAnPlusB = new PseudoClassAnPlusB(0, 1, true, false, null);
                                    selector.a();
                                    obj2 = pseudoClassAnPlusB;
                                    c = '+';
                                    obj = obj2;
                                    if (simpleSelector.d == null) {
                                        simpleSelector.d = new ArrayList();
                                    }
                                    simpleSelector.d.add(obj);
                                    c2 = c;
                                    str = null;
                                    break;
                                case 7:
                                    PseudoClassAnPlusB pseudoClassAnPlusB3 = new PseudoClassAnPlusB(0, 1, false, false, null);
                                    selector.a();
                                    obj2 = pseudoClassAnPlusB3;
                                    c = '+';
                                    obj = obj2;
                                    if (simpleSelector.d == null) {
                                        simpleSelector.d = new ArrayList();
                                    }
                                    simpleSelector.d.add(obj);
                                    c2 = c;
                                    str = null;
                                    break;
                                case 8:
                                    PseudoClassAnPlusB pseudoClassAnPlusB4 = new PseudoClassAnPlusB(0, 1, true, true, simpleSelector.b);
                                    selector.a();
                                    obj2 = pseudoClassAnPlusB4;
                                    c = '+';
                                    obj = obj2;
                                    if (simpleSelector.d == null) {
                                        simpleSelector.d = new ArrayList();
                                    }
                                    simpleSelector.d.add(obj);
                                    c2 = c;
                                    str = null;
                                    break;
                                case 9:
                                    pseudoClassAnPlusB = new PseudoClassAnPlusB(0, 1, false, true, simpleSelector.b);
                                    selector.a();
                                    obj2 = pseudoClassAnPlusB;
                                    c = '+';
                                    obj = obj2;
                                    if (simpleSelector.d == null) {
                                        simpleSelector.d = new ArrayList();
                                    }
                                    simpleSelector.d.add(obj);
                                    c2 = c;
                                    str = null;
                                    break;
                                case 10:
                                    PseudoClassOnlyChild pseudoClassOnlyChild = new PseudoClassOnlyChild(null, false);
                                    selector.a();
                                    obj2 = pseudoClassOnlyChild;
                                    c = '+';
                                    obj = obj2;
                                    if (simpleSelector.d == null) {
                                        simpleSelector.d = new ArrayList();
                                    }
                                    simpleSelector.d.add(obj);
                                    c2 = c;
                                    str = null;
                                    break;
                                case 11:
                                    PseudoClassOnlyChild pseudoClassOnlyChild2 = new PseudoClassOnlyChild(simpleSelector.b, true);
                                    selector.a();
                                    obj2 = pseudoClassOnlyChild2;
                                    c = '+';
                                    obj = obj2;
                                    if (simpleSelector.d == null) {
                                        simpleSelector.d = new ArrayList();
                                    }
                                    simpleSelector.d.add(obj);
                                    c2 = c;
                                    str = null;
                                    break;
                                case 12:
                                    PseudoClassEmpty pseudoClassEmpty = new PseudoClassEmpty();
                                    selector.a();
                                    obj2 = pseudoClassEmpty;
                                    c = '+';
                                    obj = obj2;
                                    if (simpleSelector.d == null) {
                                        simpleSelector.d = new ArrayList();
                                    }
                                    simpleSelector.d.add(obj);
                                    c2 = c;
                                    str = null;
                                    break;
                                case 13:
                                    if (f()) {
                                        arrayListU = str;
                                    } else {
                                        int i8 = this.b;
                                        if (d('(')) {
                                            q();
                                            arrayListU = u();
                                            if (arrayListU != null && d(')')) {
                                                int size = arrayListU.size();
                                                int i9 = 0;
                                                while (i9 < size) {
                                                    Object obj4 = arrayListU.get(i9);
                                                    i9++;
                                                    ArrayList arrayList4 = ((Selector) obj4).a;
                                                    if (arrayList4 != null) {
                                                        int size2 = arrayList4.size();
                                                        int i10 = 0;
                                                        while (true) {
                                                            if (i10 < size2) {
                                                                Object obj5 = arrayList4.get(i10);
                                                                int i11 = i10 + 1;
                                                                ArrayList arrayList5 = ((SimpleSelector) obj5).d;
                                                                if (arrayList5 == null) {
                                                                    continue;
                                                                } else {
                                                                    int size3 = arrayList5.size();
                                                                    int i12 = 0;
                                                                    while (true) {
                                                                        if (i12 < size3) {
                                                                            Object obj6 = arrayList5.get(i12);
                                                                            int i13 = i12 + 1;
                                                                            if (((PseudoClass) obj6) instanceof PseudoClassNot) {
                                                                                arrayListU = null;
                                                                            } else {
                                                                                i12 = i13;
                                                                            }
                                                                        } else {
                                                                            i10 = i11;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                this.b = i8;
                                                arrayListU = str;
                                            }
                                        } else {
                                            arrayListU = str;
                                        }
                                    }
                                    if (arrayListU == null) {
                                        throw new CSSParseException("Invalid or missing parameter section for pseudo class: ".concat(strT5));
                                    }
                                    PseudoClassNot pseudoClassNot = new PseudoClassNot();
                                    pseudoClassNot.a = arrayListU;
                                    int size4 = arrayListU.size();
                                    int i14 = Integer.MIN_VALUE;
                                    int i15 = 0;
                                    while (i15 < size4) {
                                        Object obj7 = arrayListU.get(i15);
                                        i15++;
                                        int i16 = ((Selector) obj7).b;
                                        if (i16 > i14) {
                                            i14 = i16;
                                        }
                                    }
                                    selector.b = i14;
                                    obj2 = pseudoClassNot;
                                    c = '+';
                                    obj = obj2;
                                    if (simpleSelector.d == null) {
                                        simpleSelector.d = new ArrayList();
                                    }
                                    simpleSelector.d.add(obj);
                                    c2 = c;
                                    str = null;
                                    break;
                                    break;
                                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                                    if (!f()) {
                                        int i17 = this.b;
                                        if (d('(')) {
                                            q();
                                            ?? arrayList6 = str;
                                            while (true) {
                                                String strT6 = t();
                                                arrayList6 = arrayList6;
                                                if (strT6 == null) {
                                                    this.b = i17;
                                                } else {
                                                    if (arrayList6 == 0) {
                                                        arrayList6 = new ArrayList();
                                                    }
                                                    arrayList6.add(strT6);
                                                    q();
                                                    if (!p()) {
                                                        if (!d(')')) {
                                                            this.b = i17;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    PseudoClassNotSupported pseudoClassNotSupported2 = new PseudoClassNotSupported(strT5);
                                    selector.a();
                                    pseudoClassNotSupported = pseudoClassNotSupported2;
                                    c = c2;
                                    obj = pseudoClassNotSupported;
                                    if (simpleSelector.d == null) {
                                        simpleSelector.d = new ArrayList();
                                    }
                                    simpleSelector.d.add(obj);
                                    c2 = c;
                                    str = null;
                                    break;
                                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                                case 16:
                                case 17:
                                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                                case 20:
                                case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                                case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                                case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                                    PseudoClassNotSupported pseudoClassNotSupported3 = new PseudoClassNotSupported(strT5);
                                    selector.a();
                                    pseudoClassNotSupported = pseudoClassNotSupported3;
                                    c = c2;
                                    obj = pseudoClassNotSupported;
                                    if (simpleSelector.d == null) {
                                        simpleSelector.d = new ArrayList();
                                    }
                                    simpleSelector.d.add(obj);
                                    c2 = c;
                                    str = null;
                                    break;
                                default:
                                    throw new CSSParseException("Unsupported pseudo class: ".concat(strT5));
                            }
                        } else {
                            if (simpleSelector != 0) {
                                this.b = i3;
                                arrayList = selector.a;
                                if (arrayList != null && !arrayList.isEmpty()) {
                                    arrayList2.add(selector);
                                }
                                return arrayList2;
                            }
                            if (selector.a == null) {
                                selector.a = new ArrayList();
                            }
                            selector.a.add(simpleSelector);
                            if (!p()) {
                                arrayList2.add(selector);
                                selector = new Selector();
                            }
                            str = null;
                            i2 = 1;
                        }
                    }
                }
                if (simpleSelector != 0) {
                    this.b = i3;
                    arrayList = selector.a;
                    if (arrayList != null) {
                        arrayList2.add(selector);
                    }
                    return arrayList2;
                }
                if (selector.a == null) {
                    selector.a = new ArrayList();
                }
                selector.a.add(simpleSelector);
                if (!p()) {
                    arrayList2.add(selector);
                    selector = new Selector();
                }
                str = null;
                i2 = 1;
            }
            arrayList = selector.a;
            if (arrayList != null) {
                arrayList2.add(selector);
            }
            return arrayList2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Combinator {
        public static final Combinator f;
        public static final Combinator g;
        public static final Combinator h;
        public static final /* synthetic */ Combinator[] i;

        static {
            Combinator combinator = new Combinator("DESCENDANT", 0);
            f = combinator;
            Combinator combinator2 = new Combinator("CHILD", 1);
            g = combinator2;
            Combinator combinator3 = new Combinator("FOLLOWS", 2);
            h = combinator3;
            i = new Combinator[]{combinator, combinator2, combinator3};
        }

        public static Combinator valueOf(String str) {
            return (Combinator) Enum.valueOf(Combinator.class, str);
        }

        public static Combinator[] values() {
            return (Combinator[]) i.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class MediaType {
        public static final MediaType f;
        public static final MediaType g;
        public static final /* synthetic */ MediaType[] h;

        static {
            MediaType mediaType = new MediaType("all", 0);
            f = mediaType;
            MediaType mediaType2 = new MediaType("aural", 1);
            MediaType mediaType3 = new MediaType("braille", 2);
            MediaType mediaType4 = new MediaType("embossed", 3);
            MediaType mediaType5 = new MediaType("handheld", 4);
            MediaType mediaType6 = new MediaType("print", 5);
            MediaType mediaType7 = new MediaType("projection", 6);
            MediaType mediaType8 = new MediaType("screen", 7);
            g = mediaType8;
            h = new MediaType[]{mediaType, mediaType2, mediaType3, mediaType4, mediaType5, mediaType6, mediaType7, mediaType8, new MediaType("speech", 8), new MediaType("tty", 9), new MediaType("tv", 10)};
        }

        public static MediaType valueOf(String str) {
            return (MediaType) Enum.valueOf(MediaType.class, str);
        }

        public static MediaType[] values() {
            return (MediaType[]) h.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface PseudoClass {
        boolean a(SVG.SvgElementBase svgElementBase);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class PseudoClassAnPlusB implements PseudoClass {
        public final int a;
        public final int b;
        public final boolean c;
        public final boolean d;
        public final String e;

        public PseudoClassAnPlusB(int i, int i2, boolean z, boolean z2, String str) {
            this.a = i;
            this.b = i2;
            this.c = z;
            this.d = z2;
            this.e = str;
        }

        /* JADX WARN: Code duplicated, block: B:33:0x0064 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x0065 A[RETURN] */
        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        public final boolean a(SVG.SvgElementBase svgElementBase) {
            int i;
            int i2;
            boolean z = this.d;
            String strO = this.e;
            if (z && strO == null) {
                strO = svgElementBase.o();
            }
            SVG.SvgContainer svgContainer = svgElementBase.b;
            if (svgContainer != null) {
                Iterator it = svgContainer.d().iterator();
                i = 0;
                i2 = 0;
                while (it.hasNext()) {
                    SVG.SvgElementBase svgElementBase2 = (SVG.SvgElementBase) ((SVG.SvgObject) it.next());
                    if (svgElementBase2 == svgElementBase) {
                        i = i2;
                    }
                    if (strO == null || svgElementBase2.o().equals(strO)) {
                        i2++;
                    }
                }
            } else {
                i = 0;
                i2 = 1;
            }
            int i3 = this.c ? i + 1 : i2 - i;
            int i4 = this.b;
            int i5 = this.a;
            if (i5 == 0) {
                if (i3 == i4) {
                    return true;
                }
                return false;
            }
            int i6 = i3 - i4;
            if (i6 % i5 == 0 && (Integer.signum(i6) == 0 || Integer.signum(i6) == Integer.signum(i5))) {
                return true;
            }
            return false;
        }

        public final String toString() {
            String str = this.c ? "" : "last-";
            int i = this.b;
            boolean z = this.d;
            int i2 = this.a;
            return z ? String.format("nth-%schild(%dn%+d of type <%s>)", str, Integer.valueOf(i2), Integer.valueOf(i), this.e) : String.format("nth-%schild(%dn%+d)", str, Integer.valueOf(i2), Integer.valueOf(i));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class PseudoClassEmpty implements PseudoClass {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        public final boolean a(SVG.SvgElementBase svgElementBase) {
            return !(svgElementBase instanceof SVG.SvgContainer) || ((SVG.SvgContainer) svgElementBase).d().size() == 0;
        }

        public final String toString() {
            return "empty";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class PseudoClassIdents {
        public static final PseudoClassIdents f;
        public static final PseudoClassIdents g;
        public static final PseudoClassIdents h;
        public static final PseudoClassIdents i;
        public static final HashMap j;
        public static final /* synthetic */ PseudoClassIdents[] k;

        /* JADX INFO: Fake field, exist only in values array */
        PseudoClassIdents EF1;

        static {
            PseudoClassIdents pseudoClassIdents = new PseudoClassIdents("target", 0);
            PseudoClassIdents pseudoClassIdents2 = new PseudoClassIdents("root", 1);
            PseudoClassIdents pseudoClassIdents3 = new PseudoClassIdents("nth_child", 2);
            f = pseudoClassIdents3;
            PseudoClassIdents pseudoClassIdents4 = new PseudoClassIdents("nth_last_child", 3);
            PseudoClassIdents pseudoClassIdents5 = new PseudoClassIdents("nth_of_type", 4);
            g = pseudoClassIdents5;
            PseudoClassIdents pseudoClassIdents6 = new PseudoClassIdents("nth_last_of_type", 5);
            h = pseudoClassIdents6;
            PseudoClassIdents pseudoClassIdents7 = new PseudoClassIdents("first_child", 6);
            PseudoClassIdents pseudoClassIdents8 = new PseudoClassIdents("last_child", 7);
            PseudoClassIdents pseudoClassIdents9 = new PseudoClassIdents("first_of_type", 8);
            PseudoClassIdents pseudoClassIdents10 = new PseudoClassIdents("last_of_type", 9);
            PseudoClassIdents pseudoClassIdents11 = new PseudoClassIdents("only_child", 10);
            PseudoClassIdents pseudoClassIdents12 = new PseudoClassIdents("only_of_type", 11);
            PseudoClassIdents pseudoClassIdents13 = new PseudoClassIdents("empty", 12);
            PseudoClassIdents pseudoClassIdents14 = new PseudoClassIdents("not", 13);
            PseudoClassIdents pseudoClassIdents15 = new PseudoClassIdents("lang", 14);
            PseudoClassIdents pseudoClassIdents16 = new PseudoClassIdents("link", 15);
            PseudoClassIdents pseudoClassIdents17 = new PseudoClassIdents("visited", 16);
            PseudoClassIdents pseudoClassIdents18 = new PseudoClassIdents("hover", 17);
            PseudoClassIdents pseudoClassIdents19 = new PseudoClassIdents("active", 18);
            PseudoClassIdents pseudoClassIdents20 = new PseudoClassIdents("focus", 19);
            PseudoClassIdents pseudoClassIdents21 = new PseudoClassIdents("enabled", 20);
            PseudoClassIdents pseudoClassIdents22 = new PseudoClassIdents("disabled", 21);
            PseudoClassIdents pseudoClassIdents23 = new PseudoClassIdents("checked", 22);
            PseudoClassIdents pseudoClassIdents24 = new PseudoClassIdents("indeterminate", 23);
            PseudoClassIdents pseudoClassIdents25 = new PseudoClassIdents("UNSUPPORTED", 24);
            i = pseudoClassIdents25;
            k = new PseudoClassIdents[]{pseudoClassIdents, pseudoClassIdents2, pseudoClassIdents3, pseudoClassIdents4, pseudoClassIdents5, pseudoClassIdents6, pseudoClassIdents7, pseudoClassIdents8, pseudoClassIdents9, pseudoClassIdents10, pseudoClassIdents11, pseudoClassIdents12, pseudoClassIdents13, pseudoClassIdents14, pseudoClassIdents15, pseudoClassIdents16, pseudoClassIdents17, pseudoClassIdents18, pseudoClassIdents19, pseudoClassIdents20, pseudoClassIdents21, pseudoClassIdents22, pseudoClassIdents23, pseudoClassIdents24, pseudoClassIdents25};
            j = new HashMap();
            for (PseudoClassIdents pseudoClassIdents26 : values()) {
                if (pseudoClassIdents26 != i) {
                    j.put(pseudoClassIdents26.name().replace('_', '-'), pseudoClassIdents26);
                }
            }
        }

        public static PseudoClassIdents valueOf(String str) {
            return (PseudoClassIdents) Enum.valueOf(PseudoClassIdents.class, str);
        }

        public static PseudoClassIdents[] values() {
            return (PseudoClassIdents[]) k.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class PseudoClassNot implements PseudoClass {
        public List a;

        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        public final boolean a(SVG.SvgElementBase svgElementBase) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                if (CSSParser.g((Selector) it.next(), svgElementBase)) {
                    return false;
                }
            }
            return true;
        }

        public final String toString() {
            return "not(" + this.a + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class PseudoClassNotSupported implements PseudoClass {
        public final String a;

        public PseudoClassNotSupported(String str) {
            this.a = str;
        }

        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        public final boolean a(SVG.SvgElementBase svgElementBase) {
            return false;
        }

        public final String toString() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class PseudoClassOnlyChild implements PseudoClass {
        public final boolean a;
        public final String b;

        public PseudoClassOnlyChild(String str, boolean z) {
            this.a = z;
            this.b = str;
        }

        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        public final boolean a(SVG.SvgElementBase svgElementBase) {
            int i;
            boolean z = this.a;
            String strO = this.b;
            if (z && strO == null) {
                strO = svgElementBase.o();
            }
            SVG.SvgContainer svgContainer = svgElementBase.b;
            if (svgContainer != null) {
                Iterator it = svgContainer.d().iterator();
                i = 0;
                while (it.hasNext()) {
                    SVG.SvgElementBase svgElementBase2 = (SVG.SvgElementBase) ((SVG.SvgObject) it.next());
                    if (strO == null || svgElementBase2.o().equals(strO)) {
                        i++;
                    }
                }
            } else {
                i = 1;
            }
            return i == 1;
        }

        public final String toString() {
            return this.a ? l.k("only-of-type <", this.b, ">") : "only-child";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class PseudoClassRoot implements PseudoClass {
        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        public final boolean a(SVG.SvgElementBase svgElementBase) {
            return svgElementBase.b == null;
        }

        public final String toString() {
            return "root";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class PseudoClassTarget implements PseudoClass {
        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        public final boolean a(SVG.SvgElementBase svgElementBase) {
            return false;
        }

        public final String toString() {
            return "target";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Rule {
        public Selector a;
        public SVG.Style b;
        public Source c;

        public final String toString() {
            return String.valueOf(this.a) + " {...} (src=" + this.c + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class RuleMatchContext {
        public final String toString() {
            return "";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Ruleset {
        public ArrayList a = null;

        public final void a(Rule rule) {
            if (this.a == null) {
                this.a = new ArrayList();
            }
            int i = 0;
            while (true) {
                int size = this.a.size();
                ArrayList arrayList = this.a;
                if (i >= size) {
                    arrayList.add(rule);
                    return;
                } else {
                    if (((Rule) arrayList.get(i)).a.b > rule.a.b) {
                        this.a.add(i, rule);
                        return;
                    }
                    i++;
                }
            }
        }

        public final void b(Ruleset ruleset) {
            if (ruleset.a == null) {
                return;
            }
            if (this.a == null) {
                this.a = new ArrayList(ruleset.a.size());
            }
            ArrayList arrayList = ruleset.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a((Rule) obj);
            }
        }

        public final String toString() {
            if (this.a == null) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                sb.append(((Rule) obj).toString());
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Selector {
        public ArrayList a = null;
        public int b = 0;

        public final void a() {
            this.b += 1000;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                sb.append((SimpleSelector) obj);
                sb.append(' ');
            }
            sb.append('[');
            return l.n(sb, this.b, ']');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SimpleSelector {
        public final Combinator a;
        public final String b;
        public ArrayList c = null;
        public ArrayList d = null;

        public SimpleSelector(Combinator combinator, String str) {
            this.a = null;
            this.b = null;
            this.a = combinator == null ? Combinator.f : combinator;
            this.b = str;
        }

        public final void a(String str, AttribOp attribOp, String str2) {
            if (this.c == null) {
                this.c = new ArrayList();
            }
            this.c.add(new Attrib(str, attribOp, str2));
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            Combinator combinator = Combinator.g;
            Combinator combinator2 = this.a;
            if (combinator2 == combinator) {
                sb.append("> ");
            } else if (combinator2 == Combinator.h) {
                sb.append("+ ");
            }
            String str = this.b;
            if (str == null) {
                str = "*";
            }
            sb.append(str);
            ArrayList arrayList = this.c;
            int i = 0;
            if (arrayList != null) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    Attrib attrib = (Attrib) obj;
                    sb.append('[');
                    String str2 = attrib.a;
                    String str3 = attrib.c;
                    sb.append(str2);
                    int iOrdinal = attrib.b.ordinal();
                    if (iOrdinal == 1) {
                        sb.append('=');
                        sb.append(str3);
                    } else if (iOrdinal == 2) {
                        sb.append("~=");
                        sb.append(str3);
                    } else if (iOrdinal == 3) {
                        sb.append("|=");
                        sb.append(str3);
                    }
                    sb.append(']');
                }
            }
            ArrayList arrayList2 = this.d;
            if (arrayList2 != null) {
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    sb.append(':');
                    sb.append((PseudoClass) obj2);
                }
            }
            return sb.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Source {
        public static final Source f;
        public static final Source g;
        public static final /* synthetic */ Source[] h;

        static {
            Source source = new Source("Document", 0);
            f = source;
            Source source2 = new Source("RenderOptions", 1);
            g = source2;
            h = new Source[]{source, source2};
        }

        public static Source valueOf(String str) {
            return (Source) Enum.valueOf(Source.class, str);
        }

        public static Source[] values() {
            return (Source[]) h.clone();
        }
    }

    public CSSParser(Source source) {
        this.b = source;
    }

    public static int a(ArrayList arrayList, int i, SVG.SvgElementBase svgElementBase) {
        int i2 = 0;
        if (i < 0) {
            return 0;
        }
        Object obj = arrayList.get(i);
        SVG.SvgContainer svgContainer = svgElementBase.b;
        if (obj != svgContainer) {
            return -1;
        }
        Iterator it = svgContainer.d().iterator();
        while (it.hasNext()) {
            if (((SVG.SvgObject) it.next()) == svgElementBase) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static ArrayList c(CSSTextScanner cSSTextScanner) {
        ArrayList arrayList = new ArrayList();
        while (!cSSTextScanner.f()) {
            String str = cSSTextScanner.a;
            String strSubstring = null;
            if (!cSSTextScanner.f()) {
                int i = cSSTextScanner.b;
                char cCharAt = str.charAt(i);
                if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
                    cSSTextScanner.b = i;
                } else {
                    int iA = cSSTextScanner.a();
                    while (true) {
                        if ((iA < 65 || iA > 90) && (iA < 97 || iA > 122)) {
                            break;
                        }
                        iA = cSSTextScanner.a();
                    }
                    strSubstring = str.substring(i, cSSTextScanner.b);
                }
            }
            if (strSubstring == null) {
                break;
            }
            try {
                arrayList.add(MediaType.valueOf(strSubstring));
            } catch (IllegalArgumentException unused) {
            }
            if (!cSSTextScanner.p()) {
                break;
            }
        }
        return arrayList;
    }

    public static boolean f(Selector selector, int i, ArrayList arrayList, int i2, SVG.SvgElementBase svgElementBase) {
        SimpleSelector simpleSelector = (SimpleSelector) selector.a.get(i);
        if (!i(simpleSelector, svgElementBase)) {
            return false;
        }
        Combinator combinator = simpleSelector.a;
        if (combinator == Combinator.f) {
            if (i != 0) {
                while (i2 >= 0) {
                    if (!h(selector, i - 1, arrayList, i2)) {
                        i2--;
                    }
                }
                return false;
            }
            return true;
        }
        if (combinator == Combinator.g) {
            return h(selector, i - 1, arrayList, i2);
        }
        int iA = a(arrayList, i2, svgElementBase);
        if (iA <= 0) {
            return false;
        }
        return f(selector, i - 1, arrayList, i2, (SVG.SvgElementBase) svgElementBase.b.d().get(iA - 1));
    }

    public static boolean g(Selector selector, SVG.SvgElementBase svgElementBase) {
        ArrayList arrayList = new ArrayList();
        Object obj = svgElementBase.b;
        while (true) {
            if (obj == null) {
                break;
            }
            arrayList.add(0, obj);
            obj = ((SVG.SvgObject) obj).b;
        }
        int size = arrayList.size() - 1;
        ArrayList arrayList2 = selector.a;
        int size2 = arrayList2 == null ? 0 : arrayList2.size();
        ArrayList arrayList3 = selector.a;
        if (size2 == 1) {
            return i((SimpleSelector) arrayList3.get(0), svgElementBase);
        }
        return f(selector, (arrayList3 != null ? arrayList3.size() : 0) - 1, arrayList, size, svgElementBase);
    }

    public static boolean h(Selector selector, int i, ArrayList arrayList, int i2) {
        SimpleSelector simpleSelector = (SimpleSelector) selector.a.get(i);
        SVG.SvgElementBase svgElementBase = (SVG.SvgElementBase) arrayList.get(i2);
        if (!i(simpleSelector, svgElementBase)) {
            return false;
        }
        Combinator combinator = simpleSelector.a;
        if (combinator == Combinator.f) {
            if (i != 0) {
                while (i2 > 0) {
                    i2--;
                    if (h(selector, i - 1, arrayList, i2)) {
                    }
                }
                return false;
            }
            return true;
        }
        if (combinator == Combinator.g) {
            return h(selector, i - 1, arrayList, i2 - 1);
        }
        int iA = a(arrayList, i2, svgElementBase);
        if (iA <= 0) {
            return false;
        }
        return f(selector, i - 1, arrayList, i2, (SVG.SvgElementBase) svgElementBase.b.d().get(iA - 1));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x006d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x006c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:? A[LOOP:1: B:28:0x005c->B:46:?, LOOP_END, SYNTHETIC] */
    public static boolean i(SimpleSelector simpleSelector, SVG.SvgElementBase svgElementBase) {
        ArrayList arrayList;
        int size;
        int i;
        Object obj;
        ArrayList arrayList2;
        String str = simpleSelector.b;
        if (str == null || str.equals(svgElementBase.o().toLowerCase(Locale.US))) {
            ArrayList arrayList3 = simpleSelector.c;
            if (arrayList3 == null) {
                arrayList = simpleSelector.d;
                if (arrayList != null) {
                    return true;
                }
                size = arrayList.size();
                i = 0;
                while (i < size) {
                    obj = arrayList.get(i);
                    i++;
                    if (!((PseudoClass) obj).a(svgElementBase)) {
                    }
                }
                return true;
            }
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                Attrib attrib = (Attrib) obj2;
                String str2 = attrib.a;
                String str3 = attrib.c;
                if (str2.equals("id")) {
                    if (!str3.equals(svgElementBase.c)) {
                    }
                } else if (str2.equals("class") && (arrayList2 = svgElementBase.g) != null && arrayList2.contains(str3)) {
                }
            }
            arrayList = simpleSelector.d;
            if (arrayList != null) {
                return true;
            }
            size = arrayList.size();
            i = 0;
            while (i < size) {
                obj = arrayList.get(i);
                i++;
                if (!((PseudoClass) obj).a(svgElementBase)) {
                }
            }
            return true;
        }
        return false;
    }

    public final void b(Ruleset ruleset, CSSTextScanner cSSTextScanner) throws CSSParseException {
        int iIntValue;
        char cCharAt;
        int iR;
        String strT = cSSTextScanner.t();
        cSSTextScanner.q();
        if (strT == null) {
            throw new CSSParseException("Invalid '@' rule");
        }
        int i = 0;
        if (!this.c && strT.equals("media")) {
            ArrayList arrayListC = c(cSSTextScanner);
            if (!cSSTextScanner.d('{')) {
                throw new CSSParseException("Invalid @media rule: missing rule set");
            }
            cSSTextScanner.q();
            int size = arrayListC.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    e(cSSTextScanner);
                    break;
                }
                Object obj = arrayListC.get(i2);
                i2++;
                MediaType mediaType = (MediaType) obj;
                if (mediaType == MediaType.f || mediaType == this.a) {
                    this.c = true;
                    ruleset.b(e(cSSTextScanner));
                    this.c = false;
                    break;
                }
            }
            if (!cSSTextScanner.f() && !cSSTextScanner.d('}')) {
                throw new CSSParseException("Invalid @media rule: expected '}' at end of rule set");
            }
        } else if (this.c || !strT.equals("import")) {
            Log.w("CSSParser", "Ignoring @" + strT + " rule");
            while (!cSSTextScanner.f() && ((iIntValue = cSSTextScanner.h().intValue()) != 59 || i != 0)) {
                if (iIntValue != 123) {
                    if (iIntValue == 125 && i > 0 && (i = i - 1) == 0) {
                        break;
                    }
                } else {
                    i++;
                }
            }
        } else {
            String strS = null;
            if (!cSSTextScanner.f()) {
                int i3 = cSSTextScanner.b;
                if (cSSTextScanner.e("url(")) {
                    cSSTextScanner.q();
                    String strS2 = cSSTextScanner.s();
                    if (strS2 == null) {
                        String str = cSSTextScanner.a;
                        StringBuilder sb = new StringBuilder();
                        while (!cSSTextScanner.f() && (cCharAt = str.charAt(cSSTextScanner.b)) != '\'' && cCharAt != '\"' && cCharAt != '(' && cCharAt != ')' && !SVGParser.TextScanner.g(cCharAt) && !Character.isISOControl((int) cCharAt)) {
                            cSSTextScanner.b++;
                            if (cCharAt == '\\') {
                                if (!cSSTextScanner.f()) {
                                    int i4 = cSSTextScanner.b;
                                    cSSTextScanner.b = i4 + 1;
                                    cCharAt = str.charAt(i4);
                                    if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\f') {
                                        int iR2 = CSSTextScanner.r(cCharAt);
                                        if (iR2 != -1) {
                                            for (int i5 = 1; i5 <= 5 && !cSSTextScanner.f() && (iR = CSSTextScanner.r(str.charAt(cSSTextScanner.b))) != -1; i5++) {
                                                cSSTextScanner.b++;
                                                iR2 = (iR2 * 16) + iR;
                                            }
                                            sb.append((char) iR2);
                                        }
                                    }
                                }
                            }
                            sb.append(cCharAt);
                        }
                        strS2 = sb.length() == 0 ? null : sb.toString();
                    }
                    if (strS2 == null) {
                        cSSTextScanner.b = i3;
                    } else {
                        cSSTextScanner.q();
                        if (cSSTextScanner.f() || cSSTextScanner.e(")")) {
                            strS = strS2;
                        } else {
                            cSSTextScanner.b = i3;
                        }
                    }
                }
            }
            if (strS == null) {
                strS = cSSTextScanner.s();
            }
            if (strS == null) {
                throw new CSSParseException("Invalid @import rule: expected string or url()");
            }
            cSSTextScanner.q();
            c(cSSTextScanner);
            if (!cSSTextScanner.f() && !cSSTextScanner.d(';')) {
                throw new CSSParseException("Invalid @media rule: expected '}' at end of rule set");
            }
        }
        cSSTextScanner.q();
    }

    public final boolean d(Ruleset ruleset, CSSTextScanner cSSTextScanner) throws CSSParseException {
        ArrayList arrayListU = cSSTextScanner.u();
        int i = 0;
        if (arrayListU == null || arrayListU.isEmpty()) {
            return false;
        }
        if (!cSSTextScanner.d('{')) {
            throw new CSSParseException("Malformed rule block: expected '{'");
        }
        cSSTextScanner.q();
        SVG.Style style = new SVG.Style();
        do {
            String strT = cSSTextScanner.t();
            cSSTextScanner.q();
            if (!cSSTextScanner.d(':')) {
                throw new CSSParseException("Expected ':'");
            }
            cSSTextScanner.q();
            String str = cSSTextScanner.a;
            String strSubstring = null;
            if (!cSSTextScanner.f()) {
                int i2 = cSSTextScanner.b;
                int iCharAt = str.charAt(i2);
                int i3 = i2;
                while (iCharAt != -1 && iCharAt != 59 && iCharAt != 125 && iCharAt != 33 && iCharAt != 10 && iCharAt != 13) {
                    if (!SVGParser.TextScanner.g(iCharAt)) {
                        i3 = cSSTextScanner.b + 1;
                    }
                    iCharAt = cSSTextScanner.a();
                }
                if (cSSTextScanner.b > i2) {
                    strSubstring = str.substring(i2, i3);
                } else {
                    cSSTextScanner.b = i2;
                }
            }
            if (strSubstring == null) {
                throw new CSSParseException("Expected property value");
            }
            cSSTextScanner.q();
            if (cSSTextScanner.d('!')) {
                cSSTextScanner.q();
                if (!cSSTextScanner.e("important")) {
                    throw new CSSParseException("Malformed rule set: found unexpected '!'");
                }
                cSSTextScanner.q();
            }
            cSSTextScanner.d(';');
            SVGParser.D(style, strT, strSubstring);
            cSSTextScanner.q();
            if (cSSTextScanner.f()) {
                break;
            }
        } while (!cSSTextScanner.d('}'));
        cSSTextScanner.q();
        int size = arrayListU.size();
        while (i < size) {
            Object obj = arrayListU.get(i);
            i++;
            Rule rule = new Rule();
            rule.a = (Selector) obj;
            rule.b = style;
            rule.c = this.b;
            ruleset.a(rule);
        }
        return true;
    }

    public final Ruleset e(CSSTextScanner cSSTextScanner) {
        Ruleset ruleset = new Ruleset();
        while (!cSSTextScanner.f()) {
            try {
                if (!cSSTextScanner.e("<!--") && !cSSTextScanner.e("-->")) {
                    if (!cSSTextScanner.d('@')) {
                        if (!d(ruleset, cSSTextScanner)) {
                            break;
                        }
                    } else {
                        b(ruleset, cSSTextScanner);
                    }
                }
            } catch (CSSParseException e) {
                Log.e("CSSParser", "CSS parser terminated early due to error: " + e.getMessage());
                return ruleset;
            }
        }
        return ruleset;
    }
}

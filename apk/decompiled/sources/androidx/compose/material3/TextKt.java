package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.TextUnit;
import com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextKt {
    public static final DynamicProvidableCompositionLocal a = new DynamicProvidableCompositionLocal(TextKt$LocalTextStyle$1.g);

    public static final void a(final TextStyle textStyle, final Function2 function2, Composer composer, final int i) {
        ComposerImpl composerImplO = composer.o(-460300127);
        int i2 = (composerImplO.I(textStyle) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= composerImplO.k(function2) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImplO.r()) {
            composerImplO.v();
        } else {
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = a;
            CompositionLocalKt.a(dynamicProvidableCompositionLocal.b(((TextStyle) composerImplO.w(dynamicProvidableCompositionLocal)).d(textStyle)), function2, composerImplO, i2 & 112);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$ProvideTextStyle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    TextKt.a(textStyle, function2, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0134  */
    /* JADX WARN: Code duplicated, block: B:101:0x0137  */
    /* JADX WARN: Code duplicated, block: B:105:0x013f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0144  */
    /* JADX WARN: Code duplicated, block: B:108:0x014a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0150  */
    /* JADX WARN: Code duplicated, block: B:111:0x0153  */
    /* JADX WARN: Code duplicated, block: B:113:0x0158  */
    /* JADX WARN: Code duplicated, block: B:116:0x0160  */
    /* JADX WARN: Code duplicated, block: B:118:0x0167  */
    /* JADX WARN: Code duplicated, block: B:120:0x016b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0175  */
    /* JADX WARN: Code duplicated, block: B:123:0x0178  */
    /* JADX WARN: Code duplicated, block: B:125:0x017d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0186  */
    /* JADX WARN: Code duplicated, block: B:130:0x018b  */
    /* JADX WARN: Code duplicated, block: B:132:0x018f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0197  */
    /* JADX WARN: Code duplicated, block: B:135:0x019a  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:146:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:151:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:155:0x01db  */
    /* JADX WARN: Code duplicated, block: B:159:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:160:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:162:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:169:0x0200  */
    /* JADX WARN: Code duplicated, block: B:171:0x0206  */
    /* JADX WARN: Code duplicated, block: B:175:0x0211  */
    /* JADX WARN: Code duplicated, block: B:178:0x021d  */
    /* JADX WARN: Code duplicated, block: B:184:0x0250  */
    /* JADX WARN: Code duplicated, block: B:186:0x025a  */
    /* JADX WARN: Code duplicated, block: B:193:0x027e A[PHI: r0 r5 r6 r8 r9 r10 r12 r13 r14 r15 r17 r18 r20 r22 r24 r26
  0x027e: PHI (r0v33 androidx.compose.ui.Modifier) = (r0v24 androidx.compose.ui.Modifier), (r0v36 androidx.compose.ui.Modifier) binds: [B:237:0x02d9, B:192:0x026a] A[DONT_GENERATE, DONT_INLINE]
  0x027e: PHI (r5v8 boolean) = (r5v4 boolean), (r5v3 boolean) binds: [B:237:0x02d9, B:192:0x026a] A[DONT_GENERATE, DONT_INLINE]
  0x027e: PHI (r6v9 androidx.compose.ui.text.style.TextDecoration) = (r6v6 androidx.compose.ui.text.style.TextDecoration), (r6v10 androidx.compose.ui.text.style.TextDecoration) binds: [B:237:0x02d9, B:192:0x026a] A[DONT_GENERATE, DONT_INLINE]
  0x027e: PHI (r8v6 kotlin.jvm.functions.Function1) = (r8v2 kotlin.jvm.functions.Function1), (r8v7 kotlin.jvm.functions.Function1) binds: [B:237:0x02d9, B:192:0x026a] A[DONT_GENERATE, DONT_INLINE]
  0x027e: PHI (r9v8 androidx.compose.ui.text.font.FontStyle) = (r9v4 androidx.compose.ui.text.font.FontStyle), (r9v3 androidx.compose.ui.text.font.FontStyle) binds: [B:237:0x02d9, B:192:0x026a] A[DONT_GENERATE, DONT_INLINE]
  0x027e: PHI (r10v6 long) = (r10v2 long), (r10v1 long) binds: [B:237:0x02d9, B:192:0x026a] A[DONT_GENERATE, DONT_INLINE]
  0x027e: PHI (r12v10 androidx.compose.ui.text.style.TextAlign) = (r12v6 androidx.compose.ui.text.style.TextAlign), (r12v11 androidx.compose.ui.text.style.TextAlign) binds: [B:237:0x02d9, B:192:0x026a] A[DONT_GENERATE, DONT_INLINE]
  0x027e: PHI (r13v6 androidx.compose.ui.text.font.FontWeight) = (r13v2 androidx.compose.ui.text.font.FontWeight), (r13v1 androidx.compose.ui.text.font.FontWeight) binds: [B:237:0x02d9, B:192:0x026a] A[DONT_GENERATE, DONT_INLINE]
  0x027e: PHI (r14v6 androidx.compose.ui.text.font.FontFamily) = (r14v2 androidx.compose.ui.text.font.FontFamily), (r14v1 androidx.compose.ui.text.font.FontFamily) binds: [B:237:0x02d9, B:192:0x026a] A[DONT_GENERATE, DONT_INLINE]
  0x027e: PHI (r15v6 long) = (r15v3 long), (r15v7 long) binds: [B:237:0x02d9, B:192:0x026a] A[DONT_GENERATE, DONT_INLINE]
  0x027e: PHI (r17v10 int) = (r17v6 int), (r17v11 int) binds: [B:237:0x02d9, B:192:0x026a] A[DONT_GENERATE, DONT_INLINE]
  0x027e: PHI (r18v10 int) = (r18v6 int), (r18v11 int) binds: [B:237:0x02d9, B:192:0x026a] A[DONT_GENERATE, DONT_INLINE]
  0x027e: PHI (r20v10 int) = (r20v6 int), (r20v11 int) binds: [B:237:0x02d9, B:192:0x026a] A[DONT_GENERATE, DONT_INLINE]
  0x027e: PHI (r22v9 long) = (r22v6 long), (r22v10 long) binds: [B:237:0x02d9, B:192:0x026a] A[DONT_GENERATE, DONT_INLINE]
  0x027e: PHI (r24v9 long) = (r24v6 long), (r24v10 long) binds: [B:237:0x02d9, B:192:0x026a] A[DONT_GENERATE, DONT_INLINE]
  0x027e: PHI (r26v5 int) = (r26v2 int), (r26v6 int) binds: [B:237:0x02d9, B:192:0x026a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:194:0x0282 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:195:0x0284  */
    /* JADX WARN: Code duplicated, block: B:196:0x0287  */
    /* JADX WARN: Code duplicated, block: B:198:0x028b  */
    /* JADX WARN: Code duplicated, block: B:199:0x028e  */
    /* JADX WARN: Code duplicated, block: B:201:0x0292  */
    /* JADX WARN: Code duplicated, block: B:204:0x0297  */
    /* JADX WARN: Code duplicated, block: B:206:0x029a  */
    /* JADX WARN: Code duplicated, block: B:208:0x029d  */
    /* JADX WARN: Code duplicated, block: B:210:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:211:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:213:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:214:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:216:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:217:0x02af  */
    /* JADX WARN: Code duplicated, block: B:219:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:220:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:223:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:224:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:226:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:228:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:229:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:232:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:235:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:238:0x02db  */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:241:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:242:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:245:0x0309  */
    /* JADX WARN: Code duplicated, block: B:249:0x031d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:250:0x0320  */
    /* JADX WARN: Code duplicated, block: B:254:0x0392  */
    /* JADX WARN: Code duplicated, block: B:256:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:45:0x0087  */
    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:50:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00af  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00da  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:84:0x0101  */
    /* JADX WARN: Code duplicated, block: B:85:0x0106  */
    /* JADX WARN: Code duplicated, block: B:87:0x010c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0112  */
    /* JADX WARN: Code duplicated, block: B:90:0x0115  */
    /* JADX WARN: Code duplicated, block: B:94:0x011f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0126  */
    /* JADX WARN: Code duplicated, block: B:98:0x012a  */
    public static final void b(final String str, Modifier modifier, long j, long j2, FontStyle fontStyle, FontWeight fontWeight, FontFamily fontFamily, long j3, TextDecoration textDecoration, TextAlign textAlign, long j4, int i, boolean z, int i2, int i3, Function1 function1, TextStyle textStyle, Composer composer, final int i4, final int i5, final int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        long j5;
        int i11;
        int i12;
        FontStyle fontStyle2;
        int i13;
        int i14;
        FontWeight fontWeight2;
        int i15;
        int i16;
        int i17;
        FontFamily fontFamily2;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        boolean z2;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        Modifier modifier2;
        long j6;
        long j7;
        TextDecoration textDecoration2;
        TextAlign textAlign2;
        long j8;
        int i39;
        int i40;
        int i41;
        Function1 function2;
        TextStyle textStyle2;
        long j9;
        long jB;
        int i42;
        ComposerImpl composerImpl;
        final Modifier modifier3;
        final TextStyle textStyle3;
        final FontStyle fontStyle3;
        final FontFamily fontFamily3;
        final int i43;
        final int i44;
        final long j10;
        final boolean z3;
        final Function1 function3;
        final FontWeight fontWeight3;
        final TextAlign textAlign3;
        final TextDecoration textDecoration3;
        final long j11;
        final long j12;
        final long j13;
        final int i45;
        RecomposeScopeImpl recomposeScopeImplV;
        ComposerImpl composerImplO = composer.o(-2055108902);
        if ((i4 & 6) == 0) {
            i7 = (composerImplO.I(str) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i46 = i6 & 2;
        if (i46 == 0) {
            if ((i4 & 48) == 0) {
                i7 |= composerImplO.I(modifier) ? 32 : 16;
            }
            i8 = i6 & 4;
            if (i8 != 0) {
                i7 |= 384;
            } else if ((i4 & 384) == 0) {
                if (composerImplO.i(j)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i7 |= i9;
            }
            i10 = i6 & 8;
            if (i10 != 0) {
                i7 |= 3072;
                j5 = j2;
            } else {
                j5 = j2;
                if ((i4 & 3072) == 0) {
                    if (composerImplO.i(j5)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i7 |= i11;
                }
            }
            i12 = i6 & 16;
            if (i12 != 0) {
                if ((i4 & 24576) == 0) {
                    fontStyle2 = fontStyle;
                    if (composerImplO.I(fontStyle2)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i7 |= i13;
                }
                i14 = i6 & 32;
                if (i14 != 0) {
                    i7 |= 196608;
                    fontWeight2 = fontWeight;
                } else {
                    fontWeight2 = fontWeight;
                    if ((i4 & 196608) == 0) {
                        if (composerImplO.I(fontWeight2)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i7 |= i15;
                    }
                }
                i16 = i6 & 64;
                i17 = 524288;
                if (i16 != 0) {
                    i7 |= 1572864;
                    fontFamily2 = fontFamily;
                } else {
                    fontFamily2 = fontFamily;
                    if ((i4 & 1572864) == 0) {
                        if (composerImplO.I(fontFamily2)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i7 |= i18;
                    }
                }
                i19 = i6 & 128;
                if (i19 != 0) {
                    i7 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerImplO.i(j3)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i7 |= i20;
                }
                i21 = i6 & 256;
                if (i21 != 0) {
                    i7 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (composerImplO.I(textDecoration)) {
                        i22 = 67108864;
                    } else {
                        i22 = 33554432;
                    }
                    i7 |= i22;
                }
                i23 = i6 & 512;
                if (i23 != 0) {
                    if ((i4 & 805306368) == 0) {
                        if (composerImplO.I(textAlign)) {
                            i24 = 536870912;
                        } else {
                            i24 = 268435456;
                        }
                        i7 |= i24;
                    }
                    i25 = i6 & 1024;
                    if (i25 != 0) {
                        i26 = i5 | 6;
                    } else if ((i5 & 6) == 0) {
                        if (composerImplO.i(j4)) {
                            i27 = 4;
                        } else {
                            i27 = 2;
                        }
                        i26 = i5 | i27;
                    } else {
                        i26 = i5;
                    }
                    i28 = i6 & 2048;
                    if (i28 != 0) {
                        i26 |= 48;
                    } else if ((i5 & 48) != 0) {
                        if (composerImplO.h(i)) {
                            i29 = 32;
                        } else {
                            i29 = 16;
                        }
                        i26 |= i29;
                    }
                    i30 = i26;
                    i31 = i6 & 4096;
                    if (i31 != 0) {
                        if ((i5 & 384) == 0) {
                            z2 = z;
                            if (composerImplO.c(z2)) {
                                i32 = 256;
                            } else {
                                i32 = 128;
                            }
                            i30 |= i32;
                        }
                        i33 = i6 & 8192;
                        if (i33 != 0) {
                            i35 = i30 | 3072;
                        } else {
                            i34 = i30;
                            if ((i5 & 3072) == 0) {
                                i35 = i34 | (composerImplO.h(i2) ? 2048 : 1024);
                            } else {
                                i35 = i34;
                            }
                        }
                        i36 = i6 & 16384;
                        if (i36 != 0) {
                            i37 = i35;
                            if ((i5 & 24576) == 0) {
                                i37 |= composerImplO.h(i3) ? 16384 : 8192;
                            }
                            i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                            if (i38 != 0) {
                                i37 |= 196608;
                            } else if ((i5 & 196608) == 0) {
                                i37 |= composerImplO.k(function1) ? 131072 : 65536;
                            }
                            if ((i5 & 1572864) != 0) {
                                if ((i6 & 65536) == 0 && composerImplO.I(textStyle)) {
                                    i17 = 1048576;
                                }
                                i37 |= i17;
                            }
                            if ((i7 & 306783379) != 306783378 && (i37 & 599187) == 599186 && composerImplO.r()) {
                                composerImplO.v();
                                modifier3 = modifier;
                                textDecoration3 = textDecoration;
                                i45 = i;
                                i43 = i2;
                                i44 = i3;
                                function3 = function1;
                                textStyle3 = textStyle;
                                composerImpl = composerImplO;
                                z3 = z2;
                                fontStyle3 = fontStyle2;
                                j11 = j5;
                                fontWeight3 = fontWeight2;
                                fontFamily3 = fontFamily2;
                                j10 = j;
                                j12 = j3;
                                textAlign3 = textAlign;
                                j13 = j4;
                            } else {
                                composerImplO.n0();
                                if ((i4 & 1) != 0 || composerImplO.Z()) {
                                    if (i46 != 0) {
                                        modifier2 = Modifier.Companion.f;
                                    } else {
                                        modifier2 = modifier;
                                    }
                                    if (i8 != 0) {
                                        j6 = Color.g;
                                    } else {
                                        j6 = j;
                                    }
                                    if (i10 != 0) {
                                        j5 = TextUnit.c;
                                    }
                                    if (i12 != 0) {
                                        fontStyle2 = null;
                                    }
                                    if (i14 != 0) {
                                        fontWeight2 = null;
                                    }
                                    if (i16 != 0) {
                                        fontFamily2 = null;
                                    }
                                    if (i19 != 0) {
                                        j7 = TextUnit.c;
                                    } else {
                                        j7 = j3;
                                    }
                                    if (i21 != 0) {
                                        textDecoration2 = null;
                                    } else {
                                        textDecoration2 = textDecoration;
                                    }
                                    if (i23 != 0) {
                                        textAlign2 = null;
                                    } else {
                                        textAlign2 = textAlign;
                                    }
                                    if (i25 != 0) {
                                        j8 = TextUnit.c;
                                    } else {
                                        j8 = j4;
                                    }
                                    if (i28 != 0) {
                                        i39 = 1;
                                    } else {
                                        i39 = i;
                                    }
                                    if (i31 != 0) {
                                        z2 = true;
                                    }
                                    if (i33 != 0) {
                                        i40 = Integer.MAX_VALUE;
                                    } else {
                                        i40 = i2;
                                    }
                                    i41 = i36 == 0 ? i3 : 1;
                                    function2 = i38 == 0 ? function1 : null;
                                    if ((i6 & 65536) != 0) {
                                        textStyle2 = (TextStyle) composerImplO.w(a);
                                        i37 &= -3670017;
                                    }
                                    composerImplO.U();
                                    composerImplO.e(79582827);
                                    j9 = Color.g;
                                    Modifier modifier4 = modifier2;
                                    if (j6 != j9) {
                                        jB = j6;
                                    } else {
                                        composerImplO.e(79582860);
                                        jB = textStyle2.b();
                                        if (jB == j9) {
                                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                                        }
                                        composerImplO.T(false);
                                    }
                                    composerImplO.T(false);
                                    if (textAlign2 != null) {
                                        i42 = textAlign2.a;
                                    } else {
                                        i42 = Integer.MIN_VALUE;
                                    }
                                    int i47 = i37 << 9;
                                    BasicTextKt.b(str, modifier4, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i47) | (458752 & i47) | (3670016 & i47) | (i47 & 29360128));
                                    composerImpl = composerImplO;
                                    modifier3 = modifier4;
                                    textStyle3 = textStyle2;
                                    fontStyle3 = fontStyle2;
                                    fontFamily3 = fontFamily2;
                                    i43 = i40;
                                    i44 = i41;
                                    j10 = j6;
                                    z3 = z2;
                                    function3 = function2;
                                    fontWeight3 = fontWeight2;
                                    textAlign3 = textAlign2;
                                    textDecoration3 = textDecoration2;
                                    j11 = j5;
                                    j12 = j7;
                                    j13 = j8;
                                    i45 = i39;
                                } else {
                                    composerImplO.v();
                                    if ((i6 & 65536) != 0) {
                                        i37 &= -3670017;
                                    }
                                    modifier2 = modifier;
                                    j6 = j;
                                    j7 = j3;
                                    textDecoration2 = textDecoration;
                                    textAlign2 = textAlign;
                                    j8 = j4;
                                    i39 = i;
                                    i40 = i2;
                                    i41 = i3;
                                    function2 = function1;
                                }
                                textStyle2 = textStyle;
                                composerImplO.U();
                                composerImplO.e(79582827);
                                j9 = Color.g;
                                Modifier modifier5 = modifier2;
                                if (j6 != j9) {
                                    jB = j6;
                                } else {
                                    composerImplO.e(79582860);
                                    jB = textStyle2.b();
                                    if (jB == j9) {
                                        jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                                    }
                                    composerImplO.T(false);
                                }
                                composerImplO.T(false);
                                if (textAlign2 != null) {
                                    i42 = textAlign2.a;
                                } else {
                                    i42 = Integer.MIN_VALUE;
                                }
                                int i48 = i37 << 9;
                                BasicTextKt.b(str, modifier5, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i48) | (458752 & i48) | (3670016 & i48) | (i48 & 29360128));
                                composerImpl = composerImplO;
                                modifier3 = modifier5;
                                textStyle3 = textStyle2;
                                fontStyle3 = fontStyle2;
                                fontFamily3 = fontFamily2;
                                i43 = i40;
                                i44 = i41;
                                j10 = j6;
                                z3 = z2;
                                function3 = function2;
                                fontWeight3 = fontWeight2;
                                textAlign3 = textAlign2;
                                textDecoration3 = textDecoration2;
                                j11 = j5;
                                j12 = j7;
                                j13 = j8;
                                i45 = i39;
                            }
                            recomposeScopeImplV = composerImpl.V();
                            if (recomposeScopeImplV != null) {
                                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Number) obj2).intValue();
                                        int iA = RecomposeScopeImplKt.a(i4 | 1);
                                        int iA2 = RecomposeScopeImplKt.a(i5);
                                        int i49 = i6;
                                        TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i49);
                                        return Unit.a;
                                    }
                                };
                            }
                        }
                        i37 = i35 | 24576;
                        i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                        if (i38 != 0) {
                            i37 |= 196608;
                        } else if ((i5 & 196608) == 0) {
                            i37 |= composerImplO.k(function1) ? 131072 : 65536;
                        }
                        if ((i5 & 1572864) != 0) {
                            if ((i6 & 65536) == 0) {
                                i17 = 1048576;
                            }
                            i37 |= i17;
                        }
                        if ((i7 & 306783379) != 306783378) {
                            composerImplO.n0();
                            if ((i4 & 1) != 0) {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            } else {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            }
                            composerImplO.U();
                            composerImplO.e(79582827);
                            j9 = Color.g;
                            Modifier modifier6 = modifier2;
                            if (j6 != j9) {
                                jB = j6;
                            } else {
                                composerImplO.e(79582860);
                                jB = textStyle2.b();
                                if (jB == j9) {
                                    jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                                }
                                composerImplO.T(false);
                            }
                            composerImplO.T(false);
                            if (textAlign2 != null) {
                                i42 = textAlign2.a;
                            } else {
                                i42 = Integer.MIN_VALUE;
                            }
                            int i49 = i37 << 9;
                            BasicTextKt.b(str, modifier6, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i49) | (458752 & i49) | (3670016 & i49) | (i49 & 29360128));
                            composerImpl = composerImplO;
                            modifier3 = modifier6;
                            textStyle3 = textStyle2;
                            fontStyle3 = fontStyle2;
                            fontFamily3 = fontFamily2;
                            i43 = i40;
                            i44 = i41;
                            j10 = j6;
                            z3 = z2;
                            function3 = function2;
                            fontWeight3 = fontWeight2;
                            textAlign3 = textAlign2;
                            textDecoration3 = textDecoration2;
                            j11 = j5;
                            j12 = j7;
                            j13 = j8;
                            i45 = i39;
                        } else {
                            composerImplO.n0();
                            if ((i4 & 1) != 0) {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            } else {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            }
                            composerImplO.U();
                            composerImplO.e(79582827);
                            j9 = Color.g;
                            Modifier modifier7 = modifier2;
                            if (j6 != j9) {
                                jB = j6;
                            } else {
                                composerImplO.e(79582860);
                                jB = textStyle2.b();
                                if (jB == j9) {
                                    jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                                }
                                composerImplO.T(false);
                            }
                            composerImplO.T(false);
                            if (textAlign2 != null) {
                                i42 = textAlign2.a;
                            } else {
                                i42 = Integer.MIN_VALUE;
                            }
                            int i410 = i37 << 9;
                            BasicTextKt.b(str, modifier7, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i410) | (458752 & i410) | (3670016 & i410) | (i410 & 29360128));
                            composerImpl = composerImplO;
                            modifier3 = modifier7;
                            textStyle3 = textStyle2;
                            fontStyle3 = fontStyle2;
                            fontFamily3 = fontFamily2;
                            i43 = i40;
                            i44 = i41;
                            j10 = j6;
                            z3 = z2;
                            function3 = function2;
                            fontWeight3 = fontWeight2;
                            textAlign3 = textAlign2;
                            textDecoration3 = textDecoration2;
                            j11 = j5;
                            j12 = j7;
                            j13 = j8;
                            i45 = i39;
                        }
                        recomposeScopeImplV = composerImpl.V();
                        if (recomposeScopeImplV != null) {
                            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Number) obj2).intValue();
                                    int iA = RecomposeScopeImplKt.a(i4 | 1);
                                    int iA2 = RecomposeScopeImplKt.a(i5);
                                    int i411 = i6;
                                    TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i411);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i30 |= 384;
                    z2 = z;
                    i33 = i6 & 8192;
                    if (i33 != 0) {
                        i35 = i30 | 3072;
                    } else {
                        i34 = i30;
                        if ((i5 & 3072) == 0) {
                            i35 = i34 | (composerImplO.h(i2) ? 2048 : 1024);
                        } else {
                            i35 = i34;
                        }
                    }
                    i36 = i6 & 16384;
                    if (i36 != 0) {
                        i37 = i35;
                        if ((i5 & 24576) == 0) {
                            i37 |= composerImplO.h(i3) ? 16384 : 8192;
                        }
                        i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                        if (i38 != 0) {
                            i37 |= 196608;
                        } else if ((i5 & 196608) == 0) {
                            i37 |= composerImplO.k(function1) ? 131072 : 65536;
                        }
                        if ((i5 & 1572864) != 0) {
                            if ((i6 & 65536) == 0) {
                                i17 = 1048576;
                            }
                            i37 |= i17;
                        }
                        if ((i7 & 306783379) != 306783378) {
                            composerImplO.n0();
                            if ((i4 & 1) != 0) {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            } else {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            }
                            composerImplO.U();
                            composerImplO.e(79582827);
                            j9 = Color.g;
                            Modifier modifier8 = modifier2;
                            if (j6 != j9) {
                                jB = j6;
                            } else {
                                composerImplO.e(79582860);
                                jB = textStyle2.b();
                                if (jB == j9) {
                                    jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                                }
                                composerImplO.T(false);
                            }
                            composerImplO.T(false);
                            if (textAlign2 != null) {
                                i42 = textAlign2.a;
                            } else {
                                i42 = Integer.MIN_VALUE;
                            }
                            int i411 = i37 << 9;
                            BasicTextKt.b(str, modifier8, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i411) | (458752 & i411) | (3670016 & i411) | (i411 & 29360128));
                            composerImpl = composerImplO;
                            modifier3 = modifier8;
                            textStyle3 = textStyle2;
                            fontStyle3 = fontStyle2;
                            fontFamily3 = fontFamily2;
                            i43 = i40;
                            i44 = i41;
                            j10 = j6;
                            z3 = z2;
                            function3 = function2;
                            fontWeight3 = fontWeight2;
                            textAlign3 = textAlign2;
                            textDecoration3 = textDecoration2;
                            j11 = j5;
                            j12 = j7;
                            j13 = j8;
                            i45 = i39;
                        } else {
                            composerImplO.n0();
                            if ((i4 & 1) != 0) {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            } else {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            }
                            composerImplO.U();
                            composerImplO.e(79582827);
                            j9 = Color.g;
                            Modifier modifier9 = modifier2;
                            if (j6 != j9) {
                                jB = j6;
                            } else {
                                composerImplO.e(79582860);
                                jB = textStyle2.b();
                                if (jB == j9) {
                                    jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                                }
                                composerImplO.T(false);
                            }
                            composerImplO.T(false);
                            if (textAlign2 != null) {
                                i42 = textAlign2.a;
                            } else {
                                i42 = Integer.MIN_VALUE;
                            }
                            int i412 = i37 << 9;
                            BasicTextKt.b(str, modifier9, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i412) | (458752 & i412) | (3670016 & i412) | (i412 & 29360128));
                            composerImpl = composerImplO;
                            modifier3 = modifier9;
                            textStyle3 = textStyle2;
                            fontStyle3 = fontStyle2;
                            fontFamily3 = fontFamily2;
                            i43 = i40;
                            i44 = i41;
                            j10 = j6;
                            z3 = z2;
                            function3 = function2;
                            fontWeight3 = fontWeight2;
                            textAlign3 = textAlign2;
                            textDecoration3 = textDecoration2;
                            j11 = j5;
                            j12 = j7;
                            j13 = j8;
                            i45 = i39;
                        }
                        recomposeScopeImplV = composerImpl.V();
                        if (recomposeScopeImplV != null) {
                            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Number) obj2).intValue();
                                    int iA = RecomposeScopeImplKt.a(i4 | 1);
                                    int iA2 = RecomposeScopeImplKt.a(i5);
                                    int i413 = i6;
                                    TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i413);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i37 = i35 | 24576;
                    i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        i37 |= composerImplO.k(function1) ? 131072 : 65536;
                    }
                    if ((i5 & 1572864) != 0) {
                        if ((i6 & 65536) == 0) {
                            i17 = 1048576;
                        }
                        i37 |= i17;
                    }
                    if ((i7 & 306783379) != 306783378) {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier10 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i413 = i37 << 9;
                        BasicTextKt.b(str, modifier10, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i413) | (458752 & i413) | (3670016 & i413) | (i413 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier10;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    } else {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier11 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i414 = i37 << 9;
                        BasicTextKt.b(str, modifier11, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i414) | (458752 & i414) | (3670016 & i414) | (i414 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier11;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    }
                    recomposeScopeImplV = composerImpl.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                int iA = RecomposeScopeImplKt.a(i4 | 1);
                                int iA2 = RecomposeScopeImplKt.a(i5);
                                int i415 = i6;
                                TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i415);
                                return Unit.a;
                            }
                        };
                    }
                }
                i7 |= 805306368;
                i25 = i6 & 1024;
                if (i25 != 0) {
                    i26 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if (composerImplO.i(j4)) {
                        i27 = 4;
                    } else {
                        i27 = 2;
                    }
                    i26 = i5 | i27;
                } else {
                    i26 = i5;
                }
                i28 = i6 & 2048;
                if (i28 != 0) {
                    i26 |= 48;
                } else if ((i5 & 48) != 0) {
                    if (composerImplO.h(i)) {
                        i29 = 32;
                    } else {
                        i29 = 16;
                    }
                    i26 |= i29;
                }
                i30 = i26;
                i31 = i6 & 4096;
                if (i31 != 0) {
                    if ((i5 & 384) == 0) {
                        z2 = z;
                        if (composerImplO.c(z2)) {
                            i32 = 256;
                        } else {
                            i32 = 128;
                        }
                        i30 |= i32;
                    }
                    i33 = i6 & 8192;
                    if (i33 != 0) {
                        i35 = i30 | 3072;
                    } else {
                        i34 = i30;
                        if ((i5 & 3072) == 0) {
                            i35 = i34 | (composerImplO.h(i2) ? 2048 : 1024);
                        } else {
                            i35 = i34;
                        }
                    }
                    i36 = i6 & 16384;
                    if (i36 != 0) {
                        i37 = i35;
                        if ((i5 & 24576) == 0) {
                            i37 |= composerImplO.h(i3) ? 16384 : 8192;
                        }
                        i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                        if (i38 != 0) {
                            i37 |= 196608;
                        } else if ((i5 & 196608) == 0) {
                            i37 |= composerImplO.k(function1) ? 131072 : 65536;
                        }
                        if ((i5 & 1572864) != 0) {
                            if ((i6 & 65536) == 0) {
                                i17 = 1048576;
                            }
                            i37 |= i17;
                        }
                        if ((i7 & 306783379) != 306783378) {
                            composerImplO.n0();
                            if ((i4 & 1) != 0) {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            } else {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            }
                            composerImplO.U();
                            composerImplO.e(79582827);
                            j9 = Color.g;
                            Modifier modifier12 = modifier2;
                            if (j6 != j9) {
                                jB = j6;
                            } else {
                                composerImplO.e(79582860);
                                jB = textStyle2.b();
                                if (jB == j9) {
                                    jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                                }
                                composerImplO.T(false);
                            }
                            composerImplO.T(false);
                            if (textAlign2 != null) {
                                i42 = textAlign2.a;
                            } else {
                                i42 = Integer.MIN_VALUE;
                            }
                            int i415 = i37 << 9;
                            BasicTextKt.b(str, modifier12, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i415) | (458752 & i415) | (3670016 & i415) | (i415 & 29360128));
                            composerImpl = composerImplO;
                            modifier3 = modifier12;
                            textStyle3 = textStyle2;
                            fontStyle3 = fontStyle2;
                            fontFamily3 = fontFamily2;
                            i43 = i40;
                            i44 = i41;
                            j10 = j6;
                            z3 = z2;
                            function3 = function2;
                            fontWeight3 = fontWeight2;
                            textAlign3 = textAlign2;
                            textDecoration3 = textDecoration2;
                            j11 = j5;
                            j12 = j7;
                            j13 = j8;
                            i45 = i39;
                        } else {
                            composerImplO.n0();
                            if ((i4 & 1) != 0) {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            } else {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            }
                            composerImplO.U();
                            composerImplO.e(79582827);
                            j9 = Color.g;
                            Modifier modifier13 = modifier2;
                            if (j6 != j9) {
                                jB = j6;
                            } else {
                                composerImplO.e(79582860);
                                jB = textStyle2.b();
                                if (jB == j9) {
                                    jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                                }
                                composerImplO.T(false);
                            }
                            composerImplO.T(false);
                            if (textAlign2 != null) {
                                i42 = textAlign2.a;
                            } else {
                                i42 = Integer.MIN_VALUE;
                            }
                            int i416 = i37 << 9;
                            BasicTextKt.b(str, modifier13, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i416) | (458752 & i416) | (3670016 & i416) | (i416 & 29360128));
                            composerImpl = composerImplO;
                            modifier3 = modifier13;
                            textStyle3 = textStyle2;
                            fontStyle3 = fontStyle2;
                            fontFamily3 = fontFamily2;
                            i43 = i40;
                            i44 = i41;
                            j10 = j6;
                            z3 = z2;
                            function3 = function2;
                            fontWeight3 = fontWeight2;
                            textAlign3 = textAlign2;
                            textDecoration3 = textDecoration2;
                            j11 = j5;
                            j12 = j7;
                            j13 = j8;
                            i45 = i39;
                        }
                        recomposeScopeImplV = composerImpl.V();
                        if (recomposeScopeImplV != null) {
                            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Number) obj2).intValue();
                                    int iA = RecomposeScopeImplKt.a(i4 | 1);
                                    int iA2 = RecomposeScopeImplKt.a(i5);
                                    int i417 = i6;
                                    TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i417);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i37 = i35 | 24576;
                    i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        i37 |= composerImplO.k(function1) ? 131072 : 65536;
                    }
                    if ((i5 & 1572864) != 0) {
                        if ((i6 & 65536) == 0) {
                            i17 = 1048576;
                        }
                        i37 |= i17;
                    }
                    if ((i7 & 306783379) != 306783378) {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier14 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i417 = i37 << 9;
                        BasicTextKt.b(str, modifier14, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i417) | (458752 & i417) | (3670016 & i417) | (i417 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier14;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    } else {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier15 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i418 = i37 << 9;
                        BasicTextKt.b(str, modifier15, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i418) | (458752 & i418) | (3670016 & i418) | (i418 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier15;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    }
                    recomposeScopeImplV = composerImpl.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                int iA = RecomposeScopeImplKt.a(i4 | 1);
                                int iA2 = RecomposeScopeImplKt.a(i5);
                                int i419 = i6;
                                TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i419);
                                return Unit.a;
                            }
                        };
                    }
                }
                i30 |= 384;
                z2 = z;
                i33 = i6 & 8192;
                if (i33 != 0) {
                    i35 = i30 | 3072;
                } else {
                    i34 = i30;
                    if ((i5 & 3072) == 0) {
                        i35 = i34 | (composerImplO.h(i2) ? 2048 : 1024);
                    } else {
                        i35 = i34;
                    }
                }
                i36 = i6 & 16384;
                if (i36 != 0) {
                    i37 = i35;
                    if ((i5 & 24576) == 0) {
                        i37 |= composerImplO.h(i3) ? 16384 : 8192;
                    }
                    i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        i37 |= composerImplO.k(function1) ? 131072 : 65536;
                    }
                    if ((i5 & 1572864) != 0) {
                        if ((i6 & 65536) == 0) {
                            i17 = 1048576;
                        }
                        i37 |= i17;
                    }
                    if ((i7 & 306783379) != 306783378) {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier16 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i419 = i37 << 9;
                        BasicTextKt.b(str, modifier16, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i419) | (458752 & i419) | (3670016 & i419) | (i419 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier16;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    } else {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier17 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i4110 = i37 << 9;
                        BasicTextKt.b(str, modifier17, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4110) | (458752 & i4110) | (3670016 & i4110) | (i4110 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier17;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    }
                    recomposeScopeImplV = composerImpl.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                int iA = RecomposeScopeImplKt.a(i4 | 1);
                                int iA2 = RecomposeScopeImplKt.a(i5);
                                int i4111 = i6;
                                TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i4111);
                                return Unit.a;
                            }
                        };
                    }
                }
                i37 = i35 | 24576;
                i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    i37 |= composerImplO.k(function1) ? 131072 : 65536;
                }
                if ((i5 & 1572864) != 0) {
                    if ((i6 & 65536) == 0) {
                        i17 = 1048576;
                    }
                    i37 |= i17;
                }
                if ((i7 & 306783379) != 306783378) {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier18 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i4111 = i37 << 9;
                    BasicTextKt.b(str, modifier18, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4111) | (458752 & i4111) | (3670016 & i4111) | (i4111 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier18;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                } else {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier19 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i4112 = i37 << 9;
                    BasicTextKt.b(str, modifier19, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4112) | (458752 & i4112) | (3670016 & i4112) | (i4112 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier19;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                }
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int iA = RecomposeScopeImplKt.a(i4 | 1);
                            int iA2 = RecomposeScopeImplKt.a(i5);
                            int i4113 = i6;
                            TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i4113);
                            return Unit.a;
                        }
                    };
                }
            }
            i7 |= 24576;
            fontStyle2 = fontStyle;
            i14 = i6 & 32;
            if (i14 != 0) {
                i7 |= 196608;
                fontWeight2 = fontWeight;
            } else {
                fontWeight2 = fontWeight;
                if ((i4 & 196608) == 0) {
                    if (composerImplO.I(fontWeight2)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i7 |= i15;
                }
            }
            i16 = i6 & 64;
            i17 = 524288;
            if (i16 != 0) {
                i7 |= 1572864;
                fontFamily2 = fontFamily;
            } else {
                fontFamily2 = fontFamily;
                if ((i4 & 1572864) == 0) {
                    if (composerImplO.I(fontFamily2)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i7 |= i18;
                }
            }
            i19 = i6 & 128;
            if (i19 != 0) {
                i7 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerImplO.i(j3)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i7 |= i20;
            }
            i21 = i6 & 256;
            if (i21 != 0) {
                i7 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (composerImplO.I(textDecoration)) {
                    i22 = 67108864;
                } else {
                    i22 = 33554432;
                }
                i7 |= i22;
            }
            i23 = i6 & 512;
            if (i23 != 0) {
                if ((i4 & 805306368) == 0) {
                    if (composerImplO.I(textAlign)) {
                        i24 = 536870912;
                    } else {
                        i24 = 268435456;
                    }
                    i7 |= i24;
                }
                i25 = i6 & 1024;
                if (i25 != 0) {
                    i26 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if (composerImplO.i(j4)) {
                        i27 = 4;
                    } else {
                        i27 = 2;
                    }
                    i26 = i5 | i27;
                } else {
                    i26 = i5;
                }
                i28 = i6 & 2048;
                if (i28 != 0) {
                    i26 |= 48;
                } else if ((i5 & 48) != 0) {
                    if (composerImplO.h(i)) {
                        i29 = 32;
                    } else {
                        i29 = 16;
                    }
                    i26 |= i29;
                }
                i30 = i26;
                i31 = i6 & 4096;
                if (i31 != 0) {
                    if ((i5 & 384) == 0) {
                        z2 = z;
                        if (composerImplO.c(z2)) {
                            i32 = 256;
                        } else {
                            i32 = 128;
                        }
                        i30 |= i32;
                    }
                    i33 = i6 & 8192;
                    if (i33 != 0) {
                        i35 = i30 | 3072;
                    } else {
                        i34 = i30;
                        if ((i5 & 3072) == 0) {
                            i35 = i34 | (composerImplO.h(i2) ? 2048 : 1024);
                        } else {
                            i35 = i34;
                        }
                    }
                    i36 = i6 & 16384;
                    if (i36 != 0) {
                        i37 = i35;
                        if ((i5 & 24576) == 0) {
                            i37 |= composerImplO.h(i3) ? 16384 : 8192;
                        }
                        i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                        if (i38 != 0) {
                            i37 |= 196608;
                        } else if ((i5 & 196608) == 0) {
                            i37 |= composerImplO.k(function1) ? 131072 : 65536;
                        }
                        if ((i5 & 1572864) != 0) {
                            if ((i6 & 65536) == 0) {
                                i17 = 1048576;
                            }
                            i37 |= i17;
                        }
                        if ((i7 & 306783379) != 306783378) {
                            composerImplO.n0();
                            if ((i4 & 1) != 0) {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            } else {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            }
                            composerImplO.U();
                            composerImplO.e(79582827);
                            j9 = Color.g;
                            Modifier modifier110 = modifier2;
                            if (j6 != j9) {
                                jB = j6;
                            } else {
                                composerImplO.e(79582860);
                                jB = textStyle2.b();
                                if (jB == j9) {
                                    jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                                }
                                composerImplO.T(false);
                            }
                            composerImplO.T(false);
                            if (textAlign2 != null) {
                                i42 = textAlign2.a;
                            } else {
                                i42 = Integer.MIN_VALUE;
                            }
                            int i4113 = i37 << 9;
                            BasicTextKt.b(str, modifier110, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4113) | (458752 & i4113) | (3670016 & i4113) | (i4113 & 29360128));
                            composerImpl = composerImplO;
                            modifier3 = modifier110;
                            textStyle3 = textStyle2;
                            fontStyle3 = fontStyle2;
                            fontFamily3 = fontFamily2;
                            i43 = i40;
                            i44 = i41;
                            j10 = j6;
                            z3 = z2;
                            function3 = function2;
                            fontWeight3 = fontWeight2;
                            textAlign3 = textAlign2;
                            textDecoration3 = textDecoration2;
                            j11 = j5;
                            j12 = j7;
                            j13 = j8;
                            i45 = i39;
                        } else {
                            composerImplO.n0();
                            if ((i4 & 1) != 0) {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            } else {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            }
                            composerImplO.U();
                            composerImplO.e(79582827);
                            j9 = Color.g;
                            Modifier modifier111 = modifier2;
                            if (j6 != j9) {
                                jB = j6;
                            } else {
                                composerImplO.e(79582860);
                                jB = textStyle2.b();
                                if (jB == j9) {
                                    jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                                }
                                composerImplO.T(false);
                            }
                            composerImplO.T(false);
                            if (textAlign2 != null) {
                                i42 = textAlign2.a;
                            } else {
                                i42 = Integer.MIN_VALUE;
                            }
                            int i4114 = i37 << 9;
                            BasicTextKt.b(str, modifier111, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4114) | (458752 & i4114) | (3670016 & i4114) | (i4114 & 29360128));
                            composerImpl = composerImplO;
                            modifier3 = modifier111;
                            textStyle3 = textStyle2;
                            fontStyle3 = fontStyle2;
                            fontFamily3 = fontFamily2;
                            i43 = i40;
                            i44 = i41;
                            j10 = j6;
                            z3 = z2;
                            function3 = function2;
                            fontWeight3 = fontWeight2;
                            textAlign3 = textAlign2;
                            textDecoration3 = textDecoration2;
                            j11 = j5;
                            j12 = j7;
                            j13 = j8;
                            i45 = i39;
                        }
                        recomposeScopeImplV = composerImpl.V();
                        if (recomposeScopeImplV != null) {
                            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Number) obj2).intValue();
                                    int iA = RecomposeScopeImplKt.a(i4 | 1);
                                    int iA2 = RecomposeScopeImplKt.a(i5);
                                    int i4115 = i6;
                                    TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i4115);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i37 = i35 | 24576;
                    i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        i37 |= composerImplO.k(function1) ? 131072 : 65536;
                    }
                    if ((i5 & 1572864) != 0) {
                        if ((i6 & 65536) == 0) {
                            i17 = 1048576;
                        }
                        i37 |= i17;
                    }
                    if ((i7 & 306783379) != 306783378) {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier112 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i4115 = i37 << 9;
                        BasicTextKt.b(str, modifier112, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4115) | (458752 & i4115) | (3670016 & i4115) | (i4115 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier112;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    } else {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier113 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i4116 = i37 << 9;
                        BasicTextKt.b(str, modifier113, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4116) | (458752 & i4116) | (3670016 & i4116) | (i4116 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier113;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    }
                    recomposeScopeImplV = composerImpl.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                int iA = RecomposeScopeImplKt.a(i4 | 1);
                                int iA2 = RecomposeScopeImplKt.a(i5);
                                int i4117 = i6;
                                TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i4117);
                                return Unit.a;
                            }
                        };
                    }
                }
                i30 |= 384;
                z2 = z;
                i33 = i6 & 8192;
                if (i33 != 0) {
                    i35 = i30 | 3072;
                } else {
                    i34 = i30;
                    if ((i5 & 3072) == 0) {
                        i35 = i34 | (composerImplO.h(i2) ? 2048 : 1024);
                    } else {
                        i35 = i34;
                    }
                }
                i36 = i6 & 16384;
                if (i36 != 0) {
                    i37 = i35;
                    if ((i5 & 24576) == 0) {
                        i37 |= composerImplO.h(i3) ? 16384 : 8192;
                    }
                    i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        i37 |= composerImplO.k(function1) ? 131072 : 65536;
                    }
                    if ((i5 & 1572864) != 0) {
                        if ((i6 & 65536) == 0) {
                            i17 = 1048576;
                        }
                        i37 |= i17;
                    }
                    if ((i7 & 306783379) != 306783378) {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier114 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i4117 = i37 << 9;
                        BasicTextKt.b(str, modifier114, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4117) | (458752 & i4117) | (3670016 & i4117) | (i4117 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier114;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    } else {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier115 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i4118 = i37 << 9;
                        BasicTextKt.b(str, modifier115, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4118) | (458752 & i4118) | (3670016 & i4118) | (i4118 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier115;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    }
                    recomposeScopeImplV = composerImpl.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                int iA = RecomposeScopeImplKt.a(i4 | 1);
                                int iA2 = RecomposeScopeImplKt.a(i5);
                                int i4119 = i6;
                                TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i4119);
                                return Unit.a;
                            }
                        };
                    }
                }
                i37 = i35 | 24576;
                i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    i37 |= composerImplO.k(function1) ? 131072 : 65536;
                }
                if ((i5 & 1572864) != 0) {
                    if ((i6 & 65536) == 0) {
                        i17 = 1048576;
                    }
                    i37 |= i17;
                }
                if ((i7 & 306783379) != 306783378) {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier116 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i4119 = i37 << 9;
                    BasicTextKt.b(str, modifier116, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4119) | (458752 & i4119) | (3670016 & i4119) | (i4119 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier116;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                } else {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier117 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i41110 = i37 << 9;
                    BasicTextKt.b(str, modifier117, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41110) | (458752 & i41110) | (3670016 & i41110) | (i41110 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier117;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                }
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int iA = RecomposeScopeImplKt.a(i4 | 1);
                            int iA2 = RecomposeScopeImplKt.a(i5);
                            int i41111 = i6;
                            TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i41111);
                            return Unit.a;
                        }
                    };
                }
            }
            i7 |= 805306368;
            i25 = i6 & 1024;
            if (i25 != 0) {
                i26 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (composerImplO.i(j4)) {
                    i27 = 4;
                } else {
                    i27 = 2;
                }
                i26 = i5 | i27;
            } else {
                i26 = i5;
            }
            i28 = i6 & 2048;
            if (i28 != 0) {
                i26 |= 48;
            } else if ((i5 & 48) != 0) {
                if (composerImplO.h(i)) {
                    i29 = 32;
                } else {
                    i29 = 16;
                }
                i26 |= i29;
            }
            i30 = i26;
            i31 = i6 & 4096;
            if (i31 != 0) {
                if ((i5 & 384) == 0) {
                    z2 = z;
                    if (composerImplO.c(z2)) {
                        i32 = 256;
                    } else {
                        i32 = 128;
                    }
                    i30 |= i32;
                }
                i33 = i6 & 8192;
                if (i33 != 0) {
                    i35 = i30 | 3072;
                } else {
                    i34 = i30;
                    if ((i5 & 3072) == 0) {
                        i35 = i34 | (composerImplO.h(i2) ? 2048 : 1024);
                    } else {
                        i35 = i34;
                    }
                }
                i36 = i6 & 16384;
                if (i36 != 0) {
                    i37 = i35;
                    if ((i5 & 24576) == 0) {
                        i37 |= composerImplO.h(i3) ? 16384 : 8192;
                    }
                    i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        i37 |= composerImplO.k(function1) ? 131072 : 65536;
                    }
                    if ((i5 & 1572864) != 0) {
                        if ((i6 & 65536) == 0) {
                            i17 = 1048576;
                        }
                        i37 |= i17;
                    }
                    if ((i7 & 306783379) != 306783378) {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier118 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i41111 = i37 << 9;
                        BasicTextKt.b(str, modifier118, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41111) | (458752 & i41111) | (3670016 & i41111) | (i41111 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier118;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    } else {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier119 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i41112 = i37 << 9;
                        BasicTextKt.b(str, modifier119, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41112) | (458752 & i41112) | (3670016 & i41112) | (i41112 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier119;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    }
                    recomposeScopeImplV = composerImpl.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                int iA = RecomposeScopeImplKt.a(i4 | 1);
                                int iA2 = RecomposeScopeImplKt.a(i5);
                                int i41113 = i6;
                                TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i41113);
                                return Unit.a;
                            }
                        };
                    }
                }
                i37 = i35 | 24576;
                i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    i37 |= composerImplO.k(function1) ? 131072 : 65536;
                }
                if ((i5 & 1572864) != 0) {
                    if ((i6 & 65536) == 0) {
                        i17 = 1048576;
                    }
                    i37 |= i17;
                }
                if ((i7 & 306783379) != 306783378) {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier1110 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i41113 = i37 << 9;
                    BasicTextKt.b(str, modifier1110, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41113) | (458752 & i41113) | (3670016 & i41113) | (i41113 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier1110;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                } else {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier1111 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i41114 = i37 << 9;
                    BasicTextKt.b(str, modifier1111, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41114) | (458752 & i41114) | (3670016 & i41114) | (i41114 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier1111;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                }
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int iA = RecomposeScopeImplKt.a(i4 | 1);
                            int iA2 = RecomposeScopeImplKt.a(i5);
                            int i41115 = i6;
                            TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i41115);
                            return Unit.a;
                        }
                    };
                }
            }
            i30 |= 384;
            z2 = z;
            i33 = i6 & 8192;
            if (i33 != 0) {
                i35 = i30 | 3072;
            } else {
                i34 = i30;
                if ((i5 & 3072) == 0) {
                    i35 = i34 | (composerImplO.h(i2) ? 2048 : 1024);
                } else {
                    i35 = i34;
                }
            }
            i36 = i6 & 16384;
            if (i36 != 0) {
                i37 = i35;
                if ((i5 & 24576) == 0) {
                    i37 |= composerImplO.h(i3) ? 16384 : 8192;
                }
                i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    i37 |= composerImplO.k(function1) ? 131072 : 65536;
                }
                if ((i5 & 1572864) != 0) {
                    if ((i6 & 65536) == 0) {
                        i17 = 1048576;
                    }
                    i37 |= i17;
                }
                if ((i7 & 306783379) != 306783378) {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier1112 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i41115 = i37 << 9;
                    BasicTextKt.b(str, modifier1112, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41115) | (458752 & i41115) | (3670016 & i41115) | (i41115 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier1112;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                } else {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier1113 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i41116 = i37 << 9;
                    BasicTextKt.b(str, modifier1113, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41116) | (458752 & i41116) | (3670016 & i41116) | (i41116 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier1113;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                }
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int iA = RecomposeScopeImplKt.a(i4 | 1);
                            int iA2 = RecomposeScopeImplKt.a(i5);
                            int i41117 = i6;
                            TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i41117);
                            return Unit.a;
                        }
                    };
                }
            }
            i37 = i35 | 24576;
            i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
            if (i38 != 0) {
                i37 |= 196608;
            } else if ((i5 & 196608) == 0) {
                i37 |= composerImplO.k(function1) ? 131072 : 65536;
            }
            if ((i5 & 1572864) != 0) {
                if ((i6 & 65536) == 0) {
                    i17 = 1048576;
                }
                i37 |= i17;
            }
            if ((i7 & 306783379) != 306783378) {
                composerImplO.n0();
                if ((i4 & 1) != 0) {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                } else {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                }
                composerImplO.U();
                composerImplO.e(79582827);
                j9 = Color.g;
                Modifier modifier1114 = modifier2;
                if (j6 != j9) {
                    jB = j6;
                } else {
                    composerImplO.e(79582860);
                    jB = textStyle2.b();
                    if (jB == j9) {
                        jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    }
                    composerImplO.T(false);
                }
                composerImplO.T(false);
                if (textAlign2 != null) {
                    i42 = textAlign2.a;
                } else {
                    i42 = Integer.MIN_VALUE;
                }
                int i41117 = i37 << 9;
                BasicTextKt.b(str, modifier1114, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41117) | (458752 & i41117) | (3670016 & i41117) | (i41117 & 29360128));
                composerImpl = composerImplO;
                modifier3 = modifier1114;
                textStyle3 = textStyle2;
                fontStyle3 = fontStyle2;
                fontFamily3 = fontFamily2;
                i43 = i40;
                i44 = i41;
                j10 = j6;
                z3 = z2;
                function3 = function2;
                fontWeight3 = fontWeight2;
                textAlign3 = textAlign2;
                textDecoration3 = textDecoration2;
                j11 = j5;
                j12 = j7;
                j13 = j8;
                i45 = i39;
            } else {
                composerImplO.n0();
                if ((i4 & 1) != 0) {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                } else {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                }
                composerImplO.U();
                composerImplO.e(79582827);
                j9 = Color.g;
                Modifier modifier1115 = modifier2;
                if (j6 != j9) {
                    jB = j6;
                } else {
                    composerImplO.e(79582860);
                    jB = textStyle2.b();
                    if (jB == j9) {
                        jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    }
                    composerImplO.T(false);
                }
                composerImplO.T(false);
                if (textAlign2 != null) {
                    i42 = textAlign2.a;
                } else {
                    i42 = Integer.MIN_VALUE;
                }
                int i41118 = i37 << 9;
                BasicTextKt.b(str, modifier1115, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41118) | (458752 & i41118) | (3670016 & i41118) | (i41118 & 29360128));
                composerImpl = composerImplO;
                modifier3 = modifier1115;
                textStyle3 = textStyle2;
                fontStyle3 = fontStyle2;
                fontFamily3 = fontFamily2;
                i43 = i40;
                i44 = i41;
                j10 = j6;
                z3 = z2;
                function3 = function2;
                fontWeight3 = fontWeight2;
                textAlign3 = textAlign2;
                textDecoration3 = textDecoration2;
                j11 = j5;
                j12 = j7;
                j13 = j8;
                i45 = i39;
            }
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        int iA = RecomposeScopeImplKt.a(i4 | 1);
                        int iA2 = RecomposeScopeImplKt.a(i5);
                        int i41119 = i6;
                        TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i41119);
                        return Unit.a;
                    }
                };
            }
        }
        i7 |= 48;
        i8 = i6 & 4;
        if (i8 != 0) {
            i7 |= 384;
        } else if ((i4 & 384) == 0) {
            if (composerImplO.i(j)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i7 |= i9;
        }
        i10 = i6 & 8;
        if (i10 != 0) {
            i7 |= 3072;
            j5 = j2;
        } else {
            j5 = j2;
            if ((i4 & 3072) == 0) {
                if (composerImplO.i(j5)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i7 |= i11;
            }
        }
        i12 = i6 & 16;
        if (i12 != 0) {
            if ((i4 & 24576) == 0) {
                fontStyle2 = fontStyle;
                if (composerImplO.I(fontStyle2)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i7 |= i13;
            }
            i14 = i6 & 32;
            if (i14 != 0) {
                i7 |= 196608;
                fontWeight2 = fontWeight;
            } else {
                fontWeight2 = fontWeight;
                if ((i4 & 196608) == 0) {
                    if (composerImplO.I(fontWeight2)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i7 |= i15;
                }
            }
            i16 = i6 & 64;
            i17 = 524288;
            if (i16 != 0) {
                i7 |= 1572864;
                fontFamily2 = fontFamily;
            } else {
                fontFamily2 = fontFamily;
                if ((i4 & 1572864) == 0) {
                    if (composerImplO.I(fontFamily2)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i7 |= i18;
                }
            }
            i19 = i6 & 128;
            if (i19 != 0) {
                i7 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerImplO.i(j3)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i7 |= i20;
            }
            i21 = i6 & 256;
            if (i21 != 0) {
                i7 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (composerImplO.I(textDecoration)) {
                    i22 = 67108864;
                } else {
                    i22 = 33554432;
                }
                i7 |= i22;
            }
            i23 = i6 & 512;
            if (i23 != 0) {
                if ((i4 & 805306368) == 0) {
                    if (composerImplO.I(textAlign)) {
                        i24 = 536870912;
                    } else {
                        i24 = 268435456;
                    }
                    i7 |= i24;
                }
                i25 = i6 & 1024;
                if (i25 != 0) {
                    i26 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if (composerImplO.i(j4)) {
                        i27 = 4;
                    } else {
                        i27 = 2;
                    }
                    i26 = i5 | i27;
                } else {
                    i26 = i5;
                }
                i28 = i6 & 2048;
                if (i28 != 0) {
                    i26 |= 48;
                } else if ((i5 & 48) != 0) {
                    if (composerImplO.h(i)) {
                        i29 = 32;
                    } else {
                        i29 = 16;
                    }
                    i26 |= i29;
                }
                i30 = i26;
                i31 = i6 & 4096;
                if (i31 != 0) {
                    if ((i5 & 384) == 0) {
                        z2 = z;
                        if (composerImplO.c(z2)) {
                            i32 = 256;
                        } else {
                            i32 = 128;
                        }
                        i30 |= i32;
                    }
                    i33 = i6 & 8192;
                    if (i33 != 0) {
                        i35 = i30 | 3072;
                    } else {
                        i34 = i30;
                        if ((i5 & 3072) == 0) {
                            i35 = i34 | (composerImplO.h(i2) ? 2048 : 1024);
                        } else {
                            i35 = i34;
                        }
                    }
                    i36 = i6 & 16384;
                    if (i36 != 0) {
                        i37 = i35;
                        if ((i5 & 24576) == 0) {
                            i37 |= composerImplO.h(i3) ? 16384 : 8192;
                        }
                        i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                        if (i38 != 0) {
                            i37 |= 196608;
                        } else if ((i5 & 196608) == 0) {
                            i37 |= composerImplO.k(function1) ? 131072 : 65536;
                        }
                        if ((i5 & 1572864) != 0) {
                            if ((i6 & 65536) == 0) {
                                i17 = 1048576;
                            }
                            i37 |= i17;
                        }
                        if ((i7 & 306783379) != 306783378) {
                            composerImplO.n0();
                            if ((i4 & 1) != 0) {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            } else {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            }
                            composerImplO.U();
                            composerImplO.e(79582827);
                            j9 = Color.g;
                            Modifier modifier1116 = modifier2;
                            if (j6 != j9) {
                                jB = j6;
                            } else {
                                composerImplO.e(79582860);
                                jB = textStyle2.b();
                                if (jB == j9) {
                                    jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                                }
                                composerImplO.T(false);
                            }
                            composerImplO.T(false);
                            if (textAlign2 != null) {
                                i42 = textAlign2.a;
                            } else {
                                i42 = Integer.MIN_VALUE;
                            }
                            int i41119 = i37 << 9;
                            BasicTextKt.b(str, modifier1116, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41119) | (458752 & i41119) | (3670016 & i41119) | (i41119 & 29360128));
                            composerImpl = composerImplO;
                            modifier3 = modifier1116;
                            textStyle3 = textStyle2;
                            fontStyle3 = fontStyle2;
                            fontFamily3 = fontFamily2;
                            i43 = i40;
                            i44 = i41;
                            j10 = j6;
                            z3 = z2;
                            function3 = function2;
                            fontWeight3 = fontWeight2;
                            textAlign3 = textAlign2;
                            textDecoration3 = textDecoration2;
                            j11 = j5;
                            j12 = j7;
                            j13 = j8;
                            i45 = i39;
                        } else {
                            composerImplO.n0();
                            if ((i4 & 1) != 0) {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            } else {
                                if (i46 != 0) {
                                    modifier2 = Modifier.Companion.f;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i8 != 0) {
                                    j6 = Color.g;
                                } else {
                                    j6 = j;
                                }
                                if (i10 != 0) {
                                    j5 = TextUnit.c;
                                }
                                if (i12 != 0) {
                                    fontStyle2 = null;
                                }
                                if (i14 != 0) {
                                    fontWeight2 = null;
                                }
                                if (i16 != 0) {
                                    fontFamily2 = null;
                                }
                                if (i19 != 0) {
                                    j7 = TextUnit.c;
                                } else {
                                    j7 = j3;
                                }
                                if (i21 != 0) {
                                    textDecoration2 = null;
                                } else {
                                    textDecoration2 = textDecoration;
                                }
                                if (i23 != 0) {
                                    textAlign2 = null;
                                } else {
                                    textAlign2 = textAlign;
                                }
                                if (i25 != 0) {
                                    j8 = TextUnit.c;
                                } else {
                                    j8 = j4;
                                }
                                if (i28 != 0) {
                                    i39 = 1;
                                } else {
                                    i39 = i;
                                }
                                if (i31 != 0) {
                                    z2 = true;
                                }
                                if (i33 != 0) {
                                    i40 = Integer.MAX_VALUE;
                                } else {
                                    i40 = i2;
                                }
                                if (i36 == 0) {
                                }
                                if (i38 == 0) {
                                }
                                if ((i6 & 65536) != 0) {
                                    textStyle2 = (TextStyle) composerImplO.w(a);
                                    i37 &= -3670017;
                                } else {
                                    textStyle2 = textStyle;
                                }
                            }
                            composerImplO.U();
                            composerImplO.e(79582827);
                            j9 = Color.g;
                            Modifier modifier1117 = modifier2;
                            if (j6 != j9) {
                                jB = j6;
                            } else {
                                composerImplO.e(79582860);
                                jB = textStyle2.b();
                                if (jB == j9) {
                                    jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                                }
                                composerImplO.T(false);
                            }
                            composerImplO.T(false);
                            if (textAlign2 != null) {
                                i42 = textAlign2.a;
                            } else {
                                i42 = Integer.MIN_VALUE;
                            }
                            int i411110 = i37 << 9;
                            BasicTextKt.b(str, modifier1117, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i411110) | (458752 & i411110) | (3670016 & i411110) | (i411110 & 29360128));
                            composerImpl = composerImplO;
                            modifier3 = modifier1117;
                            textStyle3 = textStyle2;
                            fontStyle3 = fontStyle2;
                            fontFamily3 = fontFamily2;
                            i43 = i40;
                            i44 = i41;
                            j10 = j6;
                            z3 = z2;
                            function3 = function2;
                            fontWeight3 = fontWeight2;
                            textAlign3 = textAlign2;
                            textDecoration3 = textDecoration2;
                            j11 = j5;
                            j12 = j7;
                            j13 = j8;
                            i45 = i39;
                        }
                        recomposeScopeImplV = composerImpl.V();
                        if (recomposeScopeImplV != null) {
                            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Number) obj2).intValue();
                                    int iA = RecomposeScopeImplKt.a(i4 | 1);
                                    int iA2 = RecomposeScopeImplKt.a(i5);
                                    int i411111 = i6;
                                    TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i411111);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i37 = i35 | 24576;
                    i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        i37 |= composerImplO.k(function1) ? 131072 : 65536;
                    }
                    if ((i5 & 1572864) != 0) {
                        if ((i6 & 65536) == 0) {
                            i17 = 1048576;
                        }
                        i37 |= i17;
                    }
                    if ((i7 & 306783379) != 306783378) {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier1118 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i411111 = i37 << 9;
                        BasicTextKt.b(str, modifier1118, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i411111) | (458752 & i411111) | (3670016 & i411111) | (i411111 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier1118;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    } else {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier1119 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i411112 = i37 << 9;
                        BasicTextKt.b(str, modifier1119, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i411112) | (458752 & i411112) | (3670016 & i411112) | (i411112 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier1119;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    }
                    recomposeScopeImplV = composerImpl.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                int iA = RecomposeScopeImplKt.a(i4 | 1);
                                int iA2 = RecomposeScopeImplKt.a(i5);
                                int i411113 = i6;
                                TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i411113);
                                return Unit.a;
                            }
                        };
                    }
                }
                i30 |= 384;
                z2 = z;
                i33 = i6 & 8192;
                if (i33 != 0) {
                    i35 = i30 | 3072;
                } else {
                    i34 = i30;
                    if ((i5 & 3072) == 0) {
                        i35 = i34 | (composerImplO.h(i2) ? 2048 : 1024);
                    } else {
                        i35 = i34;
                    }
                }
                i36 = i6 & 16384;
                if (i36 != 0) {
                    i37 = i35;
                    if ((i5 & 24576) == 0) {
                        i37 |= composerImplO.h(i3) ? 16384 : 8192;
                    }
                    i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        i37 |= composerImplO.k(function1) ? 131072 : 65536;
                    }
                    if ((i5 & 1572864) != 0) {
                        if ((i6 & 65536) == 0) {
                            i17 = 1048576;
                        }
                        i37 |= i17;
                    }
                    if ((i7 & 306783379) != 306783378) {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier11110 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i411113 = i37 << 9;
                        BasicTextKt.b(str, modifier11110, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i411113) | (458752 & i411113) | (3670016 & i411113) | (i411113 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier11110;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    } else {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier11111 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i411114 = i37 << 9;
                        BasicTextKt.b(str, modifier11111, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i411114) | (458752 & i411114) | (3670016 & i411114) | (i411114 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier11111;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    }
                    recomposeScopeImplV = composerImpl.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                int iA = RecomposeScopeImplKt.a(i4 | 1);
                                int iA2 = RecomposeScopeImplKt.a(i5);
                                int i411115 = i6;
                                TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i411115);
                                return Unit.a;
                            }
                        };
                    }
                }
                i37 = i35 | 24576;
                i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    i37 |= composerImplO.k(function1) ? 131072 : 65536;
                }
                if ((i5 & 1572864) != 0) {
                    if ((i6 & 65536) == 0) {
                        i17 = 1048576;
                    }
                    i37 |= i17;
                }
                if ((i7 & 306783379) != 306783378) {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier11112 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i411115 = i37 << 9;
                    BasicTextKt.b(str, modifier11112, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i411115) | (458752 & i411115) | (3670016 & i411115) | (i411115 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier11112;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                } else {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier11113 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i411116 = i37 << 9;
                    BasicTextKt.b(str, modifier11113, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i411116) | (458752 & i411116) | (3670016 & i411116) | (i411116 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier11113;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                }
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int iA = RecomposeScopeImplKt.a(i4 | 1);
                            int iA2 = RecomposeScopeImplKt.a(i5);
                            int i411117 = i6;
                            TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i411117);
                            return Unit.a;
                        }
                    };
                }
            }
            i7 |= 805306368;
            i25 = i6 & 1024;
            if (i25 != 0) {
                i26 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (composerImplO.i(j4)) {
                    i27 = 4;
                } else {
                    i27 = 2;
                }
                i26 = i5 | i27;
            } else {
                i26 = i5;
            }
            i28 = i6 & 2048;
            if (i28 != 0) {
                i26 |= 48;
            } else if ((i5 & 48) != 0) {
                if (composerImplO.h(i)) {
                    i29 = 32;
                } else {
                    i29 = 16;
                }
                i26 |= i29;
            }
            i30 = i26;
            i31 = i6 & 4096;
            if (i31 != 0) {
                if ((i5 & 384) == 0) {
                    z2 = z;
                    if (composerImplO.c(z2)) {
                        i32 = 256;
                    } else {
                        i32 = 128;
                    }
                    i30 |= i32;
                }
                i33 = i6 & 8192;
                if (i33 != 0) {
                    i35 = i30 | 3072;
                } else {
                    i34 = i30;
                    if ((i5 & 3072) == 0) {
                        i35 = i34 | (composerImplO.h(i2) ? 2048 : 1024);
                    } else {
                        i35 = i34;
                    }
                }
                i36 = i6 & 16384;
                if (i36 != 0) {
                    i37 = i35;
                    if ((i5 & 24576) == 0) {
                        i37 |= composerImplO.h(i3) ? 16384 : 8192;
                    }
                    i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        i37 |= composerImplO.k(function1) ? 131072 : 65536;
                    }
                    if ((i5 & 1572864) != 0) {
                        if ((i6 & 65536) == 0) {
                            i17 = 1048576;
                        }
                        i37 |= i17;
                    }
                    if ((i7 & 306783379) != 306783378) {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier11114 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i411117 = i37 << 9;
                        BasicTextKt.b(str, modifier11114, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i411117) | (458752 & i411117) | (3670016 & i411117) | (i411117 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier11114;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    } else {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier11115 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i411118 = i37 << 9;
                        BasicTextKt.b(str, modifier11115, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i411118) | (458752 & i411118) | (3670016 & i411118) | (i411118 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier11115;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    }
                    recomposeScopeImplV = composerImpl.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                int iA = RecomposeScopeImplKt.a(i4 | 1);
                                int iA2 = RecomposeScopeImplKt.a(i5);
                                int i411119 = i6;
                                TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i411119);
                                return Unit.a;
                            }
                        };
                    }
                }
                i37 = i35 | 24576;
                i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    i37 |= composerImplO.k(function1) ? 131072 : 65536;
                }
                if ((i5 & 1572864) != 0) {
                    if ((i6 & 65536) == 0) {
                        i17 = 1048576;
                    }
                    i37 |= i17;
                }
                if ((i7 & 306783379) != 306783378) {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier11116 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i411119 = i37 << 9;
                    BasicTextKt.b(str, modifier11116, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i411119) | (458752 & i411119) | (3670016 & i411119) | (i411119 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier11116;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                } else {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier11117 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i4111110 = i37 << 9;
                    BasicTextKt.b(str, modifier11117, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4111110) | (458752 & i4111110) | (3670016 & i4111110) | (i4111110 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier11117;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                }
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int iA = RecomposeScopeImplKt.a(i4 | 1);
                            int iA2 = RecomposeScopeImplKt.a(i5);
                            int i4111111 = i6;
                            TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i4111111);
                            return Unit.a;
                        }
                    };
                }
            }
            i30 |= 384;
            z2 = z;
            i33 = i6 & 8192;
            if (i33 != 0) {
                i35 = i30 | 3072;
            } else {
                i34 = i30;
                if ((i5 & 3072) == 0) {
                    i35 = i34 | (composerImplO.h(i2) ? 2048 : 1024);
                } else {
                    i35 = i34;
                }
            }
            i36 = i6 & 16384;
            if (i36 != 0) {
                i37 = i35;
                if ((i5 & 24576) == 0) {
                    i37 |= composerImplO.h(i3) ? 16384 : 8192;
                }
                i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    i37 |= composerImplO.k(function1) ? 131072 : 65536;
                }
                if ((i5 & 1572864) != 0) {
                    if ((i6 & 65536) == 0) {
                        i17 = 1048576;
                    }
                    i37 |= i17;
                }
                if ((i7 & 306783379) != 306783378) {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier11118 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i4111111 = i37 << 9;
                    BasicTextKt.b(str, modifier11118, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4111111) | (458752 & i4111111) | (3670016 & i4111111) | (i4111111 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier11118;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                } else {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier11119 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i4111112 = i37 << 9;
                    BasicTextKt.b(str, modifier11119, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4111112) | (458752 & i4111112) | (3670016 & i4111112) | (i4111112 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier11119;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                }
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int iA = RecomposeScopeImplKt.a(i4 | 1);
                            int iA2 = RecomposeScopeImplKt.a(i5);
                            int i4111113 = i6;
                            TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i4111113);
                            return Unit.a;
                        }
                    };
                }
            }
            i37 = i35 | 24576;
            i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
            if (i38 != 0) {
                i37 |= 196608;
            } else if ((i5 & 196608) == 0) {
                i37 |= composerImplO.k(function1) ? 131072 : 65536;
            }
            if ((i5 & 1572864) != 0) {
                if ((i6 & 65536) == 0) {
                    i17 = 1048576;
                }
                i37 |= i17;
            }
            if ((i7 & 306783379) != 306783378) {
                composerImplO.n0();
                if ((i4 & 1) != 0) {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                } else {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                }
                composerImplO.U();
                composerImplO.e(79582827);
                j9 = Color.g;
                Modifier modifier111110 = modifier2;
                if (j6 != j9) {
                    jB = j6;
                } else {
                    composerImplO.e(79582860);
                    jB = textStyle2.b();
                    if (jB == j9) {
                        jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    }
                    composerImplO.T(false);
                }
                composerImplO.T(false);
                if (textAlign2 != null) {
                    i42 = textAlign2.a;
                } else {
                    i42 = Integer.MIN_VALUE;
                }
                int i4111113 = i37 << 9;
                BasicTextKt.b(str, modifier111110, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4111113) | (458752 & i4111113) | (3670016 & i4111113) | (i4111113 & 29360128));
                composerImpl = composerImplO;
                modifier3 = modifier111110;
                textStyle3 = textStyle2;
                fontStyle3 = fontStyle2;
                fontFamily3 = fontFamily2;
                i43 = i40;
                i44 = i41;
                j10 = j6;
                z3 = z2;
                function3 = function2;
                fontWeight3 = fontWeight2;
                textAlign3 = textAlign2;
                textDecoration3 = textDecoration2;
                j11 = j5;
                j12 = j7;
                j13 = j8;
                i45 = i39;
            } else {
                composerImplO.n0();
                if ((i4 & 1) != 0) {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                } else {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                }
                composerImplO.U();
                composerImplO.e(79582827);
                j9 = Color.g;
                Modifier modifier111111 = modifier2;
                if (j6 != j9) {
                    jB = j6;
                } else {
                    composerImplO.e(79582860);
                    jB = textStyle2.b();
                    if (jB == j9) {
                        jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    }
                    composerImplO.T(false);
                }
                composerImplO.T(false);
                if (textAlign2 != null) {
                    i42 = textAlign2.a;
                } else {
                    i42 = Integer.MIN_VALUE;
                }
                int i4111114 = i37 << 9;
                BasicTextKt.b(str, modifier111111, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4111114) | (458752 & i4111114) | (3670016 & i4111114) | (i4111114 & 29360128));
                composerImpl = composerImplO;
                modifier3 = modifier111111;
                textStyle3 = textStyle2;
                fontStyle3 = fontStyle2;
                fontFamily3 = fontFamily2;
                i43 = i40;
                i44 = i41;
                j10 = j6;
                z3 = z2;
                function3 = function2;
                fontWeight3 = fontWeight2;
                textAlign3 = textAlign2;
                textDecoration3 = textDecoration2;
                j11 = j5;
                j12 = j7;
                j13 = j8;
                i45 = i39;
            }
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        int iA = RecomposeScopeImplKt.a(i4 | 1);
                        int iA2 = RecomposeScopeImplKt.a(i5);
                        int i4111115 = i6;
                        TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i4111115);
                        return Unit.a;
                    }
                };
            }
        }
        i7 |= 24576;
        fontStyle2 = fontStyle;
        i14 = i6 & 32;
        if (i14 != 0) {
            i7 |= 196608;
            fontWeight2 = fontWeight;
        } else {
            fontWeight2 = fontWeight;
            if ((i4 & 196608) == 0) {
                if (composerImplO.I(fontWeight2)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i7 |= i15;
            }
        }
        i16 = i6 & 64;
        i17 = 524288;
        if (i16 != 0) {
            i7 |= 1572864;
            fontFamily2 = fontFamily;
        } else {
            fontFamily2 = fontFamily;
            if ((i4 & 1572864) == 0) {
                if (composerImplO.I(fontFamily2)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i7 |= i18;
            }
        }
        i19 = i6 & 128;
        if (i19 != 0) {
            i7 |= 12582912;
        } else if ((i4 & 12582912) == 0) {
            if (composerImplO.i(j3)) {
                i20 = 8388608;
            } else {
                i20 = 4194304;
            }
            i7 |= i20;
        }
        i21 = i6 & 256;
        if (i21 != 0) {
            i7 |= 100663296;
        } else if ((i4 & 100663296) == 0) {
            if (composerImplO.I(textDecoration)) {
                i22 = 67108864;
            } else {
                i22 = 33554432;
            }
            i7 |= i22;
        }
        i23 = i6 & 512;
        if (i23 != 0) {
            if ((i4 & 805306368) == 0) {
                if (composerImplO.I(textAlign)) {
                    i24 = 536870912;
                } else {
                    i24 = 268435456;
                }
                i7 |= i24;
            }
            i25 = i6 & 1024;
            if (i25 != 0) {
                i26 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (composerImplO.i(j4)) {
                    i27 = 4;
                } else {
                    i27 = 2;
                }
                i26 = i5 | i27;
            } else {
                i26 = i5;
            }
            i28 = i6 & 2048;
            if (i28 != 0) {
                i26 |= 48;
            } else if ((i5 & 48) != 0) {
                if (composerImplO.h(i)) {
                    i29 = 32;
                } else {
                    i29 = 16;
                }
                i26 |= i29;
            }
            i30 = i26;
            i31 = i6 & 4096;
            if (i31 != 0) {
                if ((i5 & 384) == 0) {
                    z2 = z;
                    if (composerImplO.c(z2)) {
                        i32 = 256;
                    } else {
                        i32 = 128;
                    }
                    i30 |= i32;
                }
                i33 = i6 & 8192;
                if (i33 != 0) {
                    i35 = i30 | 3072;
                } else {
                    i34 = i30;
                    if ((i5 & 3072) == 0) {
                        i35 = i34 | (composerImplO.h(i2) ? 2048 : 1024);
                    } else {
                        i35 = i34;
                    }
                }
                i36 = i6 & 16384;
                if (i36 != 0) {
                    i37 = i35;
                    if ((i5 & 24576) == 0) {
                        i37 |= composerImplO.h(i3) ? 16384 : 8192;
                    }
                    i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        i37 |= composerImplO.k(function1) ? 131072 : 65536;
                    }
                    if ((i5 & 1572864) != 0) {
                        if ((i6 & 65536) == 0) {
                            i17 = 1048576;
                        }
                        i37 |= i17;
                    }
                    if ((i7 & 306783379) != 306783378) {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier111112 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i4111115 = i37 << 9;
                        BasicTextKt.b(str, modifier111112, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4111115) | (458752 & i4111115) | (3670016 & i4111115) | (i4111115 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier111112;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    } else {
                        composerImplO.n0();
                        if ((i4 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.Companion.f;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i8 != 0) {
                                j6 = Color.g;
                            } else {
                                j6 = j;
                            }
                            if (i10 != 0) {
                                j5 = TextUnit.c;
                            }
                            if (i12 != 0) {
                                fontStyle2 = null;
                            }
                            if (i14 != 0) {
                                fontWeight2 = null;
                            }
                            if (i16 != 0) {
                                fontFamily2 = null;
                            }
                            if (i19 != 0) {
                                j7 = TextUnit.c;
                            } else {
                                j7 = j3;
                            }
                            if (i21 != 0) {
                                textDecoration2 = null;
                            } else {
                                textDecoration2 = textDecoration;
                            }
                            if (i23 != 0) {
                                textAlign2 = null;
                            } else {
                                textAlign2 = textAlign;
                            }
                            if (i25 != 0) {
                                j8 = TextUnit.c;
                            } else {
                                j8 = j4;
                            }
                            if (i28 != 0) {
                                i39 = 1;
                            } else {
                                i39 = i;
                            }
                            if (i31 != 0) {
                                z2 = true;
                            }
                            if (i33 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i36 == 0) {
                            }
                            if (i38 == 0) {
                            }
                            if ((i6 & 65536) != 0) {
                                textStyle2 = (TextStyle) composerImplO.w(a);
                                i37 &= -3670017;
                            } else {
                                textStyle2 = textStyle;
                            }
                        }
                        composerImplO.U();
                        composerImplO.e(79582827);
                        j9 = Color.g;
                        Modifier modifier111113 = modifier2;
                        if (j6 != j9) {
                            jB = j6;
                        } else {
                            composerImplO.e(79582860);
                            jB = textStyle2.b();
                            if (jB == j9) {
                                jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            }
                            composerImplO.T(false);
                        }
                        composerImplO.T(false);
                        if (textAlign2 != null) {
                            i42 = textAlign2.a;
                        } else {
                            i42 = Integer.MIN_VALUE;
                        }
                        int i4111116 = i37 << 9;
                        BasicTextKt.b(str, modifier111113, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4111116) | (458752 & i4111116) | (3670016 & i4111116) | (i4111116 & 29360128));
                        composerImpl = composerImplO;
                        modifier3 = modifier111113;
                        textStyle3 = textStyle2;
                        fontStyle3 = fontStyle2;
                        fontFamily3 = fontFamily2;
                        i43 = i40;
                        i44 = i41;
                        j10 = j6;
                        z3 = z2;
                        function3 = function2;
                        fontWeight3 = fontWeight2;
                        textAlign3 = textAlign2;
                        textDecoration3 = textDecoration2;
                        j11 = j5;
                        j12 = j7;
                        j13 = j8;
                        i45 = i39;
                    }
                    recomposeScopeImplV = composerImpl.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                int iA = RecomposeScopeImplKt.a(i4 | 1);
                                int iA2 = RecomposeScopeImplKt.a(i5);
                                int i4111117 = i6;
                                TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i4111117);
                                return Unit.a;
                            }
                        };
                    }
                }
                i37 = i35 | 24576;
                i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    i37 |= composerImplO.k(function1) ? 131072 : 65536;
                }
                if ((i5 & 1572864) != 0) {
                    if ((i6 & 65536) == 0) {
                        i17 = 1048576;
                    }
                    i37 |= i17;
                }
                if ((i7 & 306783379) != 306783378) {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier111114 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i4111117 = i37 << 9;
                    BasicTextKt.b(str, modifier111114, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4111117) | (458752 & i4111117) | (3670016 & i4111117) | (i4111117 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier111114;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                } else {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier111115 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i4111118 = i37 << 9;
                    BasicTextKt.b(str, modifier111115, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4111118) | (458752 & i4111118) | (3670016 & i4111118) | (i4111118 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier111115;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                }
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int iA = RecomposeScopeImplKt.a(i4 | 1);
                            int iA2 = RecomposeScopeImplKt.a(i5);
                            int i4111119 = i6;
                            TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i4111119);
                            return Unit.a;
                        }
                    };
                }
            }
            i30 |= 384;
            z2 = z;
            i33 = i6 & 8192;
            if (i33 != 0) {
                i35 = i30 | 3072;
            } else {
                i34 = i30;
                if ((i5 & 3072) == 0) {
                    i35 = i34 | (composerImplO.h(i2) ? 2048 : 1024);
                } else {
                    i35 = i34;
                }
            }
            i36 = i6 & 16384;
            if (i36 != 0) {
                i37 = i35;
                if ((i5 & 24576) == 0) {
                    i37 |= composerImplO.h(i3) ? 16384 : 8192;
                }
                i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    i37 |= composerImplO.k(function1) ? 131072 : 65536;
                }
                if ((i5 & 1572864) != 0) {
                    if ((i6 & 65536) == 0) {
                        i17 = 1048576;
                    }
                    i37 |= i17;
                }
                if ((i7 & 306783379) != 306783378) {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier111116 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i4111119 = i37 << 9;
                    BasicTextKt.b(str, modifier111116, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i4111119) | (458752 & i4111119) | (3670016 & i4111119) | (i4111119 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier111116;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                } else {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier111117 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i41111110 = i37 << 9;
                    BasicTextKt.b(str, modifier111117, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41111110) | (458752 & i41111110) | (3670016 & i41111110) | (i41111110 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier111117;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                }
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int iA = RecomposeScopeImplKt.a(i4 | 1);
                            int iA2 = RecomposeScopeImplKt.a(i5);
                            int i41111111 = i6;
                            TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i41111111);
                            return Unit.a;
                        }
                    };
                }
            }
            i37 = i35 | 24576;
            i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
            if (i38 != 0) {
                i37 |= 196608;
            } else if ((i5 & 196608) == 0) {
                i37 |= composerImplO.k(function1) ? 131072 : 65536;
            }
            if ((i5 & 1572864) != 0) {
                if ((i6 & 65536) == 0) {
                    i17 = 1048576;
                }
                i37 |= i17;
            }
            if ((i7 & 306783379) != 306783378) {
                composerImplO.n0();
                if ((i4 & 1) != 0) {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                } else {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                }
                composerImplO.U();
                composerImplO.e(79582827);
                j9 = Color.g;
                Modifier modifier111118 = modifier2;
                if (j6 != j9) {
                    jB = j6;
                } else {
                    composerImplO.e(79582860);
                    jB = textStyle2.b();
                    if (jB == j9) {
                        jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    }
                    composerImplO.T(false);
                }
                composerImplO.T(false);
                if (textAlign2 != null) {
                    i42 = textAlign2.a;
                } else {
                    i42 = Integer.MIN_VALUE;
                }
                int i41111111 = i37 << 9;
                BasicTextKt.b(str, modifier111118, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41111111) | (458752 & i41111111) | (3670016 & i41111111) | (i41111111 & 29360128));
                composerImpl = composerImplO;
                modifier3 = modifier111118;
                textStyle3 = textStyle2;
                fontStyle3 = fontStyle2;
                fontFamily3 = fontFamily2;
                i43 = i40;
                i44 = i41;
                j10 = j6;
                z3 = z2;
                function3 = function2;
                fontWeight3 = fontWeight2;
                textAlign3 = textAlign2;
                textDecoration3 = textDecoration2;
                j11 = j5;
                j12 = j7;
                j13 = j8;
                i45 = i39;
            } else {
                composerImplO.n0();
                if ((i4 & 1) != 0) {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                } else {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                }
                composerImplO.U();
                composerImplO.e(79582827);
                j9 = Color.g;
                Modifier modifier111119 = modifier2;
                if (j6 != j9) {
                    jB = j6;
                } else {
                    composerImplO.e(79582860);
                    jB = textStyle2.b();
                    if (jB == j9) {
                        jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    }
                    composerImplO.T(false);
                }
                composerImplO.T(false);
                if (textAlign2 != null) {
                    i42 = textAlign2.a;
                } else {
                    i42 = Integer.MIN_VALUE;
                }
                int i41111112 = i37 << 9;
                BasicTextKt.b(str, modifier111119, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41111112) | (458752 & i41111112) | (3670016 & i41111112) | (i41111112 & 29360128));
                composerImpl = composerImplO;
                modifier3 = modifier111119;
                textStyle3 = textStyle2;
                fontStyle3 = fontStyle2;
                fontFamily3 = fontFamily2;
                i43 = i40;
                i44 = i41;
                j10 = j6;
                z3 = z2;
                function3 = function2;
                fontWeight3 = fontWeight2;
                textAlign3 = textAlign2;
                textDecoration3 = textDecoration2;
                j11 = j5;
                j12 = j7;
                j13 = j8;
                i45 = i39;
            }
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        int iA = RecomposeScopeImplKt.a(i4 | 1);
                        int iA2 = RecomposeScopeImplKt.a(i5);
                        int i41111113 = i6;
                        TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i41111113);
                        return Unit.a;
                    }
                };
            }
        }
        i7 |= 805306368;
        i25 = i6 & 1024;
        if (i25 != 0) {
            i26 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            if (composerImplO.i(j4)) {
                i27 = 4;
            } else {
                i27 = 2;
            }
            i26 = i5 | i27;
        } else {
            i26 = i5;
        }
        i28 = i6 & 2048;
        if (i28 != 0) {
            i26 |= 48;
        } else if ((i5 & 48) != 0) {
            if (composerImplO.h(i)) {
                i29 = 32;
            } else {
                i29 = 16;
            }
            i26 |= i29;
        }
        i30 = i26;
        i31 = i6 & 4096;
        if (i31 != 0) {
            if ((i5 & 384) == 0) {
                z2 = z;
                if (composerImplO.c(z2)) {
                    i32 = 256;
                } else {
                    i32 = 128;
                }
                i30 |= i32;
            }
            i33 = i6 & 8192;
            if (i33 != 0) {
                i35 = i30 | 3072;
            } else {
                i34 = i30;
                if ((i5 & 3072) == 0) {
                    i35 = i34 | (composerImplO.h(i2) ? 2048 : 1024);
                } else {
                    i35 = i34;
                }
            }
            i36 = i6 & 16384;
            if (i36 != 0) {
                i37 = i35;
                if ((i5 & 24576) == 0) {
                    i37 |= composerImplO.h(i3) ? 16384 : 8192;
                }
                i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    i37 |= composerImplO.k(function1) ? 131072 : 65536;
                }
                if ((i5 & 1572864) != 0) {
                    if ((i6 & 65536) == 0) {
                        i17 = 1048576;
                    }
                    i37 |= i17;
                }
                if ((i7 & 306783379) != 306783378) {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier1111110 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i41111113 = i37 << 9;
                    BasicTextKt.b(str, modifier1111110, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41111113) | (458752 & i41111113) | (3670016 & i41111113) | (i41111113 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier1111110;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                } else {
                    composerImplO.n0();
                    if ((i4 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.Companion.f;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i8 != 0) {
                            j6 = Color.g;
                        } else {
                            j6 = j;
                        }
                        if (i10 != 0) {
                            j5 = TextUnit.c;
                        }
                        if (i12 != 0) {
                            fontStyle2 = null;
                        }
                        if (i14 != 0) {
                            fontWeight2 = null;
                        }
                        if (i16 != 0) {
                            fontFamily2 = null;
                        }
                        if (i19 != 0) {
                            j7 = TextUnit.c;
                        } else {
                            j7 = j3;
                        }
                        if (i21 != 0) {
                            textDecoration2 = null;
                        } else {
                            textDecoration2 = textDecoration;
                        }
                        if (i23 != 0) {
                            textAlign2 = null;
                        } else {
                            textAlign2 = textAlign;
                        }
                        if (i25 != 0) {
                            j8 = TextUnit.c;
                        } else {
                            j8 = j4;
                        }
                        if (i28 != 0) {
                            i39 = 1;
                        } else {
                            i39 = i;
                        }
                        if (i31 != 0) {
                            z2 = true;
                        }
                        if (i33 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i36 == 0) {
                        }
                        if (i38 == 0) {
                        }
                        if ((i6 & 65536) != 0) {
                            textStyle2 = (TextStyle) composerImplO.w(a);
                            i37 &= -3670017;
                        } else {
                            textStyle2 = textStyle;
                        }
                    }
                    composerImplO.U();
                    composerImplO.e(79582827);
                    j9 = Color.g;
                    Modifier modifier1111111 = modifier2;
                    if (j6 != j9) {
                        jB = j6;
                    } else {
                        composerImplO.e(79582860);
                        jB = textStyle2.b();
                        if (jB == j9) {
                            jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        }
                        composerImplO.T(false);
                    }
                    composerImplO.T(false);
                    if (textAlign2 != null) {
                        i42 = textAlign2.a;
                    } else {
                        i42 = Integer.MIN_VALUE;
                    }
                    int i41111114 = i37 << 9;
                    BasicTextKt.b(str, modifier1111111, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41111114) | (458752 & i41111114) | (3670016 & i41111114) | (i41111114 & 29360128));
                    composerImpl = composerImplO;
                    modifier3 = modifier1111111;
                    textStyle3 = textStyle2;
                    fontStyle3 = fontStyle2;
                    fontFamily3 = fontFamily2;
                    i43 = i40;
                    i44 = i41;
                    j10 = j6;
                    z3 = z2;
                    function3 = function2;
                    fontWeight3 = fontWeight2;
                    textAlign3 = textAlign2;
                    textDecoration3 = textDecoration2;
                    j11 = j5;
                    j12 = j7;
                    j13 = j8;
                    i45 = i39;
                }
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int iA = RecomposeScopeImplKt.a(i4 | 1);
                            int iA2 = RecomposeScopeImplKt.a(i5);
                            int i41111115 = i6;
                            TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i41111115);
                            return Unit.a;
                        }
                    };
                }
            }
            i37 = i35 | 24576;
            i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
            if (i38 != 0) {
                i37 |= 196608;
            } else if ((i5 & 196608) == 0) {
                i37 |= composerImplO.k(function1) ? 131072 : 65536;
            }
            if ((i5 & 1572864) != 0) {
                if ((i6 & 65536) == 0) {
                    i17 = 1048576;
                }
                i37 |= i17;
            }
            if ((i7 & 306783379) != 306783378) {
                composerImplO.n0();
                if ((i4 & 1) != 0) {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                } else {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                }
                composerImplO.U();
                composerImplO.e(79582827);
                j9 = Color.g;
                Modifier modifier1111112 = modifier2;
                if (j6 != j9) {
                    jB = j6;
                } else {
                    composerImplO.e(79582860);
                    jB = textStyle2.b();
                    if (jB == j9) {
                        jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    }
                    composerImplO.T(false);
                }
                composerImplO.T(false);
                if (textAlign2 != null) {
                    i42 = textAlign2.a;
                } else {
                    i42 = Integer.MIN_VALUE;
                }
                int i41111115 = i37 << 9;
                BasicTextKt.b(str, modifier1111112, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41111115) | (458752 & i41111115) | (3670016 & i41111115) | (i41111115 & 29360128));
                composerImpl = composerImplO;
                modifier3 = modifier1111112;
                textStyle3 = textStyle2;
                fontStyle3 = fontStyle2;
                fontFamily3 = fontFamily2;
                i43 = i40;
                i44 = i41;
                j10 = j6;
                z3 = z2;
                function3 = function2;
                fontWeight3 = fontWeight2;
                textAlign3 = textAlign2;
                textDecoration3 = textDecoration2;
                j11 = j5;
                j12 = j7;
                j13 = j8;
                i45 = i39;
            } else {
                composerImplO.n0();
                if ((i4 & 1) != 0) {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                } else {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                }
                composerImplO.U();
                composerImplO.e(79582827);
                j9 = Color.g;
                Modifier modifier1111113 = modifier2;
                if (j6 != j9) {
                    jB = j6;
                } else {
                    composerImplO.e(79582860);
                    jB = textStyle2.b();
                    if (jB == j9) {
                        jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    }
                    composerImplO.T(false);
                }
                composerImplO.T(false);
                if (textAlign2 != null) {
                    i42 = textAlign2.a;
                } else {
                    i42 = Integer.MIN_VALUE;
                }
                int i41111116 = i37 << 9;
                BasicTextKt.b(str, modifier1111113, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41111116) | (458752 & i41111116) | (3670016 & i41111116) | (i41111116 & 29360128));
                composerImpl = composerImplO;
                modifier3 = modifier1111113;
                textStyle3 = textStyle2;
                fontStyle3 = fontStyle2;
                fontFamily3 = fontFamily2;
                i43 = i40;
                i44 = i41;
                j10 = j6;
                z3 = z2;
                function3 = function2;
                fontWeight3 = fontWeight2;
                textAlign3 = textAlign2;
                textDecoration3 = textDecoration2;
                j11 = j5;
                j12 = j7;
                j13 = j8;
                i45 = i39;
            }
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        int iA = RecomposeScopeImplKt.a(i4 | 1);
                        int iA2 = RecomposeScopeImplKt.a(i5);
                        int i41111117 = i6;
                        TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i41111117);
                        return Unit.a;
                    }
                };
            }
        }
        i30 |= 384;
        z2 = z;
        i33 = i6 & 8192;
        if (i33 != 0) {
            i35 = i30 | 3072;
        } else {
            i34 = i30;
            if ((i5 & 3072) == 0) {
                i35 = i34 | (composerImplO.h(i2) ? 2048 : 1024);
            } else {
                i35 = i34;
            }
        }
        i36 = i6 & 16384;
        if (i36 != 0) {
            i37 = i35;
            if ((i5 & 24576) == 0) {
                i37 |= composerImplO.h(i3) ? 16384 : 8192;
            }
            i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
            if (i38 != 0) {
                i37 |= 196608;
            } else if ((i5 & 196608) == 0) {
                i37 |= composerImplO.k(function1) ? 131072 : 65536;
            }
            if ((i5 & 1572864) != 0) {
                if ((i6 & 65536) == 0) {
                    i17 = 1048576;
                }
                i37 |= i17;
            }
            if ((i7 & 306783379) != 306783378) {
                composerImplO.n0();
                if ((i4 & 1) != 0) {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                } else {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                }
                composerImplO.U();
                composerImplO.e(79582827);
                j9 = Color.g;
                Modifier modifier1111114 = modifier2;
                if (j6 != j9) {
                    jB = j6;
                } else {
                    composerImplO.e(79582860);
                    jB = textStyle2.b();
                    if (jB == j9) {
                        jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    }
                    composerImplO.T(false);
                }
                composerImplO.T(false);
                if (textAlign2 != null) {
                    i42 = textAlign2.a;
                } else {
                    i42 = Integer.MIN_VALUE;
                }
                int i41111117 = i37 << 9;
                BasicTextKt.b(str, modifier1111114, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41111117) | (458752 & i41111117) | (3670016 & i41111117) | (i41111117 & 29360128));
                composerImpl = composerImplO;
                modifier3 = modifier1111114;
                textStyle3 = textStyle2;
                fontStyle3 = fontStyle2;
                fontFamily3 = fontFamily2;
                i43 = i40;
                i44 = i41;
                j10 = j6;
                z3 = z2;
                function3 = function2;
                fontWeight3 = fontWeight2;
                textAlign3 = textAlign2;
                textDecoration3 = textDecoration2;
                j11 = j5;
                j12 = j7;
                j13 = j8;
                i45 = i39;
            } else {
                composerImplO.n0();
                if ((i4 & 1) != 0) {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                } else {
                    if (i46 != 0) {
                        modifier2 = Modifier.Companion.f;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i8 != 0) {
                        j6 = Color.g;
                    } else {
                        j6 = j;
                    }
                    if (i10 != 0) {
                        j5 = TextUnit.c;
                    }
                    if (i12 != 0) {
                        fontStyle2 = null;
                    }
                    if (i14 != 0) {
                        fontWeight2 = null;
                    }
                    if (i16 != 0) {
                        fontFamily2 = null;
                    }
                    if (i19 != 0) {
                        j7 = TextUnit.c;
                    } else {
                        j7 = j3;
                    }
                    if (i21 != 0) {
                        textDecoration2 = null;
                    } else {
                        textDecoration2 = textDecoration;
                    }
                    if (i23 != 0) {
                        textAlign2 = null;
                    } else {
                        textAlign2 = textAlign;
                    }
                    if (i25 != 0) {
                        j8 = TextUnit.c;
                    } else {
                        j8 = j4;
                    }
                    if (i28 != 0) {
                        i39 = 1;
                    } else {
                        i39 = i;
                    }
                    if (i31 != 0) {
                        z2 = true;
                    }
                    if (i33 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i36 == 0) {
                    }
                    if (i38 == 0) {
                    }
                    if ((i6 & 65536) != 0) {
                        textStyle2 = (TextStyle) composerImplO.w(a);
                        i37 &= -3670017;
                    } else {
                        textStyle2 = textStyle;
                    }
                }
                composerImplO.U();
                composerImplO.e(79582827);
                j9 = Color.g;
                Modifier modifier1111115 = modifier2;
                if (j6 != j9) {
                    jB = j6;
                } else {
                    composerImplO.e(79582860);
                    jB = textStyle2.b();
                    if (jB == j9) {
                        jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    }
                    composerImplO.T(false);
                }
                composerImplO.T(false);
                if (textAlign2 != null) {
                    i42 = textAlign2.a;
                } else {
                    i42 = Integer.MIN_VALUE;
                }
                int i41111118 = i37 << 9;
                BasicTextKt.b(str, modifier1111115, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41111118) | (458752 & i41111118) | (3670016 & i41111118) | (i41111118 & 29360128));
                composerImpl = composerImplO;
                modifier3 = modifier1111115;
                textStyle3 = textStyle2;
                fontStyle3 = fontStyle2;
                fontFamily3 = fontFamily2;
                i43 = i40;
                i44 = i41;
                j10 = j6;
                z3 = z2;
                function3 = function2;
                fontWeight3 = fontWeight2;
                textAlign3 = textAlign2;
                textDecoration3 = textDecoration2;
                j11 = j5;
                j12 = j7;
                j13 = j8;
                i45 = i39;
            }
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        int iA = RecomposeScopeImplKt.a(i4 | 1);
                        int iA2 = RecomposeScopeImplKt.a(i5);
                        int i41111119 = i6;
                        TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i41111119);
                        return Unit.a;
                    }
                };
            }
        }
        i37 = i35 | 24576;
        i38 = i6 & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
        if (i38 != 0) {
            i37 |= 196608;
        } else if ((i5 & 196608) == 0) {
            i37 |= composerImplO.k(function1) ? 131072 : 65536;
        }
        if ((i5 & 1572864) != 0) {
            if ((i6 & 65536) == 0) {
                i17 = 1048576;
            }
            i37 |= i17;
        }
        if ((i7 & 306783379) != 306783378) {
            composerImplO.n0();
            if ((i4 & 1) != 0) {
                if (i46 != 0) {
                    modifier2 = Modifier.Companion.f;
                } else {
                    modifier2 = modifier;
                }
                if (i8 != 0) {
                    j6 = Color.g;
                } else {
                    j6 = j;
                }
                if (i10 != 0) {
                    j5 = TextUnit.c;
                }
                if (i12 != 0) {
                    fontStyle2 = null;
                }
                if (i14 != 0) {
                    fontWeight2 = null;
                }
                if (i16 != 0) {
                    fontFamily2 = null;
                }
                if (i19 != 0) {
                    j7 = TextUnit.c;
                } else {
                    j7 = j3;
                }
                if (i21 != 0) {
                    textDecoration2 = null;
                } else {
                    textDecoration2 = textDecoration;
                }
                if (i23 != 0) {
                    textAlign2 = null;
                } else {
                    textAlign2 = textAlign;
                }
                if (i25 != 0) {
                    j8 = TextUnit.c;
                } else {
                    j8 = j4;
                }
                if (i28 != 0) {
                    i39 = 1;
                } else {
                    i39 = i;
                }
                if (i31 != 0) {
                    z2 = true;
                }
                if (i33 != 0) {
                    i40 = Integer.MAX_VALUE;
                } else {
                    i40 = i2;
                }
                if (i36 == 0) {
                }
                if (i38 == 0) {
                }
                if ((i6 & 65536) != 0) {
                    textStyle2 = (TextStyle) composerImplO.w(a);
                    i37 &= -3670017;
                } else {
                    textStyle2 = textStyle;
                }
            } else {
                if (i46 != 0) {
                    modifier2 = Modifier.Companion.f;
                } else {
                    modifier2 = modifier;
                }
                if (i8 != 0) {
                    j6 = Color.g;
                } else {
                    j6 = j;
                }
                if (i10 != 0) {
                    j5 = TextUnit.c;
                }
                if (i12 != 0) {
                    fontStyle2 = null;
                }
                if (i14 != 0) {
                    fontWeight2 = null;
                }
                if (i16 != 0) {
                    fontFamily2 = null;
                }
                if (i19 != 0) {
                    j7 = TextUnit.c;
                } else {
                    j7 = j3;
                }
                if (i21 != 0) {
                    textDecoration2 = null;
                } else {
                    textDecoration2 = textDecoration;
                }
                if (i23 != 0) {
                    textAlign2 = null;
                } else {
                    textAlign2 = textAlign;
                }
                if (i25 != 0) {
                    j8 = TextUnit.c;
                } else {
                    j8 = j4;
                }
                if (i28 != 0) {
                    i39 = 1;
                } else {
                    i39 = i;
                }
                if (i31 != 0) {
                    z2 = true;
                }
                if (i33 != 0) {
                    i40 = Integer.MAX_VALUE;
                } else {
                    i40 = i2;
                }
                if (i36 == 0) {
                }
                if (i38 == 0) {
                }
                if ((i6 & 65536) != 0) {
                    textStyle2 = (TextStyle) composerImplO.w(a);
                    i37 &= -3670017;
                } else {
                    textStyle2 = textStyle;
                }
            }
            composerImplO.U();
            composerImplO.e(79582827);
            j9 = Color.g;
            Modifier modifier1111116 = modifier2;
            if (j6 != j9) {
                jB = j6;
            } else {
                composerImplO.e(79582860);
                jB = textStyle2.b();
                if (jB == j9) {
                    jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                }
                composerImplO.T(false);
            }
            composerImplO.T(false);
            if (textAlign2 != null) {
                i42 = textAlign2.a;
            } else {
                i42 = Integer.MIN_VALUE;
            }
            int i41111119 = i37 << 9;
            BasicTextKt.b(str, modifier1111116, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i41111119) | (458752 & i41111119) | (3670016 & i41111119) | (i41111119 & 29360128));
            composerImpl = composerImplO;
            modifier3 = modifier1111116;
            textStyle3 = textStyle2;
            fontStyle3 = fontStyle2;
            fontFamily3 = fontFamily2;
            i43 = i40;
            i44 = i41;
            j10 = j6;
            z3 = z2;
            function3 = function2;
            fontWeight3 = fontWeight2;
            textAlign3 = textAlign2;
            textDecoration3 = textDecoration2;
            j11 = j5;
            j12 = j7;
            j13 = j8;
            i45 = i39;
        } else {
            composerImplO.n0();
            if ((i4 & 1) != 0) {
                if (i46 != 0) {
                    modifier2 = Modifier.Companion.f;
                } else {
                    modifier2 = modifier;
                }
                if (i8 != 0) {
                    j6 = Color.g;
                } else {
                    j6 = j;
                }
                if (i10 != 0) {
                    j5 = TextUnit.c;
                }
                if (i12 != 0) {
                    fontStyle2 = null;
                }
                if (i14 != 0) {
                    fontWeight2 = null;
                }
                if (i16 != 0) {
                    fontFamily2 = null;
                }
                if (i19 != 0) {
                    j7 = TextUnit.c;
                } else {
                    j7 = j3;
                }
                if (i21 != 0) {
                    textDecoration2 = null;
                } else {
                    textDecoration2 = textDecoration;
                }
                if (i23 != 0) {
                    textAlign2 = null;
                } else {
                    textAlign2 = textAlign;
                }
                if (i25 != 0) {
                    j8 = TextUnit.c;
                } else {
                    j8 = j4;
                }
                if (i28 != 0) {
                    i39 = 1;
                } else {
                    i39 = i;
                }
                if (i31 != 0) {
                    z2 = true;
                }
                if (i33 != 0) {
                    i40 = Integer.MAX_VALUE;
                } else {
                    i40 = i2;
                }
                if (i36 == 0) {
                }
                if (i38 == 0) {
                }
                if ((i6 & 65536) != 0) {
                    textStyle2 = (TextStyle) composerImplO.w(a);
                    i37 &= -3670017;
                } else {
                    textStyle2 = textStyle;
                }
            } else {
                if (i46 != 0) {
                    modifier2 = Modifier.Companion.f;
                } else {
                    modifier2 = modifier;
                }
                if (i8 != 0) {
                    j6 = Color.g;
                } else {
                    j6 = j;
                }
                if (i10 != 0) {
                    j5 = TextUnit.c;
                }
                if (i12 != 0) {
                    fontStyle2 = null;
                }
                if (i14 != 0) {
                    fontWeight2 = null;
                }
                if (i16 != 0) {
                    fontFamily2 = null;
                }
                if (i19 != 0) {
                    j7 = TextUnit.c;
                } else {
                    j7 = j3;
                }
                if (i21 != 0) {
                    textDecoration2 = null;
                } else {
                    textDecoration2 = textDecoration;
                }
                if (i23 != 0) {
                    textAlign2 = null;
                } else {
                    textAlign2 = textAlign;
                }
                if (i25 != 0) {
                    j8 = TextUnit.c;
                } else {
                    j8 = j4;
                }
                if (i28 != 0) {
                    i39 = 1;
                } else {
                    i39 = i;
                }
                if (i31 != 0) {
                    z2 = true;
                }
                if (i33 != 0) {
                    i40 = Integer.MAX_VALUE;
                } else {
                    i40 = i2;
                }
                if (i36 == 0) {
                }
                if (i38 == 0) {
                }
                if ((i6 & 65536) != 0) {
                    textStyle2 = (TextStyle) composerImplO.w(a);
                    i37 &= -3670017;
                } else {
                    textStyle2 = textStyle;
                }
            }
            composerImplO.U();
            composerImplO.e(79582827);
            j9 = Color.g;
            Modifier modifier1111117 = modifier2;
            if (j6 != j9) {
                jB = j6;
            } else {
                composerImplO.e(79582860);
                jB = textStyle2.b();
                if (jB == j9) {
                    jB = ((Color) composerImplO.w(ContentColorKt.a)).a;
                }
                composerImplO.T(false);
            }
            composerImplO.T(false);
            if (textAlign2 != null) {
                i42 = textAlign2.a;
            } else {
                i42 = Integer.MIN_VALUE;
            }
            int i411111110 = i37 << 9;
            BasicTextKt.b(str, modifier1111117, TextStyle.e(textStyle2, jB, j5, fontWeight2, fontStyle2, fontFamily2, j7, textDecoration2, i42, j8, 16609104), function2, i39, z2, i40, i41, composerImplO, (i7 & 126) | ((i37 >> 6) & 7168) | (57344 & i411111110) | (458752 & i411111110) | (3670016 & i411111110) | (i411111110 & 29360128));
            composerImpl = composerImplO;
            modifier3 = modifier1111117;
            textStyle3 = textStyle2;
            fontStyle3 = fontStyle2;
            fontFamily3 = fontFamily2;
            i43 = i40;
            i44 = i41;
            j10 = j6;
            z3 = z2;
            function3 = function2;
            fontWeight3 = fontWeight2;
            textAlign3 = textAlign2;
            textDecoration3 = textDecoration2;
            j11 = j5;
            j12 = j7;
            j13 = j8;
            i45 = i39;
        }
        recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextKt$Text$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i4 | 1);
                    int iA2 = RecomposeScopeImplKt.a(i5);
                    int i411111111 = i6;
                    TextKt.b(str, modifier3, j10, j11, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j13, i45, z3, i43, i44, function3, textStyle3, (Composer) obj, iA, iA2, i411111111);
                    return Unit.a;
                }
            };
        }
    }
}

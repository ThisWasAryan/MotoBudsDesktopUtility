package androidx.compose.material3;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DividerKt {
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:47:0x0086  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00da  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public static final void a(Modifier modifier, float f, long j, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        float f2;
        final long j2;
        int i4;
        int i5;
        Modifier modifier3;
        final float f3;
        boolean z;
        boolean z2;
        Object objF;
        final Modifier modifier4;
        final float f4;
        final long j3;
        RecomposeScopeImpl recomposeScopeImplV;
        ComposerImpl composerImplO = composer.o(75144485);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            i3 = i | (composerImplO.I(modifier2) ? 4 : 2);
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                f2 = f;
                i3 |= composerImplO.g(f2) ? 32 : 16;
            }
            j2 = j;
            if ((i2 & 4) == 0 || !composerImplO.i(j2)) {
                i4 = 128;
            } else {
                i4 = 256;
            }
            i5 = i3 | i4;
            if ((i5 & 147) == 146 || !composerImplO.r()) {
                composerImplO.n0();
                if ((i & 1) != 0 || composerImplO.Z()) {
                    if (i6 != 0) {
                        modifier3 = Modifier.Companion.f;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f2;
                    }
                    if ((i2 & 4) != 0) {
                        composerImplO.e(77461041);
                        long jD = ColorSchemeKt.d(ColorSchemeKeyTokens.l, composerImplO);
                        composerImplO.G();
                        i5 &= -897;
                        j2 = jD;
                    }
                } else {
                    composerImplO.v();
                    if ((i2 & 4) != 0) {
                        i5 &= -897;
                    }
                    modifier3 = modifier2;
                    f3 = f2;
                }
                composerImplO.U();
                Modifier modifierC = SizeKt.c(modifier3.K(SizeKt.a), f3);
                composerImplO.e(941664184);
                boolean z3 = true;
                if ((i5 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                if ((((i5 & 896) ^ 384) > 256 || !composerImplO.i(j2)) && (i5 & 384) != 256) {
                }
                z2 = z | z3;
                objF = composerImplO.f();
                if (z2 || objF == Composer.Companion.a) {
                    objF = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.DividerKt$HorizontalDivider$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj) {
                            DrawScope drawScope = (DrawScope) obj;
                            float f5 = f3;
                            float fG0 = drawScope.G0(f5);
                            drawScope.t1(j2, OffsetKt.a(0.0f, drawScope.G0(f5) / 2.0f), OffsetKt.a(Size.d(drawScope.t()), drawScope.G0(f5) / 2.0f), fG0, (496 & 16) != 0 ? 0 : 0, 3);
                            return Unit.a;
                        }
                    };
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                CanvasKt.a(modifierC, (Function1) objF, composerImplO, 0);
                modifier4 = modifier3;
                f4 = f3;
            } else {
                composerImplO.v();
                modifier4 = modifier2;
                f4 = f2;
            }
            j3 = j2;
            recomposeScopeImplV = composerImplO.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DividerKt$HorizontalDivider$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        DividerKt.a(modifier4, f4, j3, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 48;
        f2 = f;
        j2 = j;
        if ((i2 & 4) == 0) {
            i4 = 128;
        } else {
            i4 = 128;
        }
        i5 = i3 | i4;
        if ((i5 & 147) == 146) {
            composerImplO.n0();
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.Companion.f;
                } else {
                    modifier3 = modifier2;
                }
                if (i7 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if ((i2 & 4) != 0) {
                    composerImplO.e(77461041);
                    long jD2 = ColorSchemeKt.d(ColorSchemeKeyTokens.l, composerImplO);
                    composerImplO.G();
                    i5 &= -897;
                    j2 = jD2;
                }
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.Companion.f;
                } else {
                    modifier3 = modifier2;
                }
                if (i7 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if ((i2 & 4) != 0) {
                    composerImplO.e(77461041);
                    long jD3 = ColorSchemeKt.d(ColorSchemeKeyTokens.l, composerImplO);
                    composerImplO.G();
                    i5 &= -897;
                    j2 = jD3;
                }
            }
            composerImplO.U();
            Modifier modifierC2 = SizeKt.c(modifier3.K(SizeKt.a), f3);
            composerImplO.e(941664184);
            boolean z4 = true;
            if ((i5 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            z4 = ((i5 & 896) ^ 384) > 256 ? false : false;
            z2 = z | z4;
            objF = composerImplO.f();
            if (z2) {
                objF = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.DividerKt$HorizontalDivider$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        DrawScope drawScope = (DrawScope) obj;
                        float f5 = f3;
                        float fG0 = drawScope.G0(f5);
                        drawScope.t1(j2, OffsetKt.a(0.0f, drawScope.G0(f5) / 2.0f), OffsetKt.a(Size.d(drawScope.t()), drawScope.G0(f5) / 2.0f), fG0, (496 & 16) != 0 ? 0 : 0, 3);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            } else {
                objF = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.DividerKt$HorizontalDivider$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        DrawScope drawScope = (DrawScope) obj;
                        float f5 = f3;
                        float fG0 = drawScope.G0(f5);
                        drawScope.t1(j2, OffsetKt.a(0.0f, drawScope.G0(f5) / 2.0f), OffsetKt.a(Size.d(drawScope.t()), drawScope.G0(f5) / 2.0f), fG0, (496 & 16) != 0 ? 0 : 0, 3);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            CanvasKt.a(modifierC2, (Function1) objF, composerImplO, 0);
            modifier4 = modifier3;
            f4 = f3;
        } else {
            composerImplO.n0();
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.Companion.f;
                } else {
                    modifier3 = modifier2;
                }
                if (i7 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if ((i2 & 4) != 0) {
                    composerImplO.e(77461041);
                    long jD4 = ColorSchemeKt.d(ColorSchemeKeyTokens.l, composerImplO);
                    composerImplO.G();
                    i5 &= -897;
                    j2 = jD4;
                }
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.Companion.f;
                } else {
                    modifier3 = modifier2;
                }
                if (i7 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                if ((i2 & 4) != 0) {
                    composerImplO.e(77461041);
                    long jD5 = ColorSchemeKt.d(ColorSchemeKeyTokens.l, composerImplO);
                    composerImplO.G();
                    i5 &= -897;
                    j2 = jD5;
                }
            }
            composerImplO.U();
            Modifier modifierC3 = SizeKt.c(modifier3.K(SizeKt.a), f3);
            composerImplO.e(941664184);
            boolean z5 = true;
            if ((i5 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            if (((i5 & 896) ^ 384) > 256) {
            }
            z2 = z | z5;
            objF = composerImplO.f();
            if (z2) {
                objF = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.DividerKt$HorizontalDivider$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        DrawScope drawScope = (DrawScope) obj;
                        float f5 = f3;
                        float fG0 = drawScope.G0(f5);
                        drawScope.t1(j2, OffsetKt.a(0.0f, drawScope.G0(f5) / 2.0f), OffsetKt.a(Size.d(drawScope.t()), drawScope.G0(f5) / 2.0f), fG0, (496 & 16) != 0 ? 0 : 0, 3);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            } else {
                objF = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.DividerKt$HorizontalDivider$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        DrawScope drawScope = (DrawScope) obj;
                        float f5 = f3;
                        float fG0 = drawScope.G0(f5);
                        drawScope.t1(j2, OffsetKt.a(0.0f, drawScope.G0(f5) / 2.0f), OffsetKt.a(Size.d(drawScope.t()), drawScope.G0(f5) / 2.0f), fG0, (496 & 16) != 0 ? 0 : 0, 3);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            CanvasKt.a(modifierC3, (Function1) objF, composerImplO, 0);
            modifier4 = modifier3;
            f4 = f3;
        }
        j3 = j2;
        recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DividerKt$HorizontalDivider$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    DividerKt.a(modifier4, f4, j3, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }
}

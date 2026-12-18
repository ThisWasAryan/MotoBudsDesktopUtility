package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import defpackage.e3;
import defpackage.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ButtonKt {
    /* JADX WARN: Code duplicated, block: B:100:0x0133  */
    /* JADX WARN: Code duplicated, block: B:107:0x014d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x014f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0155  */
    /* JADX WARN: Code duplicated, block: B:112:0x016a  */
    /* JADX WARN: Code duplicated, block: B:114:0x016e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0171  */
    /* JADX WARN: Code duplicated, block: B:118:0x0175  */
    /* JADX WARN: Code duplicated, block: B:120:0x0181  */
    /* JADX WARN: Code duplicated, block: B:123:0x0194  */
    /* JADX WARN: Code duplicated, block: B:126:0x019c  */
    /* JADX WARN: Code duplicated, block: B:127:0x019f  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:135:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:142:0x0205  */
    /* JADX WARN: Code duplicated, block: B:148:0x0213 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x0215  */
    /* JADX WARN: Code duplicated, block: B:152:0x022f  */
    /* JADX WARN: Code duplicated, block: B:153:0x0231  */
    /* JADX WARN: Code duplicated, block: B:155:0x0235  */
    /* JADX WARN: Code duplicated, block: B:156:0x0238  */
    /* JADX WARN: Code duplicated, block: B:158:0x023c  */
    /* JADX WARN: Code duplicated, block: B:159:0x023f  */
    /* JADX WARN: Code duplicated, block: B:161:0x0243  */
    /* JADX WARN: Code duplicated, block: B:162:0x0246  */
    /* JADX WARN: Code duplicated, block: B:165:0x0254  */
    /* JADX WARN: Code duplicated, block: B:166:0x026b  */
    /* JADX WARN: Code duplicated, block: B:169:0x0290  */
    /* JADX WARN: Code duplicated, block: B:171:0x0296  */
    /* JADX WARN: Code duplicated, block: B:177:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:179:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:185:0x02c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:188:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:192:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:193:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:195:0x0301 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:196:0x0303  */
    /* JADX WARN: Code duplicated, block: B:197:0x0306  */
    /* JADX WARN: Code duplicated, block: B:199:0x030a  */
    /* JADX WARN: Code duplicated, block: B:203:0x0355  */
    /* JADX WARN: Code duplicated, block: B:205:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:90:0x0100  */
    /* JADX WARN: Code duplicated, block: B:94:0x0110  */
    /* JADX WARN: Code duplicated, block: B:98:0x0123  */
    public static final void a(final Function0 function0, final Modifier modifier, boolean z, final Shape shape, final ButtonColors buttonColors, ButtonElevation buttonElevation, BorderStroke borderStroke, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, final Function3 function3, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        ButtonElevation buttonElevation2;
        int i4;
        final BorderStroke borderStroke2;
        int i5;
        int i6;
        final PaddingValues paddingValues2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        Composer$Companion$Empty$1 composer$Companion$Empty$1;
        boolean z3;
        ButtonElevation buttonElevation3;
        MutableInteractionSource mutableInteractionSource2;
        BorderStroke borderStroke3;
        boolean z4;
        int i12;
        Object objF;
        long j;
        final long j2;
        int i13;
        Object objF2;
        SnapshotStateList snapshotStateList;
        boolean z5;
        Object objF3;
        Interaction interaction;
        float f;
        Object objF4;
        Animatable animatable;
        boolean zK;
        Object objF5;
        boolean z6;
        boolean z7;
        AnimationState animationState;
        float f2;
        float f3;
        ComposerImpl composerImpl;
        final PaddingValues paddingValues3;
        final MutableInteractionSource mutableInteractionSource3;
        final boolean z8;
        final ButtonElevation buttonElevation4;
        float f4;
        RecomposeScopeImpl recomposeScopeImplV;
        int i14;
        int i15;
        int i16;
        ComposerImpl composerImplO = composer.o(650121315);
        if ((i & 6) == 0) {
            i3 = (composerImplO.k(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImplO.I(modifier) ? 32 : 16;
        }
        int i17 = i2 & 4;
        if (i17 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i3 |= composerImplO.c(z2) ? 256 : 128;
            }
            if ((i & 3072) != 0) {
                if (composerImplO.I(shape)) {
                    i16 = 2048;
                } else {
                    i16 = 1024;
                }
                i3 |= i16;
            }
            if ((i & 24576) == 0) {
                if (composerImplO.I(buttonColors)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i3 |= i15;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    buttonElevation2 = buttonElevation;
                    int i18 = composerImplO.I(buttonElevation2) ? 131072 : 65536;
                    i3 |= i18;
                } else {
                    buttonElevation2 = buttonElevation;
                }
                i3 |= i18;
            } else {
                buttonElevation2 = buttonElevation;
            }
            i4 = i2 & 64;
            if (i4 != 0) {
                i3 |= 1572864;
                borderStroke2 = borderStroke;
            } else {
                borderStroke2 = borderStroke;
                if ((i & 1572864) == 0) {
                    if (composerImplO.I(borderStroke2)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                    i3 |= i5;
                }
            }
            i6 = i2 & 128;
            if (i6 != 0) {
                i3 |= 12582912;
                paddingValues2 = paddingValues;
            } else {
                paddingValues2 = paddingValues;
                if ((i & 12582912) == 0) {
                    if (composerImplO.I(paddingValues2)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i3 |= i7;
                }
            }
            i8 = i3;
            i9 = i2 & 256;
            if (i9 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerImplO.I(mutableInteractionSource)) {
                        i10 = 67108864;
                    } else {
                        i10 = 33554432;
                    }
                    i8 |= i10;
                }
                if ((i & 805306368) == 0) {
                    if (composerImplO.k(function3)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i8 |= i14;
                }
                if ((i8 & 306783379) == 306783378 || !composerImplO.r()) {
                    composerImplO.n0();
                    i11 = i & 1;
                    composer$Companion$Empty$1 = Composer.Companion.a;
                    z3 = true;
                    if (i11 != 0 || composerImplO.Z()) {
                        if (i17 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 32) != 0) {
                            composerImplO.e(1827791191);
                            buttonElevation3 = new ButtonElevation(0.0f, 0.0f, 0.0f, 1.0f);
                            composerImplO.T(false);
                            i8 &= -458753;
                        } else {
                            buttonElevation3 = buttonElevation2;
                        }
                        if (i4 != 0) {
                            borderStroke2 = null;
                        }
                        if (i6 != 0) {
                            paddingValues2 = ButtonDefaults.a;
                        }
                        if (i9 != 0) {
                            composerImplO.e(823568939);
                            objF = composerImplO.f();
                            if (objF == composer$Companion$Empty$1) {
                                objF = InteractionSourceKt.a();
                                composerImplO.C(objF);
                            }
                            mutableInteractionSource2 = (MutableInteractionSource) objF;
                            composerImplO.T(false);
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        borderStroke3 = borderStroke2;
                        z4 = z2;
                        i12 = i8;
                    } else {
                        composerImplO.v();
                        if ((i2 & 32) != 0) {
                            i8 &= -458753;
                        }
                        borderStroke3 = borderStroke2;
                        z4 = z2;
                        buttonElevation3 = buttonElevation2;
                        i12 = i8;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    composerImplO.U();
                    if (z4) {
                        j = buttonColors.a;
                    } else {
                        j = buttonColors.c;
                    }
                    long j3 = j;
                    if (z4) {
                        j2 = buttonColors.b;
                    } else {
                        j2 = buttonColors.d;
                    }
                    composerImplO.e(823569174);
                    if (buttonElevation3 == null) {
                        i12 = i12;
                        mutableInteractionSource2 = mutableInteractionSource2;
                        z6 = z4;
                        animationState = null;
                        z7 = false;
                    } else {
                        i13 = ((i12 >> 9) & 896) | ((i12 >> 6) & 14) | ((i12 >> 21) & 112);
                        composerImplO.e(-2045116089);
                        composerImplO.e(-1312510462);
                        composerImplO.e(-719928451);
                        objF2 = composerImplO.f();
                        if (objF2 == composer$Companion$Empty$1) {
                            objF2 = new SnapshotStateList();
                            composerImplO.C(objF2);
                        }
                        snapshotStateList = (SnapshotStateList) objF2;
                        composerImplO.T(false);
                        composerImplO.e(-719928362);
                        z5 = (((i13 & 112) ^ 48) <= 32 && composerImplO.I(mutableInteractionSource2)) || (i13 & 48) == 32;
                        objF3 = composerImplO.f();
                        if (z5 || objF3 == composer$Companion$Empty$1) {
                            objF3 = new ButtonElevation$animateElevation$1$1(mutableInteractionSource2, snapshotStateList, null);
                            composerImplO.C(objF3);
                        }
                        composerImplO.T(false);
                        EffectsKt.c(composerImplO, mutableInteractionSource2, (Function2) objF3);
                        interaction = (Interaction) CollectionsKt.F(snapshotStateList);
                        if (!z4) {
                            f = 0.0f;
                        } else if (interaction instanceof PressInteraction.Press) {
                            f = buttonElevation3.b;
                        } else if (interaction instanceof HoverInteraction.Enter) {
                            f = buttonElevation3.d;
                        } else if (interaction instanceof FocusInteraction.Focus) {
                            f = buttonElevation3.c;
                        } else {
                            f = buttonElevation3.a;
                        }
                        composerImplO.e(-719926782);
                        objF4 = composerImplO.f();
                        if (objF4 == composer$Companion$Empty$1) {
                            objF4 = new Animatable(new Dp(f), VectorConvertersKt.c, null, 12);
                            composerImplO.C(objF4);
                        }
                        animatable = (Animatable) objF4;
                        composerImplO.T(false);
                        Dp dp = new Dp(f);
                        composerImplO.e(-719926698);
                        boolean zK2 = composerImplO.k(animatable) | composerImplO.g(f) | ((((i13 & 14) ^ 6) <= 4 && composerImplO.c(z4)) || (i13 & 6) == 4);
                        if ((((i13 & 896) ^ 384) > 256 || !composerImplO.I(buttonElevation3)) && (i13 & 384) != 256) {
                        }
                        zK = zK2 | z3 | composerImplO.k(interaction);
                        objF5 = composerImplO.f();
                        if (!zK || objF5 == composer$Companion$Empty$1) {
                            z6 = z4;
                            objF5 = new ButtonElevation$animateElevation$2$1(animatable, f, z6, buttonElevation3, interaction, null);
                            composerImplO.C(objF5);
                        } else {
                            z6 = z4;
                        }
                        z7 = false;
                        composerImplO.T(false);
                        EffectsKt.c(composerImplO, dp, (Function2) objF5);
                        animationState = animatable.c;
                        composerImplO.T(false);
                        composerImplO.T(false);
                    }
                    composerImplO.T(z7);
                    if (animationState != null) {
                        f2 = ((Dp) animationState.g.getF()).f;
                    } else {
                        f2 = 0.0f;
                    }
                    if (buttonElevation3 != null) {
                        if (z6) {
                            f4 = buttonElevation3.a;
                        } else {
                            f4 = 0.0f;
                        }
                        f3 = f4;
                    } else {
                        f3 = 0.0f;
                    }
                    int i19 = i12;
                    composerImpl = composerImplO;
                    MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource2;
                    SurfaceKt.c(function0, SemanticsModifierKt.b(modifier, false, ButtonKt$Button$2.g), z6, shape, j3, j2, f3, f2, borderStroke3, mutableInteractionSource4, ComposableLambdaKt.b(composerImplO, 956488494, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$Button$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer2 = (Composer) obj;
                            if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                composer2.v();
                            } else {
                                TextStyle textStyle = MaterialTheme.b(composer2).m;
                                final PaddingValues paddingValues4 = paddingValues2;
                                final Function3 function4 = function3;
                                ProvideContentColorTextStyleKt.a(j2, textStyle, ComposableLambdaKt.b(composer2, 1327513942, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$Button$3.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj3, Object obj4) {
                                        Composer composer3 = (Composer) obj3;
                                        if ((((Number) obj4).intValue() & 3) == 2 && composer3.r()) {
                                            composer3.v();
                                        } else {
                                            Modifier modifierE = PaddingKt.e(SizeKt.a(Modifier.Companion.f, ButtonDefaults.c, ButtonDefaults.d), paddingValues4);
                                            composer3.e(693286680);
                                            MeasurePolicy measurePolicyA = RowKt.a(Arrangement.e, Alignment.Companion.i, composer3);
                                            composer3.e(-1323940314);
                                            int p = composer3.getP();
                                            PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer3.z();
                                            ComposeUiNode.b.getClass();
                                            Function0 function1 = ComposeUiNode.Companion.b;
                                            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierE);
                                            if (composer3.s() == null) {
                                                ComposablesKt.b();
                                                throw null;
                                            }
                                            composer3.q();
                                            if (composer3.getO()) {
                                                composer3.t(function1);
                                            } else {
                                                composer3.A();
                                            }
                                            Updater.a(composer3, measurePolicyA, ComposeUiNode.Companion.g);
                                            Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                            Function2 function2 = ComposeUiNode.Companion.j;
                                            if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p))) {
                                                e3.t(p, composer3, p, function2);
                                            }
                                            l.w(0, composableLambdaImplC, new SkippableUpdater(composer3), composer3, 2058660585);
                                            function4.g(RowScopeInstance.a, composer3, 6);
                                            composer3.G();
                                            composer3.H();
                                            composer3.G();
                                            composer3.G();
                                        }
                                        return Unit.a;
                                    }
                                }), composer2, 384);
                            }
                            return Unit.a;
                        }
                    }), composerImpl, (i19 & 8078) | ((i19 << 6) & 234881024) | ((i19 << 3) & 1879048192), 0);
                    paddingValues3 = paddingValues2;
                    borderStroke2 = borderStroke3;
                    mutableInteractionSource3 = mutableInteractionSource4;
                    z8 = z6;
                    buttonElevation4 = buttonElevation3;
                } else {
                    composerImplO.v();
                    mutableInteractionSource3 = mutableInteractionSource;
                    composerImpl = composerImplO;
                    z8 = z2;
                    paddingValues3 = paddingValues2;
                    buttonElevation4 = buttonElevation2;
                }
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$Button$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            ButtonKt.a(function0, modifier, z8, shape, buttonColors, buttonElevation4, borderStroke2, paddingValues3, mutableInteractionSource3, function3, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i8 |= 100663296;
            if ((i & 805306368) == 0) {
                if (composerImplO.k(function3)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i8 |= i14;
            }
            if ((i8 & 306783379) == 306783378) {
                composerImplO.n0();
                i11 = i & 1;
                composer$Companion$Empty$1 = Composer.Companion.a;
                z3 = true;
                if (i11 != 0) {
                    if (i17 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 32) != 0) {
                        composerImplO.e(1827791191);
                        buttonElevation3 = new ButtonElevation(0.0f, 0.0f, 0.0f, 1.0f);
                        composerImplO.T(false);
                        i8 &= -458753;
                    } else {
                        buttonElevation3 = buttonElevation2;
                    }
                    if (i4 != 0) {
                        borderStroke2 = null;
                    }
                    if (i6 != 0) {
                        paddingValues2 = ButtonDefaults.a;
                    }
                    if (i9 != 0) {
                        composerImplO.e(823568939);
                        objF = composerImplO.f();
                        if (objF == composer$Companion$Empty$1) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    borderStroke3 = borderStroke2;
                    z4 = z2;
                    i12 = i8;
                } else {
                    if (i17 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 32) != 0) {
                        composerImplO.e(1827791191);
                        buttonElevation3 = new ButtonElevation(0.0f, 0.0f, 0.0f, 1.0f);
                        composerImplO.T(false);
                        i8 &= -458753;
                    } else {
                        buttonElevation3 = buttonElevation2;
                    }
                    if (i4 != 0) {
                        borderStroke2 = null;
                    }
                    if (i6 != 0) {
                        paddingValues2 = ButtonDefaults.a;
                    }
                    if (i9 != 0) {
                        composerImplO.e(823568939);
                        objF = composerImplO.f();
                        if (objF == composer$Companion$Empty$1) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    borderStroke3 = borderStroke2;
                    z4 = z2;
                    i12 = i8;
                }
                composerImplO.U();
                if (z4) {
                    j = buttonColors.a;
                } else {
                    j = buttonColors.c;
                }
                long j4 = j;
                if (z4) {
                    j2 = buttonColors.b;
                } else {
                    j2 = buttonColors.d;
                }
                composerImplO.e(823569174);
                if (buttonElevation3 == null) {
                    i12 = i12;
                    mutableInteractionSource2 = mutableInteractionSource2;
                    z6 = z4;
                    animationState = null;
                    z7 = false;
                } else {
                    i13 = ((i12 >> 9) & 896) | ((i12 >> 6) & 14) | ((i12 >> 21) & 112);
                    composerImplO.e(-2045116089);
                    composerImplO.e(-1312510462);
                    composerImplO.e(-719928451);
                    objF2 = composerImplO.f();
                    if (objF2 == composer$Companion$Empty$1) {
                        objF2 = new SnapshotStateList();
                        composerImplO.C(objF2);
                    }
                    snapshotStateList = (SnapshotStateList) objF2;
                    composerImplO.T(false);
                    composerImplO.e(-719928362);
                    if (((i13 & 112) ^ 48) <= 32) {
                    }
                    objF3 = composerImplO.f();
                    if (z5) {
                        objF3 = new ButtonElevation$animateElevation$1$1(mutableInteractionSource2, snapshotStateList, null);
                        composerImplO.C(objF3);
                    } else {
                        objF3 = new ButtonElevation$animateElevation$1$1(mutableInteractionSource2, snapshotStateList, null);
                        composerImplO.C(objF3);
                    }
                    composerImplO.T(false);
                    EffectsKt.c(composerImplO, mutableInteractionSource2, (Function2) objF3);
                    interaction = (Interaction) CollectionsKt.F(snapshotStateList);
                    if (!z4) {
                        f = 0.0f;
                    } else if (interaction instanceof PressInteraction.Press) {
                        f = buttonElevation3.b;
                    } else if (interaction instanceof HoverInteraction.Enter) {
                        f = buttonElevation3.d;
                    } else if (interaction instanceof FocusInteraction.Focus) {
                        f = buttonElevation3.c;
                    } else {
                        f = buttonElevation3.a;
                    }
                    composerImplO.e(-719926782);
                    objF4 = composerImplO.f();
                    if (objF4 == composer$Companion$Empty$1) {
                        objF4 = new Animatable(new Dp(f), VectorConvertersKt.c, null, 12);
                        composerImplO.C(objF4);
                    }
                    animatable = (Animatable) objF4;
                    composerImplO.T(false);
                    Dp dp2 = new Dp(f);
                    composerImplO.e(-719926698);
                    boolean zK3 = composerImplO.k(animatable) | composerImplO.g(f) | ((((i13 & 14) ^ 6) <= 4 && composerImplO.c(z4)) || (i13 & 6) == 4);
                    z3 = ((i13 & 896) ^ 384) > 256 ? false : false;
                    zK = zK3 | z3 | composerImplO.k(interaction);
                    objF5 = composerImplO.f();
                    if (zK) {
                        z6 = z4;
                        objF5 = new ButtonElevation$animateElevation$2$1(animatable, f, z6, buttonElevation3, interaction, null);
                        composerImplO.C(objF5);
                    } else {
                        z6 = z4;
                        objF5 = new ButtonElevation$animateElevation$2$1(animatable, f, z6, buttonElevation3, interaction, null);
                        composerImplO.C(objF5);
                    }
                    z7 = false;
                    composerImplO.T(false);
                    EffectsKt.c(composerImplO, dp2, (Function2) objF5);
                    animationState = animatable.c;
                    composerImplO.T(false);
                    composerImplO.T(false);
                }
                composerImplO.T(z7);
                if (animationState != null) {
                    f2 = ((Dp) animationState.g.getF()).f;
                } else {
                    f2 = 0.0f;
                }
                if (buttonElevation3 != null) {
                    if (z6) {
                        f4 = buttonElevation3.a;
                    } else {
                        f4 = 0.0f;
                    }
                    f3 = f4;
                } else {
                    f3 = 0.0f;
                }
                int i110 = i12;
                composerImpl = composerImplO;
                MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource2;
                SurfaceKt.c(function0, SemanticsModifierKt.b(modifier, false, ButtonKt$Button$2.g), z6, shape, j4, j2, f3, f2, borderStroke3, mutableInteractionSource5, ComposableLambdaKt.b(composerImplO, 956488494, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$Button$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            TextStyle textStyle = MaterialTheme.b(composer2).m;
                            final PaddingValues paddingValues4 = paddingValues2;
                            final Function3 function4 = function3;
                            ProvideContentColorTextStyleKt.a(j2, textStyle, ComposableLambdaKt.b(composer2, 1327513942, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$Button$3.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj3, Object obj4) {
                                    Composer composer3 = (Composer) obj3;
                                    if ((((Number) obj4).intValue() & 3) == 2 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        Modifier modifierE = PaddingKt.e(SizeKt.a(Modifier.Companion.f, ButtonDefaults.c, ButtonDefaults.d), paddingValues4);
                                        composer3.e(693286680);
                                        MeasurePolicy measurePolicyA = RowKt.a(Arrangement.e, Alignment.Companion.i, composer3);
                                        composer3.e(-1323940314);
                                        int p = composer3.getP();
                                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer3.z();
                                        ComposeUiNode.b.getClass();
                                        Function0 function1 = ComposeUiNode.Companion.b;
                                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierE);
                                        if (composer3.s() == null) {
                                            ComposablesKt.b();
                                            throw null;
                                        }
                                        composer3.q();
                                        if (composer3.getO()) {
                                            composer3.t(function1);
                                        } else {
                                            composer3.A();
                                        }
                                        Updater.a(composer3, measurePolicyA, ComposeUiNode.Companion.g);
                                        Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                        Function2 function2 = ComposeUiNode.Companion.j;
                                        if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p))) {
                                            e3.t(p, composer3, p, function2);
                                        }
                                        l.w(0, composableLambdaImplC, new SkippableUpdater(composer3), composer3, 2058660585);
                                        function4.g(RowScopeInstance.a, composer3, 6);
                                        composer3.G();
                                        composer3.H();
                                        composer3.G();
                                        composer3.G();
                                    }
                                    return Unit.a;
                                }
                            }), composer2, 384);
                        }
                        return Unit.a;
                    }
                }), composerImpl, (i110 & 8078) | ((i110 << 6) & 234881024) | ((i110 << 3) & 1879048192), 0);
                paddingValues3 = paddingValues2;
                borderStroke2 = borderStroke3;
                mutableInteractionSource3 = mutableInteractionSource5;
                z8 = z6;
                buttonElevation4 = buttonElevation3;
            } else {
                composerImplO.n0();
                i11 = i & 1;
                composer$Companion$Empty$1 = Composer.Companion.a;
                z3 = true;
                if (i11 != 0) {
                    if (i17 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 32) != 0) {
                        composerImplO.e(1827791191);
                        buttonElevation3 = new ButtonElevation(0.0f, 0.0f, 0.0f, 1.0f);
                        composerImplO.T(false);
                        i8 &= -458753;
                    } else {
                        buttonElevation3 = buttonElevation2;
                    }
                    if (i4 != 0) {
                        borderStroke2 = null;
                    }
                    if (i6 != 0) {
                        paddingValues2 = ButtonDefaults.a;
                    }
                    if (i9 != 0) {
                        composerImplO.e(823568939);
                        objF = composerImplO.f();
                        if (objF == composer$Companion$Empty$1) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    borderStroke3 = borderStroke2;
                    z4 = z2;
                    i12 = i8;
                } else {
                    if (i17 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 32) != 0) {
                        composerImplO.e(1827791191);
                        buttonElevation3 = new ButtonElevation(0.0f, 0.0f, 0.0f, 1.0f);
                        composerImplO.T(false);
                        i8 &= -458753;
                    } else {
                        buttonElevation3 = buttonElevation2;
                    }
                    if (i4 != 0) {
                        borderStroke2 = null;
                    }
                    if (i6 != 0) {
                        paddingValues2 = ButtonDefaults.a;
                    }
                    if (i9 != 0) {
                        composerImplO.e(823568939);
                        objF = composerImplO.f();
                        if (objF == composer$Companion$Empty$1) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    borderStroke3 = borderStroke2;
                    z4 = z2;
                    i12 = i8;
                }
                composerImplO.U();
                if (z4) {
                    j = buttonColors.a;
                } else {
                    j = buttonColors.c;
                }
                long j5 = j;
                if (z4) {
                    j2 = buttonColors.b;
                } else {
                    j2 = buttonColors.d;
                }
                composerImplO.e(823569174);
                if (buttonElevation3 == null) {
                    i12 = i12;
                    mutableInteractionSource2 = mutableInteractionSource2;
                    z6 = z4;
                    animationState = null;
                    z7 = false;
                } else {
                    i13 = ((i12 >> 9) & 896) | ((i12 >> 6) & 14) | ((i12 >> 21) & 112);
                    composerImplO.e(-2045116089);
                    composerImplO.e(-1312510462);
                    composerImplO.e(-719928451);
                    objF2 = composerImplO.f();
                    if (objF2 == composer$Companion$Empty$1) {
                        objF2 = new SnapshotStateList();
                        composerImplO.C(objF2);
                    }
                    snapshotStateList = (SnapshotStateList) objF2;
                    composerImplO.T(false);
                    composerImplO.e(-719928362);
                    if (((i13 & 112) ^ 48) <= 32) {
                    }
                    objF3 = composerImplO.f();
                    if (z5) {
                        objF3 = new ButtonElevation$animateElevation$1$1(mutableInteractionSource2, snapshotStateList, null);
                        composerImplO.C(objF3);
                    } else {
                        objF3 = new ButtonElevation$animateElevation$1$1(mutableInteractionSource2, snapshotStateList, null);
                        composerImplO.C(objF3);
                    }
                    composerImplO.T(false);
                    EffectsKt.c(composerImplO, mutableInteractionSource2, (Function2) objF3);
                    interaction = (Interaction) CollectionsKt.F(snapshotStateList);
                    if (!z4) {
                        f = 0.0f;
                    } else if (interaction instanceof PressInteraction.Press) {
                        f = buttonElevation3.b;
                    } else if (interaction instanceof HoverInteraction.Enter) {
                        f = buttonElevation3.d;
                    } else if (interaction instanceof FocusInteraction.Focus) {
                        f = buttonElevation3.c;
                    } else {
                        f = buttonElevation3.a;
                    }
                    composerImplO.e(-719926782);
                    objF4 = composerImplO.f();
                    if (objF4 == composer$Companion$Empty$1) {
                        objF4 = new Animatable(new Dp(f), VectorConvertersKt.c, null, 12);
                        composerImplO.C(objF4);
                    }
                    animatable = (Animatable) objF4;
                    composerImplO.T(false);
                    Dp dp3 = new Dp(f);
                    composerImplO.e(-719926698);
                    boolean zK4 = composerImplO.k(animatable) | composerImplO.g(f) | ((((i13 & 14) ^ 6) <= 4 && composerImplO.c(z4)) || (i13 & 6) == 4);
                    if (((i13 & 896) ^ 384) > 256) {
                    }
                    zK = zK4 | z3 | composerImplO.k(interaction);
                    objF5 = composerImplO.f();
                    if (zK) {
                        z6 = z4;
                        objF5 = new ButtonElevation$animateElevation$2$1(animatable, f, z6, buttonElevation3, interaction, null);
                        composerImplO.C(objF5);
                    } else {
                        z6 = z4;
                        objF5 = new ButtonElevation$animateElevation$2$1(animatable, f, z6, buttonElevation3, interaction, null);
                        composerImplO.C(objF5);
                    }
                    z7 = false;
                    composerImplO.T(false);
                    EffectsKt.c(composerImplO, dp3, (Function2) objF5);
                    animationState = animatable.c;
                    composerImplO.T(false);
                    composerImplO.T(false);
                }
                composerImplO.T(z7);
                if (animationState != null) {
                    f2 = ((Dp) animationState.g.getF()).f;
                } else {
                    f2 = 0.0f;
                }
                if (buttonElevation3 != null) {
                    if (z6) {
                        f4 = buttonElevation3.a;
                    } else {
                        f4 = 0.0f;
                    }
                    f3 = f4;
                } else {
                    f3 = 0.0f;
                }
                int i111 = i12;
                composerImpl = composerImplO;
                MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource2;
                SurfaceKt.c(function0, SemanticsModifierKt.b(modifier, false, ButtonKt$Button$2.g), z6, shape, j5, j2, f3, f2, borderStroke3, mutableInteractionSource6, ComposableLambdaKt.b(composerImplO, 956488494, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$Button$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            TextStyle textStyle = MaterialTheme.b(composer2).m;
                            final PaddingValues paddingValues4 = paddingValues2;
                            final Function3 function4 = function3;
                            ProvideContentColorTextStyleKt.a(j2, textStyle, ComposableLambdaKt.b(composer2, 1327513942, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$Button$3.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj3, Object obj4) {
                                    Composer composer3 = (Composer) obj3;
                                    if ((((Number) obj4).intValue() & 3) == 2 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        Modifier modifierE = PaddingKt.e(SizeKt.a(Modifier.Companion.f, ButtonDefaults.c, ButtonDefaults.d), paddingValues4);
                                        composer3.e(693286680);
                                        MeasurePolicy measurePolicyA = RowKt.a(Arrangement.e, Alignment.Companion.i, composer3);
                                        composer3.e(-1323940314);
                                        int p = composer3.getP();
                                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer3.z();
                                        ComposeUiNode.b.getClass();
                                        Function0 function1 = ComposeUiNode.Companion.b;
                                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierE);
                                        if (composer3.s() == null) {
                                            ComposablesKt.b();
                                            throw null;
                                        }
                                        composer3.q();
                                        if (composer3.getO()) {
                                            composer3.t(function1);
                                        } else {
                                            composer3.A();
                                        }
                                        Updater.a(composer3, measurePolicyA, ComposeUiNode.Companion.g);
                                        Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                        Function2 function2 = ComposeUiNode.Companion.j;
                                        if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p))) {
                                            e3.t(p, composer3, p, function2);
                                        }
                                        l.w(0, composableLambdaImplC, new SkippableUpdater(composer3), composer3, 2058660585);
                                        function4.g(RowScopeInstance.a, composer3, 6);
                                        composer3.G();
                                        composer3.H();
                                        composer3.G();
                                        composer3.G();
                                    }
                                    return Unit.a;
                                }
                            }), composer2, 384);
                        }
                        return Unit.a;
                    }
                }), composerImpl, (i111 & 8078) | ((i111 << 6) & 234881024) | ((i111 << 3) & 1879048192), 0);
                paddingValues3 = paddingValues2;
                borderStroke2 = borderStroke3;
                mutableInteractionSource3 = mutableInteractionSource6;
                z8 = z6;
                buttonElevation4 = buttonElevation3;
            }
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$Button$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        ButtonKt.a(function0, modifier, z8, shape, buttonColors, buttonElevation4, borderStroke2, paddingValues3, mutableInteractionSource3, function3, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i & 3072) != 0) {
            if (composerImplO.I(shape)) {
                i16 = 2048;
            } else {
                i16 = 1024;
            }
            i3 |= i16;
        }
        if ((i & 24576) == 0) {
            if (composerImplO.I(buttonColors)) {
                i15 = 16384;
            } else {
                i15 = 8192;
            }
            i3 |= i15;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                buttonElevation2 = buttonElevation;
                if (composerImplO.I(buttonElevation2)) {
                }
                i3 |= i18;
            } else {
                buttonElevation2 = buttonElevation;
            }
            i3 |= i18;
        } else {
            buttonElevation2 = buttonElevation;
        }
        i4 = i2 & 64;
        if (i4 != 0) {
            i3 |= 1572864;
            borderStroke2 = borderStroke;
        } else {
            borderStroke2 = borderStroke;
            if ((i & 1572864) == 0) {
                if (composerImplO.I(borderStroke2)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                i3 |= i5;
            }
        }
        i6 = i2 & 128;
        if (i6 != 0) {
            i3 |= 12582912;
            paddingValues2 = paddingValues;
        } else {
            paddingValues2 = paddingValues;
            if ((i & 12582912) == 0) {
                if (composerImplO.I(paddingValues2)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i3 |= i7;
            }
        }
        i8 = i3;
        i9 = i2 & 256;
        if (i9 != 0) {
            if ((i & 100663296) == 0) {
                if (composerImplO.I(mutableInteractionSource)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i8 |= i10;
            }
            if ((i & 805306368) == 0) {
                if (composerImplO.k(function3)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i8 |= i14;
            }
            if ((i8 & 306783379) == 306783378) {
                composerImplO.n0();
                i11 = i & 1;
                composer$Companion$Empty$1 = Composer.Companion.a;
                z3 = true;
                if (i11 != 0) {
                    if (i17 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 32) != 0) {
                        composerImplO.e(1827791191);
                        buttonElevation3 = new ButtonElevation(0.0f, 0.0f, 0.0f, 1.0f);
                        composerImplO.T(false);
                        i8 &= -458753;
                    } else {
                        buttonElevation3 = buttonElevation2;
                    }
                    if (i4 != 0) {
                        borderStroke2 = null;
                    }
                    if (i6 != 0) {
                        paddingValues2 = ButtonDefaults.a;
                    }
                    if (i9 != 0) {
                        composerImplO.e(823568939);
                        objF = composerImplO.f();
                        if (objF == composer$Companion$Empty$1) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    borderStroke3 = borderStroke2;
                    z4 = z2;
                    i12 = i8;
                } else {
                    if (i17 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 32) != 0) {
                        composerImplO.e(1827791191);
                        buttonElevation3 = new ButtonElevation(0.0f, 0.0f, 0.0f, 1.0f);
                        composerImplO.T(false);
                        i8 &= -458753;
                    } else {
                        buttonElevation3 = buttonElevation2;
                    }
                    if (i4 != 0) {
                        borderStroke2 = null;
                    }
                    if (i6 != 0) {
                        paddingValues2 = ButtonDefaults.a;
                    }
                    if (i9 != 0) {
                        composerImplO.e(823568939);
                        objF = composerImplO.f();
                        if (objF == composer$Companion$Empty$1) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    borderStroke3 = borderStroke2;
                    z4 = z2;
                    i12 = i8;
                }
                composerImplO.U();
                if (z4) {
                    j = buttonColors.a;
                } else {
                    j = buttonColors.c;
                }
                long j6 = j;
                if (z4) {
                    j2 = buttonColors.b;
                } else {
                    j2 = buttonColors.d;
                }
                composerImplO.e(823569174);
                if (buttonElevation3 == null) {
                    i12 = i12;
                    mutableInteractionSource2 = mutableInteractionSource2;
                    z6 = z4;
                    animationState = null;
                    z7 = false;
                } else {
                    i13 = ((i12 >> 9) & 896) | ((i12 >> 6) & 14) | ((i12 >> 21) & 112);
                    composerImplO.e(-2045116089);
                    composerImplO.e(-1312510462);
                    composerImplO.e(-719928451);
                    objF2 = composerImplO.f();
                    if (objF2 == composer$Companion$Empty$1) {
                        objF2 = new SnapshotStateList();
                        composerImplO.C(objF2);
                    }
                    snapshotStateList = (SnapshotStateList) objF2;
                    composerImplO.T(false);
                    composerImplO.e(-719928362);
                    if (((i13 & 112) ^ 48) <= 32) {
                    }
                    objF3 = composerImplO.f();
                    if (z5) {
                        objF3 = new ButtonElevation$animateElevation$1$1(mutableInteractionSource2, snapshotStateList, null);
                        composerImplO.C(objF3);
                    } else {
                        objF3 = new ButtonElevation$animateElevation$1$1(mutableInteractionSource2, snapshotStateList, null);
                        composerImplO.C(objF3);
                    }
                    composerImplO.T(false);
                    EffectsKt.c(composerImplO, mutableInteractionSource2, (Function2) objF3);
                    interaction = (Interaction) CollectionsKt.F(snapshotStateList);
                    if (!z4) {
                        f = 0.0f;
                    } else if (interaction instanceof PressInteraction.Press) {
                        f = buttonElevation3.b;
                    } else if (interaction instanceof HoverInteraction.Enter) {
                        f = buttonElevation3.d;
                    } else if (interaction instanceof FocusInteraction.Focus) {
                        f = buttonElevation3.c;
                    } else {
                        f = buttonElevation3.a;
                    }
                    composerImplO.e(-719926782);
                    objF4 = composerImplO.f();
                    if (objF4 == composer$Companion$Empty$1) {
                        objF4 = new Animatable(new Dp(f), VectorConvertersKt.c, null, 12);
                        composerImplO.C(objF4);
                    }
                    animatable = (Animatable) objF4;
                    composerImplO.T(false);
                    Dp dp4 = new Dp(f);
                    composerImplO.e(-719926698);
                    boolean zK5 = composerImplO.k(animatable) | composerImplO.g(f) | ((((i13 & 14) ^ 6) <= 4 && composerImplO.c(z4)) || (i13 & 6) == 4);
                    if (((i13 & 896) ^ 384) > 256) {
                    }
                    zK = zK5 | z3 | composerImplO.k(interaction);
                    objF5 = composerImplO.f();
                    if (zK) {
                        z6 = z4;
                        objF5 = new ButtonElevation$animateElevation$2$1(animatable, f, z6, buttonElevation3, interaction, null);
                        composerImplO.C(objF5);
                    } else {
                        z6 = z4;
                        objF5 = new ButtonElevation$animateElevation$2$1(animatable, f, z6, buttonElevation3, interaction, null);
                        composerImplO.C(objF5);
                    }
                    z7 = false;
                    composerImplO.T(false);
                    EffectsKt.c(composerImplO, dp4, (Function2) objF5);
                    animationState = animatable.c;
                    composerImplO.T(false);
                    composerImplO.T(false);
                }
                composerImplO.T(z7);
                if (animationState != null) {
                    f2 = ((Dp) animationState.g.getF()).f;
                } else {
                    f2 = 0.0f;
                }
                if (buttonElevation3 != null) {
                    if (z6) {
                        f4 = buttonElevation3.a;
                    } else {
                        f4 = 0.0f;
                    }
                    f3 = f4;
                } else {
                    f3 = 0.0f;
                }
                int i112 = i12;
                composerImpl = composerImplO;
                MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource2;
                SurfaceKt.c(function0, SemanticsModifierKt.b(modifier, false, ButtonKt$Button$2.g), z6, shape, j6, j2, f3, f2, borderStroke3, mutableInteractionSource7, ComposableLambdaKt.b(composerImplO, 956488494, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$Button$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            TextStyle textStyle = MaterialTheme.b(composer2).m;
                            final PaddingValues paddingValues4 = paddingValues2;
                            final Function3 function4 = function3;
                            ProvideContentColorTextStyleKt.a(j2, textStyle, ComposableLambdaKt.b(composer2, 1327513942, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$Button$3.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj3, Object obj4) {
                                    Composer composer3 = (Composer) obj3;
                                    if ((((Number) obj4).intValue() & 3) == 2 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        Modifier modifierE = PaddingKt.e(SizeKt.a(Modifier.Companion.f, ButtonDefaults.c, ButtonDefaults.d), paddingValues4);
                                        composer3.e(693286680);
                                        MeasurePolicy measurePolicyA = RowKt.a(Arrangement.e, Alignment.Companion.i, composer3);
                                        composer3.e(-1323940314);
                                        int p = composer3.getP();
                                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer3.z();
                                        ComposeUiNode.b.getClass();
                                        Function0 function1 = ComposeUiNode.Companion.b;
                                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierE);
                                        if (composer3.s() == null) {
                                            ComposablesKt.b();
                                            throw null;
                                        }
                                        composer3.q();
                                        if (composer3.getO()) {
                                            composer3.t(function1);
                                        } else {
                                            composer3.A();
                                        }
                                        Updater.a(composer3, measurePolicyA, ComposeUiNode.Companion.g);
                                        Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                        Function2 function2 = ComposeUiNode.Companion.j;
                                        if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p))) {
                                            e3.t(p, composer3, p, function2);
                                        }
                                        l.w(0, composableLambdaImplC, new SkippableUpdater(composer3), composer3, 2058660585);
                                        function4.g(RowScopeInstance.a, composer3, 6);
                                        composer3.G();
                                        composer3.H();
                                        composer3.G();
                                        composer3.G();
                                    }
                                    return Unit.a;
                                }
                            }), composer2, 384);
                        }
                        return Unit.a;
                    }
                }), composerImpl, (i112 & 8078) | ((i112 << 6) & 234881024) | ((i112 << 3) & 1879048192), 0);
                paddingValues3 = paddingValues2;
                borderStroke2 = borderStroke3;
                mutableInteractionSource3 = mutableInteractionSource7;
                z8 = z6;
                buttonElevation4 = buttonElevation3;
            } else {
                composerImplO.n0();
                i11 = i & 1;
                composer$Companion$Empty$1 = Composer.Companion.a;
                z3 = true;
                if (i11 != 0) {
                    if (i17 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 32) != 0) {
                        composerImplO.e(1827791191);
                        buttonElevation3 = new ButtonElevation(0.0f, 0.0f, 0.0f, 1.0f);
                        composerImplO.T(false);
                        i8 &= -458753;
                    } else {
                        buttonElevation3 = buttonElevation2;
                    }
                    if (i4 != 0) {
                        borderStroke2 = null;
                    }
                    if (i6 != 0) {
                        paddingValues2 = ButtonDefaults.a;
                    }
                    if (i9 != 0) {
                        composerImplO.e(823568939);
                        objF = composerImplO.f();
                        if (objF == composer$Companion$Empty$1) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    borderStroke3 = borderStroke2;
                    z4 = z2;
                    i12 = i8;
                } else {
                    if (i17 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 32) != 0) {
                        composerImplO.e(1827791191);
                        buttonElevation3 = new ButtonElevation(0.0f, 0.0f, 0.0f, 1.0f);
                        composerImplO.T(false);
                        i8 &= -458753;
                    } else {
                        buttonElevation3 = buttonElevation2;
                    }
                    if (i4 != 0) {
                        borderStroke2 = null;
                    }
                    if (i6 != 0) {
                        paddingValues2 = ButtonDefaults.a;
                    }
                    if (i9 != 0) {
                        composerImplO.e(823568939);
                        objF = composerImplO.f();
                        if (objF == composer$Companion$Empty$1) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    borderStroke3 = borderStroke2;
                    z4 = z2;
                    i12 = i8;
                }
                composerImplO.U();
                if (z4) {
                    j = buttonColors.a;
                } else {
                    j = buttonColors.c;
                }
                long j7 = j;
                if (z4) {
                    j2 = buttonColors.b;
                } else {
                    j2 = buttonColors.d;
                }
                composerImplO.e(823569174);
                if (buttonElevation3 == null) {
                    i12 = i12;
                    mutableInteractionSource2 = mutableInteractionSource2;
                    z6 = z4;
                    animationState = null;
                    z7 = false;
                } else {
                    i13 = ((i12 >> 9) & 896) | ((i12 >> 6) & 14) | ((i12 >> 21) & 112);
                    composerImplO.e(-2045116089);
                    composerImplO.e(-1312510462);
                    composerImplO.e(-719928451);
                    objF2 = composerImplO.f();
                    if (objF2 == composer$Companion$Empty$1) {
                        objF2 = new SnapshotStateList();
                        composerImplO.C(objF2);
                    }
                    snapshotStateList = (SnapshotStateList) objF2;
                    composerImplO.T(false);
                    composerImplO.e(-719928362);
                    if (((i13 & 112) ^ 48) <= 32) {
                    }
                    objF3 = composerImplO.f();
                    if (z5) {
                        objF3 = new ButtonElevation$animateElevation$1$1(mutableInteractionSource2, snapshotStateList, null);
                        composerImplO.C(objF3);
                    } else {
                        objF3 = new ButtonElevation$animateElevation$1$1(mutableInteractionSource2, snapshotStateList, null);
                        composerImplO.C(objF3);
                    }
                    composerImplO.T(false);
                    EffectsKt.c(composerImplO, mutableInteractionSource2, (Function2) objF3);
                    interaction = (Interaction) CollectionsKt.F(snapshotStateList);
                    if (!z4) {
                        f = 0.0f;
                    } else if (interaction instanceof PressInteraction.Press) {
                        f = buttonElevation3.b;
                    } else if (interaction instanceof HoverInteraction.Enter) {
                        f = buttonElevation3.d;
                    } else if (interaction instanceof FocusInteraction.Focus) {
                        f = buttonElevation3.c;
                    } else {
                        f = buttonElevation3.a;
                    }
                    composerImplO.e(-719926782);
                    objF4 = composerImplO.f();
                    if (objF4 == composer$Companion$Empty$1) {
                        objF4 = new Animatable(new Dp(f), VectorConvertersKt.c, null, 12);
                        composerImplO.C(objF4);
                    }
                    animatable = (Animatable) objF4;
                    composerImplO.T(false);
                    Dp dp5 = new Dp(f);
                    composerImplO.e(-719926698);
                    boolean zK6 = composerImplO.k(animatable) | composerImplO.g(f) | ((((i13 & 14) ^ 6) <= 4 && composerImplO.c(z4)) || (i13 & 6) == 4);
                    if (((i13 & 896) ^ 384) > 256) {
                    }
                    zK = zK6 | z3 | composerImplO.k(interaction);
                    objF5 = composerImplO.f();
                    if (zK) {
                        z6 = z4;
                        objF5 = new ButtonElevation$animateElevation$2$1(animatable, f, z6, buttonElevation3, interaction, null);
                        composerImplO.C(objF5);
                    } else {
                        z6 = z4;
                        objF5 = new ButtonElevation$animateElevation$2$1(animatable, f, z6, buttonElevation3, interaction, null);
                        composerImplO.C(objF5);
                    }
                    z7 = false;
                    composerImplO.T(false);
                    EffectsKt.c(composerImplO, dp5, (Function2) objF5);
                    animationState = animatable.c;
                    composerImplO.T(false);
                    composerImplO.T(false);
                }
                composerImplO.T(z7);
                if (animationState != null) {
                    f2 = ((Dp) animationState.g.getF()).f;
                } else {
                    f2 = 0.0f;
                }
                if (buttonElevation3 != null) {
                    if (z6) {
                        f4 = buttonElevation3.a;
                    } else {
                        f4 = 0.0f;
                    }
                    f3 = f4;
                } else {
                    f3 = 0.0f;
                }
                int i113 = i12;
                composerImpl = composerImplO;
                MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource2;
                SurfaceKt.c(function0, SemanticsModifierKt.b(modifier, false, ButtonKt$Button$2.g), z6, shape, j7, j2, f3, f2, borderStroke3, mutableInteractionSource8, ComposableLambdaKt.b(composerImplO, 956488494, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$Button$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            TextStyle textStyle = MaterialTheme.b(composer2).m;
                            final PaddingValues paddingValues4 = paddingValues2;
                            final Function3 function4 = function3;
                            ProvideContentColorTextStyleKt.a(j2, textStyle, ComposableLambdaKt.b(composer2, 1327513942, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$Button$3.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj3, Object obj4) {
                                    Composer composer3 = (Composer) obj3;
                                    if ((((Number) obj4).intValue() & 3) == 2 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        Modifier modifierE = PaddingKt.e(SizeKt.a(Modifier.Companion.f, ButtonDefaults.c, ButtonDefaults.d), paddingValues4);
                                        composer3.e(693286680);
                                        MeasurePolicy measurePolicyA = RowKt.a(Arrangement.e, Alignment.Companion.i, composer3);
                                        composer3.e(-1323940314);
                                        int p = composer3.getP();
                                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer3.z();
                                        ComposeUiNode.b.getClass();
                                        Function0 function1 = ComposeUiNode.Companion.b;
                                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierE);
                                        if (composer3.s() == null) {
                                            ComposablesKt.b();
                                            throw null;
                                        }
                                        composer3.q();
                                        if (composer3.getO()) {
                                            composer3.t(function1);
                                        } else {
                                            composer3.A();
                                        }
                                        Updater.a(composer3, measurePolicyA, ComposeUiNode.Companion.g);
                                        Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                        Function2 function2 = ComposeUiNode.Companion.j;
                                        if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p))) {
                                            e3.t(p, composer3, p, function2);
                                        }
                                        l.w(0, composableLambdaImplC, new SkippableUpdater(composer3), composer3, 2058660585);
                                        function4.g(RowScopeInstance.a, composer3, 6);
                                        composer3.G();
                                        composer3.H();
                                        composer3.G();
                                        composer3.G();
                                    }
                                    return Unit.a;
                                }
                            }), composer2, 384);
                        }
                        return Unit.a;
                    }
                }), composerImpl, (i113 & 8078) | ((i113 << 6) & 234881024) | ((i113 << 3) & 1879048192), 0);
                paddingValues3 = paddingValues2;
                borderStroke2 = borderStroke3;
                mutableInteractionSource3 = mutableInteractionSource8;
                z8 = z6;
                buttonElevation4 = buttonElevation3;
            }
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$Button$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        ButtonKt.a(function0, modifier, z8, shape, buttonColors, buttonElevation4, borderStroke2, paddingValues3, mutableInteractionSource3, function3, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i8 |= 100663296;
        if ((i & 805306368) == 0) {
            if (composerImplO.k(function3)) {
                i14 = 536870912;
            } else {
                i14 = 268435456;
            }
            i8 |= i14;
        }
        if ((i8 & 306783379) == 306783378) {
            composerImplO.n0();
            i11 = i & 1;
            composer$Companion$Empty$1 = Composer.Companion.a;
            z3 = true;
            if (i11 != 0) {
                if (i17 != 0) {
                    z2 = true;
                }
                if ((i2 & 32) != 0) {
                    composerImplO.e(1827791191);
                    buttonElevation3 = new ButtonElevation(0.0f, 0.0f, 0.0f, 1.0f);
                    composerImplO.T(false);
                    i8 &= -458753;
                } else {
                    buttonElevation3 = buttonElevation2;
                }
                if (i4 != 0) {
                    borderStroke2 = null;
                }
                if (i6 != 0) {
                    paddingValues2 = ButtonDefaults.a;
                }
                if (i9 != 0) {
                    composerImplO.e(823568939);
                    objF = composerImplO.f();
                    if (objF == composer$Companion$Empty$1) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    composerImplO.T(false);
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                borderStroke3 = borderStroke2;
                z4 = z2;
                i12 = i8;
            } else {
                if (i17 != 0) {
                    z2 = true;
                }
                if ((i2 & 32) != 0) {
                    composerImplO.e(1827791191);
                    buttonElevation3 = new ButtonElevation(0.0f, 0.0f, 0.0f, 1.0f);
                    composerImplO.T(false);
                    i8 &= -458753;
                } else {
                    buttonElevation3 = buttonElevation2;
                }
                if (i4 != 0) {
                    borderStroke2 = null;
                }
                if (i6 != 0) {
                    paddingValues2 = ButtonDefaults.a;
                }
                if (i9 != 0) {
                    composerImplO.e(823568939);
                    objF = composerImplO.f();
                    if (objF == composer$Companion$Empty$1) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    composerImplO.T(false);
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                borderStroke3 = borderStroke2;
                z4 = z2;
                i12 = i8;
            }
            composerImplO.U();
            if (z4) {
                j = buttonColors.a;
            } else {
                j = buttonColors.c;
            }
            long j8 = j;
            if (z4) {
                j2 = buttonColors.b;
            } else {
                j2 = buttonColors.d;
            }
            composerImplO.e(823569174);
            if (buttonElevation3 == null) {
                i12 = i12;
                mutableInteractionSource2 = mutableInteractionSource2;
                z6 = z4;
                animationState = null;
                z7 = false;
            } else {
                i13 = ((i12 >> 9) & 896) | ((i12 >> 6) & 14) | ((i12 >> 21) & 112);
                composerImplO.e(-2045116089);
                composerImplO.e(-1312510462);
                composerImplO.e(-719928451);
                objF2 = composerImplO.f();
                if (objF2 == composer$Companion$Empty$1) {
                    objF2 = new SnapshotStateList();
                    composerImplO.C(objF2);
                }
                snapshotStateList = (SnapshotStateList) objF2;
                composerImplO.T(false);
                composerImplO.e(-719928362);
                if (((i13 & 112) ^ 48) <= 32) {
                }
                objF3 = composerImplO.f();
                if (z5) {
                    objF3 = new ButtonElevation$animateElevation$1$1(mutableInteractionSource2, snapshotStateList, null);
                    composerImplO.C(objF3);
                } else {
                    objF3 = new ButtonElevation$animateElevation$1$1(mutableInteractionSource2, snapshotStateList, null);
                    composerImplO.C(objF3);
                }
                composerImplO.T(false);
                EffectsKt.c(composerImplO, mutableInteractionSource2, (Function2) objF3);
                interaction = (Interaction) CollectionsKt.F(snapshotStateList);
                if (!z4) {
                    f = 0.0f;
                } else if (interaction instanceof PressInteraction.Press) {
                    f = buttonElevation3.b;
                } else if (interaction instanceof HoverInteraction.Enter) {
                    f = buttonElevation3.d;
                } else if (interaction instanceof FocusInteraction.Focus) {
                    f = buttonElevation3.c;
                } else {
                    f = buttonElevation3.a;
                }
                composerImplO.e(-719926782);
                objF4 = composerImplO.f();
                if (objF4 == composer$Companion$Empty$1) {
                    objF4 = new Animatable(new Dp(f), VectorConvertersKt.c, null, 12);
                    composerImplO.C(objF4);
                }
                animatable = (Animatable) objF4;
                composerImplO.T(false);
                Dp dp6 = new Dp(f);
                composerImplO.e(-719926698);
                boolean zK7 = composerImplO.k(animatable) | composerImplO.g(f) | ((((i13 & 14) ^ 6) <= 4 && composerImplO.c(z4)) || (i13 & 6) == 4);
                if (((i13 & 896) ^ 384) > 256) {
                }
                zK = zK7 | z3 | composerImplO.k(interaction);
                objF5 = composerImplO.f();
                if (zK) {
                    z6 = z4;
                    objF5 = new ButtonElevation$animateElevation$2$1(animatable, f, z6, buttonElevation3, interaction, null);
                    composerImplO.C(objF5);
                } else {
                    z6 = z4;
                    objF5 = new ButtonElevation$animateElevation$2$1(animatable, f, z6, buttonElevation3, interaction, null);
                    composerImplO.C(objF5);
                }
                z7 = false;
                composerImplO.T(false);
                EffectsKt.c(composerImplO, dp6, (Function2) objF5);
                animationState = animatable.c;
                composerImplO.T(false);
                composerImplO.T(false);
            }
            composerImplO.T(z7);
            if (animationState != null) {
                f2 = ((Dp) animationState.g.getF()).f;
            } else {
                f2 = 0.0f;
            }
            if (buttonElevation3 != null) {
                if (z6) {
                    f4 = buttonElevation3.a;
                } else {
                    f4 = 0.0f;
                }
                f3 = f4;
            } else {
                f3 = 0.0f;
            }
            int i114 = i12;
            composerImpl = composerImplO;
            MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource2;
            SurfaceKt.c(function0, SemanticsModifierKt.b(modifier, false, ButtonKt$Button$2.g), z6, shape, j8, j2, f3, f2, borderStroke3, mutableInteractionSource9, ComposableLambdaKt.b(composerImplO, 956488494, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$Button$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        TextStyle textStyle = MaterialTheme.b(composer2).m;
                        final PaddingValues paddingValues4 = paddingValues2;
                        final Function3 function4 = function3;
                        ProvideContentColorTextStyleKt.a(j2, textStyle, ComposableLambdaKt.b(composer2, 1327513942, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$Button$3.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                Composer composer3 = (Composer) obj3;
                                if ((((Number) obj4).intValue() & 3) == 2 && composer3.r()) {
                                    composer3.v();
                                } else {
                                    Modifier modifierE = PaddingKt.e(SizeKt.a(Modifier.Companion.f, ButtonDefaults.c, ButtonDefaults.d), paddingValues4);
                                    composer3.e(693286680);
                                    MeasurePolicy measurePolicyA = RowKt.a(Arrangement.e, Alignment.Companion.i, composer3);
                                    composer3.e(-1323940314);
                                    int p = composer3.getP();
                                    PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer3.z();
                                    ComposeUiNode.b.getClass();
                                    Function0 function1 = ComposeUiNode.Companion.b;
                                    ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierE);
                                    if (composer3.s() == null) {
                                        ComposablesKt.b();
                                        throw null;
                                    }
                                    composer3.q();
                                    if (composer3.getO()) {
                                        composer3.t(function1);
                                    } else {
                                        composer3.A();
                                    }
                                    Updater.a(composer3, measurePolicyA, ComposeUiNode.Companion.g);
                                    Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                    Function2 function2 = ComposeUiNode.Companion.j;
                                    if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p))) {
                                        e3.t(p, composer3, p, function2);
                                    }
                                    l.w(0, composableLambdaImplC, new SkippableUpdater(composer3), composer3, 2058660585);
                                    function4.g(RowScopeInstance.a, composer3, 6);
                                    composer3.G();
                                    composer3.H();
                                    composer3.G();
                                    composer3.G();
                                }
                                return Unit.a;
                            }
                        }), composer2, 384);
                    }
                    return Unit.a;
                }
            }), composerImpl, (i114 & 8078) | ((i114 << 6) & 234881024) | ((i114 << 3) & 1879048192), 0);
            paddingValues3 = paddingValues2;
            borderStroke2 = borderStroke3;
            mutableInteractionSource3 = mutableInteractionSource9;
            z8 = z6;
            buttonElevation4 = buttonElevation3;
        } else {
            composerImplO.n0();
            i11 = i & 1;
            composer$Companion$Empty$1 = Composer.Companion.a;
            z3 = true;
            if (i11 != 0) {
                if (i17 != 0) {
                    z2 = true;
                }
                if ((i2 & 32) != 0) {
                    composerImplO.e(1827791191);
                    buttonElevation3 = new ButtonElevation(0.0f, 0.0f, 0.0f, 1.0f);
                    composerImplO.T(false);
                    i8 &= -458753;
                } else {
                    buttonElevation3 = buttonElevation2;
                }
                if (i4 != 0) {
                    borderStroke2 = null;
                }
                if (i6 != 0) {
                    paddingValues2 = ButtonDefaults.a;
                }
                if (i9 != 0) {
                    composerImplO.e(823568939);
                    objF = composerImplO.f();
                    if (objF == composer$Companion$Empty$1) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    composerImplO.T(false);
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                borderStroke3 = borderStroke2;
                z4 = z2;
                i12 = i8;
            } else {
                if (i17 != 0) {
                    z2 = true;
                }
                if ((i2 & 32) != 0) {
                    composerImplO.e(1827791191);
                    buttonElevation3 = new ButtonElevation(0.0f, 0.0f, 0.0f, 1.0f);
                    composerImplO.T(false);
                    i8 &= -458753;
                } else {
                    buttonElevation3 = buttonElevation2;
                }
                if (i4 != 0) {
                    borderStroke2 = null;
                }
                if (i6 != 0) {
                    paddingValues2 = ButtonDefaults.a;
                }
                if (i9 != 0) {
                    composerImplO.e(823568939);
                    objF = composerImplO.f();
                    if (objF == composer$Companion$Empty$1) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    composerImplO.T(false);
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                borderStroke3 = borderStroke2;
                z4 = z2;
                i12 = i8;
            }
            composerImplO.U();
            if (z4) {
                j = buttonColors.a;
            } else {
                j = buttonColors.c;
            }
            long j9 = j;
            if (z4) {
                j2 = buttonColors.b;
            } else {
                j2 = buttonColors.d;
            }
            composerImplO.e(823569174);
            if (buttonElevation3 == null) {
                i12 = i12;
                mutableInteractionSource2 = mutableInteractionSource2;
                z6 = z4;
                animationState = null;
                z7 = false;
            } else {
                i13 = ((i12 >> 9) & 896) | ((i12 >> 6) & 14) | ((i12 >> 21) & 112);
                composerImplO.e(-2045116089);
                composerImplO.e(-1312510462);
                composerImplO.e(-719928451);
                objF2 = composerImplO.f();
                if (objF2 == composer$Companion$Empty$1) {
                    objF2 = new SnapshotStateList();
                    composerImplO.C(objF2);
                }
                snapshotStateList = (SnapshotStateList) objF2;
                composerImplO.T(false);
                composerImplO.e(-719928362);
                if (((i13 & 112) ^ 48) <= 32) {
                }
                objF3 = composerImplO.f();
                if (z5) {
                    objF3 = new ButtonElevation$animateElevation$1$1(mutableInteractionSource2, snapshotStateList, null);
                    composerImplO.C(objF3);
                } else {
                    objF3 = new ButtonElevation$animateElevation$1$1(mutableInteractionSource2, snapshotStateList, null);
                    composerImplO.C(objF3);
                }
                composerImplO.T(false);
                EffectsKt.c(composerImplO, mutableInteractionSource2, (Function2) objF3);
                interaction = (Interaction) CollectionsKt.F(snapshotStateList);
                if (!z4) {
                    f = 0.0f;
                } else if (interaction instanceof PressInteraction.Press) {
                    f = buttonElevation3.b;
                } else if (interaction instanceof HoverInteraction.Enter) {
                    f = buttonElevation3.d;
                } else if (interaction instanceof FocusInteraction.Focus) {
                    f = buttonElevation3.c;
                } else {
                    f = buttonElevation3.a;
                }
                composerImplO.e(-719926782);
                objF4 = composerImplO.f();
                if (objF4 == composer$Companion$Empty$1) {
                    objF4 = new Animatable(new Dp(f), VectorConvertersKt.c, null, 12);
                    composerImplO.C(objF4);
                }
                animatable = (Animatable) objF4;
                composerImplO.T(false);
                Dp dp7 = new Dp(f);
                composerImplO.e(-719926698);
                boolean zK8 = composerImplO.k(animatable) | composerImplO.g(f) | ((((i13 & 14) ^ 6) <= 4 && composerImplO.c(z4)) || (i13 & 6) == 4);
                if (((i13 & 896) ^ 384) > 256) {
                }
                zK = zK8 | z3 | composerImplO.k(interaction);
                objF5 = composerImplO.f();
                if (zK) {
                    z6 = z4;
                    objF5 = new ButtonElevation$animateElevation$2$1(animatable, f, z6, buttonElevation3, interaction, null);
                    composerImplO.C(objF5);
                } else {
                    z6 = z4;
                    objF5 = new ButtonElevation$animateElevation$2$1(animatable, f, z6, buttonElevation3, interaction, null);
                    composerImplO.C(objF5);
                }
                z7 = false;
                composerImplO.T(false);
                EffectsKt.c(composerImplO, dp7, (Function2) objF5);
                animationState = animatable.c;
                composerImplO.T(false);
                composerImplO.T(false);
            }
            composerImplO.T(z7);
            if (animationState != null) {
                f2 = ((Dp) animationState.g.getF()).f;
            } else {
                f2 = 0.0f;
            }
            if (buttonElevation3 != null) {
                if (z6) {
                    f4 = buttonElevation3.a;
                } else {
                    f4 = 0.0f;
                }
                f3 = f4;
            } else {
                f3 = 0.0f;
            }
            int i115 = i12;
            composerImpl = composerImplO;
            MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource2;
            SurfaceKt.c(function0, SemanticsModifierKt.b(modifier, false, ButtonKt$Button$2.g), z6, shape, j9, j2, f3, f2, borderStroke3, mutableInteractionSource10, ComposableLambdaKt.b(composerImplO, 956488494, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$Button$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        TextStyle textStyle = MaterialTheme.b(composer2).m;
                        final PaddingValues paddingValues4 = paddingValues2;
                        final Function3 function4 = function3;
                        ProvideContentColorTextStyleKt.a(j2, textStyle, ComposableLambdaKt.b(composer2, 1327513942, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$Button$3.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                Composer composer3 = (Composer) obj3;
                                if ((((Number) obj4).intValue() & 3) == 2 && composer3.r()) {
                                    composer3.v();
                                } else {
                                    Modifier modifierE = PaddingKt.e(SizeKt.a(Modifier.Companion.f, ButtonDefaults.c, ButtonDefaults.d), paddingValues4);
                                    composer3.e(693286680);
                                    MeasurePolicy measurePolicyA = RowKt.a(Arrangement.e, Alignment.Companion.i, composer3);
                                    composer3.e(-1323940314);
                                    int p = composer3.getP();
                                    PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer3.z();
                                    ComposeUiNode.b.getClass();
                                    Function0 function1 = ComposeUiNode.Companion.b;
                                    ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierE);
                                    if (composer3.s() == null) {
                                        ComposablesKt.b();
                                        throw null;
                                    }
                                    composer3.q();
                                    if (composer3.getO()) {
                                        composer3.t(function1);
                                    } else {
                                        composer3.A();
                                    }
                                    Updater.a(composer3, measurePolicyA, ComposeUiNode.Companion.g);
                                    Updater.a(composer3, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                    Function2 function2 = ComposeUiNode.Companion.j;
                                    if (composer3.getO() || !Intrinsics.a(composer3.f(), Integer.valueOf(p))) {
                                        e3.t(p, composer3, p, function2);
                                    }
                                    l.w(0, composableLambdaImplC, new SkippableUpdater(composer3), composer3, 2058660585);
                                    function4.g(RowScopeInstance.a, composer3, 6);
                                    composer3.G();
                                    composer3.H();
                                    composer3.G();
                                    composer3.G();
                                }
                                return Unit.a;
                            }
                        }), composer2, 384);
                    }
                    return Unit.a;
                }
            }), composerImpl, (i115 & 8078) | ((i115 << 6) & 234881024) | ((i115 << 3) & 1879048192), 0);
            paddingValues3 = paddingValues2;
            borderStroke2 = borderStroke3;
            mutableInteractionSource3 = mutableInteractionSource10;
            z8 = z6;
            buttonElevation4 = buttonElevation3;
        }
        recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$Button$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    ButtonKt.a(function0, modifier, z8, shape, buttonColors, buttonElevation4, borderStroke2, paddingValues3, mutableInteractionSource3, function3, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final Function0 function0, final Modifier modifier, boolean z, final Shape shape, final ButtonColors buttonColors, final BorderStroke borderStroke, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        PaddingValues paddingValues2;
        MutableInteractionSource mutableInteractionSource2;
        final boolean z2;
        final PaddingValues paddingValues3;
        final MutableInteractionSource mutableInteractionSource3;
        ComposerImpl composerImplO = composer.o(-1694808287);
        int i2 = i | (composerImplO.k(function0) ? 4 : 2) | (composerImplO.I(modifier) ? 32 : 16) | 384 | (composerImplO.I(shape) ? 2048 : 1024) | (composerImplO.I(buttonColors) ? 16384 : 8192) | 196608 | (composerImplO.I(borderStroke) ? 1048576 : 524288) | 113246208;
        if ((306783379 & i2) == 306783378 && composerImplO.r()) {
            composerImplO.v();
            z2 = z;
            paddingValues3 = paddingValues;
            mutableInteractionSource3 = mutableInteractionSource;
        } else {
            composerImplO.n0();
            if ((i & 1) == 0 || composerImplO.Z()) {
                composerImplO.e(-219967464);
                Object objF = composerImplO.f();
                if (objF == Composer.Companion.a) {
                    objF = InteractionSourceKt.a();
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                paddingValues2 = ButtonDefaults.a;
                mutableInteractionSource2 = (MutableInteractionSource) objF;
                z2 = true;
            } else {
                composerImplO.v();
                z2 = z;
                paddingValues2 = paddingValues;
                mutableInteractionSource2 = mutableInteractionSource;
            }
            composerImplO.U();
            a(function0, modifier, z2, shape, buttonColors, null, borderStroke, paddingValues2, mutableInteractionSource2, composableLambdaImpl, composerImplO, i2 & 2147483646, 0);
            paddingValues3 = paddingValues2;
            mutableInteractionSource3 = mutableInteractionSource2;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(modifier, z2, shape, buttonColors, borderStroke, paddingValues3, mutableInteractionSource3, composableLambdaImpl, i) { // from class: androidx.compose.material3.ButtonKt$OutlinedButton$2
                public final /* synthetic */ Modifier h;
                public final /* synthetic */ boolean i;
                public final /* synthetic */ Shape j;
                public final /* synthetic */ ButtonColors k;
                public final /* synthetic */ BorderStroke l;
                public final /* synthetic */ PaddingValues m;
                public final /* synthetic */ MutableInteractionSource n;
                public final /* synthetic */ ComposableLambdaImpl o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(805306369);
                    ButtonKt.b(this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0119  */
    /* JADX WARN: Code duplicated, block: B:101:0x012b  */
    /* JADX WARN: Code duplicated, block: B:103:0x012e  */
    /* JADX WARN: Code duplicated, block: B:106:0x013f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0175  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0091  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:81:0x00da  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:95:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0110  */
    /* JADX WARN: Code duplicated, block: B:97:0x0113  */
    public static final void c(final Function0 function0, Modifier modifier, boolean z, Shape shape, final ButtonColors buttonColors, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        final Shape shape2;
        ButtonColors buttonColors2;
        int i5;
        int i6;
        int i7;
        PaddingValues paddingValues2;
        int i8;
        int i9;
        ComposableLambdaImpl composableLambdaImpl2;
        Modifier modifier3;
        Shape shapeA;
        Object objF;
        Modifier modifier4;
        Shape shape3;
        MutableInteractionSource mutableInteractionSource2;
        boolean z2;
        ComposerImpl composerImpl;
        final Modifier modifier5;
        final boolean z3;
        final PaddingValues paddingValues3;
        final MutableInteractionSource mutableInteractionSource3;
        RecomposeScopeImpl recomposeScopeImplV;
        int i10;
        int i11;
        ComposerImpl composerImplO = composer.o(-2106428362);
        if ((i & 6) == 0) {
            i3 = (composerImplO.k(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerImplO.I(modifier2) ? 32 : 16;
            }
            i4 = i3 | 384;
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    shape2 = shape;
                    int i13 = composerImplO.I(shape2) ? 2048 : 1024;
                    i4 |= i13;
                } else {
                    shape2 = shape;
                }
                i4 |= i13;
            } else {
                shape2 = shape;
            }
            if ((i & 24576) == 0) {
                buttonColors2 = buttonColors;
                if (composerImplO.I(buttonColors2)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i4 |= i11;
            } else {
                buttonColors2 = buttonColors;
            }
            if ((i2 & 32) != 0) {
                i4 |= 196608;
            } else if ((i & 196608) == 0) {
                if (composerImplO.I(null)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i4 |= i5;
            }
            if ((i2 & 64) != 0) {
                i4 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerImplO.I(null)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                i4 |= i6;
            }
            i7 = i2 & 128;
            if (i7 != 0) {
                if ((12582912 & i) == 0) {
                    paddingValues2 = paddingValues;
                    if (composerImplO.I(paddingValues2)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i4 |= i8;
                }
                i9 = i4 | 100663296;
                if ((805306368 & i) == 0) {
                    composableLambdaImpl2 = composableLambdaImpl;
                    if (composerImplO.k(composableLambdaImpl2)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i9 |= i10;
                } else {
                    composableLambdaImpl2 = composableLambdaImpl;
                }
                if ((306783379 & i9) == 306783378 || !composerImplO.r()) {
                    composerImplO.n0();
                    if ((i & 1) != 0 || composerImplO.Z()) {
                        if (i12 != 0) {
                            modifier3 = Modifier.Companion.f;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i2 & 8) != 0) {
                            composerImplO.e(-349121587);
                            shapeA = ShapesKt.a(ShapeKeyTokens.g, composerImplO);
                            composerImplO.T(false);
                            i9 &= -7169;
                        } else {
                            shapeA = shape2;
                        }
                        if (i7 != 0) {
                            paddingValues2 = ButtonDefaults.b;
                        }
                        composerImplO.e(593745314);
                        objF = composerImplO.f();
                        if (objF == Composer.Companion.a) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        composerImplO.T(false);
                        modifier4 = modifier3;
                        shape3 = shapeA;
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        z2 = true;
                    } else {
                        composerImplO.v();
                        if ((i2 & 8) != 0) {
                            i9 &= -7169;
                        }
                        z2 = z;
                        mutableInteractionSource2 = mutableInteractionSource;
                        modifier4 = modifier2;
                        shape3 = shape2;
                    }
                    PaddingValues paddingValues4 = paddingValues2;
                    composerImplO.U();
                    composerImpl = composerImplO;
                    a(function0, modifier4, z2, shape3, buttonColors2, null, null, paddingValues4, mutableInteractionSource2, composableLambdaImpl2, composerImpl, i9 & 2147483646, 0);
                    modifier5 = modifier4;
                    z3 = z2;
                    shape2 = shape3;
                    paddingValues3 = paddingValues4;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerImplO.v();
                    composerImpl = composerImplO;
                    modifier5 = modifier2;
                    paddingValues3 = paddingValues2;
                    z3 = z;
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$TextButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            ButtonKt.c(function0, modifier5, z3, shape2, buttonColors, paddingValues3, mutableInteractionSource3, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 12582912;
            paddingValues2 = paddingValues;
            i9 = i4 | 100663296;
            if ((805306368 & i) == 0) {
                composableLambdaImpl2 = composableLambdaImpl;
                if (composerImplO.k(composableLambdaImpl2)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i9 |= i10;
            } else {
                composableLambdaImpl2 = composableLambdaImpl;
            }
            if ((306783379 & i9) == 306783378) {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.Companion.f;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 8) != 0) {
                        composerImplO.e(-349121587);
                        shapeA = ShapesKt.a(ShapeKeyTokens.g, composerImplO);
                        composerImplO.T(false);
                        i9 &= -7169;
                    } else {
                        shapeA = shape2;
                    }
                    if (i7 != 0) {
                        paddingValues2 = ButtonDefaults.b;
                    }
                    composerImplO.e(593745314);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    composerImplO.T(false);
                    modifier4 = modifier3;
                    shape3 = shapeA;
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    z2 = true;
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.Companion.f;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 8) != 0) {
                        composerImplO.e(-349121587);
                        shapeA = ShapesKt.a(ShapeKeyTokens.g, composerImplO);
                        composerImplO.T(false);
                        i9 &= -7169;
                    } else {
                        shapeA = shape2;
                    }
                    if (i7 != 0) {
                        paddingValues2 = ButtonDefaults.b;
                    }
                    composerImplO.e(593745314);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    composerImplO.T(false);
                    modifier4 = modifier3;
                    shape3 = shapeA;
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    z2 = true;
                }
                PaddingValues paddingValues5 = paddingValues2;
                composerImplO.U();
                composerImpl = composerImplO;
                a(function0, modifier4, z2, shape3, buttonColors2, null, null, paddingValues5, mutableInteractionSource2, composableLambdaImpl2, composerImpl, i9 & 2147483646, 0);
                modifier5 = modifier4;
                z3 = z2;
                shape2 = shape3;
                paddingValues3 = paddingValues5;
                mutableInteractionSource3 = mutableInteractionSource2;
            } else {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.Companion.f;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 8) != 0) {
                        composerImplO.e(-349121587);
                        shapeA = ShapesKt.a(ShapeKeyTokens.g, composerImplO);
                        composerImplO.T(false);
                        i9 &= -7169;
                    } else {
                        shapeA = shape2;
                    }
                    if (i7 != 0) {
                        paddingValues2 = ButtonDefaults.b;
                    }
                    composerImplO.e(593745314);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    composerImplO.T(false);
                    modifier4 = modifier3;
                    shape3 = shapeA;
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    z2 = true;
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.Companion.f;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 8) != 0) {
                        composerImplO.e(-349121587);
                        shapeA = ShapesKt.a(ShapeKeyTokens.g, composerImplO);
                        composerImplO.T(false);
                        i9 &= -7169;
                    } else {
                        shapeA = shape2;
                    }
                    if (i7 != 0) {
                        paddingValues2 = ButtonDefaults.b;
                    }
                    composerImplO.e(593745314);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    composerImplO.T(false);
                    modifier4 = modifier3;
                    shape3 = shapeA;
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    z2 = true;
                }
                PaddingValues paddingValues6 = paddingValues2;
                composerImplO.U();
                composerImpl = composerImplO;
                a(function0, modifier4, z2, shape3, buttonColors2, null, null, paddingValues6, mutableInteractionSource2, composableLambdaImpl2, composerImpl, i9 & 2147483646, 0);
                modifier5 = modifier4;
                z3 = z2;
                shape2 = shape3;
                paddingValues3 = paddingValues6;
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$TextButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        ButtonKt.c(function0, modifier5, z3, shape2, buttonColors, paddingValues3, mutableInteractionSource3, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i3 | 384;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                shape2 = shape;
                if (composerImplO.I(shape2)) {
                }
                i4 |= i13;
            } else {
                shape2 = shape;
            }
            i4 |= i13;
        } else {
            shape2 = shape;
        }
        if ((i & 24576) == 0) {
            buttonColors2 = buttonColors;
            if (composerImplO.I(buttonColors2)) {
                i11 = 16384;
            } else {
                i11 = 8192;
            }
            i4 |= i11;
        } else {
            buttonColors2 = buttonColors;
        }
        if ((i2 & 32) != 0) {
            i4 |= 196608;
        } else if ((i & 196608) == 0) {
            if (composerImplO.I(null)) {
                i5 = 131072;
            } else {
                i5 = 65536;
            }
            i4 |= i5;
        }
        if ((i2 & 64) != 0) {
            i4 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (composerImplO.I(null)) {
                i6 = 1048576;
            } else {
                i6 = 524288;
            }
            i4 |= i6;
        }
        i7 = i2 & 128;
        if (i7 != 0) {
            if ((12582912 & i) == 0) {
                paddingValues2 = paddingValues;
                if (composerImplO.I(paddingValues2)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i4 |= i8;
            }
            i9 = i4 | 100663296;
            if ((805306368 & i) == 0) {
                composableLambdaImpl2 = composableLambdaImpl;
                if (composerImplO.k(composableLambdaImpl2)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i9 |= i10;
            } else {
                composableLambdaImpl2 = composableLambdaImpl;
            }
            if ((306783379 & i9) == 306783378) {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.Companion.f;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 8) != 0) {
                        composerImplO.e(-349121587);
                        shapeA = ShapesKt.a(ShapeKeyTokens.g, composerImplO);
                        composerImplO.T(false);
                        i9 &= -7169;
                    } else {
                        shapeA = shape2;
                    }
                    if (i7 != 0) {
                        paddingValues2 = ButtonDefaults.b;
                    }
                    composerImplO.e(593745314);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    composerImplO.T(false);
                    modifier4 = modifier3;
                    shape3 = shapeA;
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    z2 = true;
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.Companion.f;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 8) != 0) {
                        composerImplO.e(-349121587);
                        shapeA = ShapesKt.a(ShapeKeyTokens.g, composerImplO);
                        composerImplO.T(false);
                        i9 &= -7169;
                    } else {
                        shapeA = shape2;
                    }
                    if (i7 != 0) {
                        paddingValues2 = ButtonDefaults.b;
                    }
                    composerImplO.e(593745314);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    composerImplO.T(false);
                    modifier4 = modifier3;
                    shape3 = shapeA;
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    z2 = true;
                }
                PaddingValues paddingValues7 = paddingValues2;
                composerImplO.U();
                composerImpl = composerImplO;
                a(function0, modifier4, z2, shape3, buttonColors2, null, null, paddingValues7, mutableInteractionSource2, composableLambdaImpl2, composerImpl, i9 & 2147483646, 0);
                modifier5 = modifier4;
                z3 = z2;
                shape2 = shape3;
                paddingValues3 = paddingValues7;
                mutableInteractionSource3 = mutableInteractionSource2;
            } else {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.Companion.f;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 8) != 0) {
                        composerImplO.e(-349121587);
                        shapeA = ShapesKt.a(ShapeKeyTokens.g, composerImplO);
                        composerImplO.T(false);
                        i9 &= -7169;
                    } else {
                        shapeA = shape2;
                    }
                    if (i7 != 0) {
                        paddingValues2 = ButtonDefaults.b;
                    }
                    composerImplO.e(593745314);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    composerImplO.T(false);
                    modifier4 = modifier3;
                    shape3 = shapeA;
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    z2 = true;
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.Companion.f;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 8) != 0) {
                        composerImplO.e(-349121587);
                        shapeA = ShapesKt.a(ShapeKeyTokens.g, composerImplO);
                        composerImplO.T(false);
                        i9 &= -7169;
                    } else {
                        shapeA = shape2;
                    }
                    if (i7 != 0) {
                        paddingValues2 = ButtonDefaults.b;
                    }
                    composerImplO.e(593745314);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    composerImplO.T(false);
                    modifier4 = modifier3;
                    shape3 = shapeA;
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    z2 = true;
                }
                PaddingValues paddingValues8 = paddingValues2;
                composerImplO.U();
                composerImpl = composerImplO;
                a(function0, modifier4, z2, shape3, buttonColors2, null, null, paddingValues8, mutableInteractionSource2, composableLambdaImpl2, composerImpl, i9 & 2147483646, 0);
                modifier5 = modifier4;
                z3 = z2;
                shape2 = shape3;
                paddingValues3 = paddingValues8;
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$TextButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        ButtonKt.c(function0, modifier5, z3, shape2, buttonColors, paddingValues3, mutableInteractionSource3, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 12582912;
        paddingValues2 = paddingValues;
        i9 = i4 | 100663296;
        if ((805306368 & i) == 0) {
            composableLambdaImpl2 = composableLambdaImpl;
            if (composerImplO.k(composableLambdaImpl2)) {
                i10 = 536870912;
            } else {
                i10 = 268435456;
            }
            i9 |= i10;
        } else {
            composableLambdaImpl2 = composableLambdaImpl;
        }
        if ((306783379 & i9) == 306783378) {
            composerImplO.n0();
            if ((i & 1) != 0) {
                if (i12 != 0) {
                    modifier3 = Modifier.Companion.f;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 8) != 0) {
                    composerImplO.e(-349121587);
                    shapeA = ShapesKt.a(ShapeKeyTokens.g, composerImplO);
                    composerImplO.T(false);
                    i9 &= -7169;
                } else {
                    shapeA = shape2;
                }
                if (i7 != 0) {
                    paddingValues2 = ButtonDefaults.b;
                }
                composerImplO.e(593745314);
                objF = composerImplO.f();
                if (objF == Composer.Companion.a) {
                    objF = InteractionSourceKt.a();
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                modifier4 = modifier3;
                shape3 = shapeA;
                mutableInteractionSource2 = (MutableInteractionSource) objF;
                z2 = true;
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.Companion.f;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 8) != 0) {
                    composerImplO.e(-349121587);
                    shapeA = ShapesKt.a(ShapeKeyTokens.g, composerImplO);
                    composerImplO.T(false);
                    i9 &= -7169;
                } else {
                    shapeA = shape2;
                }
                if (i7 != 0) {
                    paddingValues2 = ButtonDefaults.b;
                }
                composerImplO.e(593745314);
                objF = composerImplO.f();
                if (objF == Composer.Companion.a) {
                    objF = InteractionSourceKt.a();
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                modifier4 = modifier3;
                shape3 = shapeA;
                mutableInteractionSource2 = (MutableInteractionSource) objF;
                z2 = true;
            }
            PaddingValues paddingValues9 = paddingValues2;
            composerImplO.U();
            composerImpl = composerImplO;
            a(function0, modifier4, z2, shape3, buttonColors2, null, null, paddingValues9, mutableInteractionSource2, composableLambdaImpl2, composerImpl, i9 & 2147483646, 0);
            modifier5 = modifier4;
            z3 = z2;
            shape2 = shape3;
            paddingValues3 = paddingValues9;
            mutableInteractionSource3 = mutableInteractionSource2;
        } else {
            composerImplO.n0();
            if ((i & 1) != 0) {
                if (i12 != 0) {
                    modifier3 = Modifier.Companion.f;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 8) != 0) {
                    composerImplO.e(-349121587);
                    shapeA = ShapesKt.a(ShapeKeyTokens.g, composerImplO);
                    composerImplO.T(false);
                    i9 &= -7169;
                } else {
                    shapeA = shape2;
                }
                if (i7 != 0) {
                    paddingValues2 = ButtonDefaults.b;
                }
                composerImplO.e(593745314);
                objF = composerImplO.f();
                if (objF == Composer.Companion.a) {
                    objF = InteractionSourceKt.a();
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                modifier4 = modifier3;
                shape3 = shapeA;
                mutableInteractionSource2 = (MutableInteractionSource) objF;
                z2 = true;
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.Companion.f;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 8) != 0) {
                    composerImplO.e(-349121587);
                    shapeA = ShapesKt.a(ShapeKeyTokens.g, composerImplO);
                    composerImplO.T(false);
                    i9 &= -7169;
                } else {
                    shapeA = shape2;
                }
                if (i7 != 0) {
                    paddingValues2 = ButtonDefaults.b;
                }
                composerImplO.e(593745314);
                objF = composerImplO.f();
                if (objF == Composer.Companion.a) {
                    objF = InteractionSourceKt.a();
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                modifier4 = modifier3;
                shape3 = shapeA;
                mutableInteractionSource2 = (MutableInteractionSource) objF;
                z2 = true;
            }
            PaddingValues paddingValues10 = paddingValues2;
            composerImplO.U();
            composerImpl = composerImplO;
            a(function0, modifier4, z2, shape3, buttonColors2, null, null, paddingValues10, mutableInteractionSource2, composableLambdaImpl2, composerImpl, i9 & 2147483646, 0);
            modifier5 = modifier4;
            z3 = z2;
            shape2 = shape3;
            paddingValues3 = paddingValues10;
            mutableInteractionSource3 = mutableInteractionSource2;
        }
        recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ButtonKt$TextButton$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    ButtonKt.c(function0, modifier5, z3, shape2, buttonColors, paddingValues3, mutableInteractionSource3, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }
}

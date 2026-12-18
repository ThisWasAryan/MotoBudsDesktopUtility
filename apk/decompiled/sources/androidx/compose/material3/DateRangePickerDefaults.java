package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import defpackage.l;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalMaterial3Api
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/DateRangePickerDefaults;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@Stable
@SourceDebugExtension
public final class DateRangePickerDefaults {
    /* JADX WARN: Code duplicated, block: B:102:0x015a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x015c  */
    /* JADX WARN: Code duplicated, block: B:104:0x015e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0161  */
    /* JADX WARN: Code duplicated, block: B:109:0x0175  */
    /* JADX WARN: Code duplicated, block: B:111:0x0179  */
    /* JADX WARN: Code duplicated, block: B:112:0x017c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0180  */
    /* JADX WARN: Code duplicated, block: B:115:0x0196  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:124:0x0228  */
    /* JADX WARN: Code duplicated, block: B:125:0x022c  */
    /* JADX WARN: Code duplicated, block: B:128:0x023f  */
    /* JADX WARN: Code duplicated, block: B:130:0x024d  */
    /* JADX WARN: Code duplicated, block: B:133:0x025e  */
    /* JADX WARN: Code duplicated, block: B:134:0x029c  */
    /* JADX WARN: Code duplicated, block: B:137:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f7  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(final Long l, final Long l2, final int i, final DatePickerFormatter datePickerFormatter, final Modifier modifier, final String str, final String str2, final ComposableLambdaImpl composableLambdaImpl, final ComposableLambdaImpl composableLambdaImpl2, Composer composer, final int i2, final int i3) {
        int i4;
        boolean z;
        String str3;
        String strA;
        boolean z2;
        final String str4;
        final String str5;
        boolean zI;
        Object objF;
        int i5;
        Function0 function0;
        Function2 function2;
        boolean z3;
        boolean z4;
        ComposerImpl composerImpl;
        boolean z5;
        boolean z6;
        ComposerImpl composerImpl2;
        ComposableLambdaImpl composableLambdaImpl3 = ComposableSingletons$DateRangePickerKt.a;
        ComposerImpl composerImplO = composer.o(-820363420);
        if ((i2 & 6) == 0) {
            i4 = (composerImplO.I(l) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerImplO.I(l2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerImplO.h(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= (i2 & 4096) == 0 ? composerImplO.I(datePickerFormatter) : composerImplO.k(datePickerFormatter) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerImplO.I(modifier) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= composerImplO.I(str) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= composerImplO.I(str2) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= composerImplO.k(composableLambdaImpl) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= composerImplO.k(composableLambdaImpl2) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i4 |= composerImplO.k(composableLambdaImpl3) ? 536870912 : 268435456;
        }
        int i6 = i4;
        if ((i6 & 306783379) == 306783378 && (i3 & 1) == 0 && composerImplO.r()) {
            composerImplO.v();
            composerImpl2 = composerImplO;
        } else {
            Locale localeA = ActualAndroid_androidKt.a(composerImplO);
            String strA2 = datePickerFormatter.a(l, localeA, false);
            String strA3 = datePickerFormatter.a(l2, localeA, false);
            String strA4 = datePickerFormatter.a(l, localeA, true);
            composerImplO.e(-1212631660);
            String strA5 = "";
            if (strA4 == null) {
                if (i == 0) {
                    composerImplO.e(-1212631439);
                    strA4 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_picker_no_selection_description, composerImplO);
                    z = false;
                    composerImplO.T(false);
                } else {
                    z = false;
                    if (i == 1) {
                        composerImplO.e(-1212631354);
                        strA4 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_input_no_input_description, composerImplO);
                        composerImplO.T(false);
                    } else {
                        composerImplO.e(1063135767);
                        composerImplO.T(false);
                        str3 = "";
                    }
                    composerImplO.T(z);
                    strA = datePickerFormatter.a(l2, localeA, true);
                    composerImplO.e(-1212631233);
                    if (strA == null) {
                        if (i == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            composerImplO.e(-1212631014);
                            strA5 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_picker_no_selection_description, composerImplO);
                            z2 = false;
                            composerImplO.T(false);
                        } else {
                            z2 = false;
                            if (i == 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                composerImplO.e(-1212630929);
                                String strA6 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_input_no_input_description, composerImplO);
                                composerImplO.T(false);
                                strA = strA6;
                            } else {
                                composerImplO.e(1063148942);
                                composerImplO.T(false);
                            }
                            composerImplO.T(z2);
                            str4 = str + ": " + str3;
                            str5 = str2 + ": " + strA;
                            composerImplO.e(-1212630615);
                            zI = composerImplO.I(str4) | composerImplO.I(str5);
                            objF = composerImplO.f();
                            if (zI || objF == Composer.Companion.a) {
                                objF = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object i(Object obj) {
                                        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                                        SemanticsPropertiesKt.m(semanticsPropertyReceiver, 0);
                                        SemanticsPropertiesKt.k(semanticsPropertyReceiver, str4 + ", " + str5);
                                        return Unit.a;
                                    }
                                };
                                composerImplO.C(objF);
                            }
                            composerImplO.T(false);
                            Modifier modifierA = SemanticsModifierKt.a(modifier, (Function1) objF);
                            Arrangement.SpacedAligned spacedAlignedG = Arrangement.g(4.0f);
                            composerImplO.e(693286680);
                            MeasurePolicy measurePolicyA = RowKt.a(spacedAlignedG, Alignment.Companion.i, composerImplO);
                            composerImplO.e(-1323940314);
                            i5 = composerImplO.P;
                            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
                            ComposeUiNode.b.getClass();
                            function0 = ComposeUiNode.Companion.b;
                            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierA);
                            composerImplO.q();
                            if (composerImplO.O) {
                                composerImplO.t(function0);
                            } else {
                                composerImplO.A();
                            }
                            Updater.a(composerImplO, measurePolicyA, ComposeUiNode.Companion.g);
                            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
                            function2 = ComposeUiNode.Companion.j;
                            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i5))) {
                                l.v(i5, composerImplO, i5, function2);
                            }
                            l.x(0, composableLambdaImplC, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
                            if (strA2 != null) {
                                composerImplO.e(1922100124);
                                z3 = false;
                                z4 = true;
                                TextKt.b(strA2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerImplO, 0, 0, 131070);
                                ComposerImpl composerImpl3 = composerImplO;
                                composerImpl3.T(false);
                                composerImpl = composerImpl3;
                            } else {
                                ComposerImpl composerImpl4 = composerImplO;
                                z3 = false;
                                z4 = true;
                                composerImpl4.e(1922100193);
                                composableLambdaImpl.invoke(composerImpl4, Integer.valueOf((i6 >> 21) & 14));
                                composerImpl4.T(false);
                                composerImpl = composerImpl4;
                            }
                            composableLambdaImpl3.invoke(composerImpl, Integer.valueOf((i6 >> 27) & 14));
                            if (strA3 != null) {
                                composerImpl.e(1922100319);
                                TextKt.b(strA3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerImpl, 0, 0, 131070);
                                composerImpl.T(z3);
                            } else {
                                composerImpl.e(1922100386);
                                composableLambdaImpl2.invoke(composerImpl, Integer.valueOf((i6 >> 24) & 14));
                                composerImpl.T(z3);
                            }
                            l.z(composerImpl, z3, z4, z3, z3);
                            composerImpl2 = composerImpl;
                        }
                        strA = strA5;
                    } else {
                        z2 = false;
                    }
                    composerImplO.T(z2);
                    str4 = str + ": " + str3;
                    str5 = str2 + ": " + strA;
                    composerImplO.e(-1212630615);
                    zI = composerImplO.I(str4) | composerImplO.I(str5);
                    objF = composerImplO.f();
                    if (zI) {
                        objF = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj) {
                                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                                SemanticsPropertiesKt.m(semanticsPropertyReceiver, 0);
                                SemanticsPropertiesKt.k(semanticsPropertyReceiver, str4 + ", " + str5);
                                return Unit.a;
                            }
                        };
                        composerImplO.C(objF);
                    } else {
                        objF = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj) {
                                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                                SemanticsPropertiesKt.m(semanticsPropertyReceiver, 0);
                                SemanticsPropertiesKt.k(semanticsPropertyReceiver, str4 + ", " + str5);
                                return Unit.a;
                            }
                        };
                        composerImplO.C(objF);
                    }
                    composerImplO.T(false);
                    Modifier modifierA2 = SemanticsModifierKt.a(modifier, (Function1) objF);
                    Arrangement.SpacedAligned spacedAlignedG2 = Arrangement.g(4.0f);
                    composerImplO.e(693286680);
                    MeasurePolicy measurePolicyA2 = RowKt.a(spacedAlignedG2, Alignment.Companion.i, composerImplO);
                    composerImplO.e(-1323940314);
                    i5 = composerImplO.P;
                    PersistentCompositionLocalMap persistentCompositionLocalMapO2 = composerImplO.O();
                    ComposeUiNode.b.getClass();
                    function0 = ComposeUiNode.Companion.b;
                    ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierA2);
                    composerImplO.q();
                    if (composerImplO.O) {
                        composerImplO.t(function0);
                    } else {
                        composerImplO.A();
                    }
                    Updater.a(composerImplO, measurePolicyA2, ComposeUiNode.Companion.g);
                    Updater.a(composerImplO, persistentCompositionLocalMapO2, ComposeUiNode.Companion.f);
                    function2 = ComposeUiNode.Companion.j;
                    if (composerImplO.O) {
                        l.v(i5, composerImplO, i5, function2);
                    } else {
                        l.v(i5, composerImplO, i5, function2);
                    }
                    l.x(0, composableLambdaImplC2, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
                    if (strA2 != null) {
                        composerImplO.e(1922100124);
                        z3 = false;
                        z4 = true;
                        TextKt.b(strA2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerImplO, 0, 0, 131070);
                        ComposerImpl composerImpl5 = composerImplO;
                        composerImpl5.T(false);
                        composerImpl = composerImpl5;
                    } else {
                        ComposerImpl composerImpl6 = composerImplO;
                        z3 = false;
                        z4 = true;
                        composerImpl6.e(1922100193);
                        composableLambdaImpl.invoke(composerImpl6, Integer.valueOf((i6 >> 21) & 14));
                        composerImpl6.T(false);
                        composerImpl = composerImpl6;
                    }
                    composableLambdaImpl3.invoke(composerImpl, Integer.valueOf((i6 >> 27) & 14));
                    if (strA3 != null) {
                        composerImpl.e(1922100319);
                        TextKt.b(strA3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerImpl, 0, 0, 131070);
                        composerImpl.T(z3);
                    } else {
                        composerImpl.e(1922100386);
                        composableLambdaImpl2.invoke(composerImpl, Integer.valueOf((i6 >> 24) & 14));
                        composerImpl.T(z3);
                    }
                    l.z(composerImpl, z3, z4, z3, z3);
                    composerImpl2 = composerImpl;
                }
            } else {
                z = false;
            }
            str3 = strA4;
            composerImplO.T(z);
            strA = datePickerFormatter.a(l2, localeA, true);
            composerImplO.e(-1212631233);
            if (strA == null) {
                if (i == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    composerImplO.e(-1212631014);
                    strA5 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_picker_no_selection_description, composerImplO);
                    z2 = false;
                    composerImplO.T(false);
                } else {
                    z2 = false;
                    if (i == 1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        composerImplO.e(-1212630929);
                        String strA7 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_input_no_input_description, composerImplO);
                        composerImplO.T(false);
                        strA = strA7;
                    } else {
                        composerImplO.e(1063148942);
                        composerImplO.T(false);
                    }
                    composerImplO.T(z2);
                    str4 = str + ": " + str3;
                    str5 = str2 + ": " + strA;
                    composerImplO.e(-1212630615);
                    zI = composerImplO.I(str4) | composerImplO.I(str5);
                    objF = composerImplO.f();
                    if (zI) {
                        objF = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj) {
                                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                                SemanticsPropertiesKt.m(semanticsPropertyReceiver, 0);
                                SemanticsPropertiesKt.k(semanticsPropertyReceiver, str4 + ", " + str5);
                                return Unit.a;
                            }
                        };
                        composerImplO.C(objF);
                    } else {
                        objF = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj) {
                                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                                SemanticsPropertiesKt.m(semanticsPropertyReceiver, 0);
                                SemanticsPropertiesKt.k(semanticsPropertyReceiver, str4 + ", " + str5);
                                return Unit.a;
                            }
                        };
                        composerImplO.C(objF);
                    }
                    composerImplO.T(false);
                    Modifier modifierA3 = SemanticsModifierKt.a(modifier, (Function1) objF);
                    Arrangement.SpacedAligned spacedAlignedG3 = Arrangement.g(4.0f);
                    composerImplO.e(693286680);
                    MeasurePolicy measurePolicyA3 = RowKt.a(spacedAlignedG3, Alignment.Companion.i, composerImplO);
                    composerImplO.e(-1323940314);
                    i5 = composerImplO.P;
                    PersistentCompositionLocalMap persistentCompositionLocalMapO3 = composerImplO.O();
                    ComposeUiNode.b.getClass();
                    function0 = ComposeUiNode.Companion.b;
                    ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(modifierA3);
                    composerImplO.q();
                    if (composerImplO.O) {
                        composerImplO.t(function0);
                    } else {
                        composerImplO.A();
                    }
                    Updater.a(composerImplO, measurePolicyA3, ComposeUiNode.Companion.g);
                    Updater.a(composerImplO, persistentCompositionLocalMapO3, ComposeUiNode.Companion.f);
                    function2 = ComposeUiNode.Companion.j;
                    if (composerImplO.O) {
                        l.v(i5, composerImplO, i5, function2);
                    } else {
                        l.v(i5, composerImplO, i5, function2);
                    }
                    l.x(0, composableLambdaImplC3, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
                    if (strA2 != null) {
                        composerImplO.e(1922100124);
                        z3 = false;
                        z4 = true;
                        TextKt.b(strA2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerImplO, 0, 0, 131070);
                        ComposerImpl composerImpl7 = composerImplO;
                        composerImpl7.T(false);
                        composerImpl = composerImpl7;
                    } else {
                        ComposerImpl composerImpl8 = composerImplO;
                        z3 = false;
                        z4 = true;
                        composerImpl8.e(1922100193);
                        composableLambdaImpl.invoke(composerImpl8, Integer.valueOf((i6 >> 21) & 14));
                        composerImpl8.T(false);
                        composerImpl = composerImpl8;
                    }
                    composableLambdaImpl3.invoke(composerImpl, Integer.valueOf((i6 >> 27) & 14));
                    if (strA3 != null) {
                        composerImpl.e(1922100319);
                        TextKt.b(strA3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerImpl, 0, 0, 131070);
                        composerImpl.T(z3);
                    } else {
                        composerImpl.e(1922100386);
                        composableLambdaImpl2.invoke(composerImpl, Integer.valueOf((i6 >> 24) & 14));
                        composerImpl.T(z3);
                    }
                    l.z(composerImpl, z3, z4, z3, z3);
                    composerImpl2 = composerImpl;
                }
                strA = strA5;
            } else {
                z2 = false;
            }
            composerImplO.T(z2);
            str4 = str + ": " + str3;
            str5 = str2 + ": " + strA;
            composerImplO.e(-1212630615);
            zI = composerImplO.I(str4) | composerImplO.I(str5);
            objF = composerImplO.f();
            if (zI) {
                objF = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                        SemanticsPropertiesKt.m(semanticsPropertyReceiver, 0);
                        SemanticsPropertiesKt.k(semanticsPropertyReceiver, str4 + ", " + str5);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            } else {
                objF = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                        SemanticsPropertiesKt.m(semanticsPropertyReceiver, 0);
                        SemanticsPropertiesKt.k(semanticsPropertyReceiver, str4 + ", " + str5);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            Modifier modifierA4 = SemanticsModifierKt.a(modifier, (Function1) objF);
            Arrangement.SpacedAligned spacedAlignedG4 = Arrangement.g(4.0f);
            composerImplO.e(693286680);
            MeasurePolicy measurePolicyA4 = RowKt.a(spacedAlignedG4, Alignment.Companion.i, composerImplO);
            composerImplO.e(-1323940314);
            i5 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO4 = composerImplO.O();
            ComposeUiNode.b.getClass();
            function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC4 = LayoutKt.c(modifierA4);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyA4, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO4, ComposeUiNode.Companion.f);
            function2 = ComposeUiNode.Companion.j;
            if (composerImplO.O) {
                l.v(i5, composerImplO, i5, function2);
            } else {
                l.v(i5, composerImplO, i5, function2);
            }
            l.x(0, composableLambdaImplC4, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
            if (strA2 != null) {
                composerImplO.e(1922100124);
                z3 = false;
                z4 = true;
                TextKt.b(strA2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerImplO, 0, 0, 131070);
                ComposerImpl composerImpl9 = composerImplO;
                composerImpl9.T(false);
                composerImpl = composerImpl9;
            } else {
                ComposerImpl composerImpl10 = composerImplO;
                z3 = false;
                z4 = true;
                composerImpl10.e(1922100193);
                composableLambdaImpl.invoke(composerImpl10, Integer.valueOf((i6 >> 21) & 14));
                composerImpl10.T(false);
                composerImpl = composerImpl10;
            }
            composableLambdaImpl3.invoke(composerImpl, Integer.valueOf((i6 >> 27) & 14));
            if (strA3 != null) {
                composerImpl.e(1922100319);
                TextKt.b(strA3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerImpl, 0, 0, 131070);
                composerImpl.T(z3);
            } else {
                composerImpl.e(1922100386);
                composableLambdaImpl2.invoke(composerImpl, Integer.valueOf((i6 >> 24) & 14));
                composerImpl.T(z3);
            }
            l.z(composerImpl, z3, z4, z3, z3);
            composerImpl2 = composerImpl;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl2.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(this) { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$6
                public final /* synthetic */ DateRangePickerDefaults g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                    ComposableLambdaImpl composableLambdaImpl4 = ComposableSingletons$DateRangePickerKt.a;
                    this.g = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    ((Number) obj2).intValue();
                    ComposableLambdaImpl composableLambdaImpl4 = ComposableSingletons$DateRangePickerKt.a;
                    this.g.a(l, l2, i, datePickerFormatter, modifier, str, str2, composableLambdaImpl, composableLambdaImpl2, composer2, RecomposeScopeImplKt.a(i2 | 1), RecomposeScopeImplKt.a(i3));
                    return Unit.a;
                }
            };
        }
    }
}

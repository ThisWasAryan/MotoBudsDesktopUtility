package androidx.compose.foundation.text2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableDefaults;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.AndroidCursorHandle_androidKt;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.HeightInLinesModifierKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.TextFieldSizeKt;
import androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt;
import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.foundation.text.selection.SelectionHandleAnchor;
import androidx.compose.foundation.text.selection.SelectionHandleInfo;
import androidx.compose.foundation.text.selection.SelectionHandlesKt;
import androidx.compose.foundation.text2.input.CodepointTransformation;
import androidx.compose.foundation.text2.input.InputTransformation;
import androidx.compose.foundation.text2.input.SingleLineCodepointTransformation;
import androidx.compose.foundation.text2.input.TextFieldLineLimits;
import androidx.compose.foundation.text2.input.TextFieldState;
import androidx.compose.foundation.text2.input.internal.TextFieldCoreModifier;
import androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifier;
import androidx.compose.foundation.text2.input.internal.TextFieldTextLayoutModifier;
import androidx.compose.foundation.text2.input.internal.TextLayoutState;
import androidx.compose.foundation.text2.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState;
import androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.e3;
import defpackage.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002¨\u0006\u0002²\u0006\u000e\u0010\u0001\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/text/input/TextFieldValue;", "valueWithSelection", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BasicTextField2Kt {
    public static final TextFieldDecorator a = null;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v33 */
    public static final void a(final TextFieldState textFieldState, final Modifier modifier, final boolean z, final boolean z2, final InputTransformation inputTransformation, final TextStyle textStyle, final KeyboardOptions keyboardOptions, final KeyboardActions keyboardActions, final TextFieldLineLimits textFieldLineLimits, final Function2 function2, final MutableInteractionSource mutableInteractionSource, final Brush brush, final CodepointTransformation codepointTransformation, final TextFieldDecorator textFieldDecorator, final ScrollState scrollState, Composer composer, final int i, final int i2) {
        int i3;
        boolean z3;
        int i4;
        ?? r4;
        MutableInteractionSource mutableInteractionSource2;
        CodepointTransformation codepointTransformation2;
        Object textFieldSelectionState;
        TextLayoutState textLayoutState;
        ComposerImpl composerImpl;
        ComposerImpl composerImpl2;
        ComposerImpl composerImplO = composer.o(437246650);
        if ((i & 14) == 0) {
            i3 = (composerImplO.I(textFieldState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= composerImplO.I(modifier) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= composerImplO.c(z) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            z3 = z2;
            i3 |= composerImplO.c(z3) ? 2048 : 1024;
        } else {
            z3 = z2;
        }
        if ((i & 57344) == 0) {
            i3 |= composerImplO.I(inputTransformation) ? 16384 : 8192;
        }
        if ((i & 458752) == 0) {
            i3 |= composerImplO.I(textStyle) ? 131072 : 65536;
        }
        if ((i & 3670016) == 0) {
            i3 |= composerImplO.I(keyboardOptions) ? 1048576 : 524288;
        }
        if ((i & 29360128) == 0) {
            i3 |= composerImplO.I(keyboardActions) ? 8388608 : 4194304;
        }
        if ((i & 234881024) == 0) {
            i3 |= composerImplO.I(textFieldLineLimits) ? 67108864 : 33554432;
        }
        if ((i & 1879048192) == 0) {
            i3 |= composerImplO.k(function2) ? 536870912 : 268435456;
        }
        if ((i2 & 14) == 0) {
            i4 = (composerImplO.I(mutableInteractionSource) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 112) == 0) {
            i4 |= composerImplO.I(brush) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i4 |= composerImplO.I(codepointTransformation) ? 256 : 128;
        }
        if ((i2 & 7168) == 0) {
            i4 |= composerImplO.I(textFieldDecorator) ? 2048 : 1024;
        }
        if ((i2 & 57344) == 0) {
            i4 |= composerImplO.I(scrollState) ? 16384 : 8192;
        }
        if ((1533916891 & i3) == 306783378 && (46811 & i4) == 9362 && composerImplO.r()) {
            composerImplO.v();
            composerImpl2 = composerImplO;
        } else {
            composerImplO.n0();
            if ((i & 1) != 0 && !composerImplO.Z()) {
                composerImplO.v();
            }
            composerImplO.U();
            final Density density = (Density) composerImplO.w(CompositionLocalsKt.e);
            LayoutDirection layoutDirection = (LayoutDirection) composerImplO.w(CompositionLocalsKt.k);
            WindowInfo windowInfo = (WindowInfo) composerImplO.w(CompositionLocalsKt.q);
            final boolean zA = Intrinsics.a(textFieldLineLimits, TextFieldLineLimits.SingleLine.a);
            composerImplO.e(-957633428);
            Object obj = Composer.Companion.a;
            if (mutableInteractionSource == null) {
                composerImplO.e(-492369756);
                Object objF = composerImplO.f();
                if (objF == obj) {
                    objF = InteractionSourceKt.a();
                    composerImplO.C(objF);
                }
                r4 = 0;
                composerImplO.T(false);
                mutableInteractionSource2 = (MutableInteractionSource) objF;
            } else {
                r4 = 0;
                mutableInteractionSource2 = mutableInteractionSource;
            }
            composerImplO.T(r4);
            final Orientation orientation = zA ? Orientation.g : Orientation.f;
            final boolean zBooleanValue = ((Boolean) FocusInteractionKt.a(mutableInteractionSource2, composerImplO, r4).getF()).booleanValue();
            final boolean zA2 = windowInfo.a();
            composerImplO.e(1618982084);
            boolean zI = composerImplO.I(textFieldState) | composerImplO.I(inputTransformation) | composerImplO.I(codepointTransformation);
            Object objF2 = composerImplO.f();
            if (zI || objF2 == obj) {
                if (codepointTransformation == null) {
                    codepointTransformation2 = zA ? SingleLineCodepointTransformation.f : null;
                } else {
                    codepointTransformation2 = codepointTransformation;
                }
                objF2 = new TransformedTextFieldState(textFieldState, inputTransformation, codepointTransformation2);
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            final TransformedTextFieldState transformedTextFieldState = (TransformedTextFieldState) objF2;
            composerImplO.e(1157296644);
            boolean zI2 = composerImplO.I(transformedTextFieldState);
            Object objF3 = composerImplO.f();
            if (zI2 || objF3 == obj) {
                objF3 = new TextLayoutState();
                composerImplO.C(objF3);
            }
            composerImplO.T(false);
            TextLayoutState textLayoutState2 = (TextLayoutState) objF3;
            composerImplO.e(1157296644);
            boolean zI3 = composerImplO.I(transformedTextFieldState);
            Object objF4 = composerImplO.f();
            if (zI3 || objF4 == obj) {
                ComposerImpl composerImpl3 = composerImplO;
                textFieldSelectionState = new TextFieldSelectionState(transformedTextFieldState, textLayoutState2, density, z, z3, zBooleanValue && zA2);
                textLayoutState = textLayoutState2;
                composerImpl3.C(textFieldSelectionState);
                composerImpl = composerImpl3;
            } else {
                textFieldSelectionState = objF4;
                composerImpl = composerImplO;
                textLayoutState = textLayoutState2;
            }
            composerImpl.T(false);
            final TextFieldSelectionState textFieldSelectionState2 = (TextFieldSelectionState) textFieldSelectionState;
            final HapticFeedback hapticFeedback = (HapticFeedback) composerImpl.w(CompositionLocalsKt.i);
            final ClipboardManager clipboardManager = (ClipboardManager) composerImpl.w(CompositionLocalsKt.d);
            final TextToolbar textToolbar = (TextToolbar) composerImpl.w(CompositionLocalsKt.n);
            composerImpl.J(new Function0<Unit>() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    TextFieldSelectionState textFieldSelectionState3 = textFieldSelectionState2;
                    boolean z4 = z;
                    if (!z4) {
                        textFieldSelectionState3.r();
                    }
                    textFieldSelectionState3.g = hapticFeedback;
                    textFieldSelectionState3.i = clipboardManager;
                    textFieldSelectionState3.h = textToolbar;
                    textFieldSelectionState3.c = density;
                    textFieldSelectionState3.d = z4;
                    textFieldSelectionState3.e = z2;
                    return Unit.a;
                }
            });
            EffectsKt.b(textFieldSelectionState2, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$4
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj2) {
                    final TextFieldSelectionState textFieldSelectionState3 = textFieldSelectionState2;
                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$4$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public final void b() {
                            TextFieldSelectionState textFieldSelectionState4 = textFieldSelectionState3;
                            textFieldSelectionState4.r();
                            textFieldSelectionState4.h = null;
                            textFieldSelectionState4.i = null;
                            textFieldSelectionState4.g = null;
                        }
                    };
                }
            }, composerImpl);
            final TextLayoutState textLayoutState3 = textLayoutState;
            Modifier modifierB = ScrollableKt.b(FocusableKt.a(mutableInteractionSource2, modifier.K(new TextFieldDecoratorModifier(transformedTextFieldState, textLayoutState3, textFieldSelectionState2, inputTransformation, z, z2, keyboardOptions, keyboardActions, zA)), z), scrollState, orientation, null, z && scrollState.d.f() > 0 && textFieldSelectionState2.m() == null, ScrollableDefaults.c(layoutDirection, orientation, false), null, mutableInteractionSource2);
            composerImpl.e(733328855);
            MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, true, composerImpl);
            composerImpl.e(-1323940314);
            int i5 = composerImpl.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImpl.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierB);
            composerImpl.q();
            if (composerImpl.O) {
                composerImpl.t(function0);
            } else {
                composerImpl.A();
            }
            Updater.a(composerImpl, measurePolicyC, ComposeUiNode.Companion.g);
            Updater.a(composerImpl, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Function2 function3 = ComposeUiNode.Companion.j;
            if (composerImpl.O || !Intrinsics.a(composerImpl.f(), Integer.valueOf(i5))) {
                l.v(i5, composerImpl, i5, function3);
            }
            l.x(0, composableLambdaImplC, new SkippableUpdater(composerImpl), composerImpl, 2058660585);
            (textFieldDecorator == null ? BasicTextField2Kt$DefaultTextFieldDecorator$1.a : textFieldDecorator).a(ComposableLambdaKt.b(composerImpl, 1476233751, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$5$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Composer composer2 = (Composer) obj2;
                    if ((((Number) obj3).intValue() & 11) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        int i6 = textFieldLineLimits instanceof TextFieldLineLimits.MultiLine ? Integer.MAX_VALUE : 1;
                        Modifier modifierE = SizeKt.e(Modifier.Companion.f, ((Dp) textLayoutState3.g.getF()).f, 2);
                        TextStyle textStyle2 = textStyle;
                        Modifier modifierB2 = ClipKt.b(TextFieldSizeKt.a(HeightInLinesModifierKt.a(modifierE, textStyle2, 1, i6), textStyle2));
                        boolean z4 = zA2;
                        boolean z5 = zBooleanValue;
                        boolean z6 = z5 && z4;
                        boolean z7 = z2;
                        boolean z8 = z;
                        Modifier modifierK = modifierB2.K(new TextFieldCoreModifier(z6, textLayoutState3, transformedTextFieldState, textFieldSelectionState2, brush, z8 && !z7, scrollState, orientation));
                        composer2.e(733328855);
                        MeasurePolicy measurePolicyC2 = BoxKt.c(Alignment.Companion.a, true, composer2);
                        composer2.e(-1323940314);
                        int p = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                        ComposeUiNode.b.getClass();
                        Function0 function1 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierK);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            composer2.t(function1);
                        } else {
                            composer2.A();
                        }
                        Updater.a(composer2, measurePolicyC2, ComposeUiNode.Companion.g);
                        Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                        Function2 function4 = ComposeUiNode.Companion.j;
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                            e3.t(p, composer2, p, function4);
                        }
                        composableLambdaImplC2.g(new SkippableUpdater(composer2), composer2, 0);
                        composer2.e(2058660585);
                        BoxKt.a(new TextFieldTextLayoutModifier(textLayoutState3, transformedTextFieldState, textStyle, zA, function2), composer2, 0);
                        composer2.e(-39277302);
                        if (z8 && z5 && z4) {
                            TextFieldSelectionState textFieldSelectionState3 = textFieldSelectionState2;
                            if (((Boolean) textFieldSelectionState3.j.getF()).booleanValue()) {
                                BasicTextField2Kt.c(textFieldSelectionState3, composer2, 8);
                                if (!z7) {
                                    BasicTextField2Kt.b(textFieldSelectionState3, composer2, 8);
                                }
                            }
                        }
                        composer2.G();
                        composer2.G();
                        composer2.H();
                        composer2.G();
                        composer2.G();
                    }
                    return Unit.a;
                }
            }), composerImpl, 6);
            l.z(composerImpl, false, true, false, false);
            composerImpl2 = composerImpl;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl2.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$BasicTextField2$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Number) obj3).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    int iA2 = RecomposeScopeImplKt.a(i2);
                    BasicTextField2Kt.a(textFieldState, modifier, z, z2, inputTransformation, textStyle, keyboardOptions, keyboardActions, textFieldLineLimits, function2, mutableInteractionSource, brush, codepointTransformation, textFieldDecorator, scrollState, (Composer) obj2, iA, iA2);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final TextFieldSelectionState textFieldSelectionState, Composer composer, final int i) {
        ComposerImpl composerImplO = composer.o(773754631);
        final TextFieldHandleState textFieldHandleState = (TextFieldHandleState) textFieldSelectionState.r.getF();
        if (textFieldHandleState.a) {
            long j = textFieldHandleState.b;
            composerImplO.e(-949361180);
            boolean zI = composerImplO.I(textFieldHandleState);
            Object objF = composerImplO.f();
            if (zI || objF == Composer.Companion.a) {
                objF = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$TextFieldCursorHandle$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        ((SemanticsPropertyReceiver) obj).b(SelectionHandlesKt.a, new SelectionHandleInfo(Handle.f, textFieldHandleState.b, SelectionHandleAnchor.g, true));
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            AndroidCursorHandle_androidKt.a(j, SuspendingPointerInputFilterKt.a(SemanticsModifierKt.b(Modifier.Companion.f, false, (Function1) objF), textFieldSelectionState, new BasicTextField2Kt$TextFieldCursorHandle$2(textFieldSelectionState, null)), composerImplO, 384);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(i) { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$TextFieldCursorHandle$3
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(9);
                    BasicTextField2Kt.b(this.g, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(final TextFieldSelectionState textFieldSelectionState, Composer composer, final int i) {
        ComposerImpl composerImplO = composer.o(-1194626330);
        TextFieldHandleState textFieldHandleState = (TextFieldHandleState) textFieldSelectionState.u.getF();
        composerImplO.e(-1453543870);
        boolean z = textFieldHandleState.a;
        Modifier.Companion companion = Modifier.Companion.f;
        if (z) {
            AndroidSelectionHandles_androidKt.b(new OffsetProvider() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$TextFieldSelectionHandles$1
                @Override // androidx.compose.foundation.text.selection.OffsetProvider
                public final long b() {
                    return ((TextFieldHandleState) textFieldSelectionState.u.getF()).b;
                }
            }, true, textFieldHandleState.c, textFieldHandleState.d, SuspendingPointerInputFilterKt.a(companion, textFieldSelectionState, new BasicTextField2Kt$TextFieldSelectionHandles$2(textFieldSelectionState, null)), composerImplO, 48);
        }
        composerImplO.T(false);
        TextFieldHandleState textFieldHandleState2 = (TextFieldHandleState) textFieldSelectionState.v.getF();
        if (textFieldHandleState2.a) {
            AndroidSelectionHandles_androidKt.b(new OffsetProvider() { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$TextFieldSelectionHandles$3
                @Override // androidx.compose.foundation.text.selection.OffsetProvider
                public final long b() {
                    return ((TextFieldHandleState) textFieldSelectionState.v.getF()).b;
                }
            }, false, textFieldHandleState2.c, textFieldHandleState2.d, SuspendingPointerInputFilterKt.a(companion, textFieldSelectionState, new BasicTextField2Kt$TextFieldSelectionHandles$4(textFieldSelectionState, null)), composerImplO, 48);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(i) { // from class: androidx.compose.foundation.text2.BasicTextField2Kt$TextFieldSelectionHandles$5
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(9);
                    BasicTextField2Kt.c(this.g, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }
}

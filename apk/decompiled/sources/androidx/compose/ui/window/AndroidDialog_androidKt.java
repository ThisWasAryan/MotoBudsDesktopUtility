package androidx.compose.ui.window;

import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.j;
import defpackage.l;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002¨\u0006\u0004²\u0006\u0017\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00028\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "currentContent", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidDialog_androidKt {
    public static final void a(Function0 function0, DialogProperties dialogProperties, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        int i2;
        final Function0 function1;
        final DialogProperties dialogProperties2;
        Object obj;
        ComposerImpl composerImplO = composer.o(-2032877254);
        if ((i & 14) == 0) {
            i2 = (composerImplO.k(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImplO.I(dialogProperties) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl) ? 256 : 128;
        }
        if ((i2 & 731) == 146 && composerImplO.r()) {
            composerImplO.v();
            function1 = function0;
            dialogProperties2 = dialogProperties;
        } else {
            View view = (View) composerImplO.w(AndroidCompositionLocals_androidKt.f);
            Density density = (Density) composerImplO.w(CompositionLocalsKt.e);
            final LayoutDirection layoutDirection = (LayoutDirection) composerImplO.w(CompositionLocalsKt.k);
            CompositionContext compositionContextC = ComposablesKt.c(composerImplO);
            final MutableState mutableStateJ = SnapshotStateKt.j(composableLambdaImpl, composerImplO);
            UUID uuid = (UUID) RememberSaveableKt.b(new Object[0], null, AndroidDialog_androidKt$Dialog$dialogId$1.g, composerImplO, 6);
            composerImplO.e(511388516);
            boolean zI = composerImplO.I(view) | composerImplO.I(density);
            Object objF = composerImplO.f();
            if (zI || objF == Composer.Companion.a) {
                function1 = function0;
                dialogProperties2 = dialogProperties;
                DialogWrapper dialogWrapper = new DialogWrapper(function1, dialogProperties2, view, layoutDirection, density, uuid);
                ComposableLambdaImpl composableLambdaImpl2 = new ComposableLambdaImpl(488261145, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1

                    /* JADX INFO: renamed from: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                        public static final AnonymousClass1 g = new AnonymousClass1(1);

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj) {
                            KProperty[] kPropertyArr = SemanticsPropertiesKt.a;
                            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.r;
                            Unit unit = Unit.a;
                            ((SemanticsPropertyReceiver) obj).b(semanticsPropertyKey, unit);
                            return unit;
                        }
                    }

                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Composer composer2 = (Composer) obj2;
                        if ((((Number) obj3).intValue() & 11) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            Modifier modifierB = SemanticsModifierKt.b(Modifier.Companion.f, false, AnonymousClass1.g);
                            final MutableState mutableState = mutableStateJ;
                            AndroidDialog_androidKt.b(modifierB, ComposableLambdaKt.b(composer2, -533674951, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.2
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    Composer composer3 = (Composer) obj4;
                                    if ((((Number) obj5).intValue() & 11) == 2 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        ((Function2) mutableState.getF()).invoke(composer3, 0);
                                    }
                                    return Unit.a;
                                }
                            }), composer2, 48);
                        }
                        return Unit.a;
                    }
                }, true);
                DialogLayout dialogLayout = dialogWrapper.l;
                dialogLayout.setParentCompositionContext(compositionContextC);
                dialogLayout.o.setValue(composableLambdaImpl2);
                dialogLayout.q = true;
                if (dialogLayout.parentContext == null && !dialogLayout.isAttachedToWindow()) {
                    j.m("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
                    return;
                } else {
                    dialogLayout.d();
                    composerImplO.C(dialogWrapper);
                    obj = dialogWrapper;
                }
            } else {
                dialogProperties2 = dialogProperties;
                obj = objF;
                function1 = function0;
            }
            composerImplO.T(false);
            final DialogWrapper dialogWrapper2 = (DialogWrapper) obj;
            EffectsKt.b(dialogWrapper2, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj2) {
                    final DialogWrapper dialogWrapper3 = dialogWrapper2;
                    dialogWrapper3.show();
                    return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public final void b() {
                            DialogWrapper dialogWrapper4 = dialogWrapper3;
                            dialogWrapper4.dismiss();
                            dialogWrapper4.l.c();
                        }
                    };
                }
            }, composerImplO);
            composerImplO.J(new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    dialogWrapper2.f(function1, dialogProperties2, layoutDirection);
                    return Unit.a;
                }
            });
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Number) obj3).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    AndroidDialog_androidKt.a(function1, dialogProperties2, composableLambdaImpl, (Composer) obj2, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final Modifier modifier, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        int i2;
        ComposerImpl composerImplO = composer.o(-1177876616);
        if ((i & 14) == 0) {
            i2 = (composerImplO.I(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.e(-1323940314);
            int i3 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifier);
            int i4 = (((((i2 << 3) & 112) | (((i2 >> 3) & 14) | 384)) << 9) & 7168) | 6;
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, AndroidDialog_androidKt$DialogLayout$1.a, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Function2 function2 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i3))) {
                l.v(i3, composerImplO, i3, function2);
            }
            l.x(0, composableLambdaImplC, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
            composableLambdaImpl.invoke(composerImplO, Integer.valueOf((i4 >> 9) & 14));
            composerImplO.T(false);
            composerImplO.T(true);
            composerImplO.T(false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$DialogLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    AndroidDialog_androidKt.b(modifier, composableLambdaImpl, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }
}

package androidx.compose.material3.internal;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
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
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import com.motorola.motobuds.R;
import defpackage.e3;
import defpackage.l;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$6 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ PopupPositionProvider g;
    public final /* synthetic */ ComposableLambdaImpl h;
    public final /* synthetic */ int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$6(PopupPositionProvider popupPositionProvider, ComposableLambdaImpl composableLambdaImpl, int i) {
        super(2);
        this.g = popupPositionProvider;
        this.h = composableLambdaImpl;
        this.i = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.runtime.Composer, androidx.compose.runtime.ComposerImpl] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v9, types: [boolean, int] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        boolean z;
        boolean z2;
        Object obj3;
        ?? r5;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.i | 1);
        ?? O = ((Composer) obj).o(-727958629);
        if ((iA & 6) == 0) {
            i = (O.k(null) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i2 = iA & 48;
        PopupPositionProvider popupPositionProvider = this.g;
        if (i2 == 0) {
            i |= O.I(popupPositionProvider) ? 32 : 16;
        }
        int i3 = iA & 384;
        ComposableLambdaImpl composableLambdaImpl = this.h;
        if (i3 == 0) {
            i |= O.k(composableLambdaImpl) ? 256 : 128;
        }
        if ((i & 147) == 146 && O.r()) {
            O.v();
        } else {
            View view = (View) O.w(AndroidCompositionLocals_androidKt.f);
            Density density = (Density) O.w(CompositionLocalsKt.e);
            final LayoutDirection layoutDirection = (LayoutDirection) O.w(CompositionLocalsKt.k);
            Object systemService = ((Context) O.w(AndroidCompositionLocals_androidKt.b)).getSystemService("accessibility");
            AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
            CompositionContext compositionContextC = ComposablesKt.c(O);
            final MutableState mutableStateJ = SnapshotStateKt.j(composableLambdaImpl, O);
            UUID uuid = (UUID) RememberSaveableKt.b(new Object[0], null, ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupId$1.g, O, 6);
            O.e(-246571105);
            boolean zI = O.I(accessibilityManager);
            Object objF = O.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (zI || objF == composer$Companion$Empty$1) {
                AccessibilityManager accessibilityManager2 = accessibilityManager;
                if (accessibilityManager2 == null || !accessibilityManager2.isTouchExplorationEnabled()) {
                    z = false;
                    z2 = false;
                } else {
                    z = false;
                    z2 = true;
                }
                final PopupLayout popupLayout = new PopupLayout(view, popupPositionProvider, z2, density, uuid);
                ComposableLambdaImpl composableLambdaImpl2 = new ComposableLambdaImpl(-493861435, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupLayout$1$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupLayout$1$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class AnonymousClass1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                        public static final AnonymousClass1 g = new AnonymousClass1(1);

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj) {
                            KProperty[] kPropertyArr = SemanticsPropertiesKt.a;
                            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.q;
                            Unit unit = Unit.a;
                            ((SemanticsPropertyReceiver) obj).b(semanticsPropertyKey, unit);
                            return unit;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        Composer composer = (Composer) obj4;
                        if ((((Number) obj5).intValue() & 3) == 2 && composer.r()) {
                            composer.v();
                        } else {
                            Modifier modifierB = SemanticsModifierKt.b(Modifier.Companion.f, false, AnonymousClass1.g);
                            composer.e(-2041182010);
                            final PopupLayout popupLayout2 = popupLayout;
                            boolean zK = composer.k(popupLayout2);
                            Object objF2 = composer.f();
                            if (zK || objF2 == Composer.Companion.a) {
                                objF2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupLayout$1$1$1$2$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object i(Object obj6) {
                                        IntSize intSize = new IntSize(((IntSize) obj6).a);
                                        PopupLayout popupLayout3 = popupLayout2;
                                        popupLayout3.t.setValue(intSize);
                                        popupLayout3.i();
                                        return Unit.a;
                                    }
                                };
                                composer.C(objF2);
                            }
                            composer.G();
                            Modifier modifierA = AlphaKt.a(OnRemeasuredModifierKt.a(modifierB, (Function1) objF2), ((Boolean) popupLayout2.u.getF()).booleanValue() ? 1.0f : 0.0f);
                            final MutableState mutableState = mutableStateJ;
                            ComposableLambdaImpl composableLambdaImplB = ComposableLambdaKt.b(composer, 1824588059, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupLayout$1$1$1.3
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj6, Object obj7) {
                                    Composer composer2 = (Composer) obj6;
                                    if ((((Number) obj7).intValue() & 3) == 2 && composer2.r()) {
                                        composer2.v();
                                    } else {
                                        ((Function2) mutableState.getF()).invoke(composer2, 0);
                                    }
                                    return Unit.a;
                                }
                            });
                            composer.e(437877758);
                            composer.e(-1323940314);
                            int p = composer.getP();
                            PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer.z();
                            ComposeUiNode.b.getClass();
                            Function0 function0 = ComposeUiNode.Companion.b;
                            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierA);
                            if (composer.s() == null) {
                                ComposablesKt.b();
                                throw null;
                            }
                            composer.q();
                            if (composer.getO()) {
                                composer.t(function0);
                            } else {
                                composer.A();
                            }
                            Updater.a(composer, ExposedDropdownMenuPopup_androidKt$SimpleStack$1.a, ComposeUiNode.Companion.g);
                            Updater.a(composer, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                            Function2 function2 = ComposeUiNode.Companion.j;
                            if (composer.getO() || !Intrinsics.a(composer.f(), Integer.valueOf(p))) {
                                e3.t(p, composer, p, function2);
                            }
                            l.w(0, composableLambdaImplC, new SkippableUpdater(composer), composer, 2058660585);
                            composableLambdaImplB.invoke(composer, 6);
                            composer.G();
                            composer.H();
                            composer.G();
                            composer.G();
                        }
                        return Unit.a;
                    }
                }, true);
                popupLayout.setParentCompositionContext(compositionContextC);
                popupLayout.x.setValue(composableLambdaImpl2);
                popupLayout.y = true;
                O.C(popupLayout);
                r5 = z;
                obj3 = popupLayout;
            } else {
                obj3 = objF;
                composer$Companion$Empty$1 = composer$Companion$Empty$1;
                r5 = 0;
            }
            final PopupLayout popupLayout2 = (PopupLayout) obj3;
            O.T(r5);
            O.e(-246570114);
            int i4 = i & 14;
            int i5 = (O.k(popupLayout2) ? 1 : 0) | (i4 == 4 ? 1 : r5) | (O.I(layoutDirection) ? 1 : 0);
            Object objF2 = O.f();
            Object obj4 = objF2;
            if (i5 != 0 || objF2 == composer$Companion$Empty$1) {
                Function1<DisposableEffectScope, DisposableEffectResult> function1 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj5) {
                        final PopupLayout popupLayout3 = popupLayout2;
                        popupLayout3.p.addView(popupLayout3, popupLayout3.q);
                        popupLayout3.h(layoutDirection);
                        return new DisposableEffectResult() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public final void b() {
                                PopupLayout popupLayout4 = popupLayout3;
                                popupLayout4.c();
                                popupLayout4.setTag(R.id.view_tree_lifecycle_owner, null);
                                popupLayout4.n.getViewTreeObserver().removeOnGlobalLayoutListener(popupLayout4);
                                popupLayout4.p.removeViewImmediate(popupLayout4);
                            }
                        };
                    }
                };
                O.C(function1);
                obj4 = function1;
            }
            O.T(r5);
            EffectsKt.b(popupLayout2, (Function1) obj4, O);
            O.e(-246569778);
            int i6 = (O.k(popupLayout2) ? 1 : 0) | (i4 == 4 ? 1 : r5) | (O.I(layoutDirection) ? 1 : 0);
            Object objF3 = O.f();
            Object obj5 = objF3;
            if (i6 != 0 || objF3 == composer$Companion$Empty$1) {
                Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        popupLayout2.h(layoutDirection);
                        return Unit.a;
                    }
                };
                O.C(function0);
                obj5 = function0;
            }
            O.T(r5);
            O.J((Function0) obj5);
            O.e(-246569371);
            boolean zK = O.k(popupLayout2);
            Object objF4 = O.f();
            Object obj6 = objF4;
            if (zK || objF4 == composer$Companion$Empty$1) {
                Function1<LayoutCoordinates, Unit> function2 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$4$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj7) {
                        LayoutCoordinates layoutCoordinatesB = ((LayoutCoordinates) obj7).B();
                        layoutCoordinatesB.getClass();
                        long jA = layoutCoordinatesB.a();
                        long jE = layoutCoordinatesB.e(Offset.b);
                        IntRect intRectA = IntRectKt.a(IntOffsetKt.a(MathKt.b(Offset.d(jE)), MathKt.b(Offset.e(jE))), jA);
                        PopupLayout popupLayout3 = popupLayout2;
                        popupLayout3.s.setValue(intRectA);
                        popupLayout3.i();
                        return Unit.a;
                    }
                };
                O.C(function2);
                obj6 = function2;
            }
            O.T(r5);
            Modifier modifierA = OnGloballyPositionedModifierKt.a(Modifier.Companion.f, (Function1) obj6);
            O.e(-246568902);
            boolean zK2 = O.k(popupLayout2) | O.I(layoutDirection);
            Object objF5 = O.f();
            Object obj7 = objF5;
            if (zK2 || objF5 == composer$Companion$Empty$1) {
                MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$5$1

                    /* JADX INFO: renamed from: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$5$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    final class AnonymousClass1 extends Lambda implements Function1<Placeable.PlacementScope, Unit> {
                        public static final AnonymousClass1 g = new AnonymousClass1(1);

                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object i(Object obj) {
                            return Unit.a;
                        }
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final MeasureResult a(MeasureScope measureScope, List list, long j) {
                        popupLayout2.r = layoutDirection;
                        return measureScope.V(0, 0, EmptyMap.f, AnonymousClass1.g);
                    }
                };
                O.C(measurePolicy);
                obj7 = measurePolicy;
            }
            MeasurePolicy measurePolicy2 = (MeasurePolicy) obj7;
            O.T(r5);
            O.e(-1323940314);
            int i7 = O.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = O.O();
            ComposeUiNode.b.getClass();
            Function0 function3 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierA);
            O.q();
            if (O.O) {
                O.t(function3);
            } else {
                O.A();
            }
            Updater.a(O, measurePolicy2, ComposeUiNode.Companion.g);
            Updater.a(O, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Function2 function4 = ComposeUiNode.Companion.j;
            if (O.O || !Intrinsics.a(O.f(), Integer.valueOf(i7))) {
                l.v(i7, O, i7, function4);
            }
            l.x(r5, composableLambdaImplC, new SkippableUpdater(O), O, 2058660585);
            O.T(r5);
            O.T(true);
            O.T(r5);
        }
        RecomposeScopeImpl recomposeScopeImplV = O.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$6(popupPositionProvider, composableLambdaImpl, iA);
        }
        return Unit.a;
    }
}

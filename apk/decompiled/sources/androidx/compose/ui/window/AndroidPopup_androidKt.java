package androidx.compose.ui.window;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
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
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002¨\u0006\u0004²\u0006\u0017\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00028\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "currentContent", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidPopup_androidKt {
    public static final DynamicProvidableCompositionLocal a = new DynamicProvidableCompositionLocal(AndroidPopup_androidKt$LocalPopupTestTag$1.g);

    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:47:0x00be  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:51:0x0141  */
    /* JADX WARN: Code duplicated, block: B:52:0x0145  */
    /* JADX WARN: Code duplicated, block: B:55:0x0158  */
    /* JADX WARN: Code duplicated, block: B:57:0x0166  */
    /* JADX WARN: Code duplicated, block: B:61:0x0184  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to calculate best type for var: r10v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v0 ??, new type: androidx.compose.runtime.ComposerImpl
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v0 ??, new type: androidx.compose.runtime.ComposerImpl
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r21v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r21v0 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r21v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r21v0 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r21v0 androidx.compose.runtime.Composer, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 5 more
     */
    public static final void a(PopupPositionProvider popupPositionProvider, Function0 function0, final PopupProperties popupProperties, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i, final int i2) {
        int i3;
        Function0 function1;
        Function0 function2;
        View view;
        Density density;
        final String str;
        CompositionContext compositionContextC;
        final MutableState mutableStateJ;
        UUID uuid;
        Object objF;
        Function0 function3;
        int i4;
        Function0 function4;
        Function2 function5;
        final Function0 function6;
        RecomposeScopeImpl recomposeScopeImplV;
        int i5;
        int i6;
        final PopupPositionProvider popupPositionProvider2 = popupPositionProvider;
        ComposerImpl composerImplO = composer.o(-830247068);
        if ((i & 14) == 0) {
            i3 = (composerImplO.I(popupPositionProvider2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 112) == 0) {
                function1 = function0;
                i3 |= composerImplO.k(function1) ? 32 : 16;
            }
            if ((i & 896) == 0) {
                if (composerImplO.I(popupProperties)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i3 |= i6;
            }
            if ((i & 7168) == 0) {
                if (composerImplO.k(composableLambdaImpl)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 5851) == 1170 || !composerImplO.r()) {
                if (i7 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                view = (View) composerImplO.w(AndroidCompositionLocals_androidKt.f);
                density = (Density) composerImplO.w(CompositionLocalsKt.e);
                str = (String) composerImplO.w(a);
                final LayoutDirection layoutDirection = (LayoutDirection) composerImplO.w(CompositionLocalsKt.k);
                compositionContextC = ComposablesKt.c(composerImplO);
                mutableStateJ = SnapshotStateKt.j(composableLambdaImpl, composerImplO);
                uuid = (UUID) RememberSaveableKt.b(new Object[0], null, AndroidPopup_androidKt$Popup$popupId$1.g, composerImplO, 6);
                composerImplO.e(-492369756);
                objF = composerImplO.f();
                if (objF == Composer.Companion.a) {
                    Function0 function7 = function2;
                    final PopupLayout popupLayout = new PopupLayout(function7, popupProperties, str, view, density, popupPositionProvider2, uuid);
                    function3 = function7;
                    popupPositionProvider2 = popupPositionProvider2;
                    popupLayout.i(compositionContextC, new ComposableLambdaImpl(1302892335, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1

                        /* JADX INFO: renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$1, reason: invalid class name */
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
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer2 = (Composer) obj;
                            if ((((Number) obj2).intValue() & 11) == 2 && composer2.r()) {
                                composer2.v();
                            } else {
                                Modifier modifierB = SemanticsModifierKt.b(Modifier.Companion.f, false, AnonymousClass1.g);
                                final PopupLayout popupLayout2 = popupLayout;
                                Modifier modifierA = AlphaKt.a(OnRemeasuredModifierKt.a(modifierB, new Function1<IntSize, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.2
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object i(Object obj3) {
                                        IntSize intSize = new IntSize(((IntSize) obj3).a);
                                        PopupLayout popupLayout3 = popupLayout2;
                                        popupLayout3.m1setPopupContentSizefhxjrPA(intSize);
                                        popupLayout3.m();
                                        return Unit.a;
                                    }
                                }), popupLayout2.getCanCalculatePosition() ? 1.0f : 0.0f);
                                final MutableState mutableState = mutableStateJ;
                                ComposableLambdaImpl composableLambdaImplB = ComposableLambdaKt.b(composer2, 606497925, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.3
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj3, Object obj4) {
                                        Composer composer3 = (Composer) obj3;
                                        if ((((Number) obj4).intValue() & 11) == 2 && composer3.r()) {
                                            composer3.v();
                                        } else {
                                            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = AndroidPopup_androidKt.a;
                                            ((Function2) mutableState.getF()).invoke(composer3, 0);
                                        }
                                        return Unit.a;
                                    }
                                });
                                composer2.e(1406149896);
                                composer2.e(-1323940314);
                                int p = composer2.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                                ComposeUiNode.b.getClass();
                                Function0 function8 = ComposeUiNode.Companion.b;
                                ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierA);
                                if (composer2.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer2.q();
                                if (composer2.getO()) {
                                    composer2.t(function8);
                                } else {
                                    composer2.A();
                                }
                                Updater.a(composer2, AndroidPopup_androidKt$SimpleStack$1.a, ComposeUiNode.Companion.g);
                                Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                Function2 function9 = ComposeUiNode.Companion.j;
                                if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                                    e3.t(p, composer2, p, function9);
                                }
                                l.w(0, composableLambdaImplC, new SkippableUpdater(composer2), composer2, 2058660585);
                                composableLambdaImplB.invoke(composer2, 6);
                                composer2.G();
                                composer2.H();
                                composer2.G();
                                composer2.G();
                            }
                            return Unit.a;
                        }
                    }, true));
                    composerImplO.C(popupLayout);
                    objF = popupLayout;
                } else {
                    function3 = function2;
                }
                composerImplO.T(r2);
                final PopupLayout popupLayout2 = (PopupLayout) objF;
                final Function0 function8 = function3;
                EffectsKt.b(popupLayout2, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        final PopupLayout popupLayout3 = popupLayout2;
                        popupLayout3.s.addView(popupLayout3, popupLayout3.params);
                        popupLayout3.j(function8, popupProperties, str, layoutDirection);
                        return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public final void b() {
                                PopupLayout popupLayout4 = popupLayout3;
                                popupLayout4.c();
                                popupLayout4.setTag(R.id.view_tree_lifecycle_owner, null);
                                popupLayout4.s.removeViewImmediate(popupLayout4);
                            }
                        };
                    }
                }, composerImplO);
                composerImplO.J(new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        popupLayout2.j(function8, popupProperties, str, layoutDirection);
                        return Unit.a;
                    }
                });
                EffectsKt.b(popupPositionProvider2, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        PopupPositionProvider popupPositionProvider3 = popupPositionProvider2;
                        PopupLayout popupLayout3 = popupLayout2;
                        popupLayout3.setPositionProvider(popupPositionProvider3);
                        popupLayout3.m();
                        return new AndroidPopup_androidKt$Popup$4$invoke$$inlined$onDispose$1();
                    }
                }, composerImplO);
                EffectsKt.c(composerImplO, popupLayout2, new AndroidPopup_androidKt$Popup$5(popupLayout2, null));
                Modifier modifierA = OnGloballyPositionedModifierKt.a(Modifier.Companion.f, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        LayoutCoordinates layoutCoordinatesB = ((LayoutCoordinates) obj).B();
                        layoutCoordinatesB.getClass();
                        popupLayout2.l(layoutCoordinatesB);
                        return Unit.a;
                    }
                });
                MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8

                    /* JADX INFO: renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1, reason: invalid class name */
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
                        popupLayout2.setParentLayoutDirection(layoutDirection);
                        return measureScope.V(0, 0, EmptyMap.f, AnonymousClass1.g);
                    }
                };
                composerImplO.e(-1323940314);
                i4 = composerImplO.P;
                PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
                ComposeUiNode.b.getClass();
                function4 = ComposeUiNode.Companion.b;
                ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierA);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function4);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicy, ComposeUiNode.Companion.g);
                Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
                function5 = ComposeUiNode.Companion.j;
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i4))) {
                    l.v(i4, composerImplO, i4, function5);
                }
                l.x(0, composableLambdaImplC, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
                composerImplO.T(false);
                composerImplO.T(true);
                composerImplO.T(false);
                function6 = function8;
            } else {
                composerImplO.v();
                function6 = function1;
            }
            recomposeScopeImplV = composerImplO.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        AndroidPopup_androidKt.a(popupPositionProvider2, function6, popupProperties, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 48;
        function1 = function0;
        if ((i & 896) == 0) {
            if (composerImplO.I(popupProperties)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i3 |= i6;
        }
        if ((i & 7168) == 0) {
            if (composerImplO.k(composableLambdaImpl)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i3 |= i5;
        }
        if ((i3 & 5851) == 1170) {
            if (i7 != 0) {
                function2 = null;
            } else {
                function2 = function1;
            }
            view = (View) composerImplO.w(AndroidCompositionLocals_androidKt.f);
            density = (Density) composerImplO.w(CompositionLocalsKt.e);
            str = (String) composerImplO.w(a);
            final LayoutDirection layoutDirection2 = (LayoutDirection) composerImplO.w(CompositionLocalsKt.k);
            compositionContextC = ComposablesKt.c(composerImplO);
            mutableStateJ = SnapshotStateKt.j(composableLambdaImpl, composerImplO);
            uuid = (UUID) RememberSaveableKt.b(new Object[0], null, AndroidPopup_androidKt$Popup$popupId$1.g, composerImplO, 6);
            composerImplO.e(-492369756);
            objF = composerImplO.f();
            if (objF == Composer.Companion.a) {
                Function0 function9 = function2;
                final PopupLayout popupLayout3 = new PopupLayout(function9, popupProperties, str, view, density, popupPositionProvider2, uuid);
                function3 = function9;
                popupPositionProvider2 = popupPositionProvider2;
                popupLayout3.i(compositionContextC, new ComposableLambdaImpl(1302892335, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1

                    /* JADX INFO: renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$1, reason: invalid class name */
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
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        if ((((Number) obj2).intValue() & 11) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            Modifier modifierB = SemanticsModifierKt.b(Modifier.Companion.f, false, AnonymousClass1.g);
                            final PopupLayout popupLayout4 = popupLayout3;
                            Modifier modifierA2 = AlphaKt.a(OnRemeasuredModifierKt.a(modifierB, new Function1<IntSize, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.2
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj3) {
                                    IntSize intSize = new IntSize(((IntSize) obj3).a);
                                    PopupLayout popupLayout5 = popupLayout4;
                                    popupLayout5.m1setPopupContentSizefhxjrPA(intSize);
                                    popupLayout5.m();
                                    return Unit.a;
                                }
                            }), popupLayout4.getCanCalculatePosition() ? 1.0f : 0.0f);
                            final MutableState mutableState = mutableStateJ;
                            ComposableLambdaImpl composableLambdaImplB = ComposableLambdaKt.b(composer2, 606497925, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.3
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj3, Object obj4) {
                                    Composer composer3 = (Composer) obj3;
                                    if ((((Number) obj4).intValue() & 11) == 2 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = AndroidPopup_androidKt.a;
                                        ((Function2) mutableState.getF()).invoke(composer3, 0);
                                    }
                                    return Unit.a;
                                }
                            });
                            composer2.e(1406149896);
                            composer2.e(-1323940314);
                            int p = composer2.getP();
                            PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                            ComposeUiNode.b.getClass();
                            Function0 function10 = ComposeUiNode.Companion.b;
                            ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierA2);
                            if (composer2.s() == null) {
                                ComposablesKt.b();
                                throw null;
                            }
                            composer2.q();
                            if (composer2.getO()) {
                                composer2.t(function10);
                            } else {
                                composer2.A();
                            }
                            Updater.a(composer2, AndroidPopup_androidKt$SimpleStack$1.a, ComposeUiNode.Companion.g);
                            Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                            Function2 function11 = ComposeUiNode.Companion.j;
                            if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                                e3.t(p, composer2, p, function11);
                            }
                            l.w(0, composableLambdaImplC2, new SkippableUpdater(composer2), composer2, 2058660585);
                            composableLambdaImplB.invoke(composer2, 6);
                            composer2.G();
                            composer2.H();
                            composer2.G();
                            composer2.G();
                        }
                        return Unit.a;
                    }
                }, true));
                composerImplO.C(popupLayout3);
                objF = popupLayout3;
            } else {
                function3 = function2;
            }
            composerImplO.T(r2);
            final PopupLayout popupLayout4 = (PopupLayout) objF;
            final Function0 function10 = function3;
            EffectsKt.b(popupLayout4, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    final PopupLayout popupLayout5 = popupLayout4;
                    popupLayout5.s.addView(popupLayout5, popupLayout5.params);
                    popupLayout5.j(function10, popupProperties, str, layoutDirection2);
                    return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public final void b() {
                            PopupLayout popupLayout6 = popupLayout5;
                            popupLayout6.c();
                            popupLayout6.setTag(R.id.view_tree_lifecycle_owner, null);
                            popupLayout6.s.removeViewImmediate(popupLayout6);
                        }
                    };
                }
            }, composerImplO);
            composerImplO.J(new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    popupLayout4.j(function10, popupProperties, str, layoutDirection2);
                    return Unit.a;
                }
            });
            EffectsKt.b(popupPositionProvider2, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    PopupPositionProvider popupPositionProvider3 = popupPositionProvider2;
                    PopupLayout popupLayout5 = popupLayout4;
                    popupLayout5.setPositionProvider(popupPositionProvider3);
                    popupLayout5.m();
                    return new AndroidPopup_androidKt$Popup$4$invoke$$inlined$onDispose$1();
                }
            }, composerImplO);
            EffectsKt.c(composerImplO, popupLayout4, new AndroidPopup_androidKt$Popup$5(popupLayout4, null));
            Modifier modifierA2 = OnGloballyPositionedModifierKt.a(Modifier.Companion.f, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    LayoutCoordinates layoutCoordinatesB = ((LayoutCoordinates) obj).B();
                    layoutCoordinatesB.getClass();
                    popupLayout4.l(layoutCoordinatesB);
                    return Unit.a;
                }
            });
            MeasurePolicy measurePolicy2 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8

                /* JADX INFO: renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1, reason: invalid class name */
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
                    popupLayout4.setParentLayoutDirection(layoutDirection2);
                    return measureScope.V(0, 0, EmptyMap.f, AnonymousClass1.g);
                }
            };
            composerImplO.e(-1323940314);
            i4 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO2 = composerImplO.O();
            ComposeUiNode.b.getClass();
            function4 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierA2);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function4);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicy2, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO2, ComposeUiNode.Companion.f);
            function5 = ComposeUiNode.Companion.j;
            if (composerImplO.O) {
                l.v(i4, composerImplO, i4, function5);
            } else {
                l.v(i4, composerImplO, i4, function5);
            }
            l.x(0, composableLambdaImplC2, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
            composerImplO.T(false);
            composerImplO.T(true);
            composerImplO.T(false);
            function6 = function10;
        } else {
            if (i7 != 0) {
                function2 = null;
            } else {
                function2 = function1;
            }
            view = (View) composerImplO.w(AndroidCompositionLocals_androidKt.f);
            density = (Density) composerImplO.w(CompositionLocalsKt.e);
            str = (String) composerImplO.w(a);
            final LayoutDirection layoutDirection3 = (LayoutDirection) composerImplO.w(CompositionLocalsKt.k);
            compositionContextC = ComposablesKt.c(composerImplO);
            mutableStateJ = SnapshotStateKt.j(composableLambdaImpl, composerImplO);
            uuid = (UUID) RememberSaveableKt.b(new Object[0], null, AndroidPopup_androidKt$Popup$popupId$1.g, composerImplO, 6);
            composerImplO.e(-492369756);
            objF = composerImplO.f();
            if (objF == Composer.Companion.a) {
                Function0 function11 = function2;
                final PopupLayout popupLayout5 = new PopupLayout(function11, popupProperties, str, view, density, popupPositionProvider2, uuid);
                function3 = function11;
                popupPositionProvider2 = popupPositionProvider2;
                popupLayout5.i(compositionContextC, new ComposableLambdaImpl(1302892335, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1

                    /* JADX INFO: renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$1, reason: invalid class name */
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
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        if ((((Number) obj2).intValue() & 11) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            Modifier modifierB = SemanticsModifierKt.b(Modifier.Companion.f, false, AnonymousClass1.g);
                            final PopupLayout popupLayout6 = popupLayout5;
                            Modifier modifierA3 = AlphaKt.a(OnRemeasuredModifierKt.a(modifierB, new Function1<IntSize, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.2
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj3) {
                                    IntSize intSize = new IntSize(((IntSize) obj3).a);
                                    PopupLayout popupLayout7 = popupLayout6;
                                    popupLayout7.m1setPopupContentSizefhxjrPA(intSize);
                                    popupLayout7.m();
                                    return Unit.a;
                                }
                            }), popupLayout6.getCanCalculatePosition() ? 1.0f : 0.0f);
                            final MutableState mutableState = mutableStateJ;
                            ComposableLambdaImpl composableLambdaImplB = ComposableLambdaKt.b(composer2, 606497925, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.3
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj3, Object obj4) {
                                    Composer composer3 = (Composer) obj3;
                                    if ((((Number) obj4).intValue() & 11) == 2 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = AndroidPopup_androidKt.a;
                                        ((Function2) mutableState.getF()).invoke(composer3, 0);
                                    }
                                    return Unit.a;
                                }
                            });
                            composer2.e(1406149896);
                            composer2.e(-1323940314);
                            int p = composer2.getP();
                            PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                            ComposeUiNode.b.getClass();
                            Function0 function12 = ComposeUiNode.Companion.b;
                            ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(modifierA3);
                            if (composer2.s() == null) {
                                ComposablesKt.b();
                                throw null;
                            }
                            composer2.q();
                            if (composer2.getO()) {
                                composer2.t(function12);
                            } else {
                                composer2.A();
                            }
                            Updater.a(composer2, AndroidPopup_androidKt$SimpleStack$1.a, ComposeUiNode.Companion.g);
                            Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                            Function2 function13 = ComposeUiNode.Companion.j;
                            if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                                e3.t(p, composer2, p, function13);
                            }
                            l.w(0, composableLambdaImplC3, new SkippableUpdater(composer2), composer2, 2058660585);
                            composableLambdaImplB.invoke(composer2, 6);
                            composer2.G();
                            composer2.H();
                            composer2.G();
                            composer2.G();
                        }
                        return Unit.a;
                    }
                }, true));
                composerImplO.C(popupLayout5);
                objF = popupLayout5;
            } else {
                function3 = function2;
            }
            composerImplO.T(r2);
            final PopupLayout popupLayout6 = (PopupLayout) objF;
            final Function0 function12 = function3;
            EffectsKt.b(popupLayout6, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    final PopupLayout popupLayout7 = popupLayout6;
                    popupLayout7.s.addView(popupLayout7, popupLayout7.params);
                    popupLayout7.j(function12, popupProperties, str, layoutDirection3);
                    return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public final void b() {
                            PopupLayout popupLayout8 = popupLayout7;
                            popupLayout8.c();
                            popupLayout8.setTag(R.id.view_tree_lifecycle_owner, null);
                            popupLayout8.s.removeViewImmediate(popupLayout8);
                        }
                    };
                }
            }, composerImplO);
            composerImplO.J(new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    popupLayout6.j(function12, popupProperties, str, layoutDirection3);
                    return Unit.a;
                }
            });
            EffectsKt.b(popupPositionProvider2, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    PopupPositionProvider popupPositionProvider3 = popupPositionProvider2;
                    PopupLayout popupLayout7 = popupLayout6;
                    popupLayout7.setPositionProvider(popupPositionProvider3);
                    popupLayout7.m();
                    return new AndroidPopup_androidKt$Popup$4$invoke$$inlined$onDispose$1();
                }
            }, composerImplO);
            EffectsKt.c(composerImplO, popupLayout6, new AndroidPopup_androidKt$Popup$5(popupLayout6, null));
            Modifier modifierA3 = OnGloballyPositionedModifierKt.a(Modifier.Companion.f, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    LayoutCoordinates layoutCoordinatesB = ((LayoutCoordinates) obj).B();
                    layoutCoordinatesB.getClass();
                    popupLayout6.l(layoutCoordinatesB);
                    return Unit.a;
                }
            });
            MeasurePolicy measurePolicy3 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8

                /* JADX INFO: renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1, reason: invalid class name */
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
                    popupLayout6.setParentLayoutDirection(layoutDirection3);
                    return measureScope.V(0, 0, EmptyMap.f, AnonymousClass1.g);
                }
            };
            composerImplO.e(-1323940314);
            i4 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO3 = composerImplO.O();
            ComposeUiNode.b.getClass();
            function4 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(modifierA3);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function4);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicy3, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO3, ComposeUiNode.Companion.f);
            function5 = ComposeUiNode.Companion.j;
            if (composerImplO.O) {
                l.v(i4, composerImplO, i4, function5);
            } else {
                l.v(i4, composerImplO, i4, function5);
            }
            l.x(0, composableLambdaImplC3, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
            composerImplO.T(false);
            composerImplO.T(true);
            composerImplO.T(false);
            function6 = function12;
        }
        recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    AndroidPopup_androidKt.a(popupPositionProvider2, function6, popupProperties, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final boolean b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}

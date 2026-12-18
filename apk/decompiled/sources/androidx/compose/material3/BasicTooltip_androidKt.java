package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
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
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.PopupPositionProvider;
import androidx.compose.ui.window.PopupProperties;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BasicTooltip_androidKt {
    public static final void a(PopupPositionProvider popupPositionProvider, final BasicTooltipState basicTooltipState, final ContextScope contextScope, final boolean z, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        int i2;
        PopupPositionProvider popupPositionProvider2;
        ComposerImpl composerImplO = composer.o(-237130298);
        if ((i & 6) == 0) {
            i2 = (composerImplO.I(popupPositionProvider) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.I(basicTooltipState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.k(contextScope) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.c(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl) ? 16384 : 8192;
        }
        if ((i2 & 9363) == 9362 && composerImplO.r()) {
            composerImplO.v();
            popupPositionProvider2 = popupPositionProvider;
        } else {
            final String strA = StringResources_androidKt.a(com.motorola.motobuds.R.string.tooltip_description, composerImplO);
            composerImplO.e(1291172190);
            boolean zK = ((i2 & 112) == 32) | composerImplO.k(contextScope);
            Object objF = composerImplO.f();
            if (zK || objF == Composer.Companion.a) {
                objF = new Function0<Unit>() { // from class: androidx.compose.material3.BasicTooltip_androidKt$TooltipPopup$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.BasicTooltip_androidKt$TooltipPopup$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    @DebugMetadata(c = "androidx.compose.material3.BasicTooltip_androidKt$TooltipPopup$1$1$1", f = "BasicTooltip.android.kt", l = {}, m = "invokeSuspend")
                    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public final /* synthetic */ BasicTooltipState j;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(BasicTooltipState basicTooltipState, Continuation continuation) {
                            super(2, continuation);
                            this.j = basicTooltipState;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new AnonymousClass1(this.j, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
                            Unit unit = Unit.a;
                            anonymousClass1.invokeSuspend(unit);
                            return unit;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            ResultKt.b(obj);
                            this.j.dismiss();
                            return Unit.a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        BasicTooltipState basicTooltipState2 = basicTooltipState;
                        if (basicTooltipState2.isVisible()) {
                            BuildersKt.c(contextScope, null, null, new AnonymousClass1(basicTooltipState2, null), 3);
                        }
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            popupPositionProvider2 = popupPositionProvider;
            AndroidPopup_androidKt.a(popupPositionProvider2, (Function0) objF, new PopupProperties(62, z), ComposableLambdaKt.b(composerImplO, 282408040, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BasicTooltip_androidKt$TooltipPopup$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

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
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        composer2.e(1706937961);
                        final String str = strA;
                        boolean zI = composer2.I(str);
                        Object objF2 = composer2.f();
                        if (zI || objF2 == Composer.Companion.a) {
                            objF2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.BasicTooltip_androidKt$TooltipPopup$2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj3) {
                                    SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj3;
                                    SemanticsPropertiesKt.m(semanticsPropertyReceiver, 1);
                                    SemanticsPropertiesKt.n(semanticsPropertyReceiver, str);
                                    return Unit.a;
                                }
                            };
                            composer2.C(objF2);
                        }
                        composer2.G();
                        Modifier modifierB = SemanticsModifierKt.b(Modifier.Companion.f, false, (Function1) objF2);
                        composer2.e(733328855);
                        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composer2);
                        composer2.e(-1323940314);
                        int p = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                        ComposeUiNode.b.getClass();
                        Function0 function0 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierB);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            composer2.t(function0);
                        } else {
                            composer2.A();
                        }
                        Updater.a(composer2, measurePolicyC, ComposeUiNode.Companion.g);
                        Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                        Function2 function2 = ComposeUiNode.Companion.j;
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                            e3.t(p, composer2, p, function2);
                        }
                        e3.w(composer2, composableLambdaImplC, composer2, 0, 2058660585);
                        composableLambdaImpl.invoke(composer2, 0);
                        composer2.G();
                        composer2.H();
                        composer2.G();
                        composer2.G();
                    }
                    return Unit.a;
                }
            }), composerImplO, (i2 & 14) | 3072, 0);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            final PopupPositionProvider popupPositionProvider3 = popupPositionProvider2;
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BasicTooltip_androidKt$TooltipPopup$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    BasicTooltip_androidKt.a(popupPositionProvider3, basicTooltipState, contextScope, z, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final boolean z, final BasicTooltipState basicTooltipState, final Modifier modifier, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        int i2;
        ComposerImpl composerImplO = composer.o(513239742);
        if ((i & 6) == 0) {
            i2 = (composerImplO.c(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.I(basicTooltipState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.I(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.e(773894976);
            composerImplO.e(-492369756);
            Object objF = composerImplO.f();
            if (objF == Composer.Companion.a) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.e(composerImplO));
                composerImplO.C(compositionScopedCoroutineScopeCanceller);
                objF = compositionScopedCoroutineScopeCanceller;
            }
            composerImplO.T(false);
            final ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) objF).f;
            composerImplO.T(false);
            final String strA = StringResources_androidKt.a(com.motorola.motobuds.R.string.tooltip_label, composerImplO);
            Modifier modifierA = z ? SuspendingPointerInputFilterKt.a(SuspendingPointerInputFilterKt.a(modifier, basicTooltipState, new BasicTooltip_androidKt$handleGestures$1(basicTooltipState, null)), basicTooltipState, new BasicTooltip_androidKt$handleGestures$2(basicTooltipState, null)) : modifier;
            if (z) {
                modifierA = SemanticsModifierKt.b(modifierA, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.BasicTooltip_androidKt$anchorSemantics$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        final ContextScope contextScope2 = contextScope;
                        final BasicTooltipState basicTooltipState2 = basicTooltipState;
                        SemanticsPropertiesKt.i((SemanticsPropertyReceiver) obj, strA, new Function0<Boolean>() { // from class: androidx.compose.material3.BasicTooltip_androidKt$anchorSemantics$1.1

                            /* JADX INFO: renamed from: androidx.compose.material3.BasicTooltip_androidKt$anchorSemantics$1$1$1, reason: invalid class name and collision with other inner class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                            @DebugMetadata(c = "androidx.compose.material3.BasicTooltip_androidKt$anchorSemantics$1$1$1", f = "BasicTooltip.android.kt", l = {219}, m = "invokeSuspend")
                            final class C00371 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                public int j;
                                public final /* synthetic */ BasicTooltipState k;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public C00371(BasicTooltipState basicTooltipState, Continuation continuation) {
                                    super(2, continuation);
                                    this.k = basicTooltipState;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation create(Object obj, Continuation continuation) {
                                    return new C00371(this.k, continuation);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ((C00371) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                    int i = this.j;
                                    if (i == 0) {
                                        ResultKt.b(obj);
                                        this.j = 1;
                                        if (this.k.a(MutatePriority.f, this) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i != 1) {
                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ResultKt.b(obj);
                                    }
                                    return Unit.a;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                BuildersKt.c(contextScope2, null, null, new C00371(basicTooltipState2, null), 3);
                                return Boolean.TRUE;
                            }
                        });
                        return Unit.a;
                    }
                });
            }
            composerImplO.e(733328855);
            MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composerImplO);
            composerImplO.e(-1323940314);
            int i3 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierA);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyC, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Function2 function2 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i3))) {
                l.v(i3, composerImplO, i3, function2);
            }
            l.x(0, composableLambdaImplC, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
            composableLambdaImpl.invoke(composerImplO, Integer.valueOf((i2 >> 9) & 14));
            composerImplO.T(false);
            composerImplO.T(true);
            composerImplO.T(false);
            composerImplO.T(false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BasicTooltip_androidKt$WrappedAnchor$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    BasicTooltip_androidKt.b(z, basicTooltipState, modifier, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }
}

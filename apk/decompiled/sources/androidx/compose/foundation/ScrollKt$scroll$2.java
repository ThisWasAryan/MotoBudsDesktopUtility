package androidx.compose.foundation;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableDefaults;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "Landroidx/compose/ui/Modifier;", "invoke", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class ScrollKt$scroll$2 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
    public final /* synthetic */ boolean g;
    public final /* synthetic */ ScrollState h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollKt$scroll$2(ScrollState scrollState, boolean z) {
        super(3);
        this.g = z;
        this.h = scrollState;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        Composer composer = (Composer) obj2;
        ((Number) obj3).intValue();
        composer.e(1478351300);
        OverscrollEffect overscrollEffectB = ScrollableDefaults.b(composer);
        composer.e(773894976);
        composer.e(-492369756);
        Object objF = composer.f();
        if (objF == Composer.Companion.a) {
            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.e(composer));
            composer.C(compositionScopedCoroutineScopeCanceller);
            objF = compositionScopedCoroutineScopeCanceller;
        }
        composer.G();
        final ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) objF).f;
        composer.G();
        final ScrollState scrollState = this.h;
        final boolean z = this.g;
        Function1<SemanticsPropertyReceiver, Unit> function1 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj4) {
                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj4;
                SemanticsPropertiesKt.s(semanticsPropertyReceiver);
                final ScrollState scrollState2 = scrollState;
                ScrollAxisRange scrollAxisRange = new ScrollAxisRange(new Function0<Float>() { // from class: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1$accessibilityScrollState$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(scrollState2.a.f());
                    }
                }, new Function0<Float>() { // from class: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1$accessibilityScrollState$2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(scrollState2.d.f());
                    }
                }, false);
                final boolean z2 = z;
                if (z2) {
                    SemanticsPropertiesKt.t(semanticsPropertyReceiver, scrollAxisRange);
                } else {
                    SemanticsPropertiesKt.l(semanticsPropertyReceiver, scrollAxisRange);
                }
                final ContextScope contextScope2 = contextScope;
                semanticsPropertyReceiver.b(SemanticsActions.d, new AccessibilityAction(null, new Function2<Float, Float, Boolean>() { // from class: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1.1

                    /* JADX INFO: renamed from: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    @DebugMetadata(c = "androidx.compose.foundation.ScrollKt$scroll$2$semantics$1$1$1", f = "Scroll.kt", l = {293, 295}, m = "invokeSuspend")
                    final class C00071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public int j;
                        public final /* synthetic */ boolean k;
                        public final /* synthetic */ ScrollState l;
                        public final /* synthetic */ float m;
                        public final /* synthetic */ float n;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C00071(boolean z, ScrollState scrollState, float f, float f2, Continuation continuation) {
                            super(2, continuation);
                            this.k = z;
                            this.l = scrollState;
                            this.m = f;
                            this.n = f2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C00071(this.k, this.l, this.m, this.n, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((C00071) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
                        
                            if (androidx.compose.foundation.gestures.ScrollExtensionsKt.a(r1, r4.m, androidx.compose.animation.core.AnimationSpecKt.c(7, null), r4) == r0) goto L17;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
                        
                            if (androidx.compose.foundation.gestures.ScrollExtensionsKt.a(r1, r4.n, androidx.compose.animation.core.AnimationSpecKt.c(7, null), r4) == r0) goto L17;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
                        
                            return r0;
                         */
                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                            /*
                                r4 = this;
                                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
                                int r1 = r4.j
                                r2 = 2
                                r3 = 1
                                if (r1 == 0) goto L18
                                if (r1 == r3) goto L14
                                if (r1 != r2) goto Ld
                                goto L14
                            Ld:
                                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                                defpackage.j.m(r4)
                                r4 = 0
                                return r4
                            L14:
                                kotlin.ResultKt.b(r5)
                                goto L3d
                            L18:
                                kotlin.ResultKt.b(r5)
                                boolean r5 = r4.k
                                androidx.compose.foundation.ScrollState r1 = r4.l
                                if (r5 == 0) goto L2f
                                r1.getClass()
                                r4.j = r3
                                float r5 = r4.m
                                java.lang.Object r4 = androidx.compose.foundation.gestures.ScrollExtensionsKt.b(r1, r5, r4)
                                if (r4 != r0) goto L3d
                                goto L3c
                            L2f:
                                r1.getClass()
                                r4.j = r2
                                float r5 = r4.n
                                java.lang.Object r4 = androidx.compose.foundation.gestures.ScrollExtensionsKt.b(r1, r5, r4)
                                if (r4 != r0) goto L3d
                            L3c:
                                return r0
                            L3d:
                                kotlin.Unit r4 = kotlin.Unit.a
                                return r4
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1.AnonymousClass1.C00071.invokeSuspend(java.lang.Object):java.lang.Object");
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj5, Object obj6) {
                        float fFloatValue = ((Number) obj5).floatValue();
                        float fFloatValue2 = ((Number) obj6).floatValue();
                        BuildersKt.c(contextScope2, null, null, new C00071(z2, scrollState2, fFloatValue2, fFloatValue, null), 3);
                        return Boolean.TRUE;
                    }
                }));
                return Unit.a;
            }
        };
        Modifier.Companion companion = Modifier.Companion.f;
        Modifier modifierB = SemanticsModifierKt.b(companion, false, function1);
        Orientation orientation = z ? Orientation.f : Orientation.g;
        Modifier modifierK = ClipScrollableContainerKt.a(modifierB, orientation).K(overscrollEffectB.getS()).K(ScrollableKt.b(companion, scrollState, orientation, overscrollEffectB, true, ScrollableDefaults.c((LayoutDirection) composer.w(CompositionLocalsKt.k), orientation, false), null, scrollState.c)).K(new ScrollingLayoutElement(scrollState, z));
        composer.G();
        return modifierK;
    }
}

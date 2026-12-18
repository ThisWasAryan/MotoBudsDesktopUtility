package androidx.compose.material3;

import android.os.Build;
import android.view.View;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.AndroidWindowInsets;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$imePadding$$inlined$windowInsetsPadding$1;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.window.SecureFlagPolicy;
import defpackage.e3;
import defpackage.j;
import defpackage.y5;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002¨\u0006\u0006²\u0006\f\u0010\u0001\u001a\u00020\u00008\nX\u008a\u0084\u0002²\u0006\u0017\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00048\nX\u008a\u0084\u0002"}, d2 = {"", "alpha", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "currentContent", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ModalBottomSheet_androidKt {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[SecureFlagPolicy.values().length];
            try {
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[0] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x022e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0231  */
    /* JADX WARN: Code duplicated, block: B:115:0x023b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0296  */
    /* JADX WARN: Code duplicated, block: B:130:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ff  */
    public static final void a(final Function0 function0, Modifier modifier, SheetState sheetState, float f, final Shape shape, final long j, long j2, float f2, long j3, Function2 function2, WindowInsets windowInsets, ModalBottomSheetProperties modalBottomSheetProperties, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        int i2;
        Shape shape2;
        long jB;
        long jB2;
        int i3;
        float f3;
        WindowInsets windowInsets2;
        ModalBottomSheetProperties modalBottomSheetProperties2;
        final float f4;
        final Function2 function3;
        final Modifier modifier2;
        Function0 function1;
        boolean z;
        boolean z2;
        boolean z3;
        Object objF;
        boolean z4;
        boolean z5;
        Object objF2;
        ComposerImpl composerImpl;
        final float f5;
        final long j4;
        final float f6;
        final Function2 function4;
        final WindowInsets windowInsets3;
        final Modifier modifier3;
        final ModalBottomSheetProperties modalBottomSheetProperties3;
        final long j5;
        Object objF3;
        final SheetState sheetState2 = sheetState;
        ComposerImpl composerImplO = composer.o(944867294);
        if ((i & 6) == 0) {
            i2 = (composerImplO.k(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 48;
        if ((i & 384) == 0) {
            i4 |= composerImplO.I(sheetState2) ? 256 : 128;
        }
        int i5 = i4 | 3072;
        if ((i & 24576) == 0) {
            shape2 = shape;
            i5 |= composerImplO.I(shape2) ? 16384 : 8192;
        } else {
            shape2 = shape;
        }
        if ((196608 & i) == 0) {
            i5 |= composerImplO.i(j) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i5 |= 524288;
        }
        int i6 = 12582912 | i5;
        if ((100663296 & i) == 0) {
            i6 = 46137344 | i5;
        }
        int i7 = 805306368 | i6;
        if ((306783379 & i7) == 306783378 && composerImplO.r()) {
            composerImplO.v();
            f5 = f;
            j4 = j2;
            f6 = f2;
            j5 = j3;
            function4 = function2;
            windowInsets3 = windowInsets;
            modalBottomSheetProperties3 = modalBottomSheetProperties;
            composerImpl = composerImplO;
            modifier3 = modifier;
        } else {
            composerImplO.n0();
            if ((i & 1) == 0 || composerImplO.Z()) {
                jB = ColorSchemeKt.b(j, composerImplO);
                composerImplO.e(-2040719176);
                jB2 = Color.b(0.32f, ColorSchemeKt.d(ColorSchemeKeyTokens.n, composerImplO));
                composerImplO.T(false);
                i3 = i7 & (-238551041);
                ComposableLambdaImpl composableLambdaImpl2 = ComposableSingletons$ModalBottomSheet_androidKt.a;
                composerImplO.e(-511309409);
                composerImplO.e(1816710665);
                composerImplO.e(-282936756);
                WeakHashMap weakHashMap = WindowInsetsHolder.x;
                AndroidWindowInsets androidWindowInsets = WindowInsetsHolder.Companion.c(composerImplO).g;
                composerImplO.G();
                composerImplO.G();
                WindowInsets windowInsetsD = WindowInsetsKt.d(androidWindowInsets, 48);
                composerImplO.T(false);
                f3 = 1.0f;
                windowInsets2 = windowInsetsD;
                modalBottomSheetProperties2 = new ModalBottomSheetProperties(SecureFlagPolicy.f);
                f4 = 640.0f;
                function3 = composableLambdaImpl2;
                modifier2 = Modifier.Companion.f;
            } else {
                composerImplO.v();
                i3 = i7 & (-238551041);
                modifier2 = modifier;
                f4 = f;
                jB = j2;
                f3 = f2;
                jB2 = j3;
                function3 = function2;
                windowInsets2 = windowInsets;
                modalBottomSheetProperties2 = modalBottomSheetProperties;
            }
            composerImplO.U();
            final Density density = (Density) composerImplO.w(CompositionLocalsKt.e);
            composerImplO.e(-203430466);
            int i8 = (i3 & 896) ^ 384;
            boolean z6 = true;
            boolean zI = ((i8 > 256 && composerImplO.I(sheetState2)) || (i3 & 384) == 256) | composerImplO.I(density);
            Object objF4 = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (zI || objF4 == composer$Companion$Empty$1) {
                objF4 = new Function0<Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        sheetState2.d = density;
                        return Unit.a;
                    }
                };
                composerImplO.C(objF4);
            }
            composerImplO.T(false);
            composerImplO.J((Function0) objF4);
            composerImplO.e(773894976);
            composerImplO.e(-492369756);
            Object objF5 = composerImplO.f();
            if (objF5 == composer$Companion$Empty$1) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.e(composerImplO));
                composerImplO.C(compositionScopedCoroutineScopeCanceller);
                objF5 = compositionScopedCoroutineScopeCanceller;
            }
            composerImplO.T(false);
            final ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) objF5).f;
            composerImplO.T(false);
            composerImplO.e(-203430341);
            int i9 = i3 & 14;
            final long j6 = jB2;
            boolean zK = (i9 == 4) | ((i8 > 256 && composerImplO.I(sheetState2)) || (i3 & 384) == 256) | composerImplO.k(contextScope);
            Object objF6 = composerImplO.f();
            if (zK || objF6 == composer$Companion$Empty$1) {
                objF6 = new Function0<Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1$1", f = "ModalBottomSheet.android.kt", l = {160}, m = "invokeSuspend")
                    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public int j;
                        public final /* synthetic */ SheetState k;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(SheetState sheetState, Continuation continuation) {
                            super(2, continuation);
                            this.k = sheetState;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new AnonymousClass1(this.k, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i = this.j;
                            if (i == 0) {
                                ResultKt.b(obj);
                                this.j = 1;
                                if (this.k.c(this) == coroutineSingletons) {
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
                        final SheetState sheetState3 = sheetState2;
                        if (((Boolean) sheetState3.c.d.i(SheetValue.f)).booleanValue()) {
                            Job jobC = BuildersKt.c(contextScope, null, null, new AnonymousClass1(sheetState3, null), 3);
                            final Function0 function5 = function0;
                            ((JobSupport) jobC).L0(new Function1<Throwable, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$animateToDismiss$1$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj) {
                                    if (!sheetState3.d()) {
                                        function5.invoke();
                                    }
                                    return Unit.a;
                                }
                            });
                        }
                        return Unit.a;
                    }
                };
                composerImplO.C(objF6);
            }
            Function0 function5 = (Function0) objF6;
            composerImplO.T(false);
            composerImplO.e(-203430010);
            boolean zK2 = composerImplO.k(contextScope);
            if (i8 <= 256 || !composerImplO.I(sheetState2)) {
                function1 = function5;
                if ((i3 & 384) != 256) {
                    z = false;
                }
                boolean z7 = z | zK2;
                if (i9 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z7 | z2;
                objF = composerImplO.f();
                if (z3 || objF == composer$Companion$Empty$1) {
                    objF = new Function1<Float, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1

                        /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                        @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1", f = "ModalBottomSheet.android.kt", l = {168}, m = "invokeSuspend")
                        final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            public int j;
                            public final /* synthetic */ SheetState k;
                            public final /* synthetic */ float l;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(SheetState sheetState, float f, Continuation continuation) {
                                super(2, continuation);
                                this.k = sheetState;
                                this.l = f;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation create(Object obj, Continuation continuation) {
                                return new AnonymousClass1(this.k, this.l, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                int i = this.j;
                                Unit unit = Unit.a;
                                if (i == 0) {
                                    ResultKt.b(obj);
                                    this.j = 1;
                                    Object objJ = this.k.c.j(this.l, this);
                                    if (objJ != coroutineSingletons) {
                                        objJ = unit;
                                    }
                                    if (objJ == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i != 1) {
                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ResultKt.b(obj);
                                }
                                return unit;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj) {
                            float fFloatValue = ((Number) obj).floatValue();
                            final SheetState sheetState3 = sheetState2;
                            Job jobC = BuildersKt.c(contextScope, null, null, new AnonymousClass1(sheetState3, fFloatValue, null), 3);
                            final Function0 function6 = function0;
                            ((JobSupport) jobC).L0(new Function1<Throwable, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj2) {
                                    if (!sheetState3.d()) {
                                        function6.invoke();
                                    }
                                    return Unit.a;
                                }
                            });
                            return Unit.a;
                        }
                    };
                    composerImplO.C(objF);
                }
                final Function1 function6 = (Function1) objF;
                composerImplO.T(false);
                composerImplO.e(-203429778);
                boolean zK3 = ((i8 <= 256 && composerImplO.I(sheetState2)) || (i3 & 384) == 256) | composerImplO.k(contextScope);
                if (i9 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = zK3 | z4;
                objF2 = composerImplO.f();
                if (z5 || objF2 == composer$Companion$Empty$1) {
                    objF2 = new Function0<Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1

                        /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                        @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1", f = "ModalBottomSheet.android.kt", l = {177}, m = "invokeSuspend")
                        final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            public int j;
                            public final /* synthetic */ SheetState k;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(SheetState sheetState, Continuation continuation) {
                                super(2, continuation);
                                this.k = sheetState;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation create(Object obj, Continuation continuation) {
                                return new AnonymousClass1(this.k, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                int i = this.j;
                                if (i == 0) {
                                    ResultKt.b(obj);
                                    this.j = 1;
                                    if (this.k.e(this) == coroutineSingletons) {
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

                        /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                        @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2", f = "ModalBottomSheet.android.kt", l = {179}, m = "invokeSuspend")
                        final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            public int j;
                            public final /* synthetic */ SheetState k;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass2(SheetState sheetState, Continuation continuation) {
                                super(2, continuation);
                                this.k = sheetState;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation create(Object obj, Continuation continuation) {
                                return new AnonymousClass2(this.k, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                int i = this.j;
                                if (i == 0) {
                                    ResultKt.b(obj);
                                    this.j = 1;
                                    if (this.k.c(this) == coroutineSingletons) {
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
                            SheetState sheetState3 = sheetState2;
                            SheetValue sheetValueB = sheetState3.b();
                            SheetValue sheetValue = SheetValue.g;
                            ContextScope contextScope2 = contextScope;
                            if (sheetValueB == sheetValue && sheetState3.c.e().f(SheetValue.h)) {
                                BuildersKt.c(contextScope2, null, null, new AnonymousClass1(sheetState3, null), 3);
                            } else {
                                Job jobC = BuildersKt.c(contextScope2, null, null, new AnonymousClass2(sheetState3, null), 3);
                                final Function0 function7 = function0;
                                ((JobSupport) jobC).L0(new Function1<Throwable, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1.3
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object i(Object obj) {
                                        function7.invoke();
                                        return Unit.a;
                                    }
                                });
                            }
                            return Unit.a;
                        }
                    };
                    composerImplO.C(objF2);
                }
                composerImplO.T(false);
                int i10 = i3;
                composerImpl = composerImplO;
                final long j7 = jB;
                final float f7 = f3;
                final Function0 function7 = function1;
                final Shape shape3 = shape2;
                Function2<Composer, Integer, Unit> function8 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3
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
                            FillElement fillElement = SizeKt.c;
                            final ContextScope contextScope2 = contextScope;
                            final ComposableLambdaImpl composableLambdaImpl3 = composableLambdaImpl;
                            final long j8 = j6;
                            final Function0 function9 = function7;
                            final SheetState sheetState3 = sheetState2;
                            final Modifier modifier4 = modifier2;
                            final float f8 = f4;
                            final Function1 function10 = function6;
                            final Shape shape4 = shape3;
                            final long j9 = j;
                            final long j10 = j7;
                            final float f9 = f7;
                            final Function2 function11 = function3;
                            BoxWithConstraintsKt.a(fillElement, null, ComposableLambdaKt.b(composer2, 2008499679, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public final Object g(Object obj3, Object obj4, Object obj5) {
                                    BoxWithConstraintsScope boxWithConstraintsScope = (BoxWithConstraintsScope) obj3;
                                    Composer composer3 = (Composer) obj4;
                                    int iIntValue = ((Number) obj5).intValue();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= composer3.I(boxWithConstraintsScope) ? 4 : 2;
                                    }
                                    if ((iIntValue & 19) == 18 && composer3.r()) {
                                        composer3.v();
                                    } else {
                                        int iH = Constraints.h(boxWithConstraintsScope.getB());
                                        final SheetState sheetState4 = sheetState3;
                                        AnchoredDraggableState anchoredDraggableState = sheetState4.c;
                                        ModalBottomSheet_androidKt.c(j8, function9, ((SheetValue) anchoredDraggableState.h.getF()) != SheetValue.f, composer3, 0);
                                        final String strA = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_bottom_sheet_pane_title, composer3);
                                        Modifier modifierC = boxWithConstraintsScope.c(SizeKt.o(modifier4, f8, 1).K(SizeKt.a), Alignment.Companion.b);
                                        composer3.e(-1482644208);
                                        boolean zI2 = composer3.I(strA);
                                        Object objF7 = composer3.f();
                                        Composer$Companion$Empty$1 composer$Companion$Empty$2 = Composer.Companion.a;
                                        if (zI2 || objF7 == composer$Companion$Empty$2) {
                                            objF7 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$1$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object i(Object obj6) {
                                                    SemanticsPropertiesKt.n((SemanticsPropertyReceiver) obj6, strA);
                                                    return Unit.a;
                                                }
                                            };
                                            composer3.C(objF7);
                                        }
                                        composer3.G();
                                        Modifier modifierB = SemanticsModifierKt.b(modifierC, false, (Function1) objF7);
                                        composer3.e(-1482644143);
                                        boolean zI3 = composer3.I(sheetState4);
                                        Object objF8 = composer3.f();
                                        if (zI3 || objF8 == composer$Companion$Empty$2) {
                                            objF8 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$2$1
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object i(Object obj6) {
                                                    return new IntOffset(IntOffsetKt.a(0, (int) sheetState4.c.g()));
                                                }
                                            };
                                            composer3.C(objF8);
                                        }
                                        composer3.G();
                                        Modifier modifierA = OffsetKt.a(modifierB, (Function1) objF8);
                                        composer3.e(-1482643839);
                                        boolean zI4 = composer3.I(sheetState4);
                                        Object objF9 = composer3.f();
                                        final Function1 function12 = function10;
                                        if (zI4 || objF9 == composer$Companion$Empty$2) {
                                            objF9 = new NestedScrollConnection() { // from class: androidx.compose.material3.SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1
                                                @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
                                                public final long A0(long j11, int i11) {
                                                    float fE = Offset.e(j11);
                                                    return (fE >= 0.0f || i11 != 1) ? Offset.b : androidx.compose.ui.geometry.OffsetKt.a(0.0f, sheetState4.c.d(fE));
                                                }

                                                @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
                                                public final Object M(long j11, long j12, Continuation continuation) {
                                                    function12.i(new Float(Velocity.c(j12)));
                                                    return new Velocity(j12);
                                                }

                                                @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
                                                public final Object Q0(long j11, Continuation continuation) {
                                                    float fC = Velocity.c(j11);
                                                    SheetState sheetState5 = sheetState4;
                                                    float fG = sheetState5.c.g();
                                                    float fB = sheetState5.c.e().b();
                                                    if (fC >= 0.0f || fG <= fB) {
                                                        j11 = Velocity.b;
                                                    } else {
                                                        function12.i(new Float(fC));
                                                    }
                                                    return new Velocity(j11);
                                                }

                                                @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
                                                public final long X(long j11, int i11, long j12) {
                                                    return i11 == 1 ? androidx.compose.ui.geometry.OffsetKt.a(0.0f, sheetState4.c.d(Offset.e(j12))) : Offset.b;
                                                }
                                            };
                                            composer3.C(objF9);
                                        }
                                        composer3.G();
                                        Modifier modifierA2 = NestedScrollModifierKt.a(modifierA, (NestedScrollConnection) objF9, null);
                                        AnchoredDraggableState$draggableState$1 anchoredDraggableState$draggableState$1 = anchoredDraggableState.f;
                                        boolean zD = sheetState4.d();
                                        boolean z8 = anchoredDraggableState.m.getF() != null;
                                        composer3.e(-1482643097);
                                        boolean zI5 = composer3.I(function12);
                                        Object objF10 = composer3.f();
                                        if (zI5 || objF10 == composer$Companion$Empty$2) {
                                            objF10 = new ModalBottomSheet_androidKt$ModalBottomSheet$3$1$4$1(null, function12);
                                            composer3.C(objF10);
                                        }
                                        composer3.G();
                                        final float f10 = iH;
                                        Modifier modifierA3 = OnRemeasuredModifierKt.a(DraggableKt.c(modifierA2, anchoredDraggableState$draggableState$1, Orientation.f, zD, null, z8, (Function3) objF10, false, 168), new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$modalBottomSheetAnchors$1

                                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                            @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                                            public /* synthetic */ class WhenMappings {
                                                static {
                                                    int[] iArr = new int[SheetValue.values().length];
                                                    try {
                                                        iArr[0] = 1;
                                                    } catch (NoSuchFieldError unused) {
                                                    }
                                                    try {
                                                        iArr[2] = 2;
                                                    } catch (NoSuchFieldError unused2) {
                                                    }
                                                    try {
                                                        iArr[1] = 3;
                                                    } catch (NoSuchFieldError unused3) {
                                                    }
                                                }
                                            }

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            /* JADX WARN: Code duplicated, block: B:13:0x003c A[PHI: r2
  0x003c: PHI (r2v4 androidx.compose.material3.SheetValue) = (r2v2 androidx.compose.material3.SheetValue), (r2v3 androidx.compose.material3.SheetValue) binds: [B:12:0x003a, B:15:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj6) {
                                                final long j11 = ((IntSize) obj6).a;
                                                final float f11 = f10;
                                                final SheetState sheetState5 = sheetState4;
                                                DraggableAnchors draggableAnchorsA = AnchoredDraggableKt.a(new Function1<DraggableAnchorsConfig<SheetValue>, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$modalBottomSheetAnchors$1$newAnchors$1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object i(Object obj7) {
                                                        DraggableAnchorsConfig draggableAnchorsConfig = (DraggableAnchorsConfig) obj7;
                                                        SheetValue sheetValue = SheetValue.f;
                                                        float f12 = f11;
                                                        draggableAnchorsConfig.a(sheetValue, f12);
                                                        int i11 = (int) (j11 & 4294967295L);
                                                        float f13 = i11;
                                                        float f14 = f12 / 2.0f;
                                                        if (f13 > f14 && !sheetState5.a) {
                                                            draggableAnchorsConfig.a(SheetValue.h, f14);
                                                        }
                                                        if (i11 != 0) {
                                                            draggableAnchorsConfig.a(SheetValue.g, Math.max(0.0f, f12 - f13));
                                                        }
                                                        return Unit.a;
                                                    }
                                                });
                                                int iOrdinal = ((SheetValue) sheetState5.c.h.getF()).ordinal();
                                                SheetValue sheetValue = SheetValue.f;
                                                if (iOrdinal != 0) {
                                                    if (iOrdinal != 1 && iOrdinal != 2) {
                                                        y5.d();
                                                        return null;
                                                    }
                                                    Map map = ((MapDraggableAnchors) draggableAnchorsA).a;
                                                    SheetValue sheetValue2 = SheetValue.h;
                                                    if (map.containsKey(sheetValue2)) {
                                                        sheetValue = sheetValue2;
                                                    } else {
                                                        sheetValue2 = SheetValue.g;
                                                        if (map.containsKey(sheetValue2)) {
                                                            sheetValue = sheetValue2;
                                                        }
                                                    }
                                                }
                                                sheetState5.c.k(draggableAnchorsA, sheetValue);
                                                return Unit.a;
                                            }
                                        });
                                        final ContextScope contextScope3 = contextScope2;
                                        final ComposableLambdaImpl composableLambdaImpl4 = composableLambdaImpl3;
                                        final Function2 function13 = function11;
                                        final SheetState sheetState5 = sheetState3;
                                        final Function0 function14 = function9;
                                        SurfaceKt.a(modifierA3, shape4, j9, j10, f9, 0.0f, null, ComposableLambdaKt.b(composer3, 1096570852, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt.ModalBottomSheet.3.1.5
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
                                            public final Object invoke(Object obj6, Object obj7) {
                                                Composer composer4 = (Composer) obj6;
                                                if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                    composer4.v();
                                                } else {
                                                    FillElement fillElement2 = SizeKt.a;
                                                    composer4.e(-483455358);
                                                    MeasurePolicy measurePolicyA = ColumnKt.a(Arrangement.c, Alignment.Companion.k, composer4);
                                                    composer4.e(-1323940314);
                                                    int p = composer4.getP();
                                                    PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer4.z();
                                                    ComposeUiNode.b.getClass();
                                                    Function0 function15 = ComposeUiNode.Companion.b;
                                                    ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(fillElement2);
                                                    if (composer4.s() == null) {
                                                        ComposablesKt.b();
                                                        throw null;
                                                    }
                                                    composer4.q();
                                                    if (composer4.getO()) {
                                                        composer4.t(function15);
                                                    } else {
                                                        composer4.A();
                                                    }
                                                    Function2 function16 = ComposeUiNode.Companion.g;
                                                    Updater.a(composer4, measurePolicyA, function16);
                                                    Function2 function17 = ComposeUiNode.Companion.f;
                                                    Updater.a(composer4, persistentCompositionLocalMapZ, function17);
                                                    Function2 function18 = ComposeUiNode.Companion.j;
                                                    if (composer4.getO() || !Intrinsics.a(composer4.f(), Integer.valueOf(p))) {
                                                        e3.t(p, composer4, p, function18);
                                                    }
                                                    e3.w(composer4, composableLambdaImplC, composer4, 0, 2058660585);
                                                    composer4.e(-11289086);
                                                    Function2 function19 = function13;
                                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.a;
                                                    if (function19 != null) {
                                                        final String strA2 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_bottom_sheet_collapse_description, composer4);
                                                        final String strA3 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_bottom_sheet_dismiss_description, composer4);
                                                        final String strA4 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_bottom_sheet_expand_description, composer4);
                                                        Modifier modifierA4 = columnScopeInstance.a(Modifier.Companion.f, Alignment.Companion.l);
                                                        composer4.e(-11288530);
                                                        final SheetState sheetState6 = sheetState5;
                                                        boolean zI6 = composer4.I(sheetState6) | composer4.I(strA3);
                                                        final Function0 function20 = function14;
                                                        boolean zI7 = zI6 | composer4.I(function20) | composer4.I(strA4);
                                                        final ContextScope contextScope4 = contextScope3;
                                                        boolean zK4 = zI7 | composer4.k(contextScope4) | composer4.I(strA2);
                                                        Object objF11 = composer4.f();
                                                        if (zK4 || objF11 == Composer.Companion.a) {
                                                            Function1<SemanticsPropertyReceiver, Unit> function21 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1
                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                {
                                                                    super(1);
                                                                }

                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object i(Object obj8) {
                                                                    SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj8;
                                                                    final Function0 function22 = function20;
                                                                    Function0<Boolean> function23 = new Function0<Boolean>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$1
                                                                        {
                                                                            super(0);
                                                                        }

                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            function22.invoke();
                                                                            return Boolean.TRUE;
                                                                        }
                                                                    };
                                                                    KProperty[] kPropertyArr = SemanticsPropertiesKt.a;
                                                                    semanticsPropertyReceiver.b(SemanticsActions.s, new AccessibilityAction(strA3, function23));
                                                                    final SheetState sheetState7 = sheetState6;
                                                                    SheetValue sheetValueB = sheetState7.b();
                                                                    final ContextScope contextScope5 = contextScope4;
                                                                    SheetValue sheetValue = SheetValue.h;
                                                                    if (sheetValueB == sheetValue) {
                                                                        semanticsPropertyReceiver.b(SemanticsActions.q, new AccessibilityAction(strA4, new Function0<Boolean>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$2

                                                                            /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$2$1, reason: invalid class name */
                                                                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                                                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                                                                            @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$2$1", f = "ModalBottomSheet.android.kt", l = {254}, m = "invokeSuspend")
                                                                            final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                                                public int j;
                                                                                public final /* synthetic */ SheetState k;

                                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                                public AnonymousClass1(SheetState sheetState, Continuation continuation) {
                                                                                    super(2, continuation);
                                                                                    this.k = sheetState;
                                                                                }

                                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                                public final Continuation create(Object obj, Continuation continuation) {
                                                                                    return new AnonymousClass1(this.k, continuation);
                                                                                }

                                                                                @Override // kotlin.jvm.functions.Function2
                                                                                public final Object invoke(Object obj, Object obj2) {
                                                                                    return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                                                                                }

                                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                                public final Object invokeSuspend(Object obj) {
                                                                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                                                                    int i = this.j;
                                                                                    Unit unit = Unit.a;
                                                                                    if (i == 0) {
                                                                                        ResultKt.b(obj);
                                                                                        this.j = 1;
                                                                                        AnchoredDraggableState anchoredDraggableState = this.k.c;
                                                                                        Object objC = AnchoredDraggableKt.c(anchoredDraggableState, SheetValue.g, anchoredDraggableState.l.d(), this);
                                                                                        if (objC != coroutineSingletons) {
                                                                                            objC = unit;
                                                                                        }
                                                                                        if (objC == coroutineSingletons) {
                                                                                            return coroutineSingletons;
                                                                                        }
                                                                                    } else {
                                                                                        if (i != 1) {
                                                                                            j.m("call to 'resume' before 'invoke' with coroutine");
                                                                                            return null;
                                                                                        }
                                                                                        ResultKt.b(obj);
                                                                                    }
                                                                                    return unit;
                                                                                }
                                                                            }

                                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                            {
                                                                                super(0);
                                                                            }

                                                                            @Override // kotlin.jvm.functions.Function0
                                                                            public final Object invoke() {
                                                                                if (((Boolean) sheetState7.c.d.i(SheetValue.g)).booleanValue()) {
                                                                                    BuildersKt.c(contextScope5, null, null, new AnonymousClass1(sheetState7, null), 3);
                                                                                }
                                                                                return Boolean.TRUE;
                                                                            }
                                                                        }));
                                                                    } else if (sheetState7.c.e().f(sheetValue)) {
                                                                        semanticsPropertyReceiver.b(SemanticsActions.r, new AccessibilityAction(strA2, new Function0<Boolean>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$3

                                                                            /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$3$1, reason: invalid class name */
                                                                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                                                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                                                                            @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$3$1", f = "ModalBottomSheet.android.kt", l = {264}, m = "invokeSuspend")
                                                                            final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                                                public int j;
                                                                                public final /* synthetic */ SheetState k;

                                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                                public AnonymousClass1(SheetState sheetState, Continuation continuation) {
                                                                                    super(2, continuation);
                                                                                    this.k = sheetState;
                                                                                }

                                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                                public final Continuation create(Object obj, Continuation continuation) {
                                                                                    return new AnonymousClass1(this.k, continuation);
                                                                                }

                                                                                @Override // kotlin.jvm.functions.Function2
                                                                                public final Object invoke(Object obj, Object obj2) {
                                                                                    return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                                                                                }

                                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                                public final Object invokeSuspend(Object obj) {
                                                                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                                                                    int i = this.j;
                                                                                    if (i == 0) {
                                                                                        ResultKt.b(obj);
                                                                                        this.j = 1;
                                                                                        if (this.k.e(this) == coroutineSingletons) {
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
                                                                                SheetState sheetState8 = sheetState7;
                                                                                if (((Boolean) sheetState8.c.d.i(SheetValue.h)).booleanValue()) {
                                                                                    BuildersKt.c(contextScope5, null, null, new AnonymousClass1(sheetState8, null), 3);
                                                                                }
                                                                                return Boolean.TRUE;
                                                                            }
                                                                        }));
                                                                    }
                                                                    return Unit.a;
                                                                }
                                                            };
                                                            composer4.C(function21);
                                                            objF11 = function21;
                                                        }
                                                        composer4.G();
                                                        Modifier modifierB2 = SemanticsModifierKt.b(modifierA4, true, (Function1) objF11);
                                                        composer4.e(733328855);
                                                        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composer4);
                                                        composer4.e(-1323940314);
                                                        int p2 = composer4.getP();
                                                        PersistentCompositionLocalMap persistentCompositionLocalMapZ2 = composer4.z();
                                                        ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierB2);
                                                        if (composer4.s() == null) {
                                                            ComposablesKt.b();
                                                            throw null;
                                                        }
                                                        composer4.q();
                                                        if (composer4.getO()) {
                                                            composer4.t(function15);
                                                        } else {
                                                            composer4.A();
                                                        }
                                                        Updater.a(composer4, measurePolicyC, function16);
                                                        Updater.a(composer4, persistentCompositionLocalMapZ2, function17);
                                                        if (composer4.getO() || !Intrinsics.a(composer4.f(), Integer.valueOf(p2))) {
                                                            e3.t(p2, composer4, p2, function18);
                                                        }
                                                        e3.w(composer4, composableLambdaImplC2, composer4, 0, 2058660585);
                                                        function19.invoke(composer4, 0);
                                                        composer4.G();
                                                        composer4.H();
                                                        composer4.G();
                                                        composer4.G();
                                                    }
                                                    composer4.G();
                                                    composableLambdaImpl4.g(columnScopeInstance, composer4, 6);
                                                    composer4.G();
                                                    composer4.H();
                                                    composer4.G();
                                                    composer4.G();
                                                }
                                                return Unit.a;
                                            }
                                        }), composer3, 12582912, 96);
                                    }
                                    return Unit.a;
                                }
                            }), composer2, 3078);
                        }
                        return Unit.a;
                    }
                };
                sheetState2 = sheetState2;
                WindowInsets windowInsets4 = windowInsets2;
                ModalBottomSheetProperties modalBottomSheetProperties4 = modalBottomSheetProperties2;
                b(modalBottomSheetProperties4, (Function0) objF2, windowInsets4, ComposableLambdaKt.b(composerImpl, -1311525899, function8), composerImpl, 3072);
                if (sheetState2.c.e().f(SheetValue.g)) {
                    composerImpl.e(-203424502);
                    if ((i8 > 256 || !composerImpl.I(sheetState2)) && (i10 & 384) != 256) {
                    }
                    objF3 = composerImpl.f();
                    if (z6 || objF3 == composer$Companion$Empty$1) {
                        objF3 = new ModalBottomSheet_androidKt$ModalBottomSheet$4$1(sheetState2, null);
                        composerImpl.C(objF3);
                    }
                    composerImpl.T(false);
                    EffectsKt.c(composerImpl, sheetState2, (Function2) objF3);
                }
                f5 = f4;
                j4 = j7;
                f6 = f7;
                function4 = function3;
                windowInsets3 = windowInsets4;
                modifier3 = modifier2;
                modalBottomSheetProperties3 = modalBottomSheetProperties4;
                j5 = j6;
            } else {
                function1 = function5;
            }
            z = true;
            boolean z8 = z | zK2;
            if (i9 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z8 | z2;
            objF = composerImplO.f();
            if (z3) {
                objF = new Function1<Float, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1", f = "ModalBottomSheet.android.kt", l = {168}, m = "invokeSuspend")
                    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public int j;
                        public final /* synthetic */ SheetState k;
                        public final /* synthetic */ float l;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(SheetState sheetState, float f, Continuation continuation) {
                            super(2, continuation);
                            this.k = sheetState;
                            this.l = f;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new AnonymousClass1(this.k, this.l, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i = this.j;
                            Unit unit = Unit.a;
                            if (i == 0) {
                                ResultKt.b(obj);
                                this.j = 1;
                                Object objJ = this.k.c.j(this.l, this);
                                if (objJ != coroutineSingletons) {
                                    objJ = unit;
                                }
                                if (objJ == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i != 1) {
                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.b(obj);
                            }
                            return unit;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        float fFloatValue = ((Number) obj).floatValue();
                        final SheetState sheetState3 = sheetState2;
                        Job jobC = BuildersKt.c(contextScope, null, null, new AnonymousClass1(sheetState3, fFloatValue, null), 3);
                        final Function0 function9 = function0;
                        ((JobSupport) jobC).L0(new Function1<Throwable, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj2) {
                                if (!sheetState3.d()) {
                                    function9.invoke();
                                }
                                return Unit.a;
                            }
                        });
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            } else {
                objF = new Function1<Float, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1$1", f = "ModalBottomSheet.android.kt", l = {168}, m = "invokeSuspend")
                    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public int j;
                        public final /* synthetic */ SheetState k;
                        public final /* synthetic */ float l;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(SheetState sheetState, float f, Continuation continuation) {
                            super(2, continuation);
                            this.k = sheetState;
                            this.l = f;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new AnonymousClass1(this.k, this.l, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i = this.j;
                            Unit unit = Unit.a;
                            if (i == 0) {
                                ResultKt.b(obj);
                                this.j = 1;
                                Object objJ = this.k.c.j(this.l, this);
                                if (objJ != coroutineSingletons) {
                                    objJ = unit;
                                }
                                if (objJ == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i != 1) {
                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.b(obj);
                            }
                            return unit;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        float fFloatValue = ((Number) obj).floatValue();
                        final SheetState sheetState3 = sheetState2;
                        Job jobC = BuildersKt.c(contextScope, null, null, new AnonymousClass1(sheetState3, fFloatValue, null), 3);
                        final Function0 function9 = function0;
                        ((JobSupport) jobC).L0(new Function1<Throwable, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$settleToDismiss$1$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj2) {
                                if (!sheetState3.d()) {
                                    function9.invoke();
                                }
                                return Unit.a;
                            }
                        });
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            }
            final Function1 function9 = (Function1) objF;
            composerImplO.T(false);
            composerImplO.e(-203429778);
            boolean zK4 = ((i8 <= 256 && composerImplO.I(sheetState2)) || (i3 & 384) == 256) | composerImplO.k(contextScope);
            if (i9 == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = zK4 | z4;
            objF2 = composerImplO.f();
            if (z5) {
                objF2 = new Function0<Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1", f = "ModalBottomSheet.android.kt", l = {177}, m = "invokeSuspend")
                    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public int j;
                        public final /* synthetic */ SheetState k;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(SheetState sheetState, Continuation continuation) {
                            super(2, continuation);
                            this.k = sheetState;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new AnonymousClass1(this.k, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i = this.j;
                            if (i == 0) {
                                ResultKt.b(obj);
                                this.j = 1;
                                if (this.k.e(this) == coroutineSingletons) {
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

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2", f = "ModalBottomSheet.android.kt", l = {179}, m = "invokeSuspend")
                    final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public int j;
                        public final /* synthetic */ SheetState k;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass2(SheetState sheetState, Continuation continuation) {
                            super(2, continuation);
                            this.k = sheetState;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new AnonymousClass2(this.k, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i = this.j;
                            if (i == 0) {
                                ResultKt.b(obj);
                                this.j = 1;
                                if (this.k.c(this) == coroutineSingletons) {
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
                        SheetState sheetState3 = sheetState2;
                        SheetValue sheetValueB = sheetState3.b();
                        SheetValue sheetValue = SheetValue.g;
                        ContextScope contextScope2 = contextScope;
                        if (sheetValueB == sheetValue && sheetState3.c.e().f(SheetValue.h)) {
                            BuildersKt.c(contextScope2, null, null, new AnonymousClass1(sheetState3, null), 3);
                        } else {
                            Job jobC = BuildersKt.c(contextScope2, null, null, new AnonymousClass2(sheetState3, null), 3);
                            final Function0 function10 = function0;
                            ((JobSupport) jobC).L0(new Function1<Throwable, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1.3
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj) {
                                    function10.invoke();
                                    return Unit.a;
                                }
                            });
                        }
                        return Unit.a;
                    }
                };
                composerImplO.C(objF2);
            } else {
                objF2 = new Function0<Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$1", f = "ModalBottomSheet.android.kt", l = {177}, m = "invokeSuspend")
                    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public int j;
                        public final /* synthetic */ SheetState k;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(SheetState sheetState, Continuation continuation) {
                            super(2, continuation);
                            this.k = sheetState;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new AnonymousClass1(this.k, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i = this.j;
                            if (i == 0) {
                                ResultKt.b(obj);
                                this.j = 1;
                                if (this.k.e(this) == coroutineSingletons) {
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

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1$2", f = "ModalBottomSheet.android.kt", l = {179}, m = "invokeSuspend")
                    final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public int j;
                        public final /* synthetic */ SheetState k;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass2(SheetState sheetState, Continuation continuation) {
                            super(2, continuation);
                            this.k = sheetState;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new AnonymousClass2(this.k, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                            int i = this.j;
                            if (i == 0) {
                                ResultKt.b(obj);
                                this.j = 1;
                                if (this.k.c(this) == coroutineSingletons) {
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
                        SheetState sheetState3 = sheetState2;
                        SheetValue sheetValueB = sheetState3.b();
                        SheetValue sheetValue = SheetValue.g;
                        ContextScope contextScope2 = contextScope;
                        if (sheetValueB == sheetValue && sheetState3.c.e().f(SheetValue.h)) {
                            BuildersKt.c(contextScope2, null, null, new AnonymousClass1(sheetState3, null), 3);
                        } else {
                            Job jobC = BuildersKt.c(contextScope2, null, null, new AnonymousClass2(sheetState3, null), 3);
                            final Function0 function10 = function0;
                            ((JobSupport) jobC).L0(new Function1<Throwable, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2$1.3
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj) {
                                    function10.invoke();
                                    return Unit.a;
                                }
                            });
                        }
                        return Unit.a;
                    }
                };
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            int i11 = i3;
            composerImpl = composerImplO;
            final long j8 = jB;
            final float f8 = f3;
            final Function0 function10 = function1;
            final Shape shape4 = shape2;
            Function2<Composer, Integer, Unit> function11 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3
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
                        FillElement fillElement = SizeKt.c;
                        final ContextScope contextScope2 = contextScope;
                        final ComposableLambdaImpl composableLambdaImpl3 = composableLambdaImpl;
                        final long j9 = j6;
                        final Function0 function12 = function10;
                        final SheetState sheetState3 = sheetState2;
                        final Modifier modifier4 = modifier2;
                        final float f9 = f4;
                        final Function1 function13 = function9;
                        final Shape shape5 = shape4;
                        final long j10 = j;
                        final long j11 = j8;
                        final float f10 = f8;
                        final Function2 function14 = function3;
                        BoxWithConstraintsKt.a(fillElement, null, ComposableLambdaKt.b(composer2, 2008499679, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public final Object g(Object obj3, Object obj4, Object obj5) {
                                BoxWithConstraintsScope boxWithConstraintsScope = (BoxWithConstraintsScope) obj3;
                                Composer composer3 = (Composer) obj4;
                                int iIntValue = ((Number) obj5).intValue();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= composer3.I(boxWithConstraintsScope) ? 4 : 2;
                                }
                                if ((iIntValue & 19) == 18 && composer3.r()) {
                                    composer3.v();
                                } else {
                                    int iH = Constraints.h(boxWithConstraintsScope.getB());
                                    final SheetState sheetState4 = sheetState3;
                                    AnchoredDraggableState anchoredDraggableState = sheetState4.c;
                                    ModalBottomSheet_androidKt.c(j9, function12, ((SheetValue) anchoredDraggableState.h.getF()) != SheetValue.f, composer3, 0);
                                    final String strA = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_bottom_sheet_pane_title, composer3);
                                    Modifier modifierC = boxWithConstraintsScope.c(SizeKt.o(modifier4, f9, 1).K(SizeKt.a), Alignment.Companion.b);
                                    composer3.e(-1482644208);
                                    boolean zI2 = composer3.I(strA);
                                    Object objF7 = composer3.f();
                                    Composer$Companion$Empty$1 composer$Companion$Empty$2 = Composer.Companion.a;
                                    if (zI2 || objF7 == composer$Companion$Empty$2) {
                                        objF7 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj6) {
                                                SemanticsPropertiesKt.n((SemanticsPropertyReceiver) obj6, strA);
                                                return Unit.a;
                                            }
                                        };
                                        composer3.C(objF7);
                                    }
                                    composer3.G();
                                    Modifier modifierB = SemanticsModifierKt.b(modifierC, false, (Function1) objF7);
                                    composer3.e(-1482644143);
                                    boolean zI3 = composer3.I(sheetState4);
                                    Object objF8 = composer3.f();
                                    if (zI3 || objF8 == composer$Companion$Empty$2) {
                                        objF8 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$2$1
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj6) {
                                                return new IntOffset(IntOffsetKt.a(0, (int) sheetState4.c.g()));
                                            }
                                        };
                                        composer3.C(objF8);
                                    }
                                    composer3.G();
                                    Modifier modifierA = OffsetKt.a(modifierB, (Function1) objF8);
                                    composer3.e(-1482643839);
                                    boolean zI4 = composer3.I(sheetState4);
                                    Object objF9 = composer3.f();
                                    final Function1 function15 = function13;
                                    if (zI4 || objF9 == composer$Companion$Empty$2) {
                                        objF9 = new NestedScrollConnection() { // from class: androidx.compose.material3.SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1
                                            @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
                                            public final long A0(long j12, int i12) {
                                                float fE = Offset.e(j12);
                                                return (fE >= 0.0f || i12 != 1) ? Offset.b : androidx.compose.ui.geometry.OffsetKt.a(0.0f, sheetState4.c.d(fE));
                                            }

                                            @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
                                            public final Object M(long j12, long j13, Continuation continuation) {
                                                function15.i(new Float(Velocity.c(j13)));
                                                return new Velocity(j13);
                                            }

                                            @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
                                            public final Object Q0(long j12, Continuation continuation) {
                                                float fC = Velocity.c(j12);
                                                SheetState sheetState5 = sheetState4;
                                                float fG = sheetState5.c.g();
                                                float fB = sheetState5.c.e().b();
                                                if (fC >= 0.0f || fG <= fB) {
                                                    j12 = Velocity.b;
                                                } else {
                                                    function15.i(new Float(fC));
                                                }
                                                return new Velocity(j12);
                                            }

                                            @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
                                            public final long X(long j12, int i12, long j13) {
                                                return i12 == 1 ? androidx.compose.ui.geometry.OffsetKt.a(0.0f, sheetState4.c.d(Offset.e(j13))) : Offset.b;
                                            }
                                        };
                                        composer3.C(objF9);
                                    }
                                    composer3.G();
                                    Modifier modifierA2 = NestedScrollModifierKt.a(modifierA, (NestedScrollConnection) objF9, null);
                                    AnchoredDraggableState$draggableState$1 anchoredDraggableState$draggableState$1 = anchoredDraggableState.f;
                                    boolean zD = sheetState4.d();
                                    boolean z9 = anchoredDraggableState.m.getF() != null;
                                    composer3.e(-1482643097);
                                    boolean zI5 = composer3.I(function15);
                                    Object objF10 = composer3.f();
                                    if (zI5 || objF10 == composer$Companion$Empty$2) {
                                        objF10 = new ModalBottomSheet_androidKt$ModalBottomSheet$3$1$4$1(null, function15);
                                        composer3.C(objF10);
                                    }
                                    composer3.G();
                                    final float f11 = iH;
                                    Modifier modifierA3 = OnRemeasuredModifierKt.a(DraggableKt.c(modifierA2, anchoredDraggableState$draggableState$1, Orientation.f, zD, null, z9, (Function3) objF10, false, 168), new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$modalBottomSheetAnchors$1

                                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                        @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                                        public /* synthetic */ class WhenMappings {
                                            static {
                                                int[] iArr = new int[SheetValue.values().length];
                                                try {
                                                    iArr[0] = 1;
                                                } catch (NoSuchFieldError unused) {
                                                }
                                                try {
                                                    iArr[2] = 2;
                                                } catch (NoSuchFieldError unused2) {
                                                }
                                                try {
                                                    iArr[1] = 3;
                                                } catch (NoSuchFieldError unused3) {
                                                }
                                            }
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX WARN: Code duplicated, block: B:13:0x003c A[PHI: r2
  0x003c: PHI (r2v4 androidx.compose.material3.SheetValue) = (r2v2 androidx.compose.material3.SheetValue), (r2v3 androidx.compose.material3.SheetValue) binds: [B:12:0x003a, B:15:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object i(Object obj6) {
                                            final long j12 = ((IntSize) obj6).a;
                                            final float f12 = f11;
                                            final SheetState sheetState5 = sheetState4;
                                            DraggableAnchors draggableAnchorsA = AnchoredDraggableKt.a(new Function1<DraggableAnchorsConfig<SheetValue>, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$modalBottomSheetAnchors$1$newAnchors$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object i(Object obj7) {
                                                    DraggableAnchorsConfig draggableAnchorsConfig = (DraggableAnchorsConfig) obj7;
                                                    SheetValue sheetValue = SheetValue.f;
                                                    float f13 = f12;
                                                    draggableAnchorsConfig.a(sheetValue, f13);
                                                    int i12 = (int) (j12 & 4294967295L);
                                                    float f14 = i12;
                                                    float f15 = f13 / 2.0f;
                                                    if (f14 > f15 && !sheetState5.a) {
                                                        draggableAnchorsConfig.a(SheetValue.h, f15);
                                                    }
                                                    if (i12 != 0) {
                                                        draggableAnchorsConfig.a(SheetValue.g, Math.max(0.0f, f13 - f14));
                                                    }
                                                    return Unit.a;
                                                }
                                            });
                                            int iOrdinal = ((SheetValue) sheetState5.c.h.getF()).ordinal();
                                            SheetValue sheetValue = SheetValue.f;
                                            if (iOrdinal != 0) {
                                                if (iOrdinal != 1 && iOrdinal != 2) {
                                                    y5.d();
                                                    return null;
                                                }
                                                Map map = ((MapDraggableAnchors) draggableAnchorsA).a;
                                                SheetValue sheetValue2 = SheetValue.h;
                                                if (map.containsKey(sheetValue2)) {
                                                    sheetValue = sheetValue2;
                                                } else {
                                                    sheetValue2 = SheetValue.g;
                                                    if (map.containsKey(sheetValue2)) {
                                                        sheetValue = sheetValue2;
                                                    }
                                                }
                                            }
                                            sheetState5.c.k(draggableAnchorsA, sheetValue);
                                            return Unit.a;
                                        }
                                    });
                                    final ContextScope contextScope3 = contextScope2;
                                    final ComposableLambdaImpl composableLambdaImpl4 = composableLambdaImpl3;
                                    final Function2 function16 = function14;
                                    final SheetState sheetState5 = sheetState3;
                                    final Function0 function17 = function12;
                                    SurfaceKt.a(modifierA3, shape5, j10, j11, f10, 0.0f, null, ComposableLambdaKt.b(composer3, 1096570852, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt.ModalBottomSheet.3.1.5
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
                                        public final Object invoke(Object obj6, Object obj7) {
                                            Composer composer4 = (Composer) obj6;
                                            if ((((Number) obj7).intValue() & 3) == 2 && composer4.r()) {
                                                composer4.v();
                                            } else {
                                                FillElement fillElement2 = SizeKt.a;
                                                composer4.e(-483455358);
                                                MeasurePolicy measurePolicyA = ColumnKt.a(Arrangement.c, Alignment.Companion.k, composer4);
                                                composer4.e(-1323940314);
                                                int p = composer4.getP();
                                                PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer4.z();
                                                ComposeUiNode.b.getClass();
                                                Function0 function18 = ComposeUiNode.Companion.b;
                                                ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(fillElement2);
                                                if (composer4.s() == null) {
                                                    ComposablesKt.b();
                                                    throw null;
                                                }
                                                composer4.q();
                                                if (composer4.getO()) {
                                                    composer4.t(function18);
                                                } else {
                                                    composer4.A();
                                                }
                                                Function2 function19 = ComposeUiNode.Companion.g;
                                                Updater.a(composer4, measurePolicyA, function19);
                                                Function2 function110 = ComposeUiNode.Companion.f;
                                                Updater.a(composer4, persistentCompositionLocalMapZ, function110);
                                                Function2 function111 = ComposeUiNode.Companion.j;
                                                if (composer4.getO() || !Intrinsics.a(composer4.f(), Integer.valueOf(p))) {
                                                    e3.t(p, composer4, p, function111);
                                                }
                                                e3.w(composer4, composableLambdaImplC, composer4, 0, 2058660585);
                                                composer4.e(-11289086);
                                                Function2 function112 = function16;
                                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.a;
                                                if (function112 != null) {
                                                    final String strA2 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_bottom_sheet_collapse_description, composer4);
                                                    final String strA3 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_bottom_sheet_dismiss_description, composer4);
                                                    final String strA4 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_bottom_sheet_expand_description, composer4);
                                                    Modifier modifierA4 = columnScopeInstance.a(Modifier.Companion.f, Alignment.Companion.l);
                                                    composer4.e(-11288530);
                                                    final SheetState sheetState6 = sheetState5;
                                                    boolean zI6 = composer4.I(sheetState6) | composer4.I(strA3);
                                                    final Function0 function20 = function17;
                                                    boolean zI7 = zI6 | composer4.I(function20) | composer4.I(strA4);
                                                    final ContextScope contextScope4 = contextScope3;
                                                    boolean zK5 = zI7 | composer4.k(contextScope4) | composer4.I(strA2);
                                                    Object objF11 = composer4.f();
                                                    if (zK5 || objF11 == Composer.Companion.a) {
                                                        Function1<SemanticsPropertyReceiver, Unit> function21 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(1);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object i(Object obj8) {
                                                                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj8;
                                                                final Function0 function22 = function20;
                                                                Function0<Boolean> function23 = new Function0<Boolean>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$1
                                                                    {
                                                                        super(0);
                                                                    }

                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final Object invoke() {
                                                                        function22.invoke();
                                                                        return Boolean.TRUE;
                                                                    }
                                                                };
                                                                KProperty[] kPropertyArr = SemanticsPropertiesKt.a;
                                                                semanticsPropertyReceiver.b(SemanticsActions.s, new AccessibilityAction(strA3, function23));
                                                                final SheetState sheetState7 = sheetState6;
                                                                SheetValue sheetValueB = sheetState7.b();
                                                                final ContextScope contextScope5 = contextScope4;
                                                                SheetValue sheetValue = SheetValue.h;
                                                                if (sheetValueB == sheetValue) {
                                                                    semanticsPropertyReceiver.b(SemanticsActions.q, new AccessibilityAction(strA4, new Function0<Boolean>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$2

                                                                        /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$2$1, reason: invalid class name */
                                                                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                                                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                                                                        @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$2$1", f = "ModalBottomSheet.android.kt", l = {254}, m = "invokeSuspend")
                                                                        final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                                            public int j;
                                                                            public final /* synthetic */ SheetState k;

                                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                            public AnonymousClass1(SheetState sheetState, Continuation continuation) {
                                                                                super(2, continuation);
                                                                                this.k = sheetState;
                                                                            }

                                                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                            public final Continuation create(Object obj, Continuation continuation) {
                                                                                return new AnonymousClass1(this.k, continuation);
                                                                            }

                                                                            @Override // kotlin.jvm.functions.Function2
                                                                            public final Object invoke(Object obj, Object obj2) {
                                                                                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                                                                            }

                                                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                            public final Object invokeSuspend(Object obj) {
                                                                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                                                                int i = this.j;
                                                                                Unit unit = Unit.a;
                                                                                if (i == 0) {
                                                                                    ResultKt.b(obj);
                                                                                    this.j = 1;
                                                                                    AnchoredDraggableState anchoredDraggableState = this.k.c;
                                                                                    Object objC = AnchoredDraggableKt.c(anchoredDraggableState, SheetValue.g, anchoredDraggableState.l.d(), this);
                                                                                    if (objC != coroutineSingletons) {
                                                                                        objC = unit;
                                                                                    }
                                                                                    if (objC == coroutineSingletons) {
                                                                                        return coroutineSingletons;
                                                                                    }
                                                                                } else {
                                                                                    if (i != 1) {
                                                                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                                                                        return null;
                                                                                    }
                                                                                    ResultKt.b(obj);
                                                                                }
                                                                                return unit;
                                                                            }
                                                                        }

                                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                        {
                                                                            super(0);
                                                                        }

                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            if (((Boolean) sheetState7.c.d.i(SheetValue.g)).booleanValue()) {
                                                                                BuildersKt.c(contextScope5, null, null, new AnonymousClass1(sheetState7, null), 3);
                                                                            }
                                                                            return Boolean.TRUE;
                                                                        }
                                                                    }));
                                                                } else if (sheetState7.c.e().f(sheetValue)) {
                                                                    semanticsPropertyReceiver.b(SemanticsActions.r, new AccessibilityAction(strA2, new Function0<Boolean>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$3

                                                                        /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$3$1, reason: invalid class name */
                                                                        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                                                                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                                                                        @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$3$1$5$1$1$1$1$3$1", f = "ModalBottomSheet.android.kt", l = {264}, m = "invokeSuspend")
                                                                        final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                                            public int j;
                                                                            public final /* synthetic */ SheetState k;

                                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                            public AnonymousClass1(SheetState sheetState, Continuation continuation) {
                                                                                super(2, continuation);
                                                                                this.k = sheetState;
                                                                            }

                                                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                            public final Continuation create(Object obj, Continuation continuation) {
                                                                                return new AnonymousClass1(this.k, continuation);
                                                                            }

                                                                            @Override // kotlin.jvm.functions.Function2
                                                                            public final Object invoke(Object obj, Object obj2) {
                                                                                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                                                                            }

                                                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                            public final Object invokeSuspend(Object obj) {
                                                                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                                                                int i = this.j;
                                                                                if (i == 0) {
                                                                                    ResultKt.b(obj);
                                                                                    this.j = 1;
                                                                                    if (this.k.e(this) == coroutineSingletons) {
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
                                                                            SheetState sheetState8 = sheetState7;
                                                                            if (((Boolean) sheetState8.c.d.i(SheetValue.h)).booleanValue()) {
                                                                                BuildersKt.c(contextScope5, null, null, new AnonymousClass1(sheetState8, null), 3);
                                                                            }
                                                                            return Boolean.TRUE;
                                                                        }
                                                                    }));
                                                                }
                                                                return Unit.a;
                                                            }
                                                        };
                                                        composer4.C(function21);
                                                        objF11 = function21;
                                                    }
                                                    composer4.G();
                                                    Modifier modifierB2 = SemanticsModifierKt.b(modifierA4, true, (Function1) objF11);
                                                    composer4.e(733328855);
                                                    MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composer4);
                                                    composer4.e(-1323940314);
                                                    int p2 = composer4.getP();
                                                    PersistentCompositionLocalMap persistentCompositionLocalMapZ2 = composer4.z();
                                                    ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierB2);
                                                    if (composer4.s() == null) {
                                                        ComposablesKt.b();
                                                        throw null;
                                                    }
                                                    composer4.q();
                                                    if (composer4.getO()) {
                                                        composer4.t(function18);
                                                    } else {
                                                        composer4.A();
                                                    }
                                                    Updater.a(composer4, measurePolicyC, function19);
                                                    Updater.a(composer4, persistentCompositionLocalMapZ2, function110);
                                                    if (composer4.getO() || !Intrinsics.a(composer4.f(), Integer.valueOf(p2))) {
                                                        e3.t(p2, composer4, p2, function111);
                                                    }
                                                    e3.w(composer4, composableLambdaImplC2, composer4, 0, 2058660585);
                                                    function112.invoke(composer4, 0);
                                                    composer4.G();
                                                    composer4.H();
                                                    composer4.G();
                                                    composer4.G();
                                                }
                                                composer4.G();
                                                composableLambdaImpl4.g(columnScopeInstance, composer4, 6);
                                                composer4.G();
                                                composer4.H();
                                                composer4.G();
                                                composer4.G();
                                            }
                                            return Unit.a;
                                        }
                                    }), composer3, 12582912, 96);
                                }
                                return Unit.a;
                            }
                        }), composer2, 3078);
                    }
                    return Unit.a;
                }
            };
            sheetState2 = sheetState2;
            WindowInsets windowInsets5 = windowInsets2;
            ModalBottomSheetProperties modalBottomSheetProperties5 = modalBottomSheetProperties2;
            b(modalBottomSheetProperties5, (Function0) objF2, windowInsets5, ComposableLambdaKt.b(composerImpl, -1311525899, function11), composerImpl, 3072);
            if (sheetState2.c.e().f(SheetValue.g)) {
                composerImpl.e(-203424502);
                z6 = i8 > 256 ? false : false;
                objF3 = composerImpl.f();
                if (z6) {
                    objF3 = new ModalBottomSheet_androidKt$ModalBottomSheet$4$1(sheetState2, null);
                    composerImpl.C(objF3);
                } else {
                    objF3 = new ModalBottomSheet_androidKt$ModalBottomSheet$4$1(sheetState2, null);
                    composerImpl.C(objF3);
                }
                composerImpl.T(false);
                EffectsKt.c(composerImpl, sheetState2, (Function2) objF3);
            }
            f5 = f4;
            j4 = j8;
            f6 = f8;
            function4 = function3;
            windowInsets3 = windowInsets5;
            modifier3 = modifier2;
            modalBottomSheetProperties3 = modalBottomSheetProperties5;
            j5 = j6;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    ModalBottomSheet_androidKt.a(function0, modifier3, sheetState2, f5, shape, j, j4, f6, j5, function4, windowInsets3, modalBottomSheetProperties3, composableLambdaImpl, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final ModalBottomSheetProperties modalBottomSheetProperties, final Function0 function0, final WindowInsets windowInsets, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        int i2;
        ComposerImpl composerImplO = composer.o(738805080);
        if ((i & 6) == 0) {
            i2 = (composerImplO.I(modalBottomSheetProperties) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.k(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.I(windowInsets) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImplO.r()) {
            composerImplO.v();
        } else {
            View view = (View) composerImplO.w(AndroidCompositionLocals_androidKt.f);
            UUID uuid = (UUID) RememberSaveableKt.b(new Object[0], null, ModalBottomSheet_androidKt$ModalBottomSheetPopup$id$1.g, composerImplO, 6);
            CompositionContext compositionContextC = ComposablesKt.c(composerImplO);
            final MutableState mutableStateJ = SnapshotStateKt.j(composableLambdaImpl, composerImplO);
            final LayoutDirection layoutDirection = (LayoutDirection) composerImplO.w(CompositionLocalsKt.k);
            composerImplO.e(173201889);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            Object obj = objF;
            if (objF == composer$Companion$Empty$1) {
                ModalBottomSheetWindow modalBottomSheetWindow = new ModalBottomSheetWindow(modalBottomSheetProperties, function0, view, uuid);
                ComposableLambdaImpl composableLambdaImpl2 = new ComposableLambdaImpl(-114385661, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetPopup$modalBottomSheetWindow$1$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetPopup$modalBottomSheetWindow$1$1$1$1, reason: invalid class name */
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
                    public final Object invoke(Object obj2, Object obj3) {
                        Composer composer2 = (Composer) obj2;
                        if ((((Number) obj3).intValue() & 3) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.g;
                            Modifier modifierA = Modifier.Companion.f;
                            Modifier modifierB = WindowInsetsPaddingKt.b(SemanticsModifierKt.b(modifierA, false, anonymousClass1), windowInsets);
                            if (Build.VERSION.SDK_INT >= 33) {
                                modifierA = ComposedModifierKt.a(modifierA, InspectableValueKt.a(), new WindowInsetsPadding_androidKt$imePadding$$inlined$windowInsetsPadding$1(3));
                            }
                            Modifier modifierK = modifierB.K(modifierA);
                            composer2.e(733328855);
                            MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composer2);
                            composer2.e(-1323940314);
                            int p = composer2.getP();
                            PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                            ComposeUiNode.b.getClass();
                            Function0 function1 = ComposeUiNode.Companion.b;
                            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierK);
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
                            Updater.a(composer2, measurePolicyC, ComposeUiNode.Companion.g);
                            Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                            Function2 function2 = ComposeUiNode.Companion.j;
                            if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                                e3.t(p, composer2, p, function2);
                            }
                            e3.w(composer2, composableLambdaImplC, composer2, 0, 2058660585);
                            ((Function2) mutableStateJ.getF()).invoke(composer2, 0);
                            composer2.G();
                            composer2.H();
                            composer2.G();
                            composer2.G();
                        }
                        return Unit.a;
                    }
                }, true);
                if (compositionContextC != null) {
                    modalBottomSheetWindow.setParentCompositionContext(compositionContextC);
                }
                modalBottomSheetWindow.t.setValue(composableLambdaImpl2);
                modalBottomSheetWindow.u = true;
                composerImplO.C(modalBottomSheetWindow);
                obj = modalBottomSheetWindow;
            }
            final ModalBottomSheetWindow modalBottomSheetWindow2 = (ModalBottomSheetWindow) obj;
            composerImplO.T(false);
            composerImplO.e(173202877);
            boolean zK = composerImplO.k(modalBottomSheetWindow2) | composerImplO.I(layoutDirection);
            Object objF2 = composerImplO.f();
            if (zK || objF2 == composer$Companion$Empty$1) {
                objF2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetPopup$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        final ModalBottomSheetWindow modalBottomSheetWindow3 = modalBottomSheetWindow2;
                        modalBottomSheetWindow3.r.addView(modalBottomSheetWindow3, modalBottomSheetWindow3.s);
                        modalBottomSheetWindow3.h(layoutDirection);
                        return new DisposableEffectResult() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetPopup$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public final void b() {
                                ModalBottomSheetWindow modalBottomSheetWindow4 = modalBottomSheetWindow3;
                                modalBottomSheetWindow4.c();
                                modalBottomSheetWindow4.setTag(com.motorola.motobuds.R.id.view_tree_lifecycle_owner, null);
                                modalBottomSheetWindow4.setTag(com.motorola.motobuds.R.id.view_tree_saved_state_registry_owner, null);
                                modalBottomSheetWindow4.p.getViewTreeObserver().removeOnGlobalLayoutListener(modalBottomSheetWindow4);
                                modalBottomSheetWindow4.r.removeViewImmediate(modalBottomSheetWindow4);
                            }
                        };
                    }
                };
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            EffectsKt.b(modalBottomSheetWindow2, (Function1) objF2, composerImplO);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetPopup$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Number) obj3).intValue();
                    ModalBottomSheet_androidKt.b(modalBottomSheetProperties, function0, windowInsets, composableLambdaImpl, (Composer) obj2, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(final long j, final Function0 function0, final boolean z, Composer composer, final int i) {
        int i2;
        ComposerImpl composerImplO = composer.o(1053897700);
        if ((i & 6) == 0) {
            i2 = (composerImplO.i(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.k(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.c(z) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerImplO.r()) {
            composerImplO.v();
        } else if (j != Color.g) {
            final State stateB = AnimateAsStateKt.b(z ? 1.0f : 0.0f, new TweenSpec(0, (Easing) null, 7), composerImplO, 48);
            composerImplO.e(-1858718943);
            Modifier modifierA = Modifier.Companion.f;
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (z) {
                composerImplO.e(-1858718859);
                boolean z2 = (i2 & 112) == 32;
                Object objF = composerImplO.f();
                if (z2 || objF == composer$Companion$Empty$1) {
                    objF = new ModalBottomSheet_androidKt$Scrim$dismissSheet$1$1(function0, null);
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                modifierA = SemanticsModifierKt.a(SuspendingPointerInputFilterKt.a(modifierA, function0, (Function2) objF), ModalBottomSheet_androidKt$Scrim$dismissSheet$2.g);
            }
            composerImplO.T(false);
            Modifier modifierK = SizeKt.c.K(modifierA);
            composerImplO.e(-1858718531);
            boolean zI = composerImplO.I(stateB) | ((i2 & 14) == 4);
            Object objF2 = composerImplO.f();
            if (zI || objF2 == composer$Companion$Empty$1) {
                objF2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$Scrim$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        DrawScope.H((DrawScope) obj, j, 0L, 0L, ((Number) stateB.getF()).floatValue(), null, 118);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            CanvasKt.a(modifierK, (Function1) objF2, composerImplO, 0);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$Scrim$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    ModalBottomSheet_androidKt.c(j, function0, z, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final SheetState d(int i, int i2, Composer composer) {
        composer.e(-1261794383);
        boolean z = true;
        final boolean z2 = (i2 & 1) == 0;
        int i3 = (i & 14) | 384;
        composer.e(1032784200);
        final Density density = (Density) composer.w(CompositionLocalsKt.e);
        Boolean boolValueOf = Boolean.valueOf(z2);
        final ModalBottomSheet_androidKt$rememberModalBottomSheetState$1 modalBottomSheet_androidKt$rememberModalBottomSheetState$1 = ModalBottomSheet_androidKt$rememberModalBottomSheetState$1.g;
        Object[] objArr = {boolValueOf, modalBottomSheet_androidKt$rememberModalBottomSheetState$1};
        Function1<SheetValue, SheetState> function1 = new Function1<SheetValue, SheetState>() { // from class: androidx.compose.material3.SheetState$Companion$Saver$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Function1 function2 = modalBottomSheet_androidKt$rememberModalBottomSheetState$1;
                return new SheetState(z2, density, (SheetValue) obj, function2, false);
            }
        };
        SaverKt$Saver$1 saverKt$Saver$1 = SaverKt.a;
        SaverKt$Saver$1 saverKt$Saver$2 = new SaverKt$Saver$1(function1, SheetState$Companion$Saver$1.g);
        composer.e(1097108455);
        if ((((i3 & 14) ^ 6) <= 4 || !composer.c(z2)) && (i3 & 6) != 4) {
            z = false;
        }
        final boolean z3 = false;
        boolean zI = composer.I(density) | z | composer.I(modalBottomSheet_androidKt$rememberModalBottomSheetState$1) | composer.c(false);
        Object objF = composer.f();
        if (zI || objF == Composer.Companion.a) {
            final SheetValue sheetValue = SheetValue.f;
            Object obj = new Function0<SheetState>() { // from class: androidx.compose.material3.SheetDefaultsKt$rememberSheetState$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return new SheetState(z2, density, sheetValue, modalBottomSheet_androidKt$rememberModalBottomSheetState$1, z3);
                }
            };
            composer.C(obj);
            objF = obj;
        }
        composer.G();
        SheetState sheetState = (SheetState) RememberSaveableKt.b(objArr, saverKt$Saver$2, (Function0) objF, composer, 4);
        composer.G();
        composer.G();
        return sheetState;
    }
}

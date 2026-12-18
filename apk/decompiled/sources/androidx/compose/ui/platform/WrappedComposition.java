package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionServices;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.tooling.InspectionTablesKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.motorola.motobuds.R;
import defpackage.j;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableSet;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/WrappedComposition;", "Landroidx/compose/runtime/Composition;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroidx/compose/runtime/CompositionServices;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class WrappedComposition implements Composition, LifecycleEventObserver, CompositionServices {
    public final AndroidComposeView f;
    public final CompositionImpl g;
    public boolean h;
    public Lifecycle i;
    public Function2 j = ComposableSingletons$Wrapper_androidKt.a;

    public WrappedComposition(AndroidComposeView androidComposeView, CompositionImpl compositionImpl) {
        this.f = androidComposeView;
        this.g = compositionImpl;
    }

    @Override // androidx.compose.runtime.Composition
    public final void b() {
        if (!this.h) {
            this.h = true;
            this.f.getView().setTag(R.id.wrapped_composition_tag, null);
            Lifecycle lifecycle = this.i;
            if (lifecycle != null) {
                lifecycle.c(this);
            }
        }
        this.g.b();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void i(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            b();
        } else {
            if (event != Lifecycle.Event.ON_CREATE || this.h) {
                return;
            }
            m(this.j);
        }
    }

    @Override // androidx.compose.runtime.Composition
    public final void m(final Function2 function2) {
        this.f.setOnViewTreeOwnersAvailable(new Function1<AndroidComposeView.ViewTreeOwners, Unit>() { // from class: androidx.compose.ui.platform.WrappedComposition$setContent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                AndroidComposeView.ViewTreeOwners viewTreeOwners = (AndroidComposeView.ViewTreeOwners) obj;
                final WrappedComposition wrappedComposition = this.g;
                if (!wrappedComposition.h) {
                    LifecycleRegistry k = viewTreeOwners.a.getK();
                    final Function2 function3 = function2;
                    wrappedComposition.j = function3;
                    if (wrappedComposition.i == null) {
                        wrappedComposition.i = k;
                        k.a(wrappedComposition);
                    } else if (k.d.compareTo(Lifecycle.State.h) >= 0) {
                        wrappedComposition.g.m(new ComposableLambdaImpl(-2000640158, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.platform.WrappedComposition$setContent$1.1

                            /* JADX INFO: renamed from: androidx.compose.ui.platform.WrappedComposition$setContent$1$1$1, reason: invalid class name and collision with other inner class name */
                            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                            @DebugMetadata(c = "androidx.compose.ui.platform.WrappedComposition$setContent$1$1$1", f = "Wrapper.android.kt", l = {136}, m = "invokeSuspend")
                            final class C00541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                public int j;
                                public final /* synthetic */ WrappedComposition k;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public C00541(WrappedComposition wrappedComposition, Continuation continuation) {
                                    super(2, continuation);
                                    this.k = wrappedComposition;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation create(Object obj, Continuation continuation) {
                                    return new C00541(this.k, continuation);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ((C00541) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) throws Throwable {
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                                    int i = this.j;
                                    Unit unit = Unit.a;
                                    if (i != 0) {
                                        if (i == 1) {
                                            ResultKt.b(obj);
                                            return unit;
                                        }
                                        j.m("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ResultKt.b(obj);
                                    AndroidComposeView androidComposeView = this.k.f;
                                    this.j = 1;
                                    Object objN = androidComposeView.t.n(this);
                                    if (objN != coroutineSingletons) {
                                        objN = unit;
                                    }
                                    return objN == coroutineSingletons ? coroutineSingletons : unit;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                Composer composer = (Composer) obj2;
                                if ((((Number) obj3).intValue() & 11) == 2 && composer.r()) {
                                    composer.v();
                                } else {
                                    final WrappedComposition wrappedComposition2 = wrappedComposition;
                                    AndroidComposeView androidComposeView = wrappedComposition2.f;
                                    Object tag = androidComposeView.getTag(R.id.inspection_slot_table_set);
                                    Set set = (!(tag instanceof Set) || ((tag instanceof KMappedMarker) && !(tag instanceof KMutableSet))) ? null : (Set) tag;
                                    if (set == null) {
                                        Object parent = androidComposeView.getParent();
                                        View view = parent instanceof View ? (View) parent : null;
                                        Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                                        set = (!(tag2 instanceof Set) || ((tag2 instanceof KMappedMarker) && !(tag2 instanceof KMutableSet))) ? null : (Set) tag2;
                                    }
                                    if (set != null) {
                                        set.add(composer.getC());
                                        composer.a();
                                    }
                                    EffectsKt.c(composer, androidComposeView, new C00541(wrappedComposition2, null));
                                    ProvidedValue providedValueB = InspectionTablesKt.a.b(set);
                                    final Function2 function4 = function3;
                                    CompositionLocalKt.a(providedValueB, ComposableLambdaKt.b(composer, -1193460702, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.platform.WrappedComposition.setContent.1.1.2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj4, Object obj5) {
                                            Composer composer2 = (Composer) obj4;
                                            if ((((Number) obj5).intValue() & 11) == 2 && composer2.r()) {
                                                composer2.v();
                                            } else {
                                                AndroidCompositionLocals_androidKt.a(wrappedComposition2.f, function4, composer2, 8);
                                            }
                                            return Unit.a;
                                        }
                                    }), composer, 56);
                                }
                                return Unit.a;
                            }
                        }, true));
                    }
                }
                return Unit.a;
            }
        });
    }
}

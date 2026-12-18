package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StructuralEqualityPolicy;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalMaterial3Api
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/material3/AnchoredDraggableState;", "T", "", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@Stable
@SourceDebugExtension
public final class AnchoredDraggableState<T> {
    public final Function1 a;
    public final Function0 b;
    public final AnimationSpec c;
    public final Function1 d;
    public final ParcelableSnapshotMutableState g;
    public final InternalMutatorMutex e = new InternalMutatorMutex();
    public final AnchoredDraggableState$draggableState$1 f = new AnchoredDraggableState$draggableState$1(this);
    public final State h = SnapshotStateKt.d(new Function0<Object>() { // from class: androidx.compose.material3.AnchoredDraggableState$targetValue$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AnchoredDraggableState anchoredDraggableState = this.g;
            Object f = anchoredDraggableState.m.getF();
            if (f != null) {
                return f;
            }
            float fD = anchoredDraggableState.j.d();
            boolean zIsNaN = Float.isNaN(fD);
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = anchoredDraggableState.g;
            return !zIsNaN ? anchoredDraggableState.c(fD, 0.0f, parcelableSnapshotMutableState.getF()) : parcelableSnapshotMutableState.getF();
        }
    });
    public final State i = SnapshotStateKt.d(new Function0<Object>() { // from class: androidx.compose.material3.AnchoredDraggableState$closestValue$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AnchoredDraggableState anchoredDraggableState = this.g;
            Object f = anchoredDraggableState.m.getF();
            if (f != null) {
                return f;
            }
            float fD = anchoredDraggableState.j.d();
            boolean zIsNaN = Float.isNaN(fD);
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = anchoredDraggableState.g;
            if (zIsNaN) {
                return parcelableSnapshotMutableState.getF();
            }
            Object f2 = parcelableSnapshotMutableState.getF();
            DraggableAnchors draggableAnchorsE = anchoredDraggableState.e();
            float fE = draggableAnchorsE.e(f2);
            if (fE != fD && !Float.isNaN(fE)) {
                if (fE < fD) {
                    Object objC = draggableAnchorsE.c(fD, true);
                    if (objC != null) {
                        return objC;
                    }
                } else {
                    Object objC2 = draggableAnchorsE.c(fD, false);
                    if (objC2 != null) {
                        return objC2;
                    }
                }
            }
            return f2;
        }
    });
    public final ParcelableSnapshotMutableFloatState j = PrimitiveSnapshotStateKt.a(Float.NaN);
    public final State k = SnapshotStateKt.c(SnapshotStateKt.l(), new Function0<Float>() { // from class: androidx.compose.material3.AnchoredDraggableState$progress$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AnchoredDraggableState anchoredDraggableState = this.g;
            float fE = anchoredDraggableState.e().e(anchoredDraggableState.g.getF());
            float fE2 = anchoredDraggableState.e().e(anchoredDraggableState.i.getF()) - fE;
            float fAbs = Math.abs(fE2);
            float f = 1.0f;
            if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                float fG = (anchoredDraggableState.g() - fE) / fE2;
                if (fG < 1.0E-6f) {
                    f = 0.0f;
                } else if (fG <= 0.999999f) {
                    f = fG;
                }
            }
            return Float.valueOf(f);
        }
    });
    public final ParcelableSnapshotMutableFloatState l = PrimitiveSnapshotStateKt.a(0.0f);
    public final ParcelableSnapshotMutableState m = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
    public final ParcelableSnapshotMutableState n = SnapshotStateKt.e(new MapDraggableAnchors(EmptyMap.f), StructuralEqualityPolicy.a);
    public final AnchoredDraggableState$anchoredDragScope$1 o = new AnchoredDragScope() { // from class: androidx.compose.material3.AnchoredDraggableState$anchoredDragScope$1
        @Override // androidx.compose.material3.AnchoredDragScope
        public final void a(float f, float f2) {
            AnchoredDraggableState anchoredDraggableState = this.a;
            anchoredDraggableState.j.l(f);
            anchoredDraggableState.l.l(f2);
        }
    };

    /* JADX INFO: renamed from: androidx.compose.material3.AnchoredDraggableState$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    final class AnonymousClass1 extends Lambda implements Function1<Object, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Object i(Object obj) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.AnchoredDraggableState$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    final class AnonymousClass2 extends Lambda implements Function1<Object, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Object i(Object obj) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/AnchoredDraggableState$Companion;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: Type inference failed for: r1v16, types: [androidx.compose.material3.AnchoredDraggableState$anchoredDragScope$1] */
    public AnchoredDraggableState(Object obj, Function1 function1, Function0 function0, AnimationSpec animationSpec, Function1 function2) {
        this.a = function1;
        this.b = function0;
        this.c = animationSpec;
        this.d = function2;
        this.g = SnapshotStateKt.e(obj, StructuralEqualityPolicy.a);
    }

    public static void l(AnchoredDraggableState anchoredDraggableState, DraggableAnchors draggableAnchors) {
        Object f;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = anchoredDraggableState.j;
        State state = anchoredDraggableState.h;
        if (Float.isNaN(parcelableSnapshotMutableFloatState.d())) {
            f = state.getF();
        } else {
            f = ((MapDraggableAnchors) draggableAnchors).d(anchoredDraggableState.j.d());
            if (f == null) {
                f = state.getF();
            }
        }
        anchoredDraggableState.k(draggableAnchors, f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(MutatePriority mutatePriority, Function3 function3, ContinuationImpl continuationImpl) {
        AnchoredDraggableState$anchoredDrag$1 anchoredDraggableState$anchoredDrag$1;
        if (continuationImpl instanceof AnchoredDraggableState$anchoredDrag$1) {
            anchoredDraggableState$anchoredDrag$1 = (AnchoredDraggableState$anchoredDrag$1) continuationImpl;
            int i = anchoredDraggableState$anchoredDrag$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                anchoredDraggableState$anchoredDrag$1.l = i - Integer.MIN_VALUE;
            } else {
                anchoredDraggableState$anchoredDrag$1 = new AnchoredDraggableState$anchoredDrag$1(this, continuationImpl);
            }
        } else {
            anchoredDraggableState$anchoredDrag$1 = new AnchoredDraggableState$anchoredDrag$1(this, continuationImpl);
        }
        Object obj = anchoredDraggableState$anchoredDrag$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = anchoredDraggableState$anchoredDrag$1.l;
        try {
            if (i2 == 0) {
                ResultKt.b(obj);
                InternalMutatorMutex internalMutatorMutex = this.e;
                AnchoredDraggableState$anchoredDrag$2 anchoredDraggableState$anchoredDrag$2 = new AnchoredDraggableState$anchoredDrag$2(this, null, function3);
                anchoredDraggableState$anchoredDrag$1.i = this;
                anchoredDraggableState$anchoredDrag$1.l = 1;
                internalMutatorMutex.getClass();
                if (CoroutineScopeKt.c(new InternalMutatorMutex$mutate$2(mutatePriority, internalMutatorMutex, anchoredDraggableState$anchoredDrag$2, null), anchoredDraggableState$anchoredDrag$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = anchoredDraggableState$anchoredDrag$1.i;
                ResultKt.b(obj);
            }
            DraggableAnchors draggableAnchorsE = this.e();
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.j;
            Object objD = draggableAnchorsE.d(parcelableSnapshotMutableFloatState.d());
            if (objD != null && Math.abs(parcelableSnapshotMutableFloatState.d() - this.e().e(objD)) <= 0.5f && ((Boolean) this.d.i(objD)).booleanValue()) {
                this.h(objD);
            }
            return Unit.a;
        } catch (Throwable th) {
            DraggableAnchors draggableAnchorsE2 = this.e();
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = this.j;
            Object objD2 = draggableAnchorsE2.d(parcelableSnapshotMutableFloatState2.d());
            if (objD2 != null && Math.abs(parcelableSnapshotMutableFloatState2.d() - this.e().e(objD2)) <= 0.5f && ((Boolean) this.d.i(objD2)).booleanValue()) {
                this.h(objD2);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Object obj, MutatePriority mutatePriority, Function4 function4, ContinuationImpl continuationImpl) {
        AnchoredDraggableState$anchoredDrag$3 anchoredDraggableState$anchoredDrag$3;
        if (continuationImpl instanceof AnchoredDraggableState$anchoredDrag$3) {
            anchoredDraggableState$anchoredDrag$3 = (AnchoredDraggableState$anchoredDrag$3) continuationImpl;
            int i = anchoredDraggableState$anchoredDrag$3.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                anchoredDraggableState$anchoredDrag$3.l = i - Integer.MIN_VALUE;
            } else {
                anchoredDraggableState$anchoredDrag$3 = new AnchoredDraggableState$anchoredDrag$3(this, continuationImpl);
            }
        } else {
            anchoredDraggableState$anchoredDrag$3 = new AnchoredDraggableState$anchoredDrag$3(this, continuationImpl);
        }
        Object obj2 = anchoredDraggableState$anchoredDrag$3.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = anchoredDraggableState$anchoredDrag$3.l;
        try {
            if (i2 == 0) {
                ResultKt.b(obj2);
                if (e().f(obj)) {
                    InternalMutatorMutex internalMutatorMutex = this.e;
                    AnchoredDraggableState$anchoredDrag$4 anchoredDraggableState$anchoredDrag$4 = new AnchoredDraggableState$anchoredDrag$4(this, obj, function4, null);
                    anchoredDraggableState$anchoredDrag$3.i = this;
                    anchoredDraggableState$anchoredDrag$3.l = 1;
                    internalMutatorMutex.getClass();
                    if (CoroutineScopeKt.c(new InternalMutatorMutex$mutate$2(mutatePriority, internalMutatorMutex, anchoredDraggableState$anchoredDrag$4, null), anchoredDraggableState$anchoredDrag$3) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    h(obj);
                }
                return Unit.a;
            }
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = anchoredDraggableState$anchoredDrag$3.i;
            ResultKt.b(obj2);
            this.i(null);
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.j;
            Object objD = this.e().d(parcelableSnapshotMutableFloatState.d());
            if (objD != null && Math.abs(parcelableSnapshotMutableFloatState.d() - this.e().e(objD)) <= 0.5f && ((Boolean) this.d.i(objD)).booleanValue()) {
                this.h(objD);
            }
            return Unit.a;
        } catch (Throwable th) {
            this.i(null);
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = this.j;
            Object objD2 = this.e().d(parcelableSnapshotMutableFloatState2.d());
            if (objD2 != null && Math.abs(parcelableSnapshotMutableFloatState2.d() - this.e().e(objD2)) <= 0.5f && ((Boolean) this.d.i(objD2)).booleanValue()) {
                this.h(objD2);
            }
            throw th;
        }
    }

    public final Object c(float f, float f2, Object obj) {
        DraggableAnchors draggableAnchorsE = e();
        float fE = draggableAnchorsE.e(obj);
        float fFloatValue = ((Number) this.b.invoke()).floatValue();
        if (fE != f && !Float.isNaN(fE)) {
            Function1 function1 = this.a;
            if (fE < f) {
                if (f2 >= fFloatValue) {
                    Object objC = draggableAnchorsE.c(f, true);
                    objC.getClass();
                    return objC;
                }
                Object objC2 = draggableAnchorsE.c(f, true);
                objC2.getClass();
                if (f >= Math.abs(Math.abs(((Number) function1.i(Float.valueOf(Math.abs(draggableAnchorsE.e(objC2) - fE)))).floatValue()) + fE)) {
                    return objC2;
                }
            } else {
                if (f2 <= (-fFloatValue)) {
                    Object objC3 = draggableAnchorsE.c(f, false);
                    objC3.getClass();
                    return objC3;
                }
                Object objC4 = draggableAnchorsE.c(f, false);
                objC4.getClass();
                float fAbs = Math.abs(fE - Math.abs(((Number) function1.i(Float.valueOf(Math.abs(fE - draggableAnchorsE.e(objC4))))).floatValue()));
                if (f >= 0.0f ? f <= fAbs : Math.abs(f) >= fAbs) {
                    return objC4;
                }
            }
        }
        return obj;
    }

    public final float d(float f) {
        float f2 = f(f);
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.j;
        float fD = Float.isNaN(parcelableSnapshotMutableFloatState.d()) ? 0.0f : parcelableSnapshotMutableFloatState.d();
        parcelableSnapshotMutableFloatState.l(f2);
        return f2 - fD;
    }

    public final DraggableAnchors e() {
        return (DraggableAnchors) this.n.getF();
    }

    public final float f(float f) {
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.j;
        return RangesKt.b((Float.isNaN(parcelableSnapshotMutableFloatState.d()) ? 0.0f : parcelableSnapshotMutableFloatState.d()) + f, e().b(), e().g());
    }

    public final float g() {
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.j;
        if (!Float.isNaN(parcelableSnapshotMutableFloatState.d())) {
            return parcelableSnapshotMutableFloatState.d();
        }
        j.m("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        return 0.0f;
    }

    public final void h(Object obj) {
        this.g.setValue(obj);
    }

    public final void i(Object obj) {
        this.m.setValue(obj);
    }

    public final Object j(float f, SuspendLambda suspendLambda) {
        Object f2 = this.g.getF();
        Object objC = c(g(), f, f2);
        if (((Boolean) this.d.i(objC)).booleanValue()) {
            Object objC2 = AnchoredDraggableKt.c(this, objC, f, suspendLambda);
            if (objC2 == CoroutineSingletons.f) {
                return objC2;
            }
        } else {
            Object objC3 = AnchoredDraggableKt.c(this, f2, f, suspendLambda);
            if (objC3 == CoroutineSingletons.f) {
                return objC3;
            }
        }
        return Unit.a;
    }

    public final void k(DraggableAnchors draggableAnchors, final Object obj) {
        if (Intrinsics.a(e(), draggableAnchors)) {
            return;
        }
        this.n.setValue(draggableAnchors);
        Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.material3.AnchoredDraggableState$trySnapTo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                AnchoredDraggableState anchoredDraggableState = this.g;
                AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = anchoredDraggableState.o;
                DraggableAnchors draggableAnchorsE = anchoredDraggableState.e();
                Object obj2 = obj;
                float fE = draggableAnchorsE.e(obj2);
                if (!Float.isNaN(fE)) {
                    anchoredDraggableState$anchoredDragScope$1.a(fE, 0.0f);
                    anchoredDraggableState.i(null);
                }
                anchoredDraggableState.h(obj2);
                return Unit.a;
            }
        };
        MutexImpl mutexImpl = this.e.b;
        boolean zG = mutexImpl.g();
        if (zG) {
            try {
                function0.invoke();
                mutexImpl.d(null);
            } catch (Throwable th) {
                mutexImpl.d(null);
                throw th;
            }
        }
        if (zG) {
            return;
        }
        i(obj);
    }
}

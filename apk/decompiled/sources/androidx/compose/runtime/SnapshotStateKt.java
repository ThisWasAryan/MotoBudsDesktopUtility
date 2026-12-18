package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"androidx/compose/runtime/SnapshotStateKt__DerivedStateKt", "androidx/compose/runtime/SnapshotStateKt__ProduceStateKt", "androidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt", "androidx/compose/runtime/SnapshotStateKt__SnapshotMutationPolicyKt", "androidx/compose/runtime/SnapshotStateKt__SnapshotStateKt"}, k = 4, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class SnapshotStateKt {
    public static final MutableState a(StateFlow stateFlow, Composer composer) {
        composer.e(-1439883919);
        Object value = stateFlow.getValue();
        composer.e(-606625098);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f;
        SnapshotStateKt__SnapshotFlowKt$collectAsState$1 snapshotStateKt__SnapshotFlowKt$collectAsState$1 = new SnapshotStateKt__SnapshotFlowKt$collectAsState$1(emptyCoroutineContext, stateFlow, null);
        composer.e(-1703169085);
        composer.e(-492369756);
        Object objF = composer.f();
        if (objF == Composer.Companion.a) {
            objF = e(value, StructuralEqualityPolicy.a);
            composer.C(objF);
        }
        composer.G();
        MutableState mutableState = (MutableState) objF;
        EffectsKt.d(stateFlow, emptyCoroutineContext, new SnapshotStateKt__ProduceStateKt$produceState$3(snapshotStateKt__SnapshotFlowKt$collectAsState$1, mutableState, null), composer);
        composer.G();
        composer.G();
        composer.G();
        return mutableState;
    }

    public static final MutableVector b() {
        SnapshotThreadLocal snapshotThreadLocal = SnapshotStateKt__DerivedStateKt.b;
        MutableVector mutableVector = (MutableVector) snapshotThreadLocal.a();
        if (mutableVector != null) {
            return mutableVector;
        }
        MutableVector mutableVector2 = new MutableVector(new DerivedStateObserver[0]);
        snapshotThreadLocal.b(mutableVector2);
        return mutableVector2;
    }

    public static final State c(SnapshotMutationPolicy snapshotMutationPolicy, Function0 function0) {
        SnapshotThreadLocal snapshotThreadLocal = SnapshotStateKt__DerivedStateKt.a;
        return new DerivedSnapshotState(snapshotMutationPolicy, function0);
    }

    public static final State d(Function0 function0) {
        SnapshotThreadLocal snapshotThreadLocal = SnapshotStateKt__DerivedStateKt.a;
        return new DerivedSnapshotState(null, function0);
    }

    public static final ParcelableSnapshotMutableState e(Object obj, SnapshotMutationPolicy snapshotMutationPolicy) {
        Lazy lazy = ActualAndroid_androidKt.a;
        return new ParcelableSnapshotMutableState(obj, snapshotMutationPolicy);
    }

    public static final SnapshotMutationPolicy g() {
        return NeverEqualPolicy.a;
    }

    public static final MutableState h(Composer composer, Object obj, Function2 function2) {
        composer.e(10454275);
        composer.e(-492369756);
        Object objF = composer.f();
        if (objF == Composer.Companion.a) {
            objF = e(obj, StructuralEqualityPolicy.a);
            composer.C(objF);
        }
        composer.G();
        MutableState mutableState = (MutableState) objF;
        EffectsKt.c(composer, Unit.a, new SnapshotStateKt__ProduceStateKt$produceState$1(function2, mutableState, null));
        composer.G();
        return mutableState;
    }

    public static final SnapshotMutationPolicy i() {
        return ReferentialEqualityPolicy.a;
    }

    public static final MutableState j(Object obj, Composer composer) {
        composer.e(-1058319986);
        composer.e(-492369756);
        Object objF = composer.f();
        if (objF == Composer.Companion.a) {
            objF = e(obj, StructuralEqualityPolicy.a);
            composer.C(objF);
        }
        composer.G();
        MutableState mutableState = (MutableState) objF;
        mutableState.setValue(obj);
        composer.G();
        return mutableState;
    }

    public static final Flow k(Function0 function0) {
        return FlowKt.r(new SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(function0, null));
    }

    public static final SnapshotMutationPolicy l() {
        return StructuralEqualityPolicy.a;
    }
}

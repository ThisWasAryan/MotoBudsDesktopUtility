package androidx.compose.foundation.gestures;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/gestures/AnchoredDraggableState;", "T", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@Stable
@ExperimentalFoundationApi
@SourceDebugExtension
public final class AnchoredDraggableState<T> {
    public final MutatorMutex a = new MutatorMutex();
    public final ParcelableSnapshotMutableState b;
    public final State c;
    public final State d;
    public final ParcelableSnapshotMutableFloatState e;
    public final State f;
    public final ParcelableSnapshotMutableFloatState g;
    public final ParcelableSnapshotMutableState h;
    public final ParcelableSnapshotMutableState i;
    public final AnchoredDraggableState$anchoredDragScope$1 j;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableState$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    final class AnonymousClass1 extends Lambda implements Function1<Object, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Object i(Object obj) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableState$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    final class AnonymousClass2 extends Lambda implements Function1<Object, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Object i(Object obj) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/gestures/AnchoredDraggableState$Companion;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public AnchoredDraggableState(Object obj) {
        new AnchoredDraggableState$draggableState$1(this);
        this.b = SnapshotStateKt.e(obj, StructuralEqualityPolicy.a);
        this.c = SnapshotStateKt.d(new Function0<Object>() { // from class: androidx.compose.foundation.gestures.AnchoredDraggableState$targetValue$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                AnchoredDraggableState anchoredDraggableState = this.g;
                Object f = anchoredDraggableState.h.getF();
                if (f != null) {
                    return f;
                }
                boolean zIsNaN = Float.isNaN(anchoredDraggableState.e.d());
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = anchoredDraggableState.b;
                if (zIsNaN) {
                    return parcelableSnapshotMutableState.getF();
                }
                anchoredDraggableState.b().e(parcelableSnapshotMutableState.getF());
                throw null;
            }
        });
        this.d = SnapshotStateKt.d(new Function0<Object>() { // from class: androidx.compose.foundation.gestures.AnchoredDraggableState$closestValue$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                AnchoredDraggableState anchoredDraggableState = this.g;
                Object f = anchoredDraggableState.h.getF();
                if (f != null) {
                    return f;
                }
                float fD = anchoredDraggableState.e.d();
                boolean zIsNaN = Float.isNaN(fD);
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = anchoredDraggableState.b;
                if (zIsNaN) {
                    return parcelableSnapshotMutableState.getF();
                }
                Object f2 = parcelableSnapshotMutableState.getF();
                DraggableAnchors draggableAnchorsB = anchoredDraggableState.b();
                float fE = draggableAnchorsB.e(f2);
                if (fE != fD && !Float.isNaN(fE)) {
                    Object objC = draggableAnchorsB.c(fD, fD - fE > 0.0f);
                    if (objC != null) {
                        return objC;
                    }
                }
                return f2;
            }
        });
        this.e = PrimitiveSnapshotStateKt.a(Float.NaN);
        this.f = SnapshotStateKt.c(SnapshotStateKt.l(), new Function0<Float>() { // from class: androidx.compose.foundation.gestures.AnchoredDraggableState$progress$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                AnchoredDraggableState anchoredDraggableState = this.g;
                float fE = anchoredDraggableState.b().e(anchoredDraggableState.b.getF());
                float fE2 = anchoredDraggableState.b().e(anchoredDraggableState.d.getF()) - fE;
                float fAbs = Math.abs(fE2);
                float f = 1.0f;
                if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                    ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = anchoredDraggableState.e;
                    if (Float.isNaN(parcelableSnapshotMutableFloatState.d())) {
                        j.m("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
                        return null;
                    }
                    float fD = (parcelableSnapshotMutableFloatState.d() - fE) / fE2;
                    if (fD < 1.0E-6f) {
                        f = 0.0f;
                    } else if (fD <= 0.999999f) {
                        f = fD;
                    }
                }
                return Float.valueOf(f);
            }
        });
        this.g = PrimitiveSnapshotStateKt.a(0.0f);
        this.h = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
        this.i = SnapshotStateKt.e(new MapDraggableAnchors(EmptyMap.f), StructuralEqualityPolicy.a);
        this.j = new AnchoredDraggableState$anchoredDragScope$1(this);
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
                MutatorMutex mutatorMutex = this.a;
                AnchoredDraggableState$anchoredDrag$2 anchoredDraggableState$anchoredDrag$2 = new AnchoredDraggableState$anchoredDrag$2(this, null, function3);
                anchoredDraggableState$anchoredDrag$1.i = this;
                anchoredDraggableState$anchoredDrag$1.l = 1;
                if (mutatorMutex.b(mutatePriority, anchoredDraggableState$anchoredDrag$2, anchoredDraggableState$anchoredDrag$1) == coroutineSingletons) {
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
            DraggableAnchors draggableAnchorsB = this.b();
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.e;
            Object objD = draggableAnchorsB.d(parcelableSnapshotMutableFloatState.d());
            if (objD == null || Math.abs(parcelableSnapshotMutableFloatState.d() - this.b().e(objD)) > 0.5f) {
                return Unit.a;
            }
            throw null;
        } catch (Throwable th) {
            DraggableAnchors draggableAnchorsB2 = this.b();
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = this.e;
            Object objD2 = draggableAnchorsB2.d(parcelableSnapshotMutableFloatState2.d());
            if (objD2 == null || Math.abs(parcelableSnapshotMutableFloatState2.d() - this.b().e(objD2)) > 0.5f) {
                throw th;
            }
            throw null;
        }
    }

    public final DraggableAnchors b() {
        return (DraggableAnchors) this.i.getF();
    }
}

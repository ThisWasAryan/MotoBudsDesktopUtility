package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableState", f = "AnchoredDraggable.kt", l = {566}, m = "anchoredDrag")
final class AnchoredDraggableState$anchoredDrag$3 extends ContinuationImpl {
    public AnchoredDraggableState i;
    public /* synthetic */ Object j;
    public final /* synthetic */ AnchoredDraggableState k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchoredDraggableState$anchoredDrag$3(AnchoredDraggableState anchoredDraggableState, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.k = anchoredDraggableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        AnchoredDraggableState anchoredDraggableState = this.k;
        anchoredDraggableState.getClass();
        int i = this.l;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.l = i - Integer.MIN_VALUE;
        } else {
            this = new AnchoredDraggableState$anchoredDrag$3(anchoredDraggableState, this);
        }
        Object obj2 = this.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = this.l;
        try {
            if (i2 == 0) {
                ResultKt.b(obj2);
                if (anchoredDraggableState.b().f(null)) {
                    MutatorMutex mutatorMutex = anchoredDraggableState.a;
                    AnchoredDraggableState$anchoredDrag$4 anchoredDraggableState$anchoredDrag$4 = new AnchoredDraggableState$anchoredDrag$4(anchoredDraggableState, null, null, null);
                    this.i = anchoredDraggableState;
                    this.l = 1;
                    if (mutatorMutex.b(null, anchoredDraggableState$anchoredDrag$4, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    anchoredDraggableState.b.setValue(null);
                }
                return Unit.a;
            }
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            anchoredDraggableState = this.i;
            ResultKt.b(obj2);
            anchoredDraggableState.h.setValue(null);
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = anchoredDraggableState.e;
            Object objD = anchoredDraggableState.b().d(parcelableSnapshotMutableFloatState.d());
            if (objD != null && Math.abs(parcelableSnapshotMutableFloatState.d() - anchoredDraggableState.b().e(objD)) <= 0.5f) {
                throw null;
            }
            return Unit.a;
        } catch (Throwable th) {
            anchoredDraggableState.h.setValue(null);
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = anchoredDraggableState.e;
            Object objD2 = anchoredDraggableState.b().d(parcelableSnapshotMutableFloatState2.d());
            if (objD2 == null || Math.abs(parcelableSnapshotMutableFloatState2.d() - anchoredDraggableState.b().e(objD2)) > 0.5f) {
                throw th;
            }
            throw null;
        }
    }
}

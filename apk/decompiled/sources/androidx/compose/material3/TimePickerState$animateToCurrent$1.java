package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import defpackage.j;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.material3.TimePickerState", f = "TimePicker.kt", l = {703, 704}, m = "animateToCurrent$material3_release")
final class TimePickerState$animateToCurrent$1 extends ContinuationImpl {
    public TimePickerState i;
    public float j;
    public /* synthetic */ Object k;
    public final /* synthetic */ TimePickerState l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimePickerState$animateToCurrent$1(TimePickerState timePickerState, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.l = timePickerState;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TimePickerState$animateToCurrent$1 timePickerState$animateToCurrent$1;
        float fFloatValue;
        this.k = obj;
        this.m |= Integer.MIN_VALUE;
        TimePickerState timePickerState = this.l;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = timePickerState.g;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = timePickerState.h;
        if (this instanceof TimePickerState$animateToCurrent$1) {
            int i = this.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                this.m = i - Integer.MIN_VALUE;
                timePickerState$animateToCurrent$1 = this;
            } else {
                timePickerState$animateToCurrent$1 = new TimePickerState$animateToCurrent$1(timePickerState, this);
            }
        } else {
            timePickerState$animateToCurrent$1 = new TimePickerState$animateToCurrent$1(timePickerState, this);
        }
        Object obj2 = timePickerState$animateToCurrent$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = timePickerState$animateToCurrent$1.m;
        if (i2 != 0) {
            if (i2 == 1) {
                float f = timePickerState$animateToCurrent$1.j;
                TimePickerState timePickerState2 = timePickerState$animateToCurrent$1.i;
                ResultKt.b(obj2);
                fFloatValue = f;
                timePickerState = timePickerState2;
            } else {
                if (i2 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj2);
            }
            return Unit.a;
        }
        ResultKt.b(obj2);
        Pair pairA = timePickerState.b() == 0 ? TimePickerKt.a(parcelableSnapshotMutableFloatState2.d(), parcelableSnapshotMutableFloatState.d()) : TimePickerKt.a(parcelableSnapshotMutableFloatState.d(), parcelableSnapshotMutableFloatState2.d());
        float fFloatValue2 = ((Number) pairA.f).floatValue();
        fFloatValue = ((Number) pairA.g).floatValue();
        Animatable animatable = timePickerState.k;
        Float f2 = new Float(fFloatValue2);
        timePickerState$animateToCurrent$1.i = timePickerState;
        timePickerState$animateToCurrent$1.j = fFloatValue;
        timePickerState$animateToCurrent$1.m = 1;
        if (animatable.e(f2, timePickerState$animateToCurrent$1) == coroutineSingletons) {
            return coroutineSingletons;
        }
        Animatable animatable2 = timePickerState.k;
        Float f3 = new Float(fFloatValue);
        TweenSpec tweenSpecD = AnimationSpecKt.d(200, 0, null, 6);
        timePickerState$animateToCurrent$1.i = null;
        timePickerState$animateToCurrent$1.m = 2;
        if (Animatable.b(animatable2, f3, tweenSpecD, null, null, timePickerState$animateToCurrent$1, 12) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.a;
    }
}

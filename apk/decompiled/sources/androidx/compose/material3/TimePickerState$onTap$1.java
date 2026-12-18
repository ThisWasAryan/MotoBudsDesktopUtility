package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.List;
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
@DebugMetadata(c = "androidx.compose.material3.TimePickerState", f = "TimePicker.kt", l = {738, 746, 747, 750}, m = "onTap$material3_release")
final class TimePickerState$onTap$1 extends ContinuationImpl {
    public TimePickerState i;
    public Pair j;
    public float k;
    public float l;
    public float m;
    public boolean n;
    public /* synthetic */ Object o;
    public final /* synthetic */ TimePickerState p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimePickerState$onTap$1(TimePickerState timePickerState, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.p = timePickerState;
    }

    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TimePickerState$onTap$1 timePickerState$onTap$1;
        char c;
        long j;
        Unit unit;
        float f;
        float f2;
        float f3;
        boolean z;
        TimePickerState timePickerState;
        Pair pair;
        Animatable animatable;
        Object obj2;
        TweenSpec tweenSpecD;
        this.o = obj;
        this.q |= Integer.MIN_VALUE;
        TimePickerState timePickerState2 = this.p;
        timePickerState2.getClass();
        if (this instanceof TimePickerState$onTap$1) {
            int i = this.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                this.q = i - Integer.MIN_VALUE;
                timePickerState$onTap$1 = this;
            } else {
                timePickerState$onTap$1 = new TimePickerState$onTap$1(timePickerState2, this);
            }
        } else {
            timePickerState$onTap$1 = new TimePickerState$onTap$1(timePickerState2, this);
        }
        Object obj3 = timePickerState$onTap$1.o;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = timePickerState$onTap$1.q;
        Unit unit2 = Unit.a;
        if (i2 != 0) {
            if (i2 == 1) {
                boolean z2 = timePickerState$onTap$1.n;
                float f4 = timePickerState$onTap$1.m;
                f3 = timePickerState$onTap$1.l;
                c = ' ';
                float f5 = timePickerState$onTap$1.k;
                j = 4294967295L;
                TimePickerState timePickerState3 = timePickerState$onTap$1.i;
                ResultKt.b(obj3);
                z = z2;
                timePickerState2 = timePickerState3;
                f2 = f5;
                f = f4;
                unit = unit2;
            } else {
                if (i2 != 2) {
                    if (i2 == 3 || i2 == 4) {
                        ResultKt.b(obj3);
                        return unit2;
                    }
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                pair = timePickerState$onTap$1.j;
                timePickerState = timePickerState$onTap$1.i;
                ResultKt.b(obj3);
                unit = unit2;
            }
            animatable = timePickerState.k;
            obj2 = pair.g;
            tweenSpecD = AnimationSpecKt.d(200, 0, null, 6);
            timePickerState$onTap$1.i = null;
            timePickerState$onTap$1.j = null;
            timePickerState$onTap$1.q = 3;
            if (Animatable.b(animatable, obj2, tweenSpecD, null, null, timePickerState$onTap$1, 12) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return unit;
        }
        c = ' ';
        j = 4294967295L;
        ResultKt.b(obj3);
        float fA = 0.0f - ((int) (timePickerState2.a() & 4294967295L));
        float fA2 = 0.0f - ((int) (timePickerState2.a() >> 32));
        List list = TimePickerKt.a;
        unit = unit2;
        float fAtan2 = ((float) Math.atan2(fA, fA2)) - 1.5707964f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 6.2831855f;
        }
        timePickerState$onTap$1.i = timePickerState2;
        timePickerState$onTap$1.k = 0.0f;
        timePickerState$onTap$1.l = 0.0f;
        timePickerState$onTap$1.m = 0.0f;
        timePickerState$onTap$1.n = false;
        timePickerState$onTap$1.q = 1;
        Object objB = timePickerState2.i.b(MutatePriority.g, new TimePickerState$update$2(timePickerState2, fAtan2, true, null), timePickerState$onTap$1);
        if (objB != coroutineSingletons) {
            objB = unit;
        }
        if (objB == coroutineSingletons) {
            return coroutineSingletons;
        }
        f = 0.0f;
        f2 = 0.0f;
        f3 = 0.0f;
        z = false;
        if (timePickerState2.b() == 0 && timePickerState2.a) {
            int iA = (int) (timePickerState2.a() >> c);
            int iA2 = (int) (timePickerState2.a() & j);
            List list2 = TimePickerKt.a;
            timePickerState2.f.setValue(Boolean.valueOf(((float) Math.hypot((double) (((float) iA) - f2), (double) (((float) iA2) - f3))) < f));
        }
        Animatable animatable2 = timePickerState2.k;
        if (timePickerState2.b() != 0) {
            timePickerState$onTap$1.i = null;
            timePickerState$onTap$1.q = 4;
            if (timePickerState2.c(timePickerState$onTap$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (z) {
            timePickerState2.d.setValue(new Selection(1));
        } else {
            Pair pairA = TimePickerKt.a(((Number) animatable2.d()).floatValue(), timePickerState2.g.d());
            Object obj4 = pairA.f;
            timePickerState$onTap$1.i = timePickerState2;
            timePickerState$onTap$1.j = pairA;
            timePickerState$onTap$1.q = 2;
            if (animatable2.e(obj4, timePickerState$onTap$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            timePickerState = timePickerState2;
            pair = pairA;
            animatable = timePickerState.k;
            obj2 = pair.g;
            tweenSpecD = AnimationSpecKt.d(200, 0, null, 6);
            timePickerState$onTap$1.i = null;
            timePickerState$onTap$1.j = null;
            timePickerState$onTap$1.q = 3;
            if (Animatable.b(animatable, obj2, tweenSpecD, null, null, timePickerState$onTap$1, 12) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return unit;
    }
}

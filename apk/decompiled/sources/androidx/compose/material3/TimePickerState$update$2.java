package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.material3.TimePickerState$update$2", f = "TimePicker.kt", l = {689, 691}, m = "invokeSuspend")
final class TimePickerState$update$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ TimePickerState k;
    public final /* synthetic */ float l;
    public final /* synthetic */ boolean m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimePickerState$update$2(TimePickerState timePickerState, float f, boolean z, Continuation continuation) {
        super(1, continuation);
        this.k = timePickerState;
        this.l = f;
        this.m = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new TimePickerState$update$2(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        return ((TimePickerState$update$2) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0079, code lost:
    
        if (r12.e(r1, r11) == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0094, code lost:
    
        if (r12.e(r0, r11) == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
    
        return r2;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            androidx.compose.material3.TimePickerState r0 = r11.k
            androidx.compose.runtime.ParcelableSnapshotMutableFloatState r1 = r0.h
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r3 = r11.j
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L1d
            if (r3 == r5) goto L18
            if (r3 != r4) goto L11
            goto L18
        L11:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r11)
            r11 = 0
            return r11
        L18:
            kotlin.ResultKt.b(r12)
            goto L97
        L1d:
            kotlin.ResultKt.b(r12)
            int r12 = r0.b()
            boolean r3 = r11.m
            float r6 = r11.l
            if (r12 != 0) goto L47
            r7 = 4610932096582823192(0x3ffd524fe4442d18, double:1.8325957218792777)
            double r9 = (double) r6
            double r9 = r9 + r7
            r7 = 4602891378177867776(0x3fe0c15240000000, double:0.5235987901687622)
            double r9 = r9 / r7
            int r12 = (int) r9
            int r12 = r12 % 12
            int r12 = r12 % 12
            float r12 = (float) r12
            r7 = 1057360530(0x3f060a92, float:0.5235988)
            float r12 = r12 * r7
            androidx.compose.runtime.ParcelableSnapshotMutableFloatState r7 = r0.g
            r7.l(r12)
            goto L66
        L47:
            r12 = 1037465424(0x3dd67750, float:0.10471976)
            if (r3 == 0) goto L5d
            int r7 = androidx.compose.material3.TimePickerState.d(r6)
            int r8 = androidx.compose.material3.TimePickerState.d(r6)
            int r8 = r8 % 5
            int r7 = r7 - r8
            float r7 = (float) r7
            float r7 = r7 * r12
            r1.l(r7)
            goto L66
        L5d:
            int r7 = androidx.compose.material3.TimePickerState.d(r6)
            float r7 = (float) r7
            float r7 = r7 * r12
            r1.l(r7)
        L66:
            androidx.compose.animation.core.Animatable r12 = r0.k
            if (r3 == 0) goto L7c
            float r0 = r1.d()
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r0)
            r11.j = r5
            java.lang.Object r11 = r12.e(r1, r11)
            if (r11 != r2) goto L97
            goto L96
        L7c:
            r0 = 1070141403(0x3fc90fdb, float:1.5707964)
            float r6 = r6 + r0
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 >= 0) goto L89
            r0 = 1086918619(0x40c90fdb, float:6.2831855)
            float r6 = r6 + r0
        L89:
            java.lang.Float r0 = new java.lang.Float
            r0.<init>(r6)
            r11.j = r4
            java.lang.Object r11 = r12.e(r0, r11)
            if (r11 != r2) goto L97
        L96:
            return r2
        L97:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TimePickerState$update$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

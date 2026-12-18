package com.motorola.motobuds.ui.fragment;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.CaseRecordingFragment$checkIotServicePermissionBeforeTurningOn$1", f = "CaseRecordingFragment.kt", l = {101}, m = "invokeSuspend", v = 2)
final class CaseRecordingFragment$checkIotServicePermissionBeforeTurningOn$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ CaseRecordingFragment k;
    public final /* synthetic */ boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CaseRecordingFragment$checkIotServicePermissionBeforeTurningOn$1(CaseRecordingFragment caseRecordingFragment, boolean z, Continuation continuation) {
        super(2, continuation);
        this.k = caseRecordingFragment;
        this.l = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CaseRecordingFragment$checkIotServicePermissionBeforeTurningOn$1(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((CaseRecordingFragment$checkIotServicePermissionBeforeTurningOn$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        return CoroutineSingletons.f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i != 0) {
            if (i == 1) {
                throw l.u(obj);
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        String str = CaseRecordingFragment.s0;
        final CaseRecordingFragment caseRecordingFragment = this.k;
        SharedFlowImpl sharedFlowImpl = caseRecordingFragment.v0().B0;
        final boolean z = this.l;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.fragment.CaseRecordingFragment$checkIotServicePermissionBeforeTurningOn$1.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                e3.A("CaseRecordingUI: Permission status changed. granted=", CaseRecordingFragment.s0, zBooleanValue);
                if (zBooleanValue) {
                    caseRecordingFragment.v0().L(z);
                }
                return Unit.a;
            }
        };
        this.j = 1;
        sharedFlowImpl.getClass();
        SharedFlowImpl.n(sharedFlowImpl, flowCollector, this);
        return coroutineSingletons;
    }
}

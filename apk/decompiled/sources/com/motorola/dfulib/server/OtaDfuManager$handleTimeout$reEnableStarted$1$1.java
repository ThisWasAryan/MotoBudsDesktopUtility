package com.motorola.dfulib.server;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.dfulib.sdk.OTAStatus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.dfulib.server.OtaDfuManager$handleTimeout$reEnableStarted$1$1", f = "OtaDfuManager.kt", l = {}, m = "invokeSuspend", v = 2)
final class OtaDfuManager$handleTimeout$reEnableStarted$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean j;
    public final /* synthetic */ OtaDfuManager k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OtaDfuManager$handleTimeout$reEnableStarted$1$1(boolean z, OtaDfuManager otaDfuManager, Continuation continuation) {
        super(2, continuation);
        this.j = z;
        this.k = otaDfuManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OtaDfuManager$handleTimeout$reEnableStarted$1$1(this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        OtaDfuManager$handleTimeout$reEnableStarted$1$1 otaDfuManager$handleTimeout$reEnableStarted$1$1 = (OtaDfuManager$handleTimeout$reEnableStarted$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        otaDfuManager$handleTimeout$reEnableStarted$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OTAStatus oTAStatus;
        OtaDfuManager otaDfuManager = this.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        boolean z = this.j;
        if (!z || !otaDfuManager.d || (oTAStatus = otaDfuManager.k) == OTAStatus.j || oTAStatus == OTAStatus.m || oTAStatus == OTAStatus.o) {
            OTAStatus oTAStatus2 = otaDfuManager.k;
            OTAStatus oTAStatus3 = OTAStatus.j;
            if (oTAStatus2 != oTAStatus3 && oTAStatus2 != OTAStatus.o) {
                BudsLogger.b(otaDfuManager.h, "Failed to re-enable OTA notification after protocol version timeout (enabled=" + z + ", isConnect=" + otaDfuManager.d + ")", null);
                otaDfuManager.s = 0;
                otaDfuManager.t._value = 0;
                otaDfuManager.k = OTAStatus.m;
                otaDfuManager.d(2387);
                otaDfuManager.k = oTAStatus3;
            }
        } else {
            BudsLogger.d(otaDfuManager.h, "OTA notification re-enabled after protocol version timeout; restarting OTA from the beginning");
            otaDfuManager.w();
        }
        return Unit.a;
    }
}

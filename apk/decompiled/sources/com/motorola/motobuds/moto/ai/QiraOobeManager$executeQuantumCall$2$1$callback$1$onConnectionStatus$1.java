package com.motorola.motobuds.moto.ai;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.sdk.QuantumClient;
import com.lenovo.quantum.sdk.apibridge.dataV1.DataContainer;
import com.lenovo.quantum.sdk.apibridge.dataV1.InputData;
import defpackage.j;
import defpackage.l;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.moto.ai.QiraOobeManager$executeQuantumCall$2$1$callback$1$onConnectionStatus$1", f = "QiraOobeManager.kt", l = {104}, m = "invokeSuspend", v = 2)
final class QiraOobeManager$executeQuantumCall$2$1$callback$1$onConnectionStatus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ String k;
    public final /* synthetic */ String l;
    public final /* synthetic */ QuantumClient m;
    public final /* synthetic */ AtomicBoolean n;
    public final /* synthetic */ CancellableContinuationImpl o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QiraOobeManager$executeQuantumCall$2$1$callback$1$onConnectionStatus$1(String str, String str2, QuantumClient quantumClient, AtomicBoolean atomicBoolean, CancellableContinuationImpl cancellableContinuationImpl, Continuation continuation) {
        super(2, continuation);
        this.k = str;
        this.l = str2;
        this.m = quantumClient;
        this.n = atomicBoolean;
        this.o = cancellableContinuationImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new QiraOobeManager$executeQuantumCall$2$1$callback$1$onConnectionStatus$1(this.k, this.l, this.m, this.n, this.o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QiraOobeManager$executeQuantumCall$2$1$callback$1$onConnectionStatus$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v7 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        String str = this.k;
        try {
            if (i == 0) {
                ResultKt.b(obj);
                Log.d(QiraOobeManager.d, "QiraOobeManager: Connected. Sending command: " + str);
                InputData inputData = new InputData(this.k, (String) null, 0L, new DataContainer(this.l, (List) null, (List) null, 6, (DefaultConstructorMarker) null), 6, (DefaultConstructorMarker) null);
                QuantumClient quantumClient = this.m;
                this.j = 1;
                Object objSendCommand = quantumClient.sendCommand(inputData, this);
                this = objSendCommand;
                if (objSendCommand == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
                this = this;
            }
        } catch (Exception e) {
            Log.e(QiraOobeManager.d, l.l("QiraOobeManager: Error sending command '", str, "': ", e.getMessage()), e);
            if (this.n.compareAndSet(false, true)) {
                CancellableContinuationImpl cancellableContinuationImpl = this.o;
                if (cancellableContinuationImpl.v()) {
                    cancellableContinuationImpl.resumeWith(null);
                }
            }
        }
        return Unit.a;
    }
}

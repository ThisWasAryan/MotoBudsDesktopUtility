package com.lenovo.quantum.sdk;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.sdk.apibridge.dataV1.InputData;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH¦@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0010H¦@¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/lenovo/quantum/sdk/QuantumClient;", "", "<init>", "()V", "Lcom/lenovo/quantum/sdk/QTCallback;", "callback", "platformContext", "", "configuration", "", "connectService", "(Lcom/lenovo/quantum/sdk/QTCallback;Ljava/lang/Object;Ljava/lang/String;)V", "disconnectFromService", "(Ljava/lang/Object;)V", "Lcom/lenovo/quantum/sdk/apibridge/dataV1/InputData;", "input", "", "sendCommand", "(Lcom/lenovo/quantum/sdk/apibridge/dataV1/InputData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "jobId", "abort", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcom/lenovo/quantum/sdk/QTCallback;", "getCallback", "()Lcom/lenovo/quantum/sdk/QTCallback;", "setCallback", "(Lcom/lenovo/quantum/sdk/QTCallback;)V", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public abstract class QuantumClient {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public QTCallback callback;

    public static /* synthetic */ void connectService$default(QuantumClient quantumClient, QTCallback qTCallback, Object obj, String str, int i, Object obj2) {
        if (obj2 != null) {
            y5.s("Super calls with default arguments not supported in this target, function: connectService");
            return;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        quantumClient.connectService(qTCallback, obj, str);
    }

    @Nullable
    public abstract Object abort(long j, @NotNull Continuation<? super Unit> continuation);

    public abstract void connectService(@NotNull QTCallback callback, @Nullable Object platformContext, @Nullable String configuration);

    public abstract void disconnectFromService(@Nullable Object platformContext);

    @Nullable
    public final QTCallback getCallback() {
        return this.callback;
    }

    @Nullable
    public abstract Object sendCommand(@NotNull InputData inputData, @NotNull Continuation<? super Long> continuation);

    public final void setCallback(@Nullable QTCallback qTCallback) {
        this.callback = qTCallback;
    }
}

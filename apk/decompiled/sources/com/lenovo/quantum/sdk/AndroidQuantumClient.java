package com.lenovo.quantum.sdk;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.IQuantumServer;
import com.lenovo.quantum.sdk.apibridge.dataV1.InputData;
import com.lenovo.quantum.sdk.logging.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/lenovo/quantum/sdk/AndroidQuantumClient;", "Lcom/lenovo/quantum/sdk/QuantumClient;", "<init>", "()V", "Lcom/lenovo/quantum/sdk/QTCallback;", "callback", "", "platformContext", "", "configuration", "", "connectService", "(Lcom/lenovo/quantum/sdk/QTCallback;Ljava/lang/Object;Ljava/lang/String;)V", "disconnectFromService", "(Ljava/lang/Object;)V", "Lcom/lenovo/quantum/sdk/apibridge/dataV1/InputData;", "input", "", "sendCommand", "(Lcom/lenovo/quantum/sdk/apibridge/dataV1/InputData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "jobId", "abort", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidQuantumClient extends QuantumClient {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public Context context;
    public final String cookie = INSTANCE.generateCookieId();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/lenovo/quantum/sdk/AndroidQuantumClient$Companion;", "", "", "generateCookieId", "()Ljava/lang/String;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public final String generateCookieId() {
            long jH = Random.f.h(1000000000000L, 9999999999999L);
            CharsKt.b(36);
            String string = Long.toString(jH, 36);
            string.getClass();
            return string;
        }
    }

    @Override // com.lenovo.quantum.sdk.QuantumClient
    @Nullable
    public Object abort(long j, @NotNull Continuation<? super Unit> continuation) {
        IQuantumServer iQuantumServer = ServiceManager.qtService;
        if (iQuantumServer != null) {
            iQuantumServer.abortJob(j);
        }
        return Unit.a;
    }

    @Override // com.lenovo.quantum.sdk.QuantumClient
    public void connectService(@NotNull QTCallback callback, @Nullable Object platformContext, @Nullable String configuration) {
        callback.getClass();
        platformContext.getClass();
        this.context = (Context) platformContext;
        setCallback(callback);
        ServiceManager serviceManager = ServiceManager.INSTANCE;
        String str = this.cookie;
        Context context = this.context;
        context.getClass();
        serviceManager.registerClient(str, callback, context);
    }

    @Override // com.lenovo.quantum.sdk.QuantumClient
    public void disconnectFromService(@Nullable Object platformContext) {
        platformContext.getClass();
        Context context = (Context) platformContext;
        this.context = context;
        ServiceManager.INSTANCE.unregisterClient(this.cookie, context);
        setCallback(null);
        this.context = null;
    }

    @Override // com.lenovo.quantum.sdk.QuantumClient
    @Nullable
    public Object sendCommand(@NotNull InputData inputData, @NotNull Continuation<? super Long> continuation) {
        Context context = this.context;
        if (context != null) {
            return new Long(ServiceManager.INSTANCE.sendCommand(this.cookie, context, inputData));
        }
        Logger logger = Logger.INSTANCE;
        logger.e(logger.getTag(), "Cannot send command: client has been disconnected");
        return new Long(-1L);
    }
}

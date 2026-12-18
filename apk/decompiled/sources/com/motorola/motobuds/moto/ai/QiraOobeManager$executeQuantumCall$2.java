package com.motorola.motobuds.moto.ai;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.sdk.QTCallback;
import com.lenovo.quantum.sdk.QuantumClient;
import com.lenovo.quantum.sdk.apibridge.dataV1.OutputData;
import com.lenovo.quantum.sdk.connection.ConnectionStatus;
import defpackage.j;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.moto.ai.QiraOobeManager$executeQuantumCall$2", f = "QiraOobeManager.kt", l = {252}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class QiraOobeManager$executeQuantumCall$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {
    public Function1 j;
    public int k;
    public final /* synthetic */ QuantumClient l;
    public final /* synthetic */ QiraOobeManager m;
    public final /* synthetic */ String n;
    public final /* synthetic */ String o;
    public final /* synthetic */ Function1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QiraOobeManager$executeQuantumCall$2(QuantumClient quantumClient, QiraOobeManager qiraOobeManager, String str, String str2, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.l = quantumClient;
        this.m = qiraOobeManager;
        this.n = str;
        this.o = str2;
        this.p = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new QiraOobeManager$executeQuantumCall$2(this.l, this.m, this.n, this.o, this.p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QiraOobeManager$executeQuantumCall$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        if (i != 0) {
            if (i == 1) {
                ResultKt.b(obj);
                return obj;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        final Function1 function1 = this.p;
        this.j = function1;
        this.k = 1;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(this));
        cancellableContinuationImpl.r();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final String str = this.n;
        final String str2 = this.o;
        final QuantumClient quantumClient = this.l;
        QTCallback qTCallback = new QTCallback() { // from class: com.motorola.motobuds.moto.ai.QiraOobeManager$executeQuantumCall$2$1$callback$1

            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[ConnectionStatus.values().length];
                    try {
                        iArr[ConnectionStatus.CONNECTED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[ConnectionStatus.ERROR.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[ConnectionStatus.NOT_AVAILABLE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[ConnectionStatus.DIED.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[ConnectionStatus.DISCONNECTED.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    a = iArr;
                }
            }

            @Override // com.lenovo.quantum.sdk.QTCallback
            public final void onConnectionStatus(ConnectionStatus connectionStatus) {
                connectionStatus.getClass();
                String str3 = QiraOobeManager.d;
                Log.d(str3, "QiraOobeManager: ConnectionStatus changed to: " + connectionStatus);
                int i2 = WhenMappings.a[connectionStatus.ordinal()];
                AtomicBoolean atomicBoolean2 = atomicBoolean;
                CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                if (i2 == 1) {
                    ContextScope contextScopeA = CoroutineScopeKt.a(cancellableContinuationImpl2.j);
                    DefaultScheduler defaultScheduler = Dispatchers.a;
                    BuildersKt.c(contextScopeA, DefaultIoScheduler.h, null, new QiraOobeManager$executeQuantumCall$2$1$callback$1$onConnectionStatus$1(str, str2, quantumClient, atomicBoolean2, cancellableContinuationImpl2, null), 2);
                    return;
                }
                if ((i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) && atomicBoolean2.compareAndSet(false, true) && cancellableContinuationImpl2.v()) {
                    Log.w(str3, "QiraOobeManager: Service connection failed with status: " + connectionStatus);
                    cancellableContinuationImpl2.resumeWith(null);
                }
            }

            @Override // com.lenovo.quantum.sdk.QTCallback
            public final void onResult(OutputData outputData) {
                outputData.getClass();
                Log.d(QiraOobeManager.d, "QiraOobeManager: Received OutputData with status='" + outputData.getStatus() + "'");
                if (atomicBoolean.compareAndSet(false, true)) {
                    CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                    if (cancellableContinuationImpl2.v()) {
                        cancellableContinuationImpl2.resumeWith(function1.i(outputData));
                    }
                }
            }
        };
        final QiraOobeManager qiraOobeManager = this.m;
        cancellableContinuationImpl.t(new Function1<Throwable, Unit>() { // from class: com.motorola.motobuds.moto.ai.QiraOobeManager$executeQuantumCall$2$1$1
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj2) {
                try {
                    Log.d(QiraOobeManager.d, "QiraOobeManager: Coroutine cancelled/timed out, unbinding service");
                    quantumClient.disconnectFromService(qiraOobeManager.a);
                } catch (Exception e) {
                    Log.w(QiraOobeManager.d, "QiraOobeManager: Exception during cancel disconnect: " + e.getMessage());
                }
                return Unit.a;
            }
        });
        try {
            quantumClient.connectService(qTCallback, qiraOobeManager.a, null);
        } catch (Exception e) {
            Log.e(QiraOobeManager.d, "QiraOobeManager: Failed to initiate connectService: " + e.getMessage(), e);
            if (atomicBoolean.compareAndSet(false, true) && cancellableContinuationImpl.v()) {
                cancellableContinuationImpl.resumeWith(null);
            }
        }
        Object objQ = cancellableContinuationImpl.q();
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f;
        return objQ == coroutineSingletons ? coroutineSingletons : objQ;
    }
}

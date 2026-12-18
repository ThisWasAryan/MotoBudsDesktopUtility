package com.motorola.motobuds.moto.ai;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.sdk.QuantumClient;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.moto.ai.QiraOobeManager", f = "QiraOobeManager.kt", l = {84}, m = "executeQuantumCall", v = 2)
final class QiraOobeManager$executeQuantumCall$1<T> extends ContinuationImpl {
    public QuantumClient i;
    public /* synthetic */ Object j;
    public final /* synthetic */ QiraOobeManager k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QiraOobeManager$executeQuantumCall$1(QiraOobeManager qiraOobeManager, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.k = qiraOobeManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        String str = QiraOobeManager.d;
        return this.k.a(null, null, 0L, null, this);
    }
}

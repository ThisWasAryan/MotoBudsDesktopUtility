package io.ktor.client.plugins.observer;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* synthetic */ class ResponseObserverKt$ResponseObserver$1 extends FunctionReferenceImpl implements Function0<ResponseObserverConfig> {
    public static final ResponseObserverKt$ResponseObserver$1 n = new ResponseObserverKt$ResponseObserver$1(0, ResponseObserverConfig.class, "<init>", "<init>()V", 0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ResponseObserverConfig responseObserverConfig = new ResponseObserverConfig();
        responseObserverConfig.a = new ResponseObserverConfig$responseHandler$1(2, null);
        return responseObserverConfig;
    }
}

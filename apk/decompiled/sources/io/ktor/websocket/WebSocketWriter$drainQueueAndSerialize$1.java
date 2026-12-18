package io.ktor.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.websocket.WebSocketWriter", f = "WebSocketWriter.kt", l = {142, 146, 160}, m = "drainQueueAndSerialize", v = 1)
final class WebSocketWriter$drainQueueAndSerialize$1 extends ContinuationImpl {
    public /* synthetic */ Object i;
    public final /* synthetic */ WebSocketWriter j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSocketWriter$drainQueueAndSerialize$1(WebSocketWriter webSocketWriter, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.j = webSocketWriter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        int i = this.k | Integer.MIN_VALUE;
        this.k = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.k = i - Integer.MIN_VALUE;
        } else {
            this = new WebSocketWriter$drainQueueAndSerialize$1(this.j, this);
        }
        Object obj2 = this.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = this.k;
        if (i2 == 0) {
            ResultKt.b(obj2);
            throw null;
        }
        if (i2 == 1) {
            ResultKt.b(obj2);
            throw null;
        }
        if (i2 == 2) {
            ResultKt.b(obj2);
            throw null;
        }
        if (i2 != 3) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj2);
        throw null;
    }
}

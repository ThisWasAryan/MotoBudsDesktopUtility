package io.ktor.client.plugins.sse;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.ByteReadChannel;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.sse.DefaultClientSSESession", f = "DefaultClientSSESession.kt", l = {179, 181, 231}, m = "parseEvent", v = 1)
final class DefaultClientSSESession$parseEvent$1 extends ContinuationImpl {
    public ByteReadChannel i;
    public StringBuilder j;
    public StringBuilder k;
    public Serializable l;
    public Serializable m;
    public String n;
    public int o;
    public int p;
    public /* synthetic */ Object q;
    public final /* synthetic */ DefaultClientSSESession r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultClientSSESession$parseEvent$1(DefaultClientSSESession defaultClientSSESession, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.r = defaultClientSSESession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = DefaultClientSSESession.r;
        return this.r.d(null, this);
    }
}

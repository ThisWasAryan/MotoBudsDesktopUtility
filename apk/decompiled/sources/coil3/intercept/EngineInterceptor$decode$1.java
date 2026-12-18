package coil3.intercept;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.ComponentRegistry;
import coil3.EventListener;
import coil3.decode.Decoder;
import coil3.fetch.SourceFetchResult;
import coil3.request.ImageRequest;
import coil3.request.Options;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {192}, m = "decode")
final class EngineInterceptor$decode$1 extends ContinuationImpl {
    public EngineInterceptor i;
    public SourceFetchResult j;
    public ComponentRegistry k;
    public ImageRequest l;
    public Object m;
    public Options n;
    public EventListener o;
    public Decoder p;
    public int q;
    public /* synthetic */ Object r;
    public final /* synthetic */ EngineInterceptor s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$decode$1(EngineInterceptor engineInterceptor, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.s = engineInterceptor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.r = obj;
        this.t |= Integer.MIN_VALUE;
        return EngineInterceptor.b(this.s, null, null, null, null, null, null, this);
    }
}

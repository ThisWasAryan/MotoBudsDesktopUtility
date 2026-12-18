package coil3.intercept;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.ComponentRegistry;
import coil3.EventListener;
import coil3.fetch.Fetcher;
import coil3.request.ImageRequest;
import coil3.request.Options;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {158}, m = "fetch")
final class EngineInterceptor$fetch$1 extends ContinuationImpl {
    public EngineInterceptor i;
    public ComponentRegistry j;
    public ImageRequest k;
    public Object l;
    public Options m;
    public EventListener n;
    public Fetcher o;
    public int p;
    public /* synthetic */ Object q;
    public final /* synthetic */ EngineInterceptor r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$fetch$1(EngineInterceptor engineInterceptor, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.r = engineInterceptor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return this.r.d(null, null, null, null, null, this);
    }
}

package coil3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.request.ImageRequest;
import coil3.request.RequestDelegate;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "coil3.RealImageLoader", f = "RealImageLoader.kt", l = {116, 128, 132}, m = "execute")
final class RealImageLoader$execute$3 extends ContinuationImpl {
    public RealImageLoader i;
    public RequestDelegate j;
    public ImageRequest k;
    public EventListener l;
    public Image m;
    public /* synthetic */ Object n;
    public final /* synthetic */ RealImageLoader o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealImageLoader$execute$3(RealImageLoader realImageLoader, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.o = realImageLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Integer.MIN_VALUE;
        int i = RealImageLoader.f;
        return this.o.b(null, 0, this);
    }
}

package coil3.intercept;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.request.ImageRequest;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {115, 119, 137}, m = "execute")
final class EngineInterceptor$execute$1 extends ContinuationImpl {
    public EngineInterceptor i;
    public ImageRequest j;
    public Object k;
    public Object l;
    public Ref.ObjectRef m;
    public Ref.ObjectRef n;
    public Ref.ObjectRef o;
    public Ref.ObjectRef p;
    public /* synthetic */ Object q;
    public final /* synthetic */ EngineInterceptor r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$execute$1(EngineInterceptor engineInterceptor, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.r = engineInterceptor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return EngineInterceptor.c(this.r, null, null, null, null, this);
    }
}

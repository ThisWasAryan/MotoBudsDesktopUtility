package coil3.intercept;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.EventListener;
import coil3.request.ImageRequest;
import coil3.request.Options;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "coil3.intercept.EngineInterceptorKt", f = "EngineInterceptor.kt", l = {52}, m = "transform")
final class EngineInterceptorKt$transform$1 extends ContinuationImpl {
    public EngineInterceptor.ExecuteResult i;
    public ImageRequest j;
    public Options k;
    public EventListener l;
    public List m;
    public int n;
    public int o;
    public /* synthetic */ Object p;
    public int q;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.q |= Integer.MIN_VALUE;
        return EngineInterceptorKt.a(null, null, null, null, this);
    }
}

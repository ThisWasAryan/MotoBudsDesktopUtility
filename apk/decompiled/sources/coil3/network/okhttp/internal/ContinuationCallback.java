package coil3.network.okhttp.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012#\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002j\u0002`\b¨\u0006\t"}, d2 = {"Lcoil3/network/okhttp/internal/ContinuationCallback;", "Lokhttp3/Callback;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "", "Lkotlinx/coroutines/CompletionHandler;", "coil-network-okhttp"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
final class ContinuationCallback implements Callback, Function1<Throwable, Unit> {
    public final Call f;
    public final CancellableContinuationImpl g;

    public ContinuationCallback(Call call, CancellableContinuationImpl cancellableContinuationImpl) {
        this.f = call;
        this.g = cancellableContinuationImpl;
    }

    @Override // okhttp3.Callback
    public final void b(Call call, Response response) {
        this.g.resumeWith(response);
    }

    @Override // okhttp3.Callback
    public final void c(Call call, IOException iOException) {
        if (call.getW()) {
            return;
        }
        this.g.resumeWith(new Result.Failure(iOException));
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        try {
            this.f.cancel();
        } catch (Throwable unused) {
        }
        return Unit.a;
    }
}

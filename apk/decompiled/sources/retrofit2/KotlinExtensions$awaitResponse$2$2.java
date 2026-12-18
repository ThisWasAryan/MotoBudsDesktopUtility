package retrofit2;

import kotlin.Metadata;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"retrofit2/KotlinExtensions$awaitResponse$2$2", "Lretrofit2/Callback;", "retrofit"}, k = 1, mv = {1, 4, 0})
public final class KotlinExtensions$awaitResponse$2$2 implements Callback<Object> {
    @Override // retrofit2.Callback
    public final void a(Call call, Throwable th) {
        new Result.Failure(th);
        throw null;
    }

    @Override // retrofit2.Callback
    public final void b(Call call, Response response) {
        throw null;
    }
}

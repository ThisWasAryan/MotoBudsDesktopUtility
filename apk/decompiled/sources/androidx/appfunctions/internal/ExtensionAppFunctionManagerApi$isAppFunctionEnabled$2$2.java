package androidx.appfunctions.internal;

import android.os.OutcomeReceiver;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0001¨\u0006\u0005"}, d2 = {"androidx/appfunctions/internal/ExtensionAppFunctionManagerApi$isAppFunctionEnabled$2$2", "Landroid/os/OutcomeReceiver;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class ExtensionAppFunctionManagerApi$isAppFunctionEnabled$2$2 implements OutcomeReceiver<Boolean, Exception> {
    @Override // android.os.OutcomeReceiver
    public final void onError(Throwable th) {
        Exception exc = (Exception) th;
        exc.getClass();
        new Result.Failure(exc);
        throw null;
    }

    @Override // android.os.OutcomeReceiver
    public final void onResult(Boolean bool) {
        if (bool != null) {
            throw null;
        }
        new Result.Failure(new IllegalStateException("Something went wrong"));
        throw null;
    }
}

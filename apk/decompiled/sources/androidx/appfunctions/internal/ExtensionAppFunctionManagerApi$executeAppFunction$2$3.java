package androidx.appfunctions.internal;

import android.os.OutcomeReceiver;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.android.extensions.appfunctions.AppFunctionException;
import com.android.extensions.appfunctions.ExecuteAppFunctionResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"androidx/appfunctions/internal/ExtensionAppFunctionManagerApi$executeAppFunction$2$3", "Landroid/os/OutcomeReceiver;", "Lcom/android/extensions/appfunctions/ExecuteAppFunctionResponse;", "Lcom/android/extensions/appfunctions/AppFunctionException;", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class ExtensionAppFunctionManagerApi$executeAppFunction$2$3 implements OutcomeReceiver<ExecuteAppFunctionResponse, AppFunctionException> {
    @Override // android.os.OutcomeReceiver
    public final void onError(Throwable th) {
        ((AppFunctionException) th).getClass();
        throw null;
    }

    @Override // android.os.OutcomeReceiver
    public final void onResult(ExecuteAppFunctionResponse executeAppFunctionResponse) {
        executeAppFunctionResponse.getClass();
        throw null;
    }
}

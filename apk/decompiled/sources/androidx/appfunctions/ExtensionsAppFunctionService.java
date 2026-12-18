package androidx.appfunctions;

import android.os.CancellationSignal;
import android.os.OutcomeReceiver;
import androidx.annotation.CallSuper;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appfunctions.internal.Dispatchers;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.c1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.internal.ContextScope;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b'\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011J9\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/appfunctions/ExtensionsAppFunctionService;", "Lcom/android/extensions/appfunctions/AppFunctionService;", "Lcom/android/extensions/appfunctions/ExecuteAppFunctionRequest;", JsonConstants.KEY_REQUEST, "", "callingPackage", "Landroid/os/CancellationSignal;", "cancellationSignal", "Landroid/os/OutcomeReceiver;", "Lcom/android/extensions/appfunctions/ExecuteAppFunctionResponse;", "Lcom/android/extensions/appfunctions/AppFunctionException;", "callback", "", "onExecuteFunction", "(Lcom/android/extensions/appfunctions/ExecuteAppFunctionRequest;Ljava/lang/String;Landroid/os/CancellationSignal;Landroid/os/OutcomeReceiver;)V", "onDestroy", "()V", "Companion", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@RestrictTo
public abstract class ExtensionsAppFunctionService extends com.android.extensions.appfunctions.AppFunctionService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public static final String SERVICE_INTERFACE = "android.app.appfunctions.AppFunctionService";
    public final ContextScope a = CoroutineScopeKt.a((CoroutineDispatcher) Dispatchers.b.getValue());

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/appfunctions/ExtensionsAppFunctionService$Companion;", "", "", "SERVICE_INTERFACE", "Ljava/lang/String;", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public abstract Object executeFunction(ExecuteAppFunctionRequest executeAppFunctionRequest, Continuation continuation);

    @CallSuper
    public final void onDestroy() {
        super.onDestroy();
        CoroutineScopeKt.b(this.a, null);
    }

    public final void onExecuteFunction(@NotNull com.android.extensions.appfunctions.ExecuteAppFunctionRequest request, @NotNull String callingPackage, @NotNull CancellationSignal cancellationSignal, @NotNull OutcomeReceiver<com.android.extensions.appfunctions.ExecuteAppFunctionResponse, com.android.extensions.appfunctions.AppFunctionException> callback) {
        request.getClass();
        callingPackage.getClass();
        cancellationSignal.getClass();
        callback.getClass();
        cancellationSignal.setOnCancelListener(new c1(BuildersKt.c(this.a, null, null, new ExtensionsAppFunctionService$onExecuteFunction$functionExecutionJob$1(this, request, callingPackage, callback, null), 3), 1));
    }
}

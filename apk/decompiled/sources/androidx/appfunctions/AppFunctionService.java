package androidx.appfunctions;

import android.content.pm.SigningInfo;
import android.os.CancellationSignal;
import android.os.OutcomeReceiver;
import androidx.annotation.CallSuper;
import androidx.annotation.RequiresApi;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001JA\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/appfunctions/AppFunctionService;", "Landroid/app/appfunctions/AppFunctionService;", "Landroid/app/appfunctions/ExecuteAppFunctionRequest;", JsonConstants.KEY_REQUEST, "", "callingPackage", "Landroid/content/pm/SigningInfo;", "signingInfo", "Landroid/os/CancellationSignal;", "cancellationSignal", "Landroid/os/OutcomeReceiver;", "Landroid/app/appfunctions/ExecuteAppFunctionResponse;", "Landroid/app/appfunctions/AppFunctionException;", "callback", "", "onExecuteFunction", "(Landroid/app/appfunctions/ExecuteAppFunctionRequest;Ljava/lang/String;Landroid/content/pm/SigningInfo;Landroid/os/CancellationSignal;Landroid/os/OutcomeReceiver;)V", "onDestroy", "()V", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public abstract class AppFunctionService extends android.app.appfunctions.AppFunctionService {
    public static final /* synthetic */ int g = 0;
    public final ContextScope f = CoroutineScopeKt.a((CoroutineDispatcher) Dispatchers.b.getValue());

    public abstract Object executeFunction(ExecuteAppFunctionRequest executeAppFunctionRequest, Continuation continuation);

    @Override // android.app.Service
    @CallSuper
    public final void onDestroy() {
        super.onDestroy();
        CoroutineScopeKt.b(this.f, null);
    }

    public final void onExecuteFunction(@NotNull android.app.appfunctions.ExecuteAppFunctionRequest request, @NotNull String callingPackage, @NotNull SigningInfo signingInfo, @NotNull CancellationSignal cancellationSignal, @NotNull OutcomeReceiver<android.app.appfunctions.ExecuteAppFunctionResponse, android.app.appfunctions.AppFunctionException> callback) {
        request.getClass();
        callingPackage.getClass();
        signingInfo.getClass();
        cancellationSignal.getClass();
        callback.getClass();
        cancellationSignal.setOnCancelListener(new c1(BuildersKt.c(this.f, null, null, new AppFunctionService$onExecuteFunction$functionExecutionJob$1(this, request, callingPackage, callback, null), 3), 0));
    }
}

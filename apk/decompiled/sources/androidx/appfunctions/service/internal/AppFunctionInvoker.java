package androidx.appfunctions.service.internal;

import androidx.annotation.RestrictTo;
import androidx.appfunctions.AppFunctionContext;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bg\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/appfunctions/service/internal/AppFunctionInvoker;", "", "appfunctions-service"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@RestrictTo
public interface AppFunctionInvoker {
    Set getSupportedFunctionIds();

    Object unsafeInvoke(AppFunctionContext appFunctionContext, String str, Map map, Continuation continuation);
}

package androidx.appfunctions.service;

import androidx.appfunctions.ExecuteAppFunctionRequest;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.appfunctions.service.AppFunctionServiceDelegate", f = "AppFunctionServiceDelegate.kt", l = {76}, m = "executeFunction", v = 1)
final class AppFunctionServiceDelegate$executeFunction$1 extends ContinuationImpl {
    public ExecuteAppFunctionRequest i;
    public /* synthetic */ Object j;
    public final /* synthetic */ AppFunctionServiceDelegate k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppFunctionServiceDelegate$executeFunction$1(AppFunctionServiceDelegate appFunctionServiceDelegate, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.k = appFunctionServiceDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        return this.k.a(null, this);
    }
}

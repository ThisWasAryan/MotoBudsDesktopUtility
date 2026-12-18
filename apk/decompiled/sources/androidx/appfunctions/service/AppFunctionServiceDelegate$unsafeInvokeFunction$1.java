package androidx.appfunctions.service;

import androidx.appfunctions.internal.Translator;
import androidx.appfunctions.metadata.AppFunctionComponentsMetadata;
import androidx.appfunctions.metadata.CompileTimeAppFunctionMetadata;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.appfunctions.service.AppFunctionServiceDelegate", f = "AppFunctionServiceDelegate.kt", l = {141}, m = "unsafeInvokeFunction", v = 1)
final class AppFunctionServiceDelegate$unsafeInvokeFunction$1 extends ContinuationImpl {
    public CompileTimeAppFunctionMetadata i;
    public AppFunctionComponentsMetadata j;
    public Translator k;
    public /* synthetic */ Object l;
    public final /* synthetic */ AppFunctionServiceDelegate m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppFunctionServiceDelegate$unsafeInvokeFunction$1(AppFunctionServiceDelegate appFunctionServiceDelegate, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.m = appFunctionServiceDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Integer.MIN_VALUE;
        return this.m.c(null, null, null, null, null, this);
    }
}

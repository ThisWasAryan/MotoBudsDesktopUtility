package androidx.appfunctions.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.appfunctions.internal.AppSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1", f = "AppSearchAppFunctionReader.kt", l = {108, 108}, m = "emit", v = 1)
final class AppSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1$emit$1 extends ContinuationImpl {
    public ProducerScope i;
    public /* synthetic */ Object j;
    public final /* synthetic */ AppSearchAppFunctionReader$searchAppFunctions$2$observerJob$1.AnonymousClass1 k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppSearchAppFunctionReader$searchAppFunctions$2$observerJob$1$1$emit$1(AppSearchAppFunctionReader$searchAppFunctions$2$observerJob$1.AnonymousClass1 anonymousClass1, Continuation continuation) {
        super(continuation);
        this.k = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        return this.k.a(this);
    }
}

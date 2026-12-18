package androidx.appfunctions.internal;

import androidx.appfunctions.metadata.AppFunctionMetadataDocument;
import androidx.appfunctions.metadata.AppFunctionResponseMetadata;
import androidx.appfunctions.metadata.AppFunctionSchemaMetadata;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.appfunctions.internal.AppSearchAppFunctionReader", f = "AppSearchAppFunctionReader.kt", l = {376, 388, 398, 424}, m = "getAppFunctionMetadata", v = 1)
final class AppSearchAppFunctionReader$getAppFunctionMetadata$1 extends ContinuationImpl {
    public String i;
    public String j;
    public Object k;
    public Object l;
    public Object m;
    public List n;
    public AppFunctionResponseMetadata o;
    public AppSearchAppFunctionReader p;
    public String q;
    public AppFunctionMetadataDocument r;
    public AppFunctionSchemaMetadata s;
    public /* synthetic */ Object t;
    public final /* synthetic */ AppSearchAppFunctionReader u;
    public int v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppSearchAppFunctionReader$getAppFunctionMetadata$1(AppSearchAppFunctionReader appSearchAppFunctionReader, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.u = appSearchAppFunctionReader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.t = obj;
        this.v |= Integer.MIN_VALUE;
        return this.u.a(null, null, this);
    }
}

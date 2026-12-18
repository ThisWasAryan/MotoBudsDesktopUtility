package androidx.appfunctions.internal;

import androidx.appsearch.app.SearchResults;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.appfunctions.internal.AppSearchUtilsKt", f = "AppSearchUtils.kt", l = {60, 63}, m = "readAll", v = 1)
final class AppSearchUtilsKt$readAll$1<T> extends ContinuationImpl {
    public SearchResults i;
    public Function1 j;
    public List k;
    public List l;
    public /* synthetic */ Object m;
    public int n;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.n |= Integer.MIN_VALUE;
        return AppSearchUtilsKt.b(null, null, this);
    }
}

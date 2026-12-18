package androidx.lifecycle;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.o;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/lifecycle/BlockRunner;", "T", "", "lifecycle-livedata_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class BlockRunner<T> {
    public final CoroutineLiveData a;
    public final Function2 b;
    public final ContextScope c;
    public final o d;
    public Job e;
    public Job f;

    public BlockRunner(CoroutineLiveData coroutineLiveData, Function2 function2, ContextScope contextScope, o oVar) {
        this.a = coroutineLiveData;
        this.b = function2;
        this.c = contextScope;
        this.d = oVar;
    }
}

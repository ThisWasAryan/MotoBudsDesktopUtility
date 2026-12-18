package androidx.activity.compose;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/activity/compose/OnBackInstance;", "", "activity-compose_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class OnBackInstance {
    public final boolean a;
    public final BufferedChannel b = ChannelKt.a(-2, 4, BufferOverflow.f);
    public final Job c;

    public OnBackInstance(ContextScope contextScope, boolean z, Function2 function2) {
        this.a = z;
        this.c = BuildersKt.c(contextScope, null, null, new OnBackInstance$job$1(function2, this, null), 3);
    }

    public final void a() {
        this.b.k(new CancellationException("onBack cancelled"));
        ((JobSupport) this.c).i(null);
    }
}

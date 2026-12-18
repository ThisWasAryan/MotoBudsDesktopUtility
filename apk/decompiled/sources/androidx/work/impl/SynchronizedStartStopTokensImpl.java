package androidx.work.impl;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.impl.model.WorkGenerationalId;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/work/impl/SynchronizedStartStopTokensImpl;", "Landroidx/work/impl/StartStopTokens;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class SynchronizedStartStopTokensImpl implements StartStopTokens {
    public final StartStopTokens a;
    public final Object b = new Object();

    public SynchronizedStartStopTokensImpl(StartStopTokens startStopTokens) {
        this.a = startStopTokens;
    }

    @Override // androidx.work.impl.StartStopTokens
    public final StartStopToken b(WorkGenerationalId workGenerationalId) {
        StartStopToken startStopTokenB;
        synchronized (this.b) {
            startStopTokenB = ((StartStopTokensImpl) this.a).b(workGenerationalId);
        }
        return startStopTokenB;
    }

    @Override // androidx.work.impl.StartStopTokens
    public final boolean c(WorkGenerationalId workGenerationalId) {
        boolean zContainsKey;
        synchronized (this.b) {
            zContainsKey = ((StartStopTokensImpl) this.a).a.containsKey(workGenerationalId);
        }
        return zContainsKey;
    }

    @Override // androidx.work.impl.StartStopTokens
    public final StartStopToken d(WorkGenerationalId workGenerationalId) {
        StartStopToken startStopTokenD;
        workGenerationalId.getClass();
        synchronized (this.b) {
            startStopTokenD = ((StartStopTokensImpl) this.a).d(workGenerationalId);
        }
        return startStopTokenD;
    }

    @Override // androidx.work.impl.StartStopTokens
    public final List remove(String str) {
        List listRemove;
        str.getClass();
        synchronized (this.b) {
            listRemove = ((StartStopTokensImpl) this.a).remove(str);
        }
        return listRemove;
    }
}

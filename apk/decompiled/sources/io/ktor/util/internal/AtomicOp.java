package io.ktor.util.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/util/internal/AtomicOp;", "T", "Lio/ktor/util/internal/OpDescriptor;", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public abstract class AtomicOp<T> extends OpDescriptor {

    @NotNull
    private volatile /* synthetic */ Object consensus;

    static {
        AtomicReferenceFieldUpdater.newUpdater(AtomicOp.class, Object.class, "consensus");
    }

    @Override // io.ktor.util.internal.OpDescriptor
    public final Object a(LockFreeLinkedListNode lockFreeLinkedListNode) {
        Object obj = this.consensus;
        if (obj != LockFreeLinkedListKt.c) {
            b(lockFreeLinkedListNode);
            return obj;
        }
        c(lockFreeLinkedListNode);
        throw null;
    }

    public abstract void b(LockFreeLinkedListNode lockFreeLinkedListNode);

    public abstract Object c(LockFreeLinkedListNode lockFreeLinkedListNode);
}

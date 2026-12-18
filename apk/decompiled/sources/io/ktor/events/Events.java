package io.ktor.events;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.util.collections.CopyOnWriteHashMap;
import io.ktor.util.internal.LockFreeLinkedListHead;
import io.ktor.util.internal.LockFreeLinkedListKt;
import io.ktor.util.internal.LockFreeLinkedListNode;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/events/Events;", "", "HandlerRegistration", "ktor-events"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Events {
    public final CopyOnWriteHashMap a = new CopyOnWriteHashMap();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/events/Events$HandlerRegistration;", "Lio/ktor/util/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/DisposableHandle;", "ktor-events"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class HandlerRegistration extends LockFreeLinkedListNode implements DisposableHandle {
    }

    public final void a(EventDefinition eventDefinition, Object obj) {
        eventDefinition.getClass();
        LockFreeLinkedListHead lockFreeLinkedListHead = (LockFreeLinkedListHead) this.a.a(eventDefinition);
        Throwable th = null;
        if (lockFreeLinkedListHead != null) {
            Object objA = lockFreeLinkedListHead.a();
            objA.getClass();
            Throwable th2 = null;
            for (LockFreeLinkedListNode lockFreeLinkedListNodeA = (LockFreeLinkedListNode) objA; !lockFreeLinkedListNodeA.equals(lockFreeLinkedListHead); lockFreeLinkedListNodeA = LockFreeLinkedListKt.a(lockFreeLinkedListNodeA.a())) {
                if (lockFreeLinkedListNodeA instanceof HandlerRegistration) {
                    try {
                        TypeIntrinsics.c(1, null);
                        throw null;
                    } catch (Throwable th3) {
                        if (th2 != null) {
                            ExceptionsKt.a(th2, th3);
                        } else {
                            th2 = th3;
                        }
                    }
                }
            }
            th = th2;
        }
        if (th != null) {
            throw th;
        }
    }
}

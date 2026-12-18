package io.ktor.network.selector;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import defpackage.j;
import java.io.Closeable;
import java.nio.channels.Selector;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.YieldKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\f"}, d2 = {"Lio/ktor/network/selector/ActorSelectorManager;", "Lio/ktor/network/selector/SelectorManagerSupport;", "Ljava/io/Closeable;", "Lkotlinx/coroutines/CoroutineScope;", "Ljava/nio/channels/Selector;", "selectorRef", "Ljava/nio/channels/Selector;", "", "inSelect", "Z", "closed", "ContinuationHolder", "ktor-network"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ActorSelectorManager extends SelectorManagerSupport implements Closeable, CoroutineScope {
    private volatile boolean closed;
    private volatile boolean inSelect;

    @Nullable
    private volatile Selector selectorRef;

    /* JADX INFO: renamed from: io.ktor.network.selector.ActorSelectorManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "io.ktor.network.selector.ActorSelectorManager$1", f = "ActorSelectorManager.kt", l = {DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER}, m = "invokeSuspend", v = 1)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            throw null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            throw null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            ResultKt.b(obj);
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/network/selector/ActorSelectorManager$ContinuationHolder;", "R", "Lkotlin/coroutines/Continuation;", "C", "", "ktor-network"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class ContinuationHolder<R, C extends Continuation<? super R>> {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(LockFreeMPSCQueue lockFreeMPSCQueue, ContinuationImpl continuationImpl) {
        ActorSelectorManager$receiveOrNullSuspend$1 actorSelectorManager$receiveOrNullSuspend$1;
        Unit unit;
        if (continuationImpl instanceof ActorSelectorManager$receiveOrNullSuspend$1) {
            actorSelectorManager$receiveOrNullSuspend$1 = (ActorSelectorManager$receiveOrNullSuspend$1) continuationImpl;
            int i = actorSelectorManager$receiveOrNullSuspend$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                actorSelectorManager$receiveOrNullSuspend$1.l = i - Integer.MIN_VALUE;
            } else {
                actorSelectorManager$receiveOrNullSuspend$1 = new ActorSelectorManager$receiveOrNullSuspend$1(this, continuationImpl);
            }
        } else {
            actorSelectorManager$receiveOrNullSuspend$1 = new ActorSelectorManager$receiveOrNullSuspend$1(this, continuationImpl);
        }
        Object obj = actorSelectorManager$receiveOrNullSuspend$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = actorSelectorManager$receiveOrNullSuspend$1.l;
        if (i2 != 0) {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lockFreeMPSCQueue = actorSelectorManager$receiveOrNullSuspend$1.i;
        }
        ResultKt.b(obj);
        do {
            Selectable selectable = (Selectable) lockFreeMPSCQueue.b();
            if (selectable != null) {
                return selectable;
            }
            if (this.closed) {
                return null;
            }
            actorSelectorManager$receiveOrNullSuspend$1.i = lockFreeMPSCQueue;
            actorSelectorManager$receiveOrNullSuspend$1.l = 1;
            if (lockFreeMPSCQueue.a() && !this.closed) {
                throw null;
            }
            unit = Unit.a;
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f;
        } while (unit != coroutineSingletons);
        return coroutineSingletons;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.closed = true;
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void d(Selector selector, ContinuationImpl continuationImpl) {
        ActorSelectorManager$select$1 actorSelectorManager$select$1;
        if (continuationImpl instanceof ActorSelectorManager$select$1) {
            actorSelectorManager$select$1 = (ActorSelectorManager$select$1) continuationImpl;
            int i = actorSelectorManager$select$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                actorSelectorManager$select$1.k = i - Integer.MIN_VALUE;
            } else {
                actorSelectorManager$select$1 = new ActorSelectorManager$select$1(this, continuationImpl);
            }
        } else {
            actorSelectorManager$select$1 = new ActorSelectorManager$select$1(this, continuationImpl);
        }
        Object obj = actorSelectorManager$select$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = actorSelectorManager$select$1.k;
        if (i2 == 0) {
            ResultKt.b(obj);
            this.inSelect = true;
            actorSelectorManager$select$1.k = 1;
            if (YieldKt.a(actorSelectorManager$select$1) == coroutineSingletons) {
                return;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            ResultKt.b(obj);
        }
        throw null;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getG() {
        return null;
    }
}

package io.ktor.network.sockets;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.u4;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lio/ktor/network/sockets/DatagramSendChannel;", "Lkotlinx/coroutines/channels/SendChannel;", "Lio/ktor/network/sockets/Datagram;", "ktor-network"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DatagramSendChannel implements SendChannel<Datagram> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(DatagramSendChannel.class, Object.class, "onCloseHandler");
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(DatagramSendChannel.class, "closed");

    @NotNull
    private volatile /* synthetic */ int closed;

    @NotNull
    private volatile /* synthetic */ Object closedCause;

    @NotNull
    private volatile /* synthetic */ Object onCloseHandler;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(io.ktor.network.sockets.Datagram r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.network.sockets.DatagramSendChannel$send$1
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.network.sockets.DatagramSendChannel$send$1 r0 = (io.ktor.network.sockets.DatagramSendChannel$send$1) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            io.ktor.network.sockets.DatagramSendChannel$send$1 r0 = new io.ktor.network.sockets.DatagramSendChannel$send$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.j
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.l
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L4c
            r6 = 2
            if (r2 == r3) goto L31
            if (r2 == r6) goto L2d
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r5)
            return r4
        L2d:
            kotlin.ResultKt.b(r7)     // Catch: java.lang.Throwable -> L4b
            goto L4a
        L31:
            io.ktor.network.sockets.Datagram r2 = r0.i
            kotlin.ResultKt.b(r7)
            kotlinx.coroutines.scheduling.DefaultScheduler r7 = kotlinx.coroutines.Dispatchers.a     // Catch: java.lang.Throwable -> L4b
            kotlinx.coroutines.scheduling.DefaultIoScheduler r7 = kotlinx.coroutines.scheduling.DefaultIoScheduler.h     // Catch: java.lang.Throwable -> L4b
            io.ktor.network.sockets.DatagramSendChannel$send$2$1 r3 = new io.ktor.network.sockets.DatagramSendChannel$send$2$1     // Catch: java.lang.Throwable -> L4b
            r3.<init>(r2, r5, r4)     // Catch: java.lang.Throwable -> L4b
            r0.i = r4     // Catch: java.lang.Throwable -> L4b
            r0.l = r6     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.f(r7, r3, r0)     // Catch: java.lang.Throwable -> L4b
            if (r5 != r1) goto L4a
            return r1
        L4a:
            throw r4
        L4b:
            throw r4
        L4c:
            kotlin.ResultKt.b(r7)
            r0.i = r6
            r0.l = r3
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.DatagramSendChannel.a(io.ktor.network.sockets.Datagram, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final boolean o(Throwable th) {
        if (!g.compareAndSet(this, 0, 1)) {
            return false;
        }
        this.closedCause = null;
        throw null;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final void r(Function1 function1) {
        String str;
        u4 u4Var = DatagramSendChannelKt.b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, null, function1)) {
            if (atomicReferenceFieldUpdater.get(this) != null) {
                Object obj = this.onCloseHandler;
                u4 u4Var2 = DatagramSendChannelKt.a;
                if (obj == u4Var2) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, u4Var2, u4Var)) {
                        if (atomicReferenceFieldUpdater2.get(this) != u4Var2) {
                            j.x("Failed requirement.");
                            return;
                        }
                    }
                    function1.i(this.closedCause);
                    return;
                }
                Function1 function2 = (Function1) this.onCloseHandler;
                if (function2 == u4Var) {
                    str = "Another handler was already registered and successfully invoked";
                } else {
                    str = "Another handler was already registered: " + function2;
                }
                j.m(str);
                return;
            }
        }
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final Object t(Object obj) {
        throw null;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final /* bridge */ /* synthetic */ Object u(Object obj, Continuation continuation) {
        a((Datagram) obj, continuation);
        return CoroutineSingletons.f;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final boolean v() {
        throw null;
    }
}

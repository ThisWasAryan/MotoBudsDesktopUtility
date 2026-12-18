package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.x3;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.core.StringsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.internal.DispatchedContinuationKt;
import kotlinx.coroutines.intrinsics.CancellableKt;
import kotlinx.io.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ByteWriteChannelOperationsKt {
    public static final ByteWriteChannelOperationsKt$NO_CALLBACK$1 a = new ByteWriteChannelOperationsKt$NO_CALLBACK$1();

    public static final void a(ByteWriteChannel byteWriteChannel, Throwable th) {
        byteWriteChannel.getClass();
        if (th == null) {
            b(new ByteWriteChannelOperationsKt$close$1(1, byteWriteChannel, ByteWriteChannel.class, "flushAndClose", "flushAndClose(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0));
        } else {
            byteWriteChannel.b(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(final Function1 function1) {
        ByteWriteChannelOperationsKt$NO_CALLBACK$1 byteWriteChannelOperationsKt$NO_CALLBACK$1 = a;
        try {
            DispatchedContinuationKt.a(Unit.a, IntrinsicsKt.b(function1 instanceof BaseContinuationImpl ? ((BaseContinuationImpl) function1).create(byteWriteChannelOperationsKt$NO_CALLBACK$1) : new RestrictedContinuationImpl() { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$1
                public int g;

                {
                    super(ByteWriteChannelOperationsKt.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    int i = this.g;
                    if (i == 0) {
                        this.g = 1;
                        ResultKt.b(obj);
                        Function1 function2 = function1;
                        TypeIntrinsics.c(1, function2);
                        return function2.i(this);
                    }
                    if (i != 1) {
                        j.m("This coroutine had already completed");
                        return null;
                    }
                    this.g = 2;
                    ResultKt.b(obj);
                    return obj;
                }
            }));
        } catch (Throwable th) {
            CancellableKt.a(byteWriteChannelOperationsKt$NO_CALLBACK$1, th);
            throw null;
        }
    }

    public static final Object c(ByteWriteChannel byteWriteChannel, byte b, ContinuationImpl continuationImpl) {
        byteWriteChannel.j().i0(b);
        Object objB = ByteWriteChannelKt.b(byteWriteChannel, continuationImpl);
        return objB == CoroutineSingletons.f ? objB : Unit.a;
    }

    public static final Object d(ByteWriteChannel byteWriteChannel, byte[] bArr, int i, int i2, ContinuationImpl continuationImpl) {
        byteWriteChannel.j().write(bArr, i, i2);
        Object objB = ByteWriteChannelKt.b(byteWriteChannel, continuationImpl);
        return objB == CoroutineSingletons.f ? objB : Unit.a;
    }

    public static final Object e(ByteWriteChannel byteWriteChannel, int i, ContinuationImpl continuationImpl) {
        byteWriteChannel.j().writeInt(i);
        Object objB = ByteWriteChannelKt.b(byteWriteChannel, continuationImpl);
        return objB == CoroutineSingletons.f ? objB : Unit.a;
    }

    public static final Object f(ByteWriteChannel byteWriteChannel, long j, ContinuationImpl continuationImpl) {
        byteWriteChannel.j().writeLong(j);
        Object objB = ByteWriteChannelKt.b(byteWriteChannel, continuationImpl);
        return objB == CoroutineSingletons.f ? objB : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object g(ByteWriteChannel byteWriteChannel, Source source, ContinuationImpl continuationImpl) {
        ByteWriteChannelOperationsKt$writePacket$2 byteWriteChannelOperationsKt$writePacket$2;
        if (continuationImpl instanceof ByteWriteChannelOperationsKt$writePacket$2) {
            byteWriteChannelOperationsKt$writePacket$2 = (ByteWriteChannelOperationsKt$writePacket$2) continuationImpl;
            int i = byteWriteChannelOperationsKt$writePacket$2.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                byteWriteChannelOperationsKt$writePacket$2.l = i - Integer.MIN_VALUE;
            } else {
                byteWriteChannelOperationsKt$writePacket$2 = new ByteWriteChannelOperationsKt$writePacket$2(continuationImpl);
            }
        } else {
            byteWriteChannelOperationsKt$writePacket$2 = new ByteWriteChannelOperationsKt$writePacket$2(continuationImpl);
        }
        Object obj = byteWriteChannelOperationsKt$writePacket$2.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = byteWriteChannelOperationsKt$writePacket$2.l;
        if (i2 == 0) {
            ResultKt.b(obj);
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Source source2 = byteWriteChannelOperationsKt$writePacket$2.j;
            ByteWriteChannel byteWriteChannel2 = byteWriteChannelOperationsKt$writePacket$2.i;
            ResultKt.b(obj);
            source = source2;
            byteWriteChannel = byteWriteChannel2;
        }
        while (!source.o()) {
            byteWriteChannel.j().j0(source, source.getH().h);
            byteWriteChannelOperationsKt$writePacket$2.i = byteWriteChannel;
            byteWriteChannelOperationsKt$writePacket$2.j = source;
            byteWriteChannelOperationsKt$writePacket$2.l = 1;
            if (ByteWriteChannelKt.b(byteWriteChannel, byteWriteChannelOperationsKt$writePacket$2) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.a;
    }

    public static final Object h(ByteWriteChannel byteWriteChannel, short s, ContinuationImpl continuationImpl) {
        byteWriteChannel.j().P(s);
        Object objB = ByteWriteChannelKt.b(byteWriteChannel, continuationImpl);
        return objB == CoroutineSingletons.f ? objB : Unit.a;
    }

    public static final Object i(ByteChannel byteChannel, String str, Continuation continuation) {
        StringsKt.c(byteChannel.j(), str);
        Object objB = ByteWriteChannelKt.b(byteChannel, (ContinuationImpl) continuation);
        return objB == CoroutineSingletons.f ? objB : Unit.a;
    }

    public static final WriterJob j(CoroutineScope coroutineScope, CoroutineContext coroutineContext, Function2 function2) {
        coroutineScope.getClass();
        coroutineContext.getClass();
        ByteChannel byteChannel = new ByteChannel(false);
        Job jobC = BuildersKt.c(coroutineScope, coroutineContext, null, new ByteWriteChannelOperationsKt$writer$job$1(function2, byteChannel, null), 2);
        ((JobSupport) jobC).L0(new x3(byteChannel, 1));
        return new WriterJob(byteChannel, jobC);
    }

    public static /* synthetic */ WriterJob k(CoroutineScope coroutineScope, CoroutineContext coroutineContext, Function2 function2, int i) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f;
        }
        return j(coroutineScope, coroutineContext, function2);
    }
}

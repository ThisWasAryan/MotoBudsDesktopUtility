package io.ktor.util.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.wa;
import io.ktor.utils.io.WriterScope;
import java.io.Closeable;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.util.cio.FileChannelsKt$readChannel$writer$1", f = "FileChannels.kt", l = {42}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class FileChannelsKt$readChannel$writer$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {
    public Closeable j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ long m;
    public final /* synthetic */ Lazy n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileChannelsKt$readChannel$writer$1(long j, Lazy lazy, Continuation continuation) {
        super(2, continuation);
        this.m = j;
        this.n = lazy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FileChannelsKt$readChannel$writer$1 fileChannelsKt$readChannel$writer$1 = new FileChannelsKt$readChannel$writer$1(this.m, this.n, continuation);
        fileChannelsKt$readChannel$writer$1.l = obj;
        return fileChannelsKt$readChannel$writer$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FileChannelsKt$readChannel$writer$1) create((WriterScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        Throwable th;
        Closeable closeable;
        WriterScope writerScope = (WriterScope) this.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        if (i != 0) {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            closeable = this.j;
            try {
                ResultKt.b(obj);
                CloseableKt.a(closeable, null);
                return Unit.a;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    CloseableKt.a(closeable, th);
                    throw th3;
                }
            }
        }
        ResultKt.b(obj);
        long j = this.m;
        if (-1 > j - 1) {
            j.v(wa.f(j, "endInclusive points to the position out of the file: file size = ", ", endInclusive = -1"));
            return null;
        }
        Closeable closeable2 = (Closeable) this.n.getValue();
        try {
            FileChannel channel = ((RandomAccessFile) closeable2).getChannel();
            channel.getClass();
            this.l = null;
            this.j = closeable2;
            this.k = 1;
            if (FileChannelsKt.a(channel, writerScope, -1L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            closeable = closeable2;
            CloseableKt.a(closeable, null);
            return Unit.a;
        } catch (Throwable th4) {
            th = th4;
            closeable = closeable2;
            throw th;
        }
    }
}

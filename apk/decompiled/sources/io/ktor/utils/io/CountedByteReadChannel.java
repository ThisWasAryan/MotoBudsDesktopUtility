package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.io.Buffer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/CountedByteReadChannel;", "Lio/ktor/utils/io/ByteReadChannel;", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class CountedByteReadChannel implements ByteReadChannel {
    public final ByteReadChannel b;
    public final Buffer c;
    public long d;
    public long e;

    public CountedByteReadChannel(ByteReadChannel byteReadChannel) {
        byteReadChannel.getClass();
        this.b = byteReadChannel;
        this.c = new Buffer();
    }

    public final void a() {
        g();
        this.d += this.c.J0(this.b.getB());
    }

    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel
    public final void b(Throwable th) {
        this.b.b(th);
    }

    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel
    public final Throwable c() {
        return this.b.c();
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    /* JADX INFO: renamed from: d */
    public final Buffer getB() {
        a();
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.utils.io.ByteReadChannel
    public final Object e(int i, ContinuationImpl continuationImpl) {
        CountedByteReadChannel$awaitContent$1 countedByteReadChannel$awaitContent$1;
        if (continuationImpl instanceof CountedByteReadChannel$awaitContent$1) {
            countedByteReadChannel$awaitContent$1 = (CountedByteReadChannel$awaitContent$1) continuationImpl;
            int i2 = countedByteReadChannel$awaitContent$1.k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                countedByteReadChannel$awaitContent$1.k = i2 - Integer.MIN_VALUE;
            } else {
                countedByteReadChannel$awaitContent$1 = new CountedByteReadChannel$awaitContent$1(this, continuationImpl);
            }
        } else {
            countedByteReadChannel$awaitContent$1 = new CountedByteReadChannel$awaitContent$1(this, continuationImpl);
        }
        Object objE = countedByteReadChannel$awaitContent$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = countedByteReadChannel$awaitContent$1.k;
        if (i3 == 0) {
            ResultKt.b(objE);
            a();
            if (this.c.h >= i) {
                return Boolean.TRUE;
            }
            countedByteReadChannel$awaitContent$1.k = 1;
            objE = this.b.e(i, countedByteReadChannel$awaitContent$1);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(objE);
        }
        if (!((Boolean) objE).booleanValue()) {
            return Boolean.FALSE;
        }
        a();
        return Boolean.TRUE;
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    public final boolean f() {
        return this.c.o() && this.b.f();
    }

    public final void g() {
        long j = this.e;
        long j2 = this.d;
        long j3 = this.c.h;
        this.e = (j2 - j3) + j;
        this.d = j3;
    }
}

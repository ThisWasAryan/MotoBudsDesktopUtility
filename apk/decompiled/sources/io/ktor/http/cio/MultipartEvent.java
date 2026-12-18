package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.ByteChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.Deferred;
import kotlinx.io.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lio/ktor/http/cio/MultipartEvent;", "", "Preamble", "MultipartPart", "Epilogue", "Lio/ktor/http/cio/MultipartEvent$Epilogue;", "Lio/ktor/http/cio/MultipartEvent$MultipartPart;", "Lio/ktor/http/cio/MultipartEvent$Preamble;", "ktor-http-cio"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public abstract class MultipartEvent {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/cio/MultipartEvent$Epilogue;", "Lio/ktor/http/cio/MultipartEvent;", "ktor-http-cio"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Epilogue extends MultipartEvent {
        public final Source a;

        public Epilogue(Source source) {
            source.getClass();
            this.a = source;
        }

        @Override // io.ktor.http.cio.MultipartEvent
        public final Object a(Continuation continuation) throws Exception {
            this.a.close();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/cio/MultipartEvent$MultipartPart;", "Lio/ktor/http/cio/MultipartEvent;", "ktor-http-cio"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class MultipartPart extends MultipartEvent {
        public final Deferred a;
        public final ByteChannel b;

        public MultipartPart(Deferred deferred, ByteChannel byteChannel) {
            this.a = deferred;
            this.b = byteChannel;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
        
            if (io.ktor.utils.io.ByteReadChannelOperationsKt.d(r5, Long.MAX_VALUE, r0) == r1) goto L33;
         */
        @Override // io.ktor.http.cio.MultipartEvent
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object a(kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
            /*
                r9 = this;
                boolean r0 = r10 instanceof io.ktor.http.cio.MultipartEvent$MultipartPart$releaseSuspend$1
                if (r0 == 0) goto L13
                r0 = r10
                io.ktor.http.cio.MultipartEvent$MultipartPart$releaseSuspend$1 r0 = (io.ktor.http.cio.MultipartEvent$MultipartPart$releaseSuspend$1) r0
                int r1 = r0.l
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.l = r1
                goto L18
            L13:
                io.ktor.http.cio.MultipartEvent$MultipartPart$releaseSuspend$1 r0 = new io.ktor.http.cio.MultipartEvent$MultipartPart$releaseSuspend$1
                r0.<init>(r9, r10)
            L18:
                java.lang.Object r10 = r0.j
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
                int r2 = r0.l
                r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                io.ktor.utils.io.ByteChannel r5 = r9.b
                r6 = 3
                r7 = 2
                r8 = 1
                if (r2 == 0) goto L47
                if (r2 == r8) goto L41
                if (r2 == r7) goto L3d
                if (r2 == r6) goto L37
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j.m(r9)
                r9 = 0
                return r9
            L37:
                java.lang.Throwable r9 = r0.i
                kotlin.ResultKt.b(r10)
                goto L71
            L3d:
                kotlin.ResultKt.b(r10)
                goto L63
            L41:
                kotlin.ResultKt.b(r10)     // Catch: java.lang.Throwable -> L45
                goto L55
            L45:
                r9 = move-exception
                goto L66
            L47:
                kotlin.ResultKt.b(r10)
                kotlinx.coroutines.Deferred r9 = r9.a     // Catch: java.lang.Throwable -> L45
                r0.l = r8     // Catch: java.lang.Throwable -> L45
                java.lang.Object r10 = r9.b0(r0)     // Catch: java.lang.Throwable -> L45
                if (r10 != r1) goto L55
                goto L70
            L55:
                io.ktor.http.cio.HttpHeadersMap r10 = (io.ktor.http.cio.HttpHeadersMap) r10     // Catch: java.lang.Throwable -> L45
                r10.d()     // Catch: java.lang.Throwable -> L45
                r0.l = r7
                java.lang.Object r9 = io.ktor.utils.io.ByteReadChannelOperationsKt.d(r5, r3, r0)
                if (r9 != r1) goto L63
                goto L70
            L63:
                kotlin.Unit r9 = kotlin.Unit.a
                return r9
            L66:
                r0.i = r9
                r0.l = r6
                java.lang.Object r10 = io.ktor.utils.io.ByteReadChannelOperationsKt.d(r5, r3, r0)
                if (r10 != r1) goto L71
            L70:
                return r1
            L71:
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartEvent.MultipartPart.a(kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/cio/MultipartEvent$Preamble;", "Lio/ktor/http/cio/MultipartEvent;", "ktor-http-cio"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Preamble extends MultipartEvent {
        public final Source a;

        public Preamble(Source source) {
            this.a = source;
        }

        @Override // io.ktor.http.cio.MultipartEvent
        public final Object a(Continuation continuation) throws Exception {
            this.a.close();
            return Unit.a;
        }
    }

    public abstract Object a(Continuation continuation);
}

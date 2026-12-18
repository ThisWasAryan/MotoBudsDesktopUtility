package io.ktor.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlinx.coroutines.CopyableThrowable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/websocket/FrameTooBigException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lkotlinx/coroutines/CopyableThrowable;", "ktor-websockets"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class FrameTooBigException extends Exception implements CopyableThrowable<FrameTooBigException> {
    public final long f;

    public FrameTooBigException(long j, FrameTooBigException frameTooBigException) {
        super(frameTooBigException);
        this.f = j;
    }

    @Override // kotlinx.coroutines.CopyableThrowable
    public final Throwable a() {
        return new FrameTooBigException(this.f, this);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String str;
        long j = this.f;
        if (j >= 0) {
            str = ": " + j;
        } else {
            str = "";
        }
        return "Frame is too big".concat(str);
    }
}

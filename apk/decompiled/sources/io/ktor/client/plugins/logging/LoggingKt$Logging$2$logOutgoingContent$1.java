package io.ktor.client.plugins.logging;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.logging.LoggingKt", f = "Logging.kt", l = {194, 227, 232, 247, 260}, m = "Logging$lambda$0$logOutgoingContent", v = 1)
final class LoggingKt$Logging$2$logOutgoingContent$1 extends ContinuationImpl {
    public OutgoingContent i;
    public ByteReadChannel j;
    public ByteReadChannel k;
    public /* synthetic */ Object l;
    public int m;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.m |= Integer.MIN_VALUE;
        return LoggingKt.c(null, null, null, null, null, null, null, this);
    }
}

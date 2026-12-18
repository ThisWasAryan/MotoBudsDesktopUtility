package io.ktor.utils.io.jvm.javaio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.pool.ByteArrayPoolKt;
import io.ktor.utils.io.pool.ByteArrayPoolKt$ByteArrayPool$1;
import java.io.InputStream;
import kotlin.Metadata;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.io.JvmCoreKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ReadingKt {
    public static RawSourceChannel a(InputStream inputStream) {
        DefaultScheduler defaultScheduler = Dispatchers.a;
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
        ByteArrayPoolKt$ByteArrayPool$1 byteArrayPoolKt$ByteArrayPool$1 = ByteArrayPoolKt.a;
        inputStream.getClass();
        defaultIoScheduler.getClass();
        byteArrayPoolKt$ByteArrayPool$1.getClass();
        return new RawSourceChannel(JvmCoreKt.b(inputStream), defaultIoScheduler);
    }
}

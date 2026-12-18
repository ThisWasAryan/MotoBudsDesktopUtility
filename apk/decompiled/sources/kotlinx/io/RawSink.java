package kotlinx.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.Flushable;
import kotlin.Metadata;
import kotlin.MustUseReturnValues;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@MustUseReturnValues
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lkotlinx/io/RawSink;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Ljava/io/Flushable;", "kotlinx-io-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface RawSink extends AutoCloseable, Flushable {
    void Y(Buffer buffer, long j);

    @Override // java.lang.AutoCloseable
    void close();

    void flush();
}

package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.jvm.javaio.BlockingKt$toInputStream$1;
import kotlin.Metadata;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/json/internal/JavaStreamSerialReader;", "Lkotlinx/serialization/json/internal/InternalJsonReader;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class JavaStreamSerialReader implements InternalJsonReader {
    public final CharsetReader a;

    public JavaStreamSerialReader(BlockingKt$toInputStream$1 blockingKt$toInputStream$1) {
        this.a = new CharsetReader(blockingKt$toInputStream$1, Charsets.a);
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonReader
    public final int a(char[] cArr, int i, int i2) {
        return this.a.a(cArr, i, i2);
    }
}

package coil3.decode;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.annotation.ExperimentalCoilApi;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/decode/ByteBufferMetadata;", "Lcoil3/decode/ImageSource$Metadata;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@ExperimentalCoilApi
public final class ByteBufferMetadata extends ImageSource.Metadata {
    public final ByteBuffer a;

    public ByteBufferMetadata(ByteBuffer byteBuffer) {
        this.a = byteBuffer;
    }
}

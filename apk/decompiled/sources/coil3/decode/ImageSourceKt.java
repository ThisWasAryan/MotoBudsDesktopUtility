package coil3.decode;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.disk.DiskCache;
import kotlin.Metadata;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class ImageSourceKt {
    public static FileImageSource a(Path path, FileSystem fileSystem, String str, DiskCache.Snapshot snapshot, int i) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            snapshot = null;
        }
        return new FileImageSource(path, fileSystem, str, snapshot);
    }
}

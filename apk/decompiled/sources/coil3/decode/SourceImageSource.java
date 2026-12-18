package coil3.decode;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.util.UtilsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.BufferedSource;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/decode/SourceImageSource;", "Lcoil3/decode/ImageSource;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SourceImageSource implements ImageSource {
    public final FileSystem f;
    public final ImageSource.Metadata g;
    public final Object h = new Object();
    public boolean i;
    public final BufferedSource j;

    public SourceImageSource(BufferedSource bufferedSource, FileSystem fileSystem, ImageSource.Metadata metadata) {
        this.f = fileSystem;
        this.g = metadata;
        this.j = bufferedSource;
    }

    @Override // coil3.decode.ImageSource
    public final BufferedSource I1() {
        BufferedSource bufferedSource;
        synchronized (this.h) {
            try {
                if (this.i) {
                    throw new IllegalStateException("closed");
                }
                bufferedSource = this.j;
                if (bufferedSource == null) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bufferedSource;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.h) {
            this.i = true;
            BufferedSource bufferedSource = this.j;
            if (bufferedSource != null) {
                Function1 function1 = UtilsKt.a;
                try {
                    bufferedSource.close();
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // coil3.decode.ImageSource
    /* JADX INFO: renamed from: getFileSystem, reason: from getter */
    public final FileSystem getF() {
        return this.f;
    }

    @Override // coil3.decode.ImageSource
    /* JADX INFO: renamed from: j, reason: from getter */
    public final ImageSource.Metadata getG() {
        return this.g;
    }

    @Override // coil3.decode.ImageSource
    public final Path k1() {
        synchronized (this.h) {
            if (this.i) {
                throw new IllegalStateException("closed");
            }
        }
        return null;
    }
}

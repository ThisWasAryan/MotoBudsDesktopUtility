package coil3.decode;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/decode/ExifInterfaceInputStream;", "Ljava/io/InputStream;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
final class ExifInterfaceInputStream extends InputStream {
    public final InputStream f;
    public int g = 1073741824;

    public ExifInterfaceInputStream(InputStream inputStream) {
        this.f = inputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.g;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i = this.f.read();
        if (i == -1) {
            this.g = 0;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        return this.f.skip(j);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i = this.f.read(bArr);
        if (i == -1) {
            this.g = 0;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f.read(bArr, i, i2);
        if (i3 == -1) {
            this.g = 0;
        }
        return i3;
    }
}

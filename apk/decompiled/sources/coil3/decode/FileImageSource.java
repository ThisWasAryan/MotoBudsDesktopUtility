package coil3.decode;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.util.UtilsKt;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.BufferedSource;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import okio.RealBufferedSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/decode/FileImageSource;", "Lcoil3/decode/ImageSource;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FileImageSource implements ImageSource {
    public final Path f;
    public final FileSystem g;
    public final String h;
    public final AutoCloseable i;
    public final Object j = new Object();
    public boolean k;
    public RealBufferedSource l;

    public FileImageSource(Path path, FileSystem fileSystem, String str, AutoCloseable autoCloseable) {
        this.f = path;
        this.g = fileSystem;
        this.h = str;
        this.i = autoCloseable;
    }

    @Override // coil3.decode.ImageSource
    public final BufferedSource I1() {
        synchronized (this.j) {
            if (this.k) {
                throw new IllegalStateException("closed");
            }
            RealBufferedSource realBufferedSource = this.l;
            if (realBufferedSource != null) {
                return realBufferedSource;
            }
            RealBufferedSource realBufferedSourceC = Okio.c(this.g.O(this.f));
            this.l = realBufferedSourceC;
            return realBufferedSourceC;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.j) {
            try {
                this.k = true;
                RealBufferedSource realBufferedSource = this.l;
                if (realBufferedSource != null) {
                    Function1 function1 = UtilsKt.a;
                    try {
                        realBufferedSource.close();
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused) {
                    }
                }
                AutoCloseable autoCloseable = this.i;
                if (autoCloseable != null) {
                    Function1 function2 = UtilsKt.a;
                    try {
                        wa.m(autoCloseable);
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // coil3.decode.ImageSource
    /* JADX INFO: renamed from: getFileSystem, reason: from getter */
    public final FileSystem getG() {
        return this.g;
    }

    @Override // coil3.decode.ImageSource
    public final ImageSource.Metadata j() {
        return null;
    }

    @Override // coil3.decode.ImageSource
    public final Path k1() {
        Path path;
        synchronized (this.j) {
            if (this.k) {
                throw new IllegalStateException("closed");
            }
            path = this.f;
        }
        return path;
    }
}

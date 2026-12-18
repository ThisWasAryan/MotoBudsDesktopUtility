package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.nio.file.NoSuchFileException;
import java.nio.file.StandardOpenOption;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/NioFileSystemWrappingFileSystem;", "Lokio/NioSystemFileSystem;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class NioFileSystemWrappingFileSystem extends NioSystemFileSystem {
    @Override // okio.NioSystemFileSystem, okio.JvmSystemFileSystem, okio.FileSystem
    public final FileMetadata G(Path path) {
        path.getClass();
        path.toString();
        throw null;
    }

    @Override // okio.JvmSystemFileSystem, okio.FileSystem
    public final FileHandle H(Path path) throws FileNotFoundException {
        try {
            path.toString();
            throw null;
        } catch (NoSuchFileException unused) {
            throw new FileNotFoundException("no such file: " + path);
        }
    }

    @Override // okio.JvmSystemFileSystem, okio.FileSystem
    public final Sink M(Path path, boolean z) throws FileNotFoundException {
        path.getClass();
        ListBuilder listBuilderR = CollectionsKt.r();
        if (z) {
            listBuilderR.add(StandardOpenOption.CREATE_NEW);
        }
        CollectionsKt.n(listBuilderR);
        try {
            path.toString();
            throw null;
        } catch (NoSuchFileException unused) {
            throw new FileNotFoundException("no such file: " + path);
        }
    }

    @Override // okio.JvmSystemFileSystem, okio.FileSystem
    public final Source O(Path path) throws FileNotFoundException {
        path.getClass();
        try {
            path.toString();
            throw null;
        } catch (NoSuchFileException unused) {
            throw new FileNotFoundException("no such file: " + path);
        }
    }

    @Override // okio.JvmSystemFileSystem, okio.FileSystem
    public final Sink a(Path path) {
        path.getClass();
        ListBuilder listBuilderR = CollectionsKt.r();
        listBuilderR.add(StandardOpenOption.APPEND);
        listBuilderR.add(StandardOpenOption.CREATE);
        CollectionsKt.n(listBuilderR);
        path.toString();
        throw null;
    }

    @Override // okio.NioSystemFileSystem, okio.JvmSystemFileSystem, okio.FileSystem
    public final void c(Path path, Path path2) throws IOException {
        path.getClass();
        path2.getClass();
        try {
            path.toString();
            throw null;
        } catch (UnsupportedOperationException unused) {
            throw new IOException("atomic move not supported");
        } catch (NoSuchFileException e) {
            throw new FileNotFoundException(e.getMessage());
        }
    }

    @Override // okio.FileSystem, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw null;
    }

    @Override // okio.JvmSystemFileSystem, okio.FileSystem
    public final void e(Path path) {
        path.getClass();
        path.toString();
        throw null;
    }

    @Override // okio.JvmSystemFileSystem, okio.FileSystem
    public final void g(Path path, boolean z) throws InterruptedIOException {
        path.getClass();
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        path.toString();
        throw null;
    }

    @Override // okio.JvmSystemFileSystem, okio.FileSystem
    public final List k(Path path) {
        path.getClass();
        path.toString();
        throw null;
    }

    @Override // okio.JvmSystemFileSystem, okio.FileSystem
    public final List s(Path path) {
        path.getClass();
        path.toString();
        throw null;
    }

    @Override // okio.NioSystemFileSystem, okio.JvmSystemFileSystem
    public final String toString() {
        throw null;
    }
}

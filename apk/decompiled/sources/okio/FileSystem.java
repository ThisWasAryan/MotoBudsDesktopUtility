package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.y5;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.internal.ResourceFileSystem;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lokio/FileSystem;", "Ljava/io/Closeable;", "Lokio/Closeable;", "Companion", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class FileSystem implements Closeable {
    public static final JvmSystemFileSystem f;
    public static final Path g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"Lokio/FileSystem$Companion;", "", "Lokio/FileSystem;", "SYSTEM", "Lokio/FileSystem;", "Lokio/Path;", "SYSTEM_TEMPORARY_DIRECTORY", "Lokio/Path;", "RESOURCES", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        JvmSystemFileSystem jvmSystemFileSystem;
        try {
            Class.forName("java.nio.file.Files");
            jvmSystemFileSystem = new NioSystemFileSystem();
        } catch (ClassNotFoundException unused) {
            jvmSystemFileSystem = new JvmSystemFileSystem();
        }
        f = jvmSystemFileSystem;
        String str = Path.g;
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        g = Path.Companion.a(property, false);
        ClassLoader classLoader = ResourceFileSystem.class.getClassLoader();
        classLoader.getClass();
        new ResourceFileSystem(classLoader);
    }

    public final FileMetadata F(Path path) throws FileNotFoundException {
        path.getClass();
        FileMetadata fileMetadataG = G(path);
        if (fileMetadataG != null) {
            return fileMetadataG;
        }
        y5.h(path, "no such file: ");
        return null;
    }

    public abstract FileMetadata G(Path path);

    public abstract FileHandle H(Path path);

    public abstract Sink M(Path path, boolean z);

    public abstract Source O(Path path);

    public abstract Sink a(Path path);

    public abstract void c(Path path, Path path2);

    public final void d(Path path) {
        ArrayDeque arrayDeque = new ArrayDeque();
        while (path != null && !i(path)) {
            arrayDeque.addFirst(path);
            path = path.d();
        }
        Iterator<E> it = arrayDeque.iterator();
        while (it.hasNext()) {
            e((Path) it.next());
        }
    }

    public abstract void e(Path path);

    public final void f(Path path) {
        path.getClass();
        g(path, false);
    }

    public abstract void g(Path path, boolean z);

    public final boolean i(Path path) {
        path.getClass();
        return G(path) != null;
    }

    public abstract List k(Path path);

    public abstract List s(Path path);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}

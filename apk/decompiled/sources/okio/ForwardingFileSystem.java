package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/ForwardingFileSystem;", "Lokio/FileSystem;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class ForwardingFileSystem extends FileSystem {
    public final FileSystem h;

    public ForwardingFileSystem(FileSystem fileSystem) {
        fileSystem.getClass();
        this.h = fileSystem;
    }

    @Override // okio.FileSystem
    public final FileMetadata G(Path path) {
        path.getClass();
        FileMetadata fileMetadataG = this.h.G(path);
        if (fileMetadataG == null) {
            return null;
        }
        Path path2 = fileMetadataG.c;
        if (path2 == null) {
            return fileMetadataG;
        }
        boolean z = fileMetadataG.a;
        boolean z2 = fileMetadataG.b;
        Long l = fileMetadataG.d;
        Long l2 = fileMetadataG.e;
        Long l3 = fileMetadataG.f;
        Long l4 = fileMetadataG.g;
        Map map = fileMetadataG.h;
        map.getClass();
        return new FileMetadata(z, z2, path2, l, l2, l3, l4, map);
    }

    @Override // okio.FileSystem
    public final FileHandle H(Path path) {
        return this.h.H(path);
    }

    @Override // okio.FileSystem
    public Sink M(Path path, boolean z) {
        path.getClass();
        return this.h.M(path, z);
    }

    @Override // okio.FileSystem
    public final Source O(Path path) {
        path.getClass();
        return this.h.O(path);
    }

    @Override // okio.FileSystem
    public final Sink a(Path path) {
        path.getClass();
        return this.h.a(path);
    }

    @Override // okio.FileSystem
    public final void c(Path path, Path path2) {
        path.getClass();
        path2.getClass();
        this.h.c(path, path2);
    }

    @Override // okio.FileSystem, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.h.close();
    }

    @Override // okio.FileSystem
    public final void e(Path path) {
        path.getClass();
        this.h.e(path);
    }

    @Override // okio.FileSystem
    public final void g(Path path, boolean z) {
        path.getClass();
        this.h.g(path, z);
    }

    @Override // okio.FileSystem
    public final List k(Path path) {
        path.getClass();
        List<Path> listK = this.h.k(path);
        ArrayList arrayList = new ArrayList();
        for (Path path2 : listK) {
            path2.getClass();
            arrayList.add(path2);
        }
        CollectionsKt.Y(arrayList);
        return arrayList;
    }

    @Override // okio.FileSystem
    public final List s(Path path) {
        path.getClass();
        List<Path> listS = this.h.s(path);
        if (listS == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Path path2 : listS) {
            path2.getClass();
            arrayList.add(path2);
        }
        CollectionsKt.Y(arrayList);
        return arrayList;
    }

    public final String toString() {
        return Reflection.a(getClass()).j() + '(' + this.h + ')';
    }
}

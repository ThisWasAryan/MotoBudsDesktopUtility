package coil3.disk;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import okio.ByteString;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcoil3/disk/RealDiskCache;", "Lcoil3/disk/DiskCache;", "RealSnapshot", "RealEditor", "Companion", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RealDiskCache implements DiskCache {
    public final FileSystem a;
    public final DiskLruCache b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcoil3/disk/RealDiskCache$Companion;", "", "", "ENTRY_METADATA", "I", "ENTRY_DATA", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/disk/RealDiskCache$RealEditor;", "Lcoil3/disk/DiskCache$Editor;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class RealEditor implements DiskCache.Editor {
        public final DiskLruCache.Editor a;

        public RealEditor(DiskLruCache.Editor editor) {
            this.a = editor;
        }

        @Override // coil3.disk.DiskCache.Editor
        public final DiskCache.Snapshot a() {
            DiskLruCache.Snapshot snapshotD;
            DiskLruCache.Editor editor = this.a;
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache.m) {
                editor.a(true);
                snapshotD = diskLruCache.d(editor.a.a);
            }
            if (snapshotD != null) {
                return new RealSnapshot(snapshotD);
            }
            return null;
        }

        @Override // coil3.disk.DiskCache.Editor
        public final void abort() {
            this.a.a(false);
        }

        @Override // coil3.disk.DiskCache.Editor
        public final Path getData() {
            return this.a.b(1);
        }

        @Override // coil3.disk.DiskCache.Editor
        public final Path j() {
            return this.a.b(0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/disk/RealDiskCache$RealSnapshot;", "Lcoil3/disk/DiskCache$Snapshot;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class RealSnapshot implements DiskCache.Snapshot {
        public final DiskLruCache.Snapshot f;

        public RealSnapshot(DiskLruCache.Snapshot snapshot) {
            this.f = snapshot;
        }

        @Override // coil3.disk.DiskCache.Snapshot
        public final DiskCache.Editor F0() {
            DiskLruCache.Editor editorC;
            DiskLruCache.Snapshot snapshot = this.f;
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache.m) {
                snapshot.close();
                editorC = diskLruCache.c(snapshot.f.a);
            }
            if (editorC != null) {
                return new RealEditor(editorC);
            }
            return null;
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            this.f.close();
        }

        @Override // coil3.disk.DiskCache.Snapshot
        public final Path getData() {
            DiskLruCache.Snapshot snapshot = this.f;
            if (!snapshot.g) {
                return (Path) snapshot.f.c.get(1);
            }
            j.m("snapshot is closed");
            return null;
        }

        @Override // coil3.disk.DiskCache.Snapshot
        public final Path j() {
            DiskLruCache.Snapshot snapshot = this.f;
            if (!snapshot.g) {
                return (Path) snapshot.f.c.get(0);
            }
            j.m("snapshot is closed");
            return null;
        }
    }

    public RealDiskCache(long j, CoroutineDispatcher coroutineDispatcher, FileSystem fileSystem, Path path) {
        this.a = fileSystem;
        this.b = new DiskLruCache(j, coroutineDispatcher, fileSystem, path);
    }

    @Override // coil3.disk.DiskCache
    public final DiskCache.Editor a(String str) {
        ByteString byteString = ByteString.i;
        DiskLruCache.Editor editorC = this.b.c(ByteString.Companion.b(str).c("SHA-256").e());
        if (editorC != null) {
            return new RealEditor(editorC);
        }
        return null;
    }

    @Override // coil3.disk.DiskCache
    public final DiskCache.Snapshot b(String str) {
        ByteString byteString = ByteString.i;
        DiskLruCache.Snapshot snapshotD = this.b.d(ByteString.Companion.b(str).c("SHA-256").e());
        if (snapshotD != null) {
            return new RealSnapshot(snapshotD);
        }
        return null;
    }

    @Override // coil3.disk.DiskCache
    /* JADX INFO: renamed from: getFileSystem, reason: from getter */
    public final FileSystem getA() {
        return this.a;
    }
}

package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.y5;
import defpackage.yb;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/JvmSystemFileSystem;", "Lokio/FileSystem;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class JvmSystemFileSystem extends FileSystem {
    public static ArrayList R(Path path, boolean z) throws IOException {
        File file = path.toFile();
        String[] list = file.list();
        if (list == null) {
            if (z) {
                if (!file.exists()) {
                    y5.h(path, "no such file: ");
                    return null;
                }
                yb.q(path, "failed to list ");
            }
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            str.getClass();
            arrayList.add(path.h(str));
        }
        CollectionsKt.Y(arrayList);
        return arrayList;
    }

    @Override // okio.FileSystem
    public FileMetadata G(Path path) {
        path.getClass();
        File file = path.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !file.exists()) {
            return null;
        }
        return new FileMetadata(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
    }

    @Override // okio.FileSystem
    public FileHandle H(Path path) {
        return new JvmFileHandle(false, new RandomAccessFile(path.toFile(), "r"));
    }

    @Override // okio.FileSystem
    public Sink M(Path path, boolean z) throws IOException {
        path.getClass();
        if (!z || !i(path)) {
            return new OutputStreamSink(new FileOutputStream(path.toFile(), false), new Timeout());
        }
        throw new IOException(path + " already exists.");
    }

    @Override // okio.FileSystem
    public Source O(Path path) {
        path.getClass();
        return Okio.e(path.toFile());
    }

    @Override // okio.FileSystem
    public Sink a(Path path) {
        path.getClass();
        return new OutputStreamSink(new FileOutputStream(path.toFile(), true), new Timeout());
    }

    @Override // okio.FileSystem
    public void c(Path path, Path path2) throws IOException {
        path.getClass();
        path2.getClass();
        if (path.toFile().renameTo(path2.toFile())) {
            return;
        }
        throw new IOException("failed to move " + path + " to " + path2);
    }

    @Override // okio.FileSystem
    public void e(Path path) throws IOException {
        path.getClass();
        if (path.toFile().mkdir()) {
            return;
        }
        FileMetadata fileMetadataG = G(path);
        if (fileMetadataG == null || !fileMetadataG.b) {
            yb.q(path, "failed to create directory: ");
        }
    }

    @Override // okio.FileSystem
    public void g(Path path, boolean z) throws IOException {
        path.getClass();
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = path.toFile();
        if (file.delete()) {
            return;
        }
        if (file.exists()) {
            yb.q(path, "failed to delete ");
        } else if (z) {
            y5.h(path, "no such file: ");
        }
    }

    @Override // okio.FileSystem
    public List k(Path path) throws IOException {
        path.getClass();
        ArrayList arrayListR = R(path, true);
        arrayListR.getClass();
        return arrayListR;
    }

    @Override // okio.FileSystem
    public List s(Path path) {
        path.getClass();
        return R(path, false);
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}

package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.sdk.windows.NamedPipeClient;
import defpackage.y5;
import defpackage.yb;
import java.io.IOException;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.Inflater;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.internal.FixedLengthSource;
import okio.internal.ZipEntry;
import okio.internal.ZipFilesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lokio/ZipFileSystem;", "Lokio/FileSystem;", "Companion", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ZipFileSystem extends FileSystem {
    public static final Path k;
    public final Path h;
    public final FileSystem i;
    public final LinkedHashMap j;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/ZipFileSystem$Companion;", "", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        String str = Path.g;
        k = Path.Companion.a("/", false);
    }

    public ZipFileSystem(Path path, FileSystem fileSystem, LinkedHashMap linkedHashMap) {
        fileSystem.getClass();
        this.h = path;
        this.i = fileSystem;
        this.j = linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00cf  */
    @Override // okio.FileSystem
    public final FileMetadata G(Path path) throws Throwable {
        Long lValueOf;
        Long lValueOf2;
        Long l;
        Long lValueOf3;
        Throwable th;
        Throwable th2;
        path.getClass();
        Path path2 = k;
        path2.getClass();
        ZipEntry zipEntryF = (ZipEntry) this.j.get(okio.internal.Path.b(path2, path, true));
        if (zipEntryF == null) {
            return null;
        }
        long j = zipEntryF.h;
        if (j != -1) {
            FileHandle fileHandleH = this.i.H(this.h);
            try {
                RealBufferedSource realBufferedSource = new RealBufferedSource(fileHandleH.g(j));
                try {
                    zipEntryF = ZipFilesKt.f(realBufferedSource, zipEntryF);
                    zipEntryF.getClass();
                    try {
                        realBufferedSource.close();
                        th2 = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        realBufferedSource.close();
                    } catch (Throwable th5) {
                        ExceptionsKt.a(th4, th5);
                    }
                    th2 = th4;
                    zipEntryF = null;
                }
                if (th2 != null) {
                    throw th2;
                }
                try {
                    fileHandleH.close();
                    th = null;
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                if (fileHandleH != null) {
                    try {
                        fileHandleH.close();
                    } catch (Throwable th8) {
                        ExceptionsKt.a(th7, th8);
                    }
                }
                th = th7;
                zipEntryF = null;
            }
            if (th != null) {
                throw th;
            }
        }
        boolean z = zipEntryF.b;
        boolean z2 = !z;
        Long lValueOf4 = z ? null : Long.valueOf(zipEntryF.f);
        Long l2 = zipEntryF.m;
        if (l2 != null) {
            lValueOf = Long.valueOf((l2.longValue() / NamedPipeClient.JOB_ID_TIMEOUT) - 11644473600000L);
        } else {
            Integer num = zipEntryF.p;
            lValueOf = num != null ? Long.valueOf(((long) num.intValue()) * 1000) : null;
        }
        Long l3 = zipEntryF.k;
        if (l3 != null) {
            lValueOf2 = Long.valueOf((l3.longValue() / NamedPipeClient.JOB_ID_TIMEOUT) - 11644473600000L);
        } else {
            Integer num2 = zipEntryF.n;
            if (num2 != null) {
                lValueOf2 = Long.valueOf(((long) num2.intValue()) * 1000);
            } else {
                int i = zipEntryF.j;
                if (i != -1) {
                    int i2 = zipEntryF.i;
                    if (i == -1) {
                        lValueOf2 = null;
                    } else {
                        int i3 = (i >> 11) & 31;
                        int i4 = (i >> 5) & 63;
                        int i5 = (i & 31) << 1;
                        GregorianCalendar gregorianCalendar = new GregorianCalendar();
                        gregorianCalendar.set(14, 0);
                        gregorianCalendar.set(((i2 >> 9) & 127) + 1980, ((i2 >> 5) & 15) - 1, i2 & 31, i3, i4, i5);
                        lValueOf2 = Long.valueOf(gregorianCalendar.getTime().getTime());
                    }
                } else {
                    lValueOf2 = null;
                }
            }
        }
        Long l4 = zipEntryF.l;
        if (l4 == null) {
            Integer num3 = zipEntryF.o;
            if (num3 != null) {
                lValueOf3 = Long.valueOf(((long) num3.intValue()) * 1000);
            } else {
                l = null;
            }
            return new FileMetadata(z2, z, null, lValueOf4, lValueOf, lValueOf2, l);
        }
        lValueOf3 = Long.valueOf((l4.longValue() / NamedPipeClient.JOB_ID_TIMEOUT) - 11644473600000L);
        l = lValueOf3;
        return new FileMetadata(z2, z, null, lValueOf4, lValueOf, lValueOf2, l);
    }

    @Override // okio.FileSystem
    public final FileHandle H(Path path) {
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // okio.FileSystem
    public final Sink M(Path path, boolean z) throws IOException {
        path.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    public final Source O(Path path) throws Throwable {
        Throwable th;
        RealBufferedSource realBufferedSource;
        path.getClass();
        Path path2 = k;
        path2.getClass();
        ZipEntry zipEntry = (ZipEntry) this.j.get(okio.internal.Path.b(path2, path, true));
        if (zipEntry == null) {
            y5.h(path, "no such file: ");
            return null;
        }
        long j = zipEntry.f;
        FileHandle fileHandleH = this.i.H(this.h);
        try {
            realBufferedSource = new RealBufferedSource(fileHandleH.g(zipEntry.h));
            try {
                fileHandleH.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (fileHandleH != null) {
                try {
                    fileHandleH.close();
                } catch (Throwable th4) {
                    ExceptionsKt.a(th3, th4);
                }
            }
            th = th3;
            realBufferedSource = null;
        }
        if (th != null) {
            throw th;
        }
        realBufferedSource.getClass();
        ZipFilesKt.f(realBufferedSource, null);
        if (zipEntry.g == 0) {
            return new FixedLengthSource(realBufferedSource, j, true);
        }
        return new FixedLengthSource(new InflaterSource(new RealBufferedSource(new FixedLengthSource(realBufferedSource, zipEntry.e, true)), new Inflater(true)), j, false);
    }

    public final List R(Path path, boolean z) throws IOException {
        Path path2 = k;
        path2.getClass();
        path.getClass();
        ZipEntry zipEntry = (ZipEntry) this.j.get(okio.internal.Path.b(path2, path, true));
        if (zipEntry != null) {
            return CollectionsKt.k0(zipEntry.q);
        }
        if (!z) {
            return null;
        }
        yb.q(path, "not a directory: ");
        return null;
    }

    @Override // okio.FileSystem
    public final Sink a(Path path) throws IOException {
        path.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    public final void c(Path path, Path path2) throws IOException {
        path.getClass();
        path2.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    public final void e(Path path) throws IOException {
        path.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    public final void g(Path path, boolean z) throws IOException {
        path.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    public final List k(Path path) throws IOException {
        path.getClass();
        List listR = R(path, true);
        listR.getClass();
        return listR;
    }

    @Override // okio.FileSystem
    public final List s(Path path) {
        path.getClass();
        return R(path, false);
    }
}

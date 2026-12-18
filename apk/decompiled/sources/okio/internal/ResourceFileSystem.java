package okio.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.qa;
import defpackage.y5;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okio.FileHandle;
import okio.FileMetadata;
import okio.FileSystem;
import okio.JvmSystemFileSystem;
import okio.Okio;
import okio.Path;
import okio.Sink;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lokio/internal/ResourceFileSystem;", "Lokio/FileSystem;", "Companion", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ResourceFileSystem extends FileSystem {
    public static final Path k;
    public final ClassLoader h;
    public final FileSystem i;
    public final Lazy j;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/internal/ResourceFileSystem$Companion;", "", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static final boolean a(Path path) {
            Path path2 = ResourceFileSystem.k;
            return !StringsKt.t(path.b(), ".class", true);
        }

        public static Path b(Path path, Path path2) {
            path.getClass();
            path2.getClass();
            String strU = path2.f.u();
            Path path3 = ResourceFileSystem.k;
            String strReplace = StringsKt.I(path.f.u(), strU).replace('\\', '/');
            strReplace.getClass();
            return path3.h(strReplace);
        }
    }

    static {
        String str = Path.g;
        k = Path.Companion.a("/", false);
    }

    public ResourceFileSystem(ClassLoader classLoader) {
        JvmSystemFileSystem jvmSystemFileSystem = FileSystem.f;
        jvmSystemFileSystem.getClass();
        this.h = classLoader;
        this.i = jvmSystemFileSystem;
        this.j = LazyKt.b(new qa(6, this));
    }

    public static String R(Path path) {
        Path path2 = k;
        path2.getClass();
        path.getClass();
        return Path.b(path2, path, true).e(path2).f.u();
    }

    @Override // okio.FileSystem
    public final FileMetadata G(Path path) {
        path.getClass();
        if (!Companion.a(path)) {
            return null;
        }
        String strR = R(path);
        for (Pair pair : (List) this.j.getValue()) {
            FileMetadata fileMetadataG = ((FileSystem) pair.f).G(((Path) pair.g).h(strR));
            if (fileMetadataG != null) {
                return fileMetadataG;
            }
        }
        return null;
    }

    @Override // okio.FileSystem
    public final FileHandle H(Path path) throws FileNotFoundException {
        if (!Companion.a(path)) {
            y5.h(path, "file not found: ");
            return null;
        }
        String strR = R(path);
        Iterator it = ((List) this.j.getValue()).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            try {
                return ((FileSystem) pair.f).H(((Path) pair.g).h(strR));
            } catch (FileNotFoundException unused) {
            }
        }
        y5.h(path, "file not found: ");
        return null;
    }

    @Override // okio.FileSystem
    public final Sink M(Path path, boolean z) throws IOException {
        path.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public final Source O(Path path) throws IOException {
        path.getClass();
        if (!Companion.a(path)) {
            y5.h(path, "file not found: ");
            return null;
        }
        Path path2 = k;
        path2.getClass();
        URL resource = this.h.getResource(Path.b(path2, path, false).e(path2).f.u());
        if (resource == null) {
            y5.h(path, "file not found: ");
            return null;
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        inputStream.getClass();
        return Okio.f(inputStream);
    }

    @Override // okio.FileSystem
    public final Sink a(Path path) throws IOException {
        path.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public final void c(Path path, Path path2) throws IOException {
        path.getClass();
        path2.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public final void e(Path path) throws IOException {
        path.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public final void g(Path path, boolean z) throws IOException {
        path.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public final List k(Path path) throws FileNotFoundException {
        path.getClass();
        String strR = R(path);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        for (Pair pair : (List) this.j.getValue()) {
            FileSystem fileSystem = (FileSystem) pair.f;
            Path path2 = (Path) pair.g;
            try {
                List listK = fileSystem.k(path2.h(strR));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listK) {
                    if (Companion.a((Path) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt.o(arrayList, 10));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    arrayList2.add(Companion.b((Path) obj2, path2));
                }
                CollectionsKt.i(linkedHashSet, arrayList2);
                z = true;
            } catch (IOException unused) {
            }
        }
        if (z) {
            return CollectionsKt.k0(linkedHashSet);
        }
        y5.h(path, "file not found: ");
        return null;
    }

    @Override // okio.FileSystem
    public final List s(Path path) {
        path.getClass();
        String strR = R(path);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = ((List) this.j.getValue()).iterator();
        boolean z = false;
        while (true) {
            ArrayList arrayList = null;
            if (!it.hasNext()) {
                break;
            }
            Pair pair = (Pair) it.next();
            FileSystem fileSystem = (FileSystem) pair.f;
            Path path2 = (Path) pair.g;
            List listS = fileSystem.s(path2.h(strR));
            if (listS != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listS) {
                    if (Companion.a((Path) obj)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt.o(arrayList2, 10));
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    arrayList3.add(Companion.b((Path) obj2, path2));
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                CollectionsKt.i(linkedHashSet, arrayList);
                z = true;
            }
        }
        if (z) {
            return CollectionsKt.k0(linkedHashSet);
        }
        return null;
    }
}

package coil3.disk;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.util.FileSystemsKt;
import defpackage.c;
import defpackage.j;
import defpackage.wa;
import defpackage.y5;
import defpackage.yb;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.internal.ContextScope;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import okio.RealBufferedSink;
import okio.RealBufferedSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0004\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcoil3/disk/DiskLruCache;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Snapshot", "Editor", "Entry", "Companion", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DiskLruCache implements AutoCloseable {
    public static final Regex w = new Regex("[a-z0-9_-]{1,120}");
    public final Path f;
    public final long g;
    public final Path h;
    public final Path i;
    public final Path j;
    public final LinkedHashMap k;
    public final ContextScope l;
    public final Object m;
    public long n;
    public int o;
    public RealBufferedSink p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public final DiskLruCache$fileSystem$1 v;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcoil3/disk/DiskLruCache$Companion;", "", "", "CLEAN", "Ljava/lang/String;", "DIRTY", "REMOVE", "READ", "Lkotlin/text/Regex;", "LEGAL_KEY_PATTERN", "Lkotlin/text/Regex;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/disk/DiskLruCache$Editor;", "", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class Editor {
        public final Entry a;
        public boolean b;
        public final boolean[] c = new boolean[2];

        public Editor(Entry entry) {
            this.a = entry;
        }

        public final void a(boolean z) {
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache.m) {
                try {
                    if (this.b) {
                        throw new IllegalStateException("editor is closed");
                    }
                    if (Intrinsics.a(this.a.g, this)) {
                        DiskLruCache.a(diskLruCache, this, z);
                    }
                    this.b = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final Path b(int i) {
            Path path;
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache.m) {
                if (this.b) {
                    throw new IllegalStateException("editor is closed");
                }
                this.c[i] = true;
                Object obj = this.a.d.get(i);
                FileSystemsKt.a(diskLruCache.v, (Path) obj);
                path = (Path) obj;
            }
            return path;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/disk/DiskLruCache$Entry;", "", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class Entry {
        public final String a;
        public final long[] b = new long[2];
        public final ArrayList c = new ArrayList(2);
        public final ArrayList d = new ArrayList(2);
        public boolean e;
        public boolean f;
        public Editor g;
        public int h;

        public Entry(String str) {
            this.a = str;
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < 2; i++) {
                sb.append(i);
                this.c.add(DiskLruCache.this.f.h(sb.toString()));
                sb.append(".tmp");
                this.d.add(DiskLruCache.this.f.h(sb.toString()));
                sb.setLength(length);
            }
        }

        public final Snapshot a() {
            if (!this.e || this.g != null || this.f) {
                return null;
            }
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                DiskLruCache diskLruCache = DiskLruCache.this;
                if (i >= size) {
                    this.h++;
                    return diskLruCache.new Snapshot(this);
                }
                if (!diskLruCache.v.i((Path) arrayList.get(i))) {
                    try {
                        diskLruCache.F(this);
                    } catch (IOException unused) {
                    }
                    return null;
                }
                i++;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lcoil3/disk/DiskLruCache$Snapshot;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class Snapshot implements AutoCloseable {
        public final Entry f;
        public boolean g;

        public Snapshot(Entry entry) {
            this.f = entry;
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            if (this.g) {
                return;
            }
            this.g = true;
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache.m) {
                Entry entry = this.f;
                int i = entry.h - 1;
                entry.h = i;
                if (i == 0 && entry.f) {
                    diskLruCache.F(entry);
                }
            }
        }
    }

    public DiskLruCache(long j, CoroutineDispatcher coroutineDispatcher, FileSystem fileSystem, Path path) {
        this.f = path;
        this.g = j;
        if (j <= 0) {
            j.x("maxSize <= 0");
            throw null;
        }
        this.h = path.h("journal");
        this.i = path.h("journal.tmp");
        this.j = path.h("journal.bkp");
        this.k = new LinkedHashMap(0, 0.75f, true);
        Job jobB = SupervisorKt.b();
        CoroutineDispatcher.Key key = CoroutineDispatcher.g;
        this.l = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c((JobSupport) jobB, coroutineDispatcher.K0(1, null)));
        this.m = new Object();
        this.v = new DiskLruCache$fileSystem$1(fileSystem);
    }

    public static void H(String str) {
        if (w.f(str)) {
            return;
        }
        j.v(wa.c('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str));
    }

    /* JADX WARN: Code duplicated, block: B:58:0x010b A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x0011, B:12:0x0018, B:14:0x001e, B:16:0x002e, B:24:0x003c, B:27:0x0056, B:29:0x0065, B:31:0x0073, B:33:0x007a, B:28:0x005a, B:37:0x009a, B:39:0x00a1, B:42:0x00a6, B:44:0x00b7, B:47:0x00bc, B:52:0x00f7, B:54:0x0102, B:58:0x010b, B:48:0x00d4, B:50:0x00e9, B:51:0x00f4, B:36:0x008a, B:61:0x0110, B:62:0x0117), top: B:65:0x0003 }] */
    public static final void a(DiskLruCache diskLruCache, Editor editor, boolean z) {
        synchronized (diskLruCache.m) {
            Entry entry = editor.a;
            if (!Intrinsics.a(entry.g, editor)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z || entry.f) {
                for (int i = 0; i < 2; i++) {
                    diskLruCache.v.f((Path) entry.d.get(i));
                }
            } else {
                for (int i2 = 0; i2 < 2; i2++) {
                    if (editor.c[i2] && !diskLruCache.v.i((Path) entry.d.get(i2))) {
                        editor.a(false);
                        return;
                    }
                }
                for (int i3 = 0; i3 < 2; i3++) {
                    Path path = (Path) entry.d.get(i3);
                    Path path2 = (Path) entry.c.get(i3);
                    boolean zI = diskLruCache.v.i(path);
                    DiskLruCache$fileSystem$1 diskLruCache$fileSystem$1 = diskLruCache.v;
                    if (zI) {
                        diskLruCache$fileSystem$1.c(path, path2);
                    } else {
                        FileSystemsKt.a(diskLruCache$fileSystem$1, (Path) entry.c.get(i3));
                    }
                    long j = entry.b[i3];
                    Long l = diskLruCache.v.F(path2).d;
                    long jLongValue = l != null ? l.longValue() : 0L;
                    entry.b[i3] = jLongValue;
                    diskLruCache.n = (diskLruCache.n - j) + jLongValue;
                }
            }
            entry.g = null;
            if (entry.f) {
                diskLruCache.F(entry);
                return;
            }
            diskLruCache.o++;
            RealBufferedSink realBufferedSink = diskLruCache.p;
            realBufferedSink.getClass();
            if (z || entry.e) {
                entry.e = true;
                realBufferedSink.M0("CLEAN");
                realBufferedSink.writeByte(32);
                realBufferedSink.M0(entry.a);
                for (long j2 : entry.b) {
                    realBufferedSink.writeByte(32);
                    realBufferedSink.c(j2);
                }
                realBufferedSink.writeByte(10);
            } else {
                diskLruCache.k.remove(entry.a);
                realBufferedSink.M0("REMOVE");
                realBufferedSink.writeByte(32);
                realBufferedSink.M0(entry.a);
                realBufferedSink.writeByte(10);
            }
            realBufferedSink.flush();
            if (diskLruCache.n > diskLruCache.g) {
                diskLruCache.f();
            } else if (diskLruCache.o >= 2000) {
                diskLruCache.f();
            }
        }
    }

    public final void F(Entry entry) {
        RealBufferedSink realBufferedSink;
        int i = entry.h;
        String str = entry.a;
        if (i > 0 && (realBufferedSink = this.p) != null) {
            realBufferedSink.M0("DIRTY");
            realBufferedSink.writeByte(32);
            realBufferedSink.M0(str);
            realBufferedSink.writeByte(10);
            realBufferedSink.flush();
        }
        if (entry.h > 0 || entry.g != null) {
            entry.f = true;
            return;
        }
        for (int i2 = 0; i2 < 2; i2++) {
            this.v.f((Path) entry.c.get(i2));
            long j = this.n;
            long[] jArr = entry.b;
            this.n = j - jArr[i2];
            jArr[i2] = 0;
        }
        this.o++;
        RealBufferedSink realBufferedSink2 = this.p;
        if (realBufferedSink2 != null) {
            realBufferedSink2.M0("REMOVE");
            realBufferedSink2.writeByte(32);
            realBufferedSink2.M0(str);
            realBufferedSink2.writeByte(10);
            realBufferedSink2.flush();
        }
        this.k.remove(str);
        if (this.o >= 2000) {
            f();
        }
    }

    public final void G() {
        while (this.n > this.g) {
            for (Entry entry : this.k.values()) {
                if (!entry.f) {
                    F(entry);
                }
            }
            return;
        }
        this.t = false;
    }

    public final void M() {
        Throwable th;
        synchronized (this.m) {
            try {
                RealBufferedSink realBufferedSink = this.p;
                if (realBufferedSink != null) {
                    realBufferedSink.close();
                }
                RealBufferedSink realBufferedSinkB = Okio.b(this.v.M(this.i, false));
                try {
                    realBufferedSinkB.M0("libcore.io.DiskLruCache");
                    realBufferedSinkB.writeByte(10);
                    realBufferedSinkB.M0("1");
                    realBufferedSinkB.writeByte(10);
                    realBufferedSinkB.c(3L);
                    realBufferedSinkB.writeByte(10);
                    realBufferedSinkB.c(2L);
                    realBufferedSinkB.writeByte(10);
                    realBufferedSinkB.writeByte(10);
                    for (Entry entry : this.k.values()) {
                        if (entry.g != null) {
                            realBufferedSinkB.M0("DIRTY");
                            realBufferedSinkB.writeByte(32);
                            realBufferedSinkB.M0(entry.a);
                            realBufferedSinkB.writeByte(10);
                        } else {
                            realBufferedSinkB.M0("CLEAN");
                            realBufferedSinkB.writeByte(32);
                            realBufferedSinkB.M0(entry.a);
                            for (long j : entry.b) {
                                realBufferedSinkB.writeByte(32);
                                realBufferedSinkB.c(j);
                            }
                            realBufferedSinkB.writeByte(10);
                        }
                    }
                    try {
                        realBufferedSinkB.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    try {
                        realBufferedSinkB.close();
                    } catch (Throwable th4) {
                        ExceptionsKt.a(th3, th4);
                    }
                    th = th3;
                }
                if (th != null) {
                    throw th;
                }
                boolean zI = this.v.i(this.h);
                DiskLruCache$fileSystem$1 diskLruCache$fileSystem$1 = this.v;
                if (zI) {
                    diskLruCache$fileSystem$1.c(this.h, this.j);
                    this.v.c(this.i, this.h);
                    this.v.f(this.j);
                } else {
                    diskLruCache$fileSystem$1.c(this.i, this.h);
                }
                this.p = g();
                this.o = 0;
                this.q = false;
                this.u = false;
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    public final Editor c(String str) {
        synchronized (this.m) {
            if (this.s) {
                throw new IllegalStateException("cache is closed");
            }
            H(str);
            e();
            Entry entry = (Entry) this.k.get(str);
            if ((entry != null ? entry.g : null) != null) {
                return null;
            }
            if (entry != null && entry.h != 0) {
                return null;
            }
            if (!this.t && !this.u) {
                RealBufferedSink realBufferedSink = this.p;
                realBufferedSink.getClass();
                realBufferedSink.M0("DIRTY");
                realBufferedSink.writeByte(32);
                realBufferedSink.M0(str);
                realBufferedSink.writeByte(10);
                realBufferedSink.flush();
                if (this.q) {
                    return null;
                }
                if (entry == null) {
                    entry = new Entry(str);
                    this.k.put(str, entry);
                }
                Editor editor = new Editor(entry);
                entry.g = editor;
                return editor;
            }
            f();
            return null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.m) {
            try {
                if (this.r && !this.s) {
                    for (Entry entry : (Entry[]) this.k.values().toArray(new Entry[0])) {
                        Editor editor = entry.g;
                        if (editor != null) {
                            Entry entry2 = editor.a;
                            if (Intrinsics.a(entry2.g, editor)) {
                                entry2.f = true;
                            }
                        }
                    }
                    G();
                    CoroutineScopeKt.b(this.l, null);
                    RealBufferedSink realBufferedSink = this.p;
                    realBufferedSink.getClass();
                    realBufferedSink.close();
                    this.p = null;
                    this.s = true;
                    return;
                }
                this.s = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Snapshot d(String str) {
        Snapshot snapshotA;
        synchronized (this.m) {
            if (this.s) {
                throw new IllegalStateException("cache is closed");
            }
            H(str);
            e();
            Entry entry = (Entry) this.k.get(str);
            if (entry != null && (snapshotA = entry.a()) != null) {
                boolean z = true;
                this.o++;
                RealBufferedSink realBufferedSink = this.p;
                realBufferedSink.getClass();
                realBufferedSink.M0("READ");
                realBufferedSink.writeByte(32);
                realBufferedSink.M0(str);
                realBufferedSink.writeByte(10);
                realBufferedSink.flush();
                if (this.o < 2000) {
                    z = false;
                }
                if (z) {
                    f();
                }
                return snapshotA;
            }
            return null;
        }
    }

    public final void e() {
        synchronized (this.m) {
            try {
                if (this.r) {
                    return;
                }
                this.v.f(this.i);
                if (this.v.i(this.j)) {
                    boolean zI = this.v.i(this.h);
                    DiskLruCache$fileSystem$1 diskLruCache$fileSystem$1 = this.v;
                    Path path = this.j;
                    if (zI) {
                        diskLruCache$fileSystem$1.f(path);
                    } else {
                        diskLruCache$fileSystem$1.c(path, this.h);
                    }
                }
                if (this.v.i(this.h)) {
                    try {
                        k();
                        i();
                        this.r = true;
                        return;
                    } catch (IOException unused) {
                        try {
                            close();
                            FileSystemsKt.b(this.v, this.f);
                            this.s = false;
                            M();
                            this.r = true;
                        } catch (Throwable th) {
                            this.s = false;
                            throw th;
                        }
                    }
                }
                M();
                this.r = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void f() {
        BuildersKt.c(this.l, null, null, new DiskLruCache$launchCleanup$1(this, null), 3);
    }

    public final RealBufferedSink g() {
        DiskLruCache$fileSystem$1 diskLruCache$fileSystem$1 = this.v;
        diskLruCache$fileSystem$1.getClass();
        Path path = this.h;
        path.getClass();
        return new RealBufferedSink(new FaultHidingSink(diskLruCache$fileSystem$1.h.a(path), new c(19, this)));
    }

    public final void i() {
        Iterator it = this.k.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            Entry entry = (Entry) it.next();
            int i = 0;
            if (entry.g == null) {
                while (i < 2) {
                    j += entry.b[i];
                    i++;
                }
            } else {
                entry.g = null;
                while (i < 2) {
                    Path path = (Path) entry.c.get(i);
                    DiskLruCache$fileSystem$1 diskLruCache$fileSystem$1 = this.v;
                    diskLruCache$fileSystem$1.f(path);
                    diskLruCache$fileSystem$1.f((Path) entry.d.get(i));
                    i++;
                }
                it.remove();
            }
        }
        this.n = j;
    }

    public final void k() throws Throwable {
        RealBufferedSource realBufferedSourceC = Okio.c(this.v.O(this.h));
        try {
            String strU0 = realBufferedSourceC.u0(Long.MAX_VALUE);
            String strU1 = realBufferedSourceC.u0(Long.MAX_VALUE);
            String strU2 = realBufferedSourceC.u0(Long.MAX_VALUE);
            String strU3 = realBufferedSourceC.u0(Long.MAX_VALUE);
            String strU4 = realBufferedSourceC.u0(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strU0) || !"1".equals(strU1) || !Intrinsics.a(String.valueOf(3), strU2) || !Intrinsics.a(String.valueOf(2), strU3) || strU4.length() > 0) {
                throw new IOException("unexpected journal header: [" + strU0 + ", " + strU1 + ", " + strU2 + ", " + strU3 + ", " + strU4 + ']');
            }
            int i = 0;
            while (true) {
                try {
                    s(realBufferedSourceC.u0(Long.MAX_VALUE));
                    i++;
                } catch (EOFException unused) {
                    this.o = i - this.k.size();
                    if (realBufferedSourceC.o()) {
                        this.p = g();
                    } else {
                        M();
                    }
                    try {
                        realBufferedSourceC.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                realBufferedSourceC.close();
            } catch (Throwable th3) {
                ExceptionsKt.a(th, th3);
            }
        }
        if (th != null) {
            throw th;
        }
    }

    public final void s(String str) throws IOException {
        String strSubstring;
        int iY = StringsKt.y(str, ' ', 0, 6);
        if (iY == -1) {
            y5.j("unexpected journal line: ".concat(str));
            return;
        }
        int i = iY + 1;
        int iY2 = StringsKt.y(str, ' ', i, 4);
        LinkedHashMap linkedHashMap = this.k;
        if (iY2 == -1) {
            strSubstring = str.substring(i);
            if (iY == 6 && StringsKt.S(str, "REMOVE", false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iY2);
        }
        Object entry = linkedHashMap.get(strSubstring);
        if (entry == null) {
            entry = new Entry(strSubstring);
            linkedHashMap.put(strSubstring, entry);
        }
        Entry entry2 = (Entry) entry;
        if (iY2 == -1 || iY != 5 || !StringsKt.S(str, "CLEAN", false)) {
            if (iY2 == -1 && iY == 5 && StringsKt.S(str, "DIRTY", false)) {
                entry2.g = new Editor(entry2);
                return;
            } else {
                if (iY2 == -1 && iY == 4 && StringsKt.S(str, "READ", false)) {
                    return;
                }
                y5.j("unexpected journal line: ".concat(str));
                return;
            }
        }
        List listO = StringsKt.O(str.substring(iY2 + 1), new char[]{' '});
        entry2.e = true;
        entry2.g = null;
        if (listO.size() != 2) {
            yb.q(listO, "unexpected journal line: ");
            return;
        }
        try {
            int size = listO.size();
            for (int i2 = 0; i2 < size; i2++) {
                entry2.b[i2] = Long.parseLong((String) listO.get(i2));
            }
        } catch (NumberFormatException unused) {
            yb.q(listO, "unexpected journal line: ");
        }
    }
}

package androidx.datastore.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.yb;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Landroidx/datastore/core/FileStorageConnection;", "T", "Landroidx/datastore/core/StorageConnection;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FileStorageConnection<T> implements StorageConnection<T> {
    public final File a;
    public final InterProcessCoordinator b;
    public final Function0 c;
    public final java.util.concurrent.atomic.AtomicBoolean d;
    public final MutexImpl e;

    public FileStorageConnection(File file, InterProcessCoordinator interProcessCoordinator, Function0 function0) {
        interProcessCoordinator.getClass();
        this.a = file;
        this.b = interProcessCoordinator;
        this.c = function0;
        this.d = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.e = new MutexImpl();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x008e */
    /* JADX WARN: Code duplicated, block: B:30:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:56:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.datastore.core.StorageConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.jvm.functions.Function3 r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof androidx.datastore.core.FileStorageConnection$readScope$1
            if (r0 == 0) goto L13
            r0 = r9
            androidx.datastore.core.FileStorageConnection$readScope$1 r0 = (androidx.datastore.core.FileStorageConnection$readScope$1) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            androidx.datastore.core.FileStorageConnection$readScope$1 r0 = new androidx.datastore.core.FileStorageConnection$readScope$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.l
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.n
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L34
            boolean r7 = r0.k
            androidx.datastore.core.FileReadScope r8 = r0.j
            androidx.datastore.core.FileStorageConnection r0 = r0.i
            kotlin.ResultKt.b(r9)     // Catch: java.lang.Throwable -> L2e
            goto L6b
        L2e:
            r9 = move-exception
            r6 = r9
            r9 = r7
            r7 = r0
            r0 = r6
            goto L85
        L34:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r7)
            return r4
        L3a:
            kotlin.ResultKt.b(r9)
            java.util.concurrent.atomic.AtomicBoolean r9 = r7.d
            boolean r9 = r9.get()
            if (r9 != 0) goto L97
            kotlinx.coroutines.sync.MutexImpl r9 = r7.e
            boolean r9 = r9.g()
            androidx.datastore.core.FileReadScope r2 = new androidx.datastore.core.FileReadScope     // Catch: java.lang.Throwable -> L8e
            java.io.File r5 = r7.a     // Catch: java.lang.Throwable -> L8e
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L8e
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r9)     // Catch: java.lang.Throwable -> L83
            r0.i = r7     // Catch: java.lang.Throwable -> L83
            r0.j = r2     // Catch: java.lang.Throwable -> L83
            r0.k = r9     // Catch: java.lang.Throwable -> L83
            r0.n = r3     // Catch: java.lang.Throwable -> L83
            androidx.datastore.core.StorageConnectionKt$readData$2 r8 = (androidx.datastore.core.StorageConnectionKt$readData$2) r8     // Catch: java.lang.Throwable -> L83
            java.lang.Object r8 = r8.g(r2, r5, r0)     // Catch: java.lang.Throwable -> L83
            if (r8 != r1) goto L67
            return r1
        L67:
            r0 = r7
            r7 = r9
            r9 = r8
            r8 = r2
        L6b:
            r8.close()     // Catch: java.lang.Throwable -> L70
            r8 = r4
            goto L71
        L70:
            r8 = move-exception
        L71:
            if (r8 != 0) goto L7b
            if (r7 == 0) goto L7a
            kotlinx.coroutines.sync.MutexImpl r7 = r0.e
            r7.d(r4)
        L7a:
            return r9
        L7b:
            throw r8     // Catch: java.lang.Throwable -> L7c
        L7c:
            r8 = move-exception
            r9 = r7
            r7 = r0
            goto L8f
        L80:
            r0 = r8
            r8 = r2
            goto L85
        L83:
            r8 = move-exception
            goto L80
        L85:
            r8.close()     // Catch: java.lang.Throwable -> L89
            goto L8d
        L89:
            r8 = move-exception
            kotlin.ExceptionsKt.a(r0, r8)     // Catch: java.lang.Throwable -> L8e
        L8d:
            throw r0     // Catch: java.lang.Throwable -> L8e
        L8e:
            r8 = move-exception
        L8f:
            if (r9 == 0) goto L96
            kotlinx.coroutines.sync.MutexImpl r7 = r7.e
            r7.d(r4)
        L96:
            throw r8
        L97:
            java.lang.String r7 = "StorageConnection has already been disposed."
            defpackage.j.m(r7)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.FileStorageConnection.a(kotlin.jvm.functions.Function3, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c9 A[Catch: all -> 0x0107, IOException -> 0x0109, TRY_ENTER, TryCatch #0 {IOException -> 0x0109, blocks: (B:42:0x00c9, B:44:0x00cf, B:48:0x00e6, B:49:0x0106, B:56:0x0113, B:63:0x0121, B:62:0x011e), top: B:75:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00cf A[Catch: all -> 0x0107, IOException -> 0x0109, TRY_LEAVE, TryCatch #0 {IOException -> 0x0109, blocks: (B:42:0x00c9, B:44:0x00cf, B:48:0x00e6, B:49:0x0106, B:56:0x0113, B:63:0x0121, B:62:0x011e), top: B:75:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0113 A[Catch: all -> 0x0107, IOException -> 0x0109, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x0109, blocks: (B:42:0x00c9, B:44:0x00cf, B:48:0x00e6, B:49:0x0106, B:56:0x0113, B:63:0x0121, B:62:0x011e), top: B:75:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.File, java.lang.Object] */
    @Override // androidx.datastore.core.StorageConnection
    public final Object b(Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        FileStorageConnection$writeScope$1 fileStorageConnection$writeScope$1;
        ?? file;
        Mutex mutex;
        FileWriteScope fileWriteScope;
        Throwable th;
        FileWriteScope fileWriteScope2;
        FileStorageConnection<T> fileStorageConnection;
        Mutex mutex2;
        ?? r10;
        if (continuationImpl instanceof FileStorageConnection$writeScope$1) {
            fileStorageConnection$writeScope$1 = (FileStorageConnection$writeScope$1) continuationImpl;
            int i = fileStorageConnection$writeScope$1.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                fileStorageConnection$writeScope$1.o = i - Integer.MIN_VALUE;
            } else {
                fileStorageConnection$writeScope$1 = new FileStorageConnection$writeScope$1(this, continuationImpl);
            }
        } else {
            fileStorageConnection$writeScope$1 = new FileStorageConnection$writeScope$1(this, continuationImpl);
        }
        ?? r11 = fileStorageConnection$writeScope$1.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = fileStorageConnection$writeScope$1.o;
        try {
            try {
                try {
                    try {
                        try {
                            if (i2 == 0) {
                                ResultKt.b(r11);
                                if (this.d.get()) {
                                    j.m("StorageConnection has already been disposed.");
                                    return null;
                                }
                                File file2 = this.a;
                                File parentFile = file2.getCanonicalFile().getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                    if (!parentFile.isDirectory()) {
                                        yb.q(file2, "Unable to create parent directories of ");
                                        return null;
                                    }
                                }
                                fileStorageConnection$writeScope$1.i = this;
                                fileStorageConnection$writeScope$1.j = function2;
                                mutex = this.e;
                                fileStorageConnection$writeScope$1.k = mutex;
                                fileStorageConnection$writeScope$1.o = 1;
                                if (mutex.a(fileStorageConnection$writeScope$1) != coroutineSingletons) {
                                }
                                return coroutineSingletons;
                            }
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    j.m("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                fileWriteScope2 = fileStorageConnection$writeScope$1.l;
                                File file3 = (File) fileStorageConnection$writeScope$1.k;
                                mutex2 = (Mutex) fileStorageConnection$writeScope$1.j;
                                fileStorageConnection = fileStorageConnection$writeScope$1.i;
                                try {
                                    ResultKt.b(r11);
                                    r10 = file3;
                                    try {
                                        fileWriteScope2.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (r10.exists()) {
                                        try {
                                            Files.move(r10.toPath(), fileStorageConnection.a.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                        } catch (IOException unused) {
                                            throw new IOException("Unable to rename " + r10 + " to " + fileStorageConnection.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                        }
                                    }
                                    mutex2.d(null);
                                    return Unit.a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        fileWriteScope2.close();
                                    } catch (Throwable th4) {
                                        ExceptionsKt.a(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            Mutex mutex3 = (Mutex) fileStorageConnection$writeScope$1.k;
                            function2 = (Function2) fileStorageConnection$writeScope$1.j;
                            FileStorageConnection<T> fileStorageConnection2 = fileStorageConnection$writeScope$1.i;
                            ResultKt.b(r11);
                            mutex = mutex3;
                            this = fileStorageConnection2;
                            fileStorageConnection$writeScope$1.i = this;
                            fileStorageConnection$writeScope$1.j = mutex;
                            fileStorageConnection$writeScope$1.k = file;
                            fileStorageConnection$writeScope$1.l = fileWriteScope;
                            fileStorageConnection$writeScope$1.o = 2;
                            if (function2.invoke(fileWriteScope, fileStorageConnection$writeScope$1) != coroutineSingletons) {
                                fileStorageConnection = this;
                                mutex2 = mutex;
                                r10 = file;
                                fileWriteScope2 = fileWriteScope;
                                fileWriteScope2.close();
                                th = null;
                                if (th == null) {
                                    throw th;
                                }
                                if (r10.exists()) {
                                    Files.move(r10.toPath(), fileStorageConnection.a.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                }
                                mutex2.d(null);
                                return Unit.a;
                            }
                            return coroutineSingletons;
                        } catch (Throwable th5) {
                            th = th5;
                            fileWriteScope2 = fileWriteScope;
                            fileWriteScope2.close();
                            throw th;
                        }
                        fileWriteScope = new FileWriteScope(file);
                    } catch (IOException e) {
                        e = e;
                        if (file.exists()) {
                            file.delete();
                        }
                        throw e;
                    }
                    file = new File(this.a.getAbsolutePath() + ".tmp");
                } catch (IOException e2) {
                    e = e2;
                    file = function2;
                }
            } catch (Throwable th6) {
                th = th6;
                r11.d(null);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            r11 = coroutineSingletons;
            r11.d(null);
            throw th;
        }
    }

    @Override // androidx.datastore.core.Closeable
    public final void close() {
        this.d.set(true);
        ((FileStorage$createConnection$2) this.c).invoke();
    }

    @Override // androidx.datastore.core.StorageConnection
    /* JADX INFO: renamed from: d, reason: from getter */
    public final InterProcessCoordinator getB() {
        return this.b;
    }
}

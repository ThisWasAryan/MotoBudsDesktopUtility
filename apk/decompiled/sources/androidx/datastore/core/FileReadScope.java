package androidx.datastore.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.PreferencesFileSerializer;
import defpackage.j;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Landroidx/datastore/core/FileReadScope;", "T", "Landroidx/datastore/core/ReadScope;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class FileReadScope<T> implements ReadScope<T> {
    public final File a;
    public final java.util.concurrent.atomic.AtomicBoolean b = new java.util.concurrent.atomic.AtomicBoolean(false);

    public FileReadScope(File file) {
        this.a = file;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [androidx.datastore.core.FileReadScope] */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.datastore.core.FileReadScope, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [androidx.datastore.core.FileReadScope] */
    public static Object f(FileReadScope fileReadScope, ContinuationImpl continuationImpl) throws IOException {
        FileReadScope$readData$1 fileReadScope$readData$1;
        Throwable th;
        java.io.Closeable closeable;
        FileInputStream fileInputStream;
        Throwable th2;
        if (continuationImpl instanceof FileReadScope$readData$1) {
            fileReadScope$readData$1 = (FileReadScope$readData$1) continuationImpl;
            int i = fileReadScope$readData$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                fileReadScope$readData$1.m = i - Integer.MIN_VALUE;
            } else {
                fileReadScope$readData$1 = new FileReadScope$readData$1(fileReadScope, continuationImpl);
            }
        } else {
            fileReadScope$readData$1 = new FileReadScope$readData$1(fileReadScope, continuationImpl);
        }
        Object obj = fileReadScope$readData$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ?? r2 = fileReadScope$readData$1.m;
        PreferencesFileSerializer preferencesFileSerializer = PreferencesFileSerializer.a;
        boolean z = true;
        try {
            if (r2 != 0) {
                if (r2 == 1) {
                    fileInputStream = fileReadScope$readData$1.j;
                    r2 = (FileReadScope) fileReadScope$readData$1.i;
                    try {
                        ResultKt.b(obj);
                        kotlin.io.CloseableKt.a(fileInputStream, null);
                        return obj;
                    } catch (Throwable th3) {
                        th2 = th3;
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            kotlin.io.CloseableKt.a(fileInputStream, th2);
                            throw th4;
                        }
                    }
                }
                if (r2 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                closeable = (java.io.Closeable) fileReadScope$readData$1.i;
                try {
                    ResultKt.b(obj);
                    kotlin.io.CloseableKt.a(closeable, null);
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } catch (Throwable th6) {
                        kotlin.io.CloseableKt.a(closeable, th);
                        throw th6;
                    }
                }
            }
            ResultKt.b(obj);
            if (fileReadScope.b.get()) {
                j.m("This scope has already been closed.");
                return null;
            }
            try {
                FileInputStream fileInputStream2 = new FileInputStream(fileReadScope.a);
                try {
                    fileReadScope$readData$1.i = fileReadScope;
                    fileReadScope$readData$1.j = fileInputStream2;
                    fileReadScope$readData$1.m = 1;
                    MutablePreferences mutablePreferencesA = preferencesFileSerializer.a(fileInputStream2);
                    if (mutablePreferencesA != coroutineSingletons) {
                        fileInputStream = fileInputStream2;
                        obj = mutablePreferencesA;
                        kotlin.io.CloseableKt.a(fileInputStream, null);
                        return obj;
                    }
                } catch (Throwable th7) {
                    r2 = fileReadScope;
                    fileInputStream = fileInputStream2;
                    th2 = th7;
                    throw th2;
                }
            } catch (FileNotFoundException unused) {
                if (!fileReadScope.a.exists()) {
                    return new MutablePreferences(z);
                }
                FileInputStream fileInputStream3 = new FileInputStream(fileReadScope.a);
                try {
                    fileReadScope$readData$1.i = fileInputStream3;
                    fileReadScope$readData$1.j = null;
                    fileReadScope$readData$1.m = 2;
                    MutablePreferences mutablePreferencesA2 = preferencesFileSerializer.a(fileInputStream3);
                    if (mutablePreferencesA2 != coroutineSingletons) {
                        obj = mutablePreferencesA2;
                        closeable = fileInputStream3;
                        kotlin.io.CloseableKt.a(closeable, null);
                        return obj;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    closeable = fileInputStream3;
                    throw th;
                }
            }
            return coroutineSingletons;
        } catch (FileNotFoundException unused2) {
            fileReadScope = r2;
        }
    }

    @Override // androidx.datastore.core.Closeable
    public final void close() {
        this.b.set(true);
    }

    @Override // androidx.datastore.core.ReadScope
    public final Object e(Continuation continuation) {
        return f(this, (ContinuationImpl) continuation);
    }
}

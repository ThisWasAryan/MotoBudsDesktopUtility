package androidx.datastore.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.core.PreferencesFileSerializer;
import defpackage.j;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Landroidx/datastore/core/FileWriteScope;", "T", "Landroidx/datastore/core/FileReadScope;", "Landroidx/datastore/core/WriteScope;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class FileWriteScope<T> extends FileReadScope<T> implements WriteScope<T> {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.datastore.core.WriteScope
    public final Object c(Object obj, ContinuationImpl continuationImpl) throws IOException {
        FileWriteScope$writeData$1 fileWriteScope$writeData$1;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (continuationImpl instanceof FileWriteScope$writeData$1) {
            fileWriteScope$writeData$1 = (FileWriteScope$writeData$1) continuationImpl;
            int i = fileWriteScope$writeData$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                fileWriteScope$writeData$1.m = i - Integer.MIN_VALUE;
            } else {
                fileWriteScope$writeData$1 = new FileWriteScope$writeData$1(this, continuationImpl);
            }
        } else {
            fileWriteScope$writeData$1 = new FileWriteScope$writeData$1(this, continuationImpl);
        }
        Object obj2 = fileWriteScope$writeData$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = fileWriteScope$writeData$1.m;
        Unit unit = Unit.a;
        if (i2 == 0) {
            ResultKt.b(obj2);
            if (this.b.get()) {
                j.m("This scope has already been closed.");
                return null;
            }
            FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
            try {
                PreferencesFileSerializer preferencesFileSerializer = PreferencesFileSerializer.a;
                UncloseableOutputStream uncloseableOutputStream = new UncloseableOutputStream(fileOutputStream3);
                fileWriteScope$writeData$1.i = fileOutputStream3;
                fileWriteScope$writeData$1.j = fileOutputStream3;
                fileWriteScope$writeData$1.m = 1;
                preferencesFileSerializer.b(obj, uncloseableOutputStream);
                if (unit == coroutineSingletons) {
                    return coroutineSingletons;
                }
                fileOutputStream2 = fileOutputStream3;
                fileOutputStream = fileOutputStream2;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream3;
                throw th;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fileOutputStream2 = fileWriteScope$writeData$1.j;
            fileOutputStream = fileWriteScope$writeData$1.i;
            try {
                ResultKt.b(obj2);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    kotlin.io.CloseableKt.a(fileOutputStream, th);
                    throw th3;
                }
            }
        }
        fileOutputStream2.getFD().sync();
        kotlin.io.CloseableKt.a(fileOutputStream, null);
        return unit;
    }
}

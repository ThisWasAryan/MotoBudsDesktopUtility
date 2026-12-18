package androidx.loader.content;

import android.database.Cursor;
import androidx.core.os.CancellationSignal;
import androidx.core.os.OperationCanceledException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class CursorLoader extends AsyncTaskLoader<Cursor> {
    public Cursor d;
    public CancellationSignal e;

    @Override // androidx.loader.content.Loader
    public final void a(Object obj) {
        Cursor cursor = (Cursor) obj;
        Cursor cursor2 = this.d;
        this.d = cursor;
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    public final void b() {
        synchronized (this) {
            CancellationSignal cancellationSignal = this.e;
            if (cancellationSignal != null) {
                synchronized (cancellationSignal) {
                    try {
                        if (!cancellationSignal.a) {
                            cancellationSignal.a = true;
                            synchronized (cancellationSignal) {
                                cancellationSignal.notifyAll();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    public final Object e() {
        synchronized (this) {
            try {
                if (this.c != null) {
                    throw new OperationCanceledException("The operation has been canceled.");
                }
                this.e = new CancellationSignal();
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            throw null;
        } catch (Throwable th2) {
            synchronized (this) {
                this.e = null;
                throw th2;
            }
        }
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    public final void f(Object obj) {
        Cursor cursor = (Cursor) obj;
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }
}

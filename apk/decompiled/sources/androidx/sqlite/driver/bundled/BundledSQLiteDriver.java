package androidx.sqlite.driver.bundled;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteDriver;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/sqlite/driver/bundled/BundledSQLiteDriver;", "Landroidx/sqlite/SQLiteDriver;", "NativeLibraryObject", "sqlite-bundled"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BundledSQLiteDriver implements SQLiteDriver {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/sqlite/driver/bundled/BundledSQLiteDriver$NativeLibraryObject;", "", "sqlite-bundled"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class NativeLibraryObject {
        public static final /* synthetic */ int a = 0;

        static {
            synchronized (NativeLibraryLoader.a) {
                String property = System.getProperty("androidx.sqlite.driver.bundled.path");
                String property2 = System.getProperty("androidx.sqlite.driver.bundled.name");
                if (property == null || property2 == null) {
                    System.loadLibrary("sqliteJni");
                    return;
                }
                File file = new File(property, property2);
                if (file.exists()) {
                    System.load(file.getAbsolutePath());
                    return;
                }
                throw new IllegalStateException(("Cannot find a suitable SQLite binary at the configured path(androidx.sqlite.driver.bundled.path = " + property + "). File " + file + " does not exist.").toString());
            }
        }
    }

    @Override // androidx.sqlite.SQLiteDriver
    public final SQLiteConnection a(String str) {
        str.getClass();
        int i = NativeLibraryObject.a;
        BundledSQLiteConnection bundledSQLiteConnection = new BundledSQLiteConnection(BundledSQLiteDriverKt.nativeOpen(str, 6));
        try {
            throw null;
        } catch (Throwable th) {
            bundledSQLiteConnection.close();
            throw th;
        }
    }

    @Override // androidx.sqlite.SQLiteDriver
    public final boolean b() {
        return false;
    }
}

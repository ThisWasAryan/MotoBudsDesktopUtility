package androidx.sqlite.db;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.Closeable;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/sqlite/db/SupportSQLiteDatabase;", "Ljava/io/Closeable;", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public interface SupportSQLiteDatabase extends Closeable {
    void A();

    void A0();

    long B0();

    void C0();

    List D();

    int D1();

    void J(int i);

    void K();

    void L(String str);

    int M1(ContentValues contentValues, Object[] objArr);

    boolean O0();

    boolean Q();

    SupportSQLiteStatement U(String str);

    boolean V0();

    void W0();

    default void d0() {
        A();
    }

    boolean f0();

    Cursor g1(SupportSQLiteQuery supportSQLiteQuery);

    boolean isOpen();

    boolean r1();

    long s0();

    String w();

    boolean x();

    boolean y0();

    void z0(Object[] objArr);

    void z1(long j);
}

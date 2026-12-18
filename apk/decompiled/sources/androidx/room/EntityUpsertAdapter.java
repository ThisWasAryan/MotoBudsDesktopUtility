package androidx.room;

import android.database.SQLException;
import androidx.annotation.RestrictTo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.SQLiteConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/room/EntityUpsertAdapter;", "T", "", "Companion", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@RestrictTo
@SourceDebugExtension
public final class EntityUpsertAdapter<T> {
    public final EntityInsertAdapter a;
    public final EntityDeleteOrUpdateAdapter b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Landroidx/room/EntityUpsertAdapter$Companion;", "", "", "SQLITE_CONSTRAINT_PRIMARYKEY", "Ljava/lang/String;", "SQLITE_CONSTRAINT_UNIQUE", "ErrorMsg", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public EntityUpsertAdapter(EntityInsertAdapter entityInsertAdapter, EntityDeleteOrUpdateAdapter entityDeleteOrUpdateAdapter) {
        this.a = entityInsertAdapter;
        this.b = entityDeleteOrUpdateAdapter;
    }

    public static void a(SQLException sQLException) {
        String message = sQLException.getMessage();
        if (message == null) {
            throw sQLException;
        }
        if (!StringsKt.m(message, "unique", true) && !StringsKt.m(message, "2067", false) && !StringsKt.m(message, "1555", false)) {
            throw sQLException;
        }
    }

    public final void b(SQLiteConnection sQLiteConnection, Object obj) {
        sQLiteConnection.getClass();
        try {
            this.a.c(sQLiteConnection, obj);
        } catch (SQLException e) {
            a(e);
            this.b.c(sQLiteConnection, obj);
        }
    }
}

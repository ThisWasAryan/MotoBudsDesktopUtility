package androidx.room;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
final /* synthetic */ class RoomDatabase$closeBarrier$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        RoomDatabase roomDatabase = (RoomDatabase) this.g;
        ContextScope contextScope = roomDatabase.a;
        if (contextScope == null) {
            Intrinsics.f("coroutineScope");
            throw null;
        }
        CoroutineScopeKt.b(contextScope, null);
        roomDatabase.k();
        RoomConnectionManager roomConnectionManager = roomDatabase.e;
        if (roomConnectionManager == null) {
            Intrinsics.f("connectionManager");
            throw null;
        }
        roomConnectionManager.f.close();
        SupportSQLiteOpenHelper supportSQLiteOpenHelper = roomConnectionManager.g;
        if (supportSQLiteOpenHelper != null) {
            supportSQLiteOpenHelper.close();
        }
        return Unit.a;
    }
}

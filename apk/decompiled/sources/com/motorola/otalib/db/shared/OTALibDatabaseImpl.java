package com.motorola.otalib.db.shared;

import androidx.compose.foundation.layout.WindowInsetsSides;
import app.cash.sqldelight.TransacterImpl;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlSchema;
import app.cash.sqldelight.driver.android.AndroidSqliteDriver;
import com.motorola.otalib.db.OTALibDatabase;
import com.motorola.otalib.db.OTALibQueries;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/otalib/db/shared/OTALibDatabaseImpl;", "Lapp/cash/sqldelight/TransacterImpl;", "Lcom/motorola/otalib/db/OTALibDatabase;", "Schema", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class OTALibDatabaseImpl extends TransacterImpl implements OTALibDatabase {
    public final OTALibQueries b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"Lcom/motorola/otalib/db/shared/OTALibDatabaseImpl$Schema;", "Lapp/cash/sqldelight/db/SqlSchema;", "Lapp/cash/sqldelight/db/QueryResult$Value;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Schema implements SqlSchema<QueryResult.Value<Unit>> {
        public static final Schema a = new Schema();
    }

    public OTALibDatabaseImpl(AndroidSqliteDriver androidSqliteDriver) {
        super(androidSqliteDriver);
        this.b = new OTALibQueries(androidSqliteDriver);
    }

    @Override // com.motorola.otalib.db.OTALibDatabase
    /* JADX INFO: renamed from: a, reason: from getter */
    public final OTALibQueries getB() {
        return this.b;
    }
}

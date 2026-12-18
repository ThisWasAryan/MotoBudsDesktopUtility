package defpackage;

import app.cash.sqldelight.db.SqlPreparedStatement;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s6 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ long g;

    public /* synthetic */ s6(long j, int i) {
        this.f = i;
        this.g = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        long j = this.g;
        switch (i) {
            case 0:
                return Long.valueOf(j);
            default:
                SqlPreparedStatement sqlPreparedStatement = (SqlPreparedStatement) obj;
                sqlPreparedStatement.getClass();
                sqlPreparedStatement.a(0, Long.valueOf(j));
                return Unit.a;
        }
    }
}

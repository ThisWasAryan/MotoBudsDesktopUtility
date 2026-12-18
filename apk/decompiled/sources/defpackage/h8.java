package defpackage;

import androidx.room.util.SQLiteConnectionUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.motorola.metrics.dao.InstantMetricDao_Impl;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h8 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ InstantMetricDao_Impl g;
    public final /* synthetic */ List h;

    public /* synthetic */ h8(InstantMetricDao_Impl instantMetricDao_Impl, List list, int i) {
        this.f = i;
        this.g = instantMetricDao_Impl;
        this.h = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        List list = this.h;
        InstantMetricDao_Impl instantMetricDao_Impl = this.g;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        switch (i) {
            case 0:
                sQLiteConnection.getClass();
                InstantMetricDao_Impl.AnonymousClass1 anonymousClass1 = instantMetricDao_Impl.b;
                if (list == null) {
                    return EmptyList.f;
                }
                ListBuilder listBuilderR = CollectionsKt.r();
                SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("INSERT OR ABORT INTO `instant_metrics` (`tag`,`event`,`id`,`timestamp`,`metricTimestamp`,`metricTimezone`,`metricsVersion`) VALUES (?,?,nullif(?, 0),?,?,?,?)");
                try {
                    for (Object obj2 : list) {
                        if (obj2 != null) {
                            anonymousClass1.a(sQLiteStatementS1, obj2);
                            sQLiteStatementS1.J1();
                            sQLiteStatementS1.reset();
                            listBuilderR.add(Long.valueOf(SQLiteConnectionUtil.a(sQLiteConnection)));
                        } else {
                            listBuilderR.add(-1L);
                        }
                        break;
                    }
                    AutoCloseableKt.a(sQLiteStatementS1, null);
                    return CollectionsKt.n(listBuilderR);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AutoCloseableKt.a(sQLiteStatementS1, th);
                        throw th2;
                    }
                }
            default:
                sQLiteConnection.getClass();
                instantMetricDao_Impl.d.d(sQLiteConnection, list);
                return Unit.a;
        }
    }
}

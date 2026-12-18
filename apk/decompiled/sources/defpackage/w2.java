package defpackage;

import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w2 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ String h;

    public /* synthetic */ w2(String str, int i, int i2) {
        this.f = i2;
        this.g = i;
        this.h = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) throws Exception {
        int i = this.f;
        Unit unit = Unit.a;
        String str = this.h;
        int i2 = this.g;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        switch (i) {
            case 0:
                sQLiteConnection.getClass();
                SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("UPDATE buds_table SET live_translation = ? WHERE br_edr_address = ?");
                try {
                    sQLiteStatementS1.p(i2, 1);
                    sQLiteStatementS1.q0(2, str);
                    sQLiteStatementS1.J1();
                    return unit;
                } finally {
                    sQLiteStatementS1.close();
                }
            default:
                sQLiteConnection.getClass();
                SQLiteStatement sQLiteStatementS2 = sQLiteConnection.S1("UPDATE buds_table SET sound_recognition = ? WHERE br_edr_address = ?");
                try {
                    sQLiteStatementS2.p(i2, 1);
                    sQLiteStatementS2.q0(2, str);
                    sQLiteStatementS2.J1();
                    return unit;
                } finally {
                    sQLiteStatementS2.close();
                }
        }
    }
}

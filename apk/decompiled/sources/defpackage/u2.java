package defpackage;

import androidx.sqlite.SQLiteConnection;
import com.motorola.buds.core.database.dao.BudsDAO_Impl;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u2 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ BudsDAO_Impl g;
    public final /* synthetic */ ScanBudsEntity h;

    public /* synthetic */ u2(BudsDAO_Impl budsDAO_Impl, ScanBudsEntity scanBudsEntity, int i) {
        this.f = i;
        this.g = budsDAO_Impl;
        this.h = scanBudsEntity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Unit unit = Unit.a;
        ScanBudsEntity scanBudsEntity = this.h;
        BudsDAO_Impl budsDAO_Impl = this.g;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        switch (i) {
            case 0:
                sQLiteConnection.getClass();
                budsDAO_Impl.b.c(sQLiteConnection, scanBudsEntity);
                break;
            default:
                sQLiteConnection.getClass();
                budsDAO_Impl.d.b(sQLiteConnection, scanBudsEntity);
                break;
        }
        return unit;
    }
}

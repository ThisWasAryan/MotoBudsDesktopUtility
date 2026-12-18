package defpackage;

import android.content.Context;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.layouts.MotoBudsImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j1 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
    public /* synthetic */ j1(String str, int i, String str2) {
        this.f = i;
        switch (i) {
        }
        AssetManagerUtil.IMAGE image = AssetManagerUtil.IMAGE.BUDS_COMBINED;
        this.g = str;
        this.h = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) throws Exception {
        int i = this.f;
        Unit unit = Unit.a;
        String str = this.h;
        String str2 = this.g;
        switch (i) {
            case 0:
                MotoBudsImageView motoBudsImageView = (MotoBudsImageView) obj;
                motoBudsImageView.getClass();
                if (str2 == null) {
                    str2 = "";
                }
                motoBudsImageView.d(str2, str != null ? str : "");
                return unit;
            case 1:
                MotoBudsImageView motoBudsImageView2 = (MotoBudsImageView) obj;
                motoBudsImageView2.getClass();
                if (str2 == null) {
                    str2 = "";
                }
                motoBudsImageView2.d(str2, str != null ? str : "");
                return unit;
            case 2:
                SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
                sQLiteConnection.getClass();
                SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("UPDATE buds_table SET equaliser_config = ? WHERE br_edr_address = ?");
                try {
                    sQLiteStatementS1.q0(1, str2);
                    sQLiteStatementS1.q0(2, str);
                    sQLiteStatementS1.J1();
                    return unit;
                } finally {
                    sQLiteStatementS1.close();
                }
            case 3:
                SQLiteConnection sQLiteConnection2 = (SQLiteConnection) obj;
                sQLiteConnection2.getClass();
                SQLiteStatement sQLiteStatementS2 = sQLiteConnection2.S1("UPDATE buds_table SET equaliser_custom = ? WHERE br_edr_address = ?");
                try {
                    sQLiteStatementS2.q0(1, str2);
                    sQLiteStatementS2.q0(2, str);
                    sQLiteStatementS2.J1();
                    return unit;
                } finally {
                    sQLiteStatementS2.close();
                }
            case 4:
                AssetManagerUtil.IMAGE image = AssetManagerUtil.IMAGE.CASE_OPEN_TOP;
                Context context = (Context) obj;
                context.getClass();
                MotoBudsImageView motoBudsImageView3 = new MotoBudsImageView(context);
                motoBudsImageView3.d(str2, str);
                motoBudsImageView3.setImageSrc(image);
                return motoBudsImageView3;
            default:
                AssetManagerUtil.IMAGE image2 = AssetManagerUtil.IMAGE.CASE_OPEN_TOP;
                MotoBudsImageView motoBudsImageView4 = (MotoBudsImageView) obj;
                motoBudsImageView4.getClass();
                motoBudsImageView4.d(str2, str);
                motoBudsImageView4.setImageSrc(image2);
                return unit;
        }
    }

    public /* synthetic */ j1(String str, int i, String str2, boolean z) {
        this.f = i;
        this.g = str;
        this.h = str2;
    }
}

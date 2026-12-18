package app.cash.sqldelight.driver.android;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "Lapp/cash/sqldelight/driver/android/AndroidStatement;", "invoke", "(Lapp/cash/sqldelight/driver/android/AndroidStatement;)Ljava/lang/Long;"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final class AndroidSqliteDriver$execute$2 extends Lambda implements Function1<AndroidStatement, Long> {
    public static final AndroidSqliteDriver$execute$2 g = new AndroidSqliteDriver$execute$2(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        AndroidStatement androidStatement = (AndroidStatement) obj;
        androidStatement.getClass();
        return Long.valueOf(androidStatement.l());
    }
}

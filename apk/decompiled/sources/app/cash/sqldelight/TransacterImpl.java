package app.cash.sqldelight;

import androidx.compose.foundation.layout.WindowInsetsSides;
import app.cash.sqldelight.driver.android.AndroidSqliteDriver;
import app.cash.sqldelight.driver.android.AndroidSqliteDriver.Transaction;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lapp/cash/sqldelight/TransacterImpl;", "Lapp/cash/sqldelight/BaseTransacterImpl;", "Lapp/cash/sqldelight/Transacter;", "runtime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class TransacterImpl extends BaseTransacterImpl implements Transacter {
    public final void d(Function1 function1) throws Throwable {
        Object objI;
        AndroidSqliteDriver androidSqliteDriver = this.a;
        ThreadLocal threadLocal = androidSqliteDriver.g;
        Transacter.Transaction transaction = (Transacter.Transaction) threadLocal.get();
        AndroidSqliteDriver.Transaction transaction2 = androidSqliteDriver.new Transaction(transaction);
        threadLocal.set(transaction2);
        if (transaction == null) {
            androidSqliteDriver.e().C0();
        }
        AndroidSqliteDriver.Transaction transaction3 = transaction2;
        Transacter.Transaction h = transaction3.getH();
        Throwable th = null;
        try {
            objI = function1.i(new TransactionWrapper());
            try {
                transaction3.f = true;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            objI = null;
        }
        transaction3.b();
        c(transaction3, h, th, objI);
    }
}

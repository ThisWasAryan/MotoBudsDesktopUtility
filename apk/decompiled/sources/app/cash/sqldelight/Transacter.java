package app.cash.sqldelight;

import androidx.compose.foundation.layout.WindowInsetsSides;
import app.cash.sqldelight.db.QueryResult;
import defpackage.j;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lapp/cash/sqldelight/Transacter;", "Lapp/cash/sqldelight/TransacterBase;", "Transaction", "runtime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public interface Transacter extends TransacterBase {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lapp/cash/sqldelight/Transacter$Transaction;", "Lapp/cash/sqldelight/TransactionCallbacks;", "runtime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static abstract class Transaction implements TransactionCallbacks {
        public boolean f;
        public final long a = Thread.currentThread().getId();
        public final ArrayList b = new ArrayList();
        public final ArrayList c = new ArrayList();
        public final LinkedHashSet d = new LinkedHashSet();
        public final LinkedHashSet e = new LinkedHashSet();
        public boolean g = true;

        public abstract QueryResult.Value a(boolean z);

        public final QueryResult b() {
            if (this.a == Thread.currentThread().getId()) {
                return a(this.f && this.g);
            }
            j.m("Transaction objects (`TransactionWithReturn` and `TransactionWithoutReturn`) must be used\nonly within the transaction lambda scope.");
            return null;
        }

        /* JADX INFO: renamed from: c */
        public abstract Transaction getH();
    }
}

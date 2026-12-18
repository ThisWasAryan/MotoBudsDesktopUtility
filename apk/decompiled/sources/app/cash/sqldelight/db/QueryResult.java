package app.cash.sqldelight.db;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0003\u0003\u0004\u0005\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lapp/cash/sqldelight/db/QueryResult;", "T", "", "AsyncValue", "Companion", "Value", "Lapp/cash/sqldelight/db/QueryResult$AsyncValue;", "Lapp/cash/sqldelight/db/QueryResult$Value;", "runtime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public interface QueryResult<T> {
    public static final Companion a = Companion.a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087@\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002\u0088\u0001\u0003\u0092\u0001\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¨\u0006\u0007"}, d2 = {"Lapp/cash/sqldelight/db/QueryResult$AsyncValue;", "T", "Lapp/cash/sqldelight/db/QueryResult;", "getter", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "runtime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    @JvmInline
    public static final class AsyncValue<T> implements QueryResult<T> {
        public final boolean equals(Object obj) {
            return (obj instanceof AsyncValue) && Intrinsics.a(null, null);
        }

        @Override // app.cash.sqldelight.db.QueryResult
        /* JADX INFO: renamed from: getValue */
        public final Object getB() {
            throw new IllegalStateException("The driver used with SQLDelight is asynchronous, so SQLDelight should be configured for\nasynchronous usage:\n\nsqldelight {\n  databases {\n    MyDatabase {\n      generateAsync = true\n    }\n  }\n}");
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            return "AsyncValue(getter=null)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lapp/cash/sqldelight/db/QueryResult$Companion;", "", "runtime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087@\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002\u0088\u0001\u0003\u0092\u0001\u00028\u0001¨\u0006\u0004"}, d2 = {"Lapp/cash/sqldelight/db/QueryResult$Value;", "T", "Lapp/cash/sqldelight/db/QueryResult;", "value", "runtime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    @JvmInline
    public static final class Value<T> implements QueryResult<T> {
        public final Object b;

        public final boolean equals(Object obj) {
            if (obj instanceof Value) {
                return Intrinsics.a(this.b, ((Value) obj).b);
            }
            return false;
        }

        @Override // app.cash.sqldelight.db.QueryResult
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final Object getB() {
            return this.b;
        }

        public final int hashCode() {
            Object obj = this.b;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public final String toString() {
            return "Value(value=" + this.b + ')';
        }
    }

    /* JADX INFO: renamed from: getValue */
    Object getB();
}

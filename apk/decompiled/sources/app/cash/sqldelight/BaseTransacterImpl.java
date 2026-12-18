package app.cash.sqldelight;

import androidx.compose.foundation.layout.WindowInsetsSides;
import app.cash.sqldelight.driver.android.AndroidSqliteDriver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lapp/cash/sqldelight/BaseTransacterImpl;", "", "runtime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class BaseTransacterImpl {
    public final AndroidSqliteDriver a;

    public BaseTransacterImpl(AndroidSqliteDriver androidSqliteDriver) {
        this.a = androidSqliteDriver;
    }

    public final void b(int i, Function1 function1) {
        AndroidSqliteDriver androidSqliteDriver = this.a;
        final Transacter.Transaction transaction = (Transacter.Transaction) androidSqliteDriver.g.get();
        if (transaction != null) {
            if (transaction.d.add(Integer.valueOf(i))) {
                function1.i(new Function1<String, Unit>() { // from class: app.cash.sqldelight.BaseTransacterImpl$notifyQueries$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        String str = (String) obj;
                        str.getClass();
                        transaction.e.add(str);
                        return Unit.a;
                    }
                });
            }
        } else {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            function1.i(new Function1<String, Unit>() { // from class: app.cash.sqldelight.BaseTransacterImpl$notifyQueries$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    String str = (String) obj;
                    str.getClass();
                    linkedHashSet.add(str);
                    return Unit.a;
                }
            });
            String[] strArr = (String[]) linkedHashSet.toArray(new String[0]);
            androidSqliteDriver.f((String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }

    public final Object c(Transacter.Transaction transaction, Transacter.Transaction transaction2, Throwable th, Object obj) throws Throwable {
        transaction.getClass();
        LinkedHashSet linkedHashSet = transaction.d;
        ArrayList arrayList = transaction.c;
        ArrayList arrayList2 = transaction.b;
        LinkedHashSet linkedHashSet2 = transaction.e;
        boolean z = transaction.f;
        boolean z2 = false;
        int i = 0;
        int i2 = 0;
        z2 = false;
        if (transaction2 != null) {
            if (z && transaction.g) {
                z2 = true;
            }
            transaction2.g = z2;
            transaction2.b.addAll(arrayList2);
            transaction2.c.addAll(arrayList);
            transaction2.d.addAll(linkedHashSet);
            transaction2.e.addAll(linkedHashSet2);
        } else if (z && transaction.g) {
            if (!linkedHashSet2.isEmpty()) {
                String[] strArr = (String[]) linkedHashSet2.toArray(new String[0]);
                this.a.f((String[]) Arrays.copyOf(strArr, strArr.length));
            }
            linkedHashSet2.clear();
            linkedHashSet.clear();
            int size = arrayList2.size();
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                ((Function0) obj2).invoke();
            }
            arrayList2.clear();
        } else {
            try {
                int size2 = arrayList.size();
                while (i2 < size2) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    ((Function0) obj3).invoke();
                }
                arrayList.clear();
            } catch (Throwable th2) {
                if (th == null) {
                    throw th2;
                }
                StringBuilder sb = new StringBuilder("Exception while rolling back from an exception.\nOriginal exception: ");
                sb.append(th);
                Throwable cause = th.getCause();
                sb.append("\nwith cause ");
                sb.append(cause);
                sb.append("\n\nRollback exception: ");
                sb.append(th2);
                throw new Throwable(sb.toString(), th2);
            }
        }
        if (transaction2 == null && (th instanceof RollbackException)) {
            return null;
        }
        if (th == null) {
            return obj;
        }
        throw th;
    }
}

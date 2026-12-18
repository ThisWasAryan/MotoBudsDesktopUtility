package okhttp3.internal.connection;

import android.util.CloseGuard;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Address;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.platform.Android10Platform;
import okhttp3.internal.platform.Platform;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lokhttp3/internal/connection/RealConnectionPool;", "", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RealConnectionPool {
    public final int a;
    public final long b;
    public final TaskQueue c;
    public final RealConnectionPool$cleanupTask$1 d;
    public final ConcurrentLinkedQueue e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/connection/RealConnectionPool$Companion;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [okhttp3.internal.connection.RealConnectionPool$cleanupTask$1] */
    public RealConnectionPool(TaskRunner taskRunner, int i) {
        taskRunner.getClass();
        TimeUnit.MINUTES.getClass();
        this.a = i;
        this.b = 300000000000L;
        this.c = taskRunner.d();
        final String strP = l.p(new StringBuilder(), _UtilJvmKt.b, " ConnectionPool connection closer");
        this.d = new Task(strP) { // from class: okhttp3.internal.connection.RealConnectionPool$cleanupTask$1
            @Override // okhttp3.internal.concurrent.Task
            public final long a() {
                RealConnectionPool realConnectionPool = this.e;
                long jNanoTime = System.nanoTime();
                long j = (jNanoTime - realConnectionPool.b) + 1;
                Iterator it = realConnectionPool.e.iterator();
                it.getClass();
                RealConnection realConnection = null;
                long j2 = Long.MAX_VALUE;
                int i2 = 0;
                RealConnection realConnection2 = null;
                RealConnection realConnection3 = null;
                int i3 = 0;
                while (it.hasNext()) {
                    RealConnection realConnection4 = (RealConnection) it.next();
                    realConnection4.getClass();
                    synchronized (realConnection4) {
                        if (realConnectionPool.a(realConnection4, jNanoTime) > 0) {
                            i3++;
                        } else {
                            long j3 = realConnection4.v;
                            if (j3 < j) {
                                realConnection2 = realConnection4;
                                j = j3;
                            }
                            i2++;
                            if (j3 < j2) {
                                realConnection3 = realConnection4;
                                j2 = j3;
                            }
                        }
                    }
                }
                if (realConnection2 != null) {
                    realConnection = realConnection2;
                } else if (i2 > realConnectionPool.a) {
                    j = j2;
                    realConnection = realConnection3;
                } else {
                    j = -1;
                }
                if (realConnection == null) {
                    if (realConnection3 != null) {
                        return (j2 + realConnectionPool.b) - jNanoTime;
                    }
                    if (i3 > 0) {
                        return realConnectionPool.b;
                    }
                    return -1L;
                }
                synchronized (realConnection) {
                    if (!realConnection.u.isEmpty()) {
                        return 0L;
                    }
                    if (realConnection.v != j) {
                        return 0L;
                    }
                    realConnection.o = true;
                    realConnectionPool.e.remove(realConnection);
                    _UtilJvmKt.c(realConnection.j);
                    if (realConnectionPool.e.isEmpty()) {
                        realConnectionPool.c.a();
                    }
                    return 0L;
                }
            }
        };
        this.e = new ConcurrentLinkedQueue();
    }

    public final int a(RealConnection realConnection, long j) {
        TimeZone timeZone = _UtilJvmKt.a;
        ArrayList arrayList = realConnection.u;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                Address address = realConnection.h.a;
                Android10Platform android10Platform = Platform.a;
                Android10Platform android10Platform2 = Platform.a;
                Object obj = ((RealCall.CallReference) reference).a;
                android10Platform2.getClass();
                obj.getClass();
                ((CloseGuard) obj).warnIfOpen();
                arrayList.remove(i);
                if (arrayList.isEmpty()) {
                    realConnection.v = j - this.b;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}

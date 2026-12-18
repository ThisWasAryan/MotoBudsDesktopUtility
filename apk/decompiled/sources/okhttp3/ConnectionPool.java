package okhttp3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.net.Socket;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RealConnectionPool;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/ConnectionPool;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class ConnectionPool {
    public final RealConnectionPool a;

    public ConnectionPool(int i) {
        TimeUnit.MINUTES.getClass();
        TaskRunner taskRunner = TaskRunner.q;
        taskRunner.getClass();
        this.a = new RealConnectionPool(taskRunner, i);
    }

    public final void a() {
        Socket socket;
        RealConnectionPool realConnectionPool = this.a;
        Iterator it = realConnectionPool.e.iterator();
        it.getClass();
        while (it.hasNext()) {
            RealConnection realConnection = (RealConnection) it.next();
            realConnection.getClass();
            synchronized (realConnection) {
                if (realConnection.u.isEmpty()) {
                    it.remove();
                    realConnection.o = true;
                    socket = realConnection.j;
                } else {
                    socket = null;
                }
            }
            if (socket != null) {
                _UtilJvmKt.c(socket);
            }
        }
        if (realConnectionPool.e.isEmpty()) {
            realConnectionPool.c.a();
        }
    }
}

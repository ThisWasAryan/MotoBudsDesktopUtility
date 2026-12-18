package coil3.network;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.annotation.InternalCoilApi;
import defpackage.j;
import java.io.EOFException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okio.RealBufferedSink;
import okio.RealBufferedSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/network/CacheNetworkResponse;", "", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@InternalCoilApi
@SourceDebugExtension
public final class CacheNetworkResponse {
    public static NetworkResponse a(RealBufferedSource realBufferedSource) throws EOFException {
        int i = Integer.parseInt(realBufferedSource.u0(Long.MAX_VALUE));
        long j = Long.parseLong(realBufferedSource.u0(Long.MAX_VALUE));
        long j2 = Long.parseLong(realBufferedSource.u0(Long.MAX_VALUE));
        NetworkHeaders.Builder builder = new NetworkHeaders.Builder();
        int i2 = Integer.parseInt(realBufferedSource.u0(Long.MAX_VALUE));
        for (int i3 = 0; i3 < i2; i3++) {
            String strU0 = realBufferedSource.u0(Long.MAX_VALUE);
            int iY = StringsKt.y(strU0, ':', 0, 6);
            if (iY == -1) {
                j.v("Unexpected header: ".concat(strU0));
                return null;
            }
            builder.a(StringsKt.f0(strU0.substring(0, iY)).toString(), strU0.substring(iY + 1));
        }
        return new NetworkResponse(i, j, j2, builder.b(), null, null);
    }

    public static void b(NetworkResponse networkResponse, RealBufferedSink realBufferedSink) {
        realBufferedSink.c(networkResponse.a);
        realBufferedSink.writeByte(10);
        realBufferedSink.c(networkResponse.b);
        realBufferedSink.writeByte(10);
        realBufferedSink.c(networkResponse.c);
        realBufferedSink.writeByte(10);
        Set<Map.Entry> setEntrySet = networkResponse.d.a.entrySet();
        Iterator it = setEntrySet.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) ((Map.Entry) it.next()).getValue()).size();
        }
        realBufferedSink.c(size);
        realBufferedSink.writeByte(10);
        for (Map.Entry entry : setEntrySet) {
            for (String str : (List) entry.getValue()) {
                realBufferedSink.M0((String) entry.getKey());
                realBufferedSink.M0(":");
                realBufferedSink.M0(str);
                realBufferedSink.writeByte(10);
            }
        }
    }
}

package com.motorola.otalib.platform;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.wa;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/otalib/platform/AndroidParallelRangeDownloader;", "", "Chunk", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidParallelRangeDownloader {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/platform/AndroidParallelRangeDownloader$Chunk;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class Chunk {
        public final int a;
        public final long b;
        public final long c;
        public int d = 0;

        public Chunk(long j, int i, long j2) {
            this.a = i;
            this.b = j;
            this.c = j2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Chunk)) {
                return false;
            }
            Chunk chunk = (Chunk) obj;
            return this.a == chunk.a && this.b == chunk.b && this.c == chunk.c && this.d == chunk.d;
        }

        public final int hashCode() {
            return Integer.hashCode(this.d) + l.b(l.b(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        }

        public final String toString() {
            int i = this.d;
            StringBuilder sb = new StringBuilder("Chunk(index=");
            sb.append(this.a);
            sb.append(", start=");
            sb.append(this.b);
            sb.append(", end=");
            sb.append(this.c);
            sb.append(", attempts=");
            return wa.g(sb, i, ")");
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007a  */
    public static boolean a(OkHttpClient okHttpClient, String str, Map map, CopyOnWriteArrayList copyOnWriteArrayList) {
        boolean z;
        okHttpClient.getClass();
        str.getClass();
        copyOnWriteArrayList.getClass();
        try {
            Request.Builder builder = new Request.Builder();
            builder.c(str);
            builder.a("Range", "bytes=0-0");
            builder.a("Connection", "Keep-Alive");
            for (Map.Entry entry : map.entrySet()) {
                builder.a((String) entry.getKey(), (String) entry.getValue());
            }
            RealCall realCall = new RealCall(okHttpClient, new Request(builder), false);
            copyOnWriteArrayList.add(realCall);
            try {
                Response responseF = realCall.f();
                try {
                    if (responseF.u) {
                        z = true;
                        if (responseF.i != 206) {
                            String strB = responseF.k.b("Accept-Ranges");
                            if (strB == null) {
                                strB = null;
                            }
                            if (strB == null || !StringsKt.m(strB, "bytes", true)) {
                                z = false;
                            }
                        }
                    } else {
                        z = false;
                    }
                    responseF.close();
                    copyOnWriteArrayList.remove(realCall);
                    return z;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.a(responseF, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                copyOnWriteArrayList.remove(realCall);
                throw th3;
            }
        } catch (Exception e) {
            OTALogger.g("Downloader", "Range probe failed: " + e.getMessage());
            return false;
        }
    }
}

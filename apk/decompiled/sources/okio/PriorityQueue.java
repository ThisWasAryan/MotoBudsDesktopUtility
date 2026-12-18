package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/PriorityQueue;", "", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PriorityQueue {
    public int a;
    public AsyncTimeout[] b;

    public final void a(int i, AsyncTimeout asyncTimeout) {
        while (true) {
            int i2 = i >> 1;
            if (i2 == 0) {
                break;
            }
            AsyncTimeout asyncTimeout2 = this.b[i2];
            asyncTimeout2.getClass();
            if (Intrinsics.c(0L, asyncTimeout.g - asyncTimeout2.g) <= 0) {
                break;
            }
            asyncTimeout2.f = i;
            this.b[i] = asyncTimeout2;
            i = i2;
        }
        this.b[i] = asyncTimeout;
        asyncTimeout.f = i;
    }

    public final void b(AsyncTimeout asyncTimeout) {
        AsyncTimeout asyncTimeout2;
        int i = asyncTimeout.f;
        if (i == -1) {
            j.x("Failed requirement.");
            return;
        }
        int i2 = this.a;
        AsyncTimeout asyncTimeout3 = this.b[i2];
        asyncTimeout3.getClass();
        asyncTimeout.f = -1;
        this.b[i2] = null;
        this.a = i2 - 1;
        if (asyncTimeout == asyncTimeout3) {
            return;
        }
        int iC = Intrinsics.c(0L, asyncTimeout3.g - asyncTimeout.g);
        if (iC == 0) {
            this.b[i] = asyncTimeout3;
            asyncTimeout3.f = i;
            return;
        }
        if (iC >= 0) {
            a(i, asyncTimeout3);
            return;
        }
        while (true) {
            int i3 = i << 1;
            int i4 = i3 + 1;
            int i5 = this.a;
            if (i4 > i5) {
                if (i3 > i5) {
                    break;
                }
                asyncTimeout2 = this.b[i3];
                asyncTimeout2.getClass();
            } else {
                asyncTimeout2 = this.b[i3];
                asyncTimeout2.getClass();
                AsyncTimeout asyncTimeout4 = this.b[i4];
                asyncTimeout4.getClass();
                if (Intrinsics.c(0L, asyncTimeout4.g - asyncTimeout2.g) >= 0) {
                    asyncTimeout2 = asyncTimeout4;
                }
            }
            if (Intrinsics.c(0L, asyncTimeout2.g - asyncTimeout3.g) <= 0) {
                break;
            }
            int i6 = asyncTimeout2.f;
            asyncTimeout2.f = i;
            this.b[i] = asyncTimeout2;
            i = i6;
        }
        this.b[i] = asyncTimeout3;
        asyncTimeout3.f = i;
    }
}

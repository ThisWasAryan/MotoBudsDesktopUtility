package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.RandomAccessFile;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/JvmFileHandle;", "Lokio/FileHandle;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class JvmFileHandle extends FileHandle {
    public final RandomAccessFile j;

    public JvmFileHandle(boolean z, RandomAccessFile randomAccessFile) {
        super(z);
        this.j = randomAccessFile;
    }

    @Override // okio.FileHandle
    public final synchronized void a() {
        this.j.close();
    }

    @Override // okio.FileHandle
    public final synchronized void c() {
        this.j.getFD().sync();
    }

    @Override // okio.FileHandle
    public final synchronized int d(long j, byte[] bArr, int i, int i2) {
        bArr.getClass();
        this.j.seek(j);
        int i3 = 0;
        while (i3 < i2) {
            int i4 = this.j.read(bArr, i, i2 - i3);
            if (i4 == -1) {
                if (i3 != 0) {
                    break;
                }
                return -1;
            }
            i3 += i4;
        }
        return i3;
    }

    @Override // okio.FileHandle
    public final synchronized long e() {
        return this.j.length();
    }

    @Override // okio.FileHandle
    public final synchronized void f(long j, byte[] bArr, int i, int i2) {
        bArr.getClass();
        this.j.seek(j);
        this.j.write(bArr, i, i2);
    }
}

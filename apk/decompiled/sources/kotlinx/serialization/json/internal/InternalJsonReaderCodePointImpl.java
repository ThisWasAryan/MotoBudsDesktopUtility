package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@JsonFriendModuleApi
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/json/internal/InternalJsonReaderCodePointImpl;", "Lkotlinx/serialization/json/internal/InternalJsonReader;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public abstract class InternalJsonReaderCodePointImpl implements InternalJsonReader {
    public Character a;

    @Override // kotlinx.serialization.json.internal.InternalJsonReader
    public final int a(char[] cArr, int i, int i2) {
        int i3;
        Character ch = this.a;
        if (ch != null) {
            cArr[i] = ch.charValue();
            this.a = null;
            i3 = 1;
        } else {
            i3 = 0;
        }
        while (i3 < i2 && !b()) {
            int iC = c();
            if (iC <= 65535) {
                cArr[i + i3] = (char) iC;
                i3++;
            } else {
                char c = (char) ((iC >>> 10) + 55232);
                char c2 = (char) ((iC & 1023) + 56320);
                cArr[i + i3] = c;
                int i4 = i3 + 1;
                if (i4 < i2) {
                    cArr[i4 + i] = c2;
                    i3 += 2;
                } else {
                    this.a = Character.valueOf(c2);
                    i3 = i4;
                }
            }
        }
        if (i3 > 0) {
            return i3;
        }
        return -1;
    }

    public abstract boolean b();

    public abstract int c();
}

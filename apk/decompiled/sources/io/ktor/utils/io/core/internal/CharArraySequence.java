package io.ktor.utils.io.core.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/core/internal/CharArraySequence;", "", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CharArraySequence implements CharSequence {
    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        if (i < 0) {
            throw null;
        }
        throw new IndexOutOfBoundsException(e3.j("String index out of bounds: ", i, " > 0"));
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return 0;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException(wa.e(i, "startIndex shouldn't be negative: ").toString());
        }
        if (i > 0) {
            throw new IllegalArgumentException(e3.j("startIndex is too large: ", i, " > 0").toString());
        }
        if (i + i2 > 0) {
            throw new IllegalArgumentException(e3.j("endIndex is too large: ", i2, " > 0").toString());
        }
        if (i2 >= i) {
            throw null;
        }
        throw new IllegalArgumentException(e3.e(i, i2, "endIndex should be greater or equal to startIndex: ", " > ").toString());
    }
}

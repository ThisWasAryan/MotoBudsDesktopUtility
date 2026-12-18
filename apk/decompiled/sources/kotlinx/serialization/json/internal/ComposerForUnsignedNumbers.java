package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/json/internal/ComposerForUnsignedNumbers;", "Lkotlinx/serialization/json/internal/Composer;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SuppressAnimalSniffer
public final class ComposerForUnsignedNumbers extends Composer {
    public final boolean c;

    public ComposerForUnsignedNumbers(InternalJsonWriter internalJsonWriter, boolean z) {
        super(internalJsonWriter);
        this.c = z;
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public final void d(byte b) {
        if (this.c) {
            i(String.valueOf(b & 255));
            return;
        }
        String strValueOf = String.valueOf(b & 255);
        strValueOf.getClass();
        this.a.c(strValueOf);
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public final void f(int i) {
        boolean z = this.c;
        String unsignedString = Integer.toUnsignedString(i);
        if (z) {
            i(unsignedString);
        } else {
            unsignedString.getClass();
            this.a.c(unsignedString);
        }
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public final void g(long j) {
        boolean z = this.c;
        String unsignedString = Long.toUnsignedString(j);
        if (z) {
            i(unsignedString);
        } else {
            unsignedString.getClass();
            this.a.c(unsignedString);
        }
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public final void h(short s) {
        if (this.c) {
            i(String.valueOf(s & 65535));
            return;
        }
        String strValueOf = String.valueOf(s & 65535);
        strValueOf.getClass();
        this.a.c(strValueOf);
    }
}

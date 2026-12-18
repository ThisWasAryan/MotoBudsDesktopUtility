package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/json/internal/ComposerWithPrettyPrint;", "Lkotlinx/serialization/json/internal/Composer;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ComposerWithPrettyPrint extends Composer {
    public int c;

    @Override // kotlinx.serialization.json.internal.Composer
    public final void a() {
        this.b = true;
        this.c++;
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public final void b() {
        this.b = false;
        this.a.c("\n");
        if (this.c > 0) {
            throw null;
        }
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public final void c() {
        if (this.b) {
            this.b = false;
        } else {
            b();
        }
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public final void j() {
        e(' ');
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public final void k() {
        this.c--;
    }
}

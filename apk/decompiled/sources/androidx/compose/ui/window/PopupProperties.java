package androidx.compose.ui.window;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import defpackage.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/window/PopupProperties;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class PopupProperties {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public PopupProperties(int i, boolean z) {
        z = (i & 1) != 0 ? false : z;
        boolean z2 = (i & 32) != 0;
        this.a = z;
        this.b = true;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PopupProperties)) {
            return false;
        }
        PopupProperties popupProperties = (PopupProperties) obj;
        return this.a == popupProperties.a && this.b == popupProperties.b && this.c == popupProperties.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + l.c(l.c((SecureFlagPolicy.f.hashCode() + l.c(l.c(l.c(Boolean.hashCode(true) * 31, 31, this.a), 31, true), 31, true)) * 31, 31, this.b), 31, this.c);
    }
}

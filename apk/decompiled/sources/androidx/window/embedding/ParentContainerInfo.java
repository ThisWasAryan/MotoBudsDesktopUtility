package androidx.window.embedding;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/ParentContainerInfo;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final /* data */ class ParentContainerInfo {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ParentContainerInfo) && Float.compare(0.0f, 0.0f) == 0;
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "ParentContainerInfo(windowBounds=null, windowLayoutInfo=null, configuration=null, density=0.0)";
    }
}

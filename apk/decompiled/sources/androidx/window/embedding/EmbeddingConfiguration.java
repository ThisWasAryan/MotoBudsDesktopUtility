package androidx.window.embedding;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/embedding/EmbeddingConfiguration;", "", "Builder", "DimAreaBehavior", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class EmbeddingConfiguration {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/EmbeddingConfiguration$Builder;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Builder {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/embedding/EmbeddingConfiguration$DimAreaBehavior;", "", "Companion", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class DimAreaBehavior {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Landroidx/window/embedding/EmbeddingConfiguration$DimAreaBehavior$Companion;", "", "Landroidx/window/embedding/EmbeddingConfiguration$DimAreaBehavior;", "ON_ACTIVITY_STACK", "Landroidx/window/embedding/EmbeddingConfiguration$DimAreaBehavior;", "ON_TASK", "UNDEFINED", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        public final String toString() {
            return "DimAreaBehavior=".concat("ON_ACTIVITY_STACK");
        }
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof EmbeddingConfiguration);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "EmbeddingConfiguration{null}";
    }
}

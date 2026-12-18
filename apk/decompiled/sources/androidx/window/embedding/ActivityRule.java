package androidx.window.embedding;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/embedding/ActivityRule;", "Landroidx/window/embedding/EmbeddingRule;", "Builder", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class ActivityRule extends EmbeddingRule {
    public final Set a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/ActivityRule$Builder;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Builder {
    }

    public ActivityRule(Set set) {
        this.a = set;
    }

    @Override // androidx.window.embedding.EmbeddingRule
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ActivityRule) && super.equals(obj)) {
            return this.a.equals(((ActivityRule) obj).a);
        }
        return false;
    }

    @Override // androidx.window.embedding.EmbeddingRule
    public final int hashCode() {
        return Boolean.hashCode(true) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ActivityRule:{tag={" + a() + "},filters={" + this.a + "}, alwaysExpand={true}}";
    }
}

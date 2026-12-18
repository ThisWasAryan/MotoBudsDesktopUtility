package androidx.compose.ui.text.android.animation;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/android/animation/Segment;", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final /* data */ class Segment {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof Segment);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + l.a(0, l.a(0, l.a(0, l.a(0, Integer.hashCode(0) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "Segment(startOffset=0, endOffset=0, left=0, top=0, right=0, bottom=0)";
    }
}

package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text2/input/MaskCodepointTransformation;", "Landroidx/compose/foundation/text2/input/CodepointTransformation;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final /* data */ class MaskCodepointTransformation implements CodepointTransformation {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof MaskCodepointTransformation);
    }

    @Override // androidx.compose.foundation.text2.input.CodepointTransformation
    public final int f(int i, int i2) {
        return 8226;
    }

    public final int hashCode() {
        return Character.hashCode((char) 8226);
    }

    public final String toString() {
        return "MaskCodepointTransformation(character=•)";
    }
}

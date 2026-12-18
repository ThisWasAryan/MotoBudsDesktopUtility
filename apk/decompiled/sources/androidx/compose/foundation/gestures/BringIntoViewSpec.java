package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Stable;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Stable
@ExperimentalFoundationApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public interface BringIntoViewSpec {
    public static final Companion a = Companion.a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/gestures/BringIntoViewSpec$Companion;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();
        public static final SpringSpec b = AnimationSpecKt.c(7, null);
        public static final BringIntoViewSpec$Companion$DefaultBringIntoViewSpec$1 c = new BringIntoViewSpec() { // from class: androidx.compose.foundation.gestures.BringIntoViewSpec$Companion$DefaultBringIntoViewSpec$1
            public final AnimationSpec b;

            {
                BringIntoViewSpec.Companion companion = BringIntoViewSpec.Companion.a;
                this.b = BringIntoViewSpec.Companion.b;
            }

            @Override // androidx.compose.foundation.gestures.BringIntoViewSpec
            public final float a(float f, float f2, float f3) {
                float f4 = f2 + f;
                if (f >= 0.0f && f4 <= f3) {
                    return 0.0f;
                }
                if (f < 0.0f && f4 > f3) {
                    return 0.0f;
                }
                float f5 = f4 - f3;
                return Math.abs(f) < Math.abs(f5) ? f : f5;
            }

            @Override // androidx.compose.foundation.gestures.BringIntoViewSpec
            /* JADX INFO: renamed from: b, reason: from getter */
            public final AnimationSpec getB() {
                return this.b;
            }
        };
    }

    float a(float f, float f2, float f3);

    /* JADX INFO: renamed from: b */
    default AnimationSpec getB() {
        a.getClass();
        return Companion.b;
    }
}

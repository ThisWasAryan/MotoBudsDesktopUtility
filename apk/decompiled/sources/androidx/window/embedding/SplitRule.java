package androidx.window.embedding;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.WindowMetrics;
import androidx.annotation.RequiresApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.util.Preconditions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Landroidx/window/embedding/SplitRule;", "Landroidx/window/embedding/EmbeddingRule;", "Api30Impl", "Api34Impl", "Companion", "FinishBehavior", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public class SplitRule extends EmbeddingRule {
    public static final EmbeddingAspectRatio e = new EmbeddingAspectRatio(1.4f, "ratio:1.4");

    /* JADX INFO: renamed from: a, reason: from toString */
    public final int minWidthDp;
    public final EmbeddingAspectRatio b;

    /* JADX INFO: renamed from: c, reason: from toString */
    public final EmbeddingAspectRatio maxAspectRatioInLandscape;
    public final SplitAttributes d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/SplitRule$Api30Impl;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Api30Impl {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/SplitRule$Api34Impl;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Api34Impl {
        public static float a(Context context, WindowMetrics windowMetrics) {
            windowMetrics.getClass();
            try {
                return windowMetrics.getDensity();
            } catch (NoSuchMethodError unused) {
                return context.getResources().getDisplayMetrics().density;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Landroidx/window/embedding/SplitRule$Companion;", "", "Landroidx/window/embedding/EmbeddingAspectRatio;", "SPLIT_MAX_ASPECT_RATIO_LANDSCAPE_DEFAULT", "Landroidx/window/embedding/EmbeddingAspectRatio;", "SPLIT_MAX_ASPECT_RATIO_PORTRAIT_DEFAULT", "", "SPLIT_MIN_DIMENSION_ALWAYS_ALLOW", "I", "SPLIT_MIN_DIMENSION_DP_DEFAULT", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/embedding/SplitRule$FinishBehavior;", "", "Companion", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class FinishBehavior {
        public static final FinishBehavior b = new FinishBehavior("NEVER");
        public static final FinishBehavior c = new FinishBehavior("ALWAYS");
        public static final FinishBehavior d = new FinishBehavior("ADJACENT");
        public final String a;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Landroidx/window/embedding/SplitRule$FinishBehavior$Companion;", "", "Landroidx/window/embedding/SplitRule$FinishBehavior;", "ADJACENT", "Landroidx/window/embedding/SplitRule$FinishBehavior;", "ALWAYS", "NEVER", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        public FinishBehavior(String str) {
            this.a = str;
        }

        /* JADX INFO: renamed from: toString, reason: from getter */
        public final String getA() {
            return this.a;
        }
    }

    public SplitRule(int i, EmbeddingAspectRatio embeddingAspectRatio, EmbeddingAspectRatio embeddingAspectRatio2, SplitAttributes splitAttributes) {
        embeddingAspectRatio.getClass();
        embeddingAspectRatio2.getClass();
        splitAttributes.getClass();
        this.minWidthDp = i;
        this.b = embeddingAspectRatio;
        this.maxAspectRatioInLandscape = embeddingAspectRatio2;
        this.d = splitAttributes;
        Preconditions.e(i, "minWidthDp must be non-negative");
        Preconditions.e(600, "minHeightDp must be non-negative");
        Preconditions.e(600, "minSmallestWidthDp must be non-negative");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    public final boolean b(Context context, WindowMetrics windowMetrics) {
        boolean z;
        windowMetrics.getClass();
        Rect bounds = windowMetrics.getBounds();
        bounds.getClass();
        float fA = Build.VERSION.SDK_INT <= 33 ? context.getResources().getDisplayMetrics().density : Api34Impl.a(context, windowMetrics);
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        if (iWidth != 0 && iHeight != 0) {
            int i = (int) ((this.minWidthDp * fA) + 0.5f);
            int i2 = (int) ((600.0f * fA) + 0.5f);
            boolean z2 = iWidth >= i;
            boolean z3 = iHeight >= i2;
            boolean z4 = Math.min(iWidth, iHeight) >= i2;
            EmbeddingAspectRatio embeddingAspectRatio = EmbeddingAspectRatio.c;
            if (iHeight >= iWidth) {
                EmbeddingAspectRatio embeddingAspectRatio2 = this.b;
                if (Intrinsics.a(embeddingAspectRatio2, embeddingAspectRatio) || (iHeight * 1.0f) / iWidth <= embeddingAspectRatio2.b) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                EmbeddingAspectRatio embeddingAspectRatio3 = this.maxAspectRatioInLandscape;
                if (Intrinsics.a(embeddingAspectRatio3, embeddingAspectRatio) || (iWidth * 1.0f) / iHeight <= embeddingAspectRatio3.b) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z2 && z3 && z4 && z) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.window.embedding.EmbeddingRule
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SplitRule) || !super.equals(obj)) {
            return false;
        }
        SplitRule splitRule = (SplitRule) obj;
        return this.minWidthDp == splitRule.minWidthDp && Intrinsics.a(this.b, splitRule.b) && Intrinsics.a(this.maxAspectRatioInLandscape, splitRule.maxAspectRatioInLandscape) && Intrinsics.a(this.d, splitRule.d);
    }

    @Override // androidx.window.embedding.EmbeddingRule
    public int hashCode() {
        return this.d.hashCode() + ((this.maxAspectRatioInLandscape.hashCode() + ((this.b.hashCode() + (((((this.minWidthDp * 31) + 600) * 31) + 600) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "SplitRule{ tag=" + a() + ", defaultSplitAttributes=" + this.d + ", minWidthDp=" + this.minWidthDp + ", minHeightDp=600, minSmallestWidthDp=600, maxAspectRatioInPortrait=" + this.b + ", maxAspectRatioInLandscape=" + this.maxAspectRatioInLandscape + '}';
    }
}

package androidx.window.embedding;

import androidx.annotation.RestrictTo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Landroidx/window/embedding/EmbeddingBounds;", "", "Alignment", "Companion", "Dimension", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@RestrictTo
@SourceDebugExtension
public final class EmbeddingBounds {
    public final Alignment a;
    public final Dimension b;
    public final Dimension c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/embedding/EmbeddingBounds$Alignment;", "", "Companion", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Alignment {
        public static final Alignment b = new Alignment(0);
        public static final Alignment c = new Alignment(1);
        public static final Alignment d = new Alignment(2);
        public static final Alignment e = new Alignment(3);
        public final int a;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Landroidx/window/embedding/EmbeddingBounds$Alignment$Companion;", "", "Landroidx/window/embedding/EmbeddingBounds$Alignment;", "ALIGN_BOTTOM", "Landroidx/window/embedding/EmbeddingBounds$Alignment;", "ALIGN_LEFT", "ALIGN_RIGHT", "ALIGN_TOP", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        public Alignment(int i) {
            this.a = i;
            if (i < 0 || i >= 4) {
                j.x("Failed requirement.");
                throw null;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Alignment) {
                return this.a == ((Alignment) obj).a;
            }
            return false;
        }

        /* JADX INFO: renamed from: hashCode, reason: from getter */
        public final int getA() {
            return this.a;
        }

        public final String toString() {
            int i = this.a;
            if (i == 0) {
                return "left";
            }
            if (i == 1) {
                return "top";
            }
            if (i != 2) {
                return i != 3 ? wa.e(i, "unknown position:") : "bottom";
            }
            return "right";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"Landroidx/window/embedding/EmbeddingBounds$Companion;", "", "Landroidx/window/embedding/EmbeddingBounds;", "BOUNDS_EXPANDED", "Landroidx/window/embedding/EmbeddingBounds;", "BOUNDS_HINGE_BOTTOM", "BOUNDS_HINGE_LEFT", "BOUNDS_HINGE_RIGHT", "BOUNDS_HINGE_TOP", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Landroidx/window/embedding/EmbeddingBounds$Dimension;", "", "Companion", "Pixel", "Ratio", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static abstract class Dimension {
        public static final Ratio b = new Ratio("dimension in ratio:1.0");
        public static final EmbeddingBounds$Dimension$Companion$DIMENSION_HINGE$1 c = new EmbeddingBounds$Dimension$Companion$DIMENSION_HINGE$1("hinge");
        public final String a;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Landroidx/window/embedding/EmbeddingBounds$Dimension$Companion;", "", "Landroidx/window/embedding/EmbeddingBounds$Dimension;", "DIMENSION_EXPANDED", "Landroidx/window/embedding/EmbeddingBounds$Dimension;", "DIMENSION_HINGE", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/EmbeddingBounds$Dimension$Pixel;", "Landroidx/window/embedding/EmbeddingBounds$Dimension;", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
        @SourceDebugExtension
        public static final class Pixel extends Dimension {
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/EmbeddingBounds$Dimension$Ratio;", "Landroidx/window/embedding/EmbeddingBounds$Dimension;", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
        @SourceDebugExtension
        public static final class Ratio extends Dimension {
        }

        public Dimension(String str) {
            this.a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Dimension)) {
                return false;
            }
            return this.a.equals(((Dimension) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        /* JADX INFO: renamed from: toString, reason: from getter */
        public final String getA() {
            return this.a;
        }
    }

    static {
        Alignment alignment = Alignment.c;
        Dimension.Ratio ratio = Dimension.b;
        new EmbeddingBounds(alignment, ratio, ratio);
        EmbeddingBounds$Dimension$Companion$DIMENSION_HINGE$1 embeddingBounds$Dimension$Companion$DIMENSION_HINGE$1 = Dimension.c;
        new EmbeddingBounds(alignment, ratio, embeddingBounds$Dimension$Companion$DIMENSION_HINGE$1);
        new EmbeddingBounds(Alignment.b, embeddingBounds$Dimension$Companion$DIMENSION_HINGE$1, ratio);
        new EmbeddingBounds(Alignment.e, ratio, embeddingBounds$Dimension$Companion$DIMENSION_HINGE$1);
        new EmbeddingBounds(Alignment.d, embeddingBounds$Dimension$Companion$DIMENSION_HINGE$1, ratio);
    }

    public EmbeddingBounds(Alignment alignment, Dimension dimension, Dimension dimension2) {
        alignment.getClass();
        dimension.getClass();
        dimension2.getClass();
        this.a = alignment;
        this.b = dimension;
        this.c = dimension2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmbeddingBounds)) {
            return false;
        }
        EmbeddingBounds embeddingBounds = (EmbeddingBounds) obj;
        return Intrinsics.a(this.a, embeddingBounds.a) && Intrinsics.a(this.b, embeddingBounds.b) && Intrinsics.a(this.c, embeddingBounds.c);
    }

    public final int hashCode() {
        return this.c.a.hashCode() + l.e(this.b.a, this.a.a * 31, 31);
    }

    public final String toString() {
        return "Bounds:{alignment=" + this.a + ", width=" + this.b + ", height=" + this.c + '}';
    }
}

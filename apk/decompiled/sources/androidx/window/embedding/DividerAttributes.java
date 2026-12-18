package androidx.window.embedding;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.RequiresWindowSdkExtension;
import defpackage.h9;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Landroidx/window/embedding/DividerAttributes;", "", "Companion", "DragRange", "DraggableDividerAttributes", "FixedDividerAttributes", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public abstract class DividerAttributes {
    public static final DividerAttributes$Companion$NO_DIVIDER$1 c = new DividerAttributes$Companion$NO_DIVIDER$1(-1, -16777216);
    public final int a;
    public final int b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0004¨\u0006\u000e"}, d2 = {"Landroidx/window/embedding/DividerAttributes$Companion;", "", "", "COLOR_SYSTEM_DEFAULT", "I", "", "DRAG_RANGE_VALUE_UNSPECIFIED", "F", "Landroidx/window/embedding/DividerAttributes;", "NO_DIVIDER", "Landroidx/window/embedding/DividerAttributes;", "TYPE_VALUE_DRAGGABLE", "TYPE_VALUE_FIXED", "WIDTH_SYSTEM_DEFAULT", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static final void a(int i) {
            if ((i >>> 24) == 255) {
                return;
            }
            h9.w(Integer.toHexString(i), "Divider color must be opaque. Got: ");
        }

        public static final void b(int i) {
            if (i == -1 || i >= 0) {
                return;
            }
            j.v(wa.e(i, "widthDp must be greater than or equal to 0 or WIDTH_SYSTEM_DEFAULT. Got: "));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/embedding/DividerAttributes$DragRange;", "", "Companion", "SplitRatioDragRange", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static abstract class DragRange {
        public static final DividerAttributes$DragRange$Companion$DRAG_RANGE_SYSTEM_DEFAULT$1 a = new DividerAttributes$DragRange$Companion$DRAG_RANGE_SYSTEM_DEFAULT$1();

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/window/embedding/DividerAttributes$DragRange$Companion;", "", "Landroidx/window/embedding/DividerAttributes$DragRange;", "DRAG_RANGE_SYSTEM_DEFAULT", "Landroidx/window/embedding/DividerAttributes$DragRange;", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/DividerAttributes$DragRange$SplitRatioDragRange;", "Landroidx/window/embedding/DividerAttributes$DragRange;", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
        public static final class SplitRatioDragRange extends DragRange {
            public final float b;
            public final float c;

            public SplitRatioDragRange(float f, float f2) {
                this.b = f;
                this.c = f2;
                if (f <= 0.0d || f >= 1.0d) {
                    j.x("minRatio must be in the interval (0.0, 1.0)");
                    throw null;
                }
                if (f2 <= 0.0d || f2 >= 1.0d) {
                    j.x("maxRatio must be in the interval (0.0, 1.0)");
                    throw null;
                }
                if (f <= f2) {
                    return;
                }
                j.x("minRatio must be less than or equal to maxRatio");
                throw null;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SplitRatioDragRange)) {
                    return false;
                }
                SplitRatioDragRange splitRatioDragRange = (SplitRatioDragRange) obj;
                return this.b == splitRatioDragRange.b && this.c == splitRatioDragRange.c;
            }

            public final int hashCode() {
                return Float.hashCode(this.c) + (Float.hashCode(this.b) * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("SplitRatioDragRange[");
                sb.append(this.b);
                sb.append(", ");
                return l.m(sb, this.c, ']');
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/embedding/DividerAttributes$DraggableDividerAttributes;", "Landroidx/window/embedding/DividerAttributes;", "Builder", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class DraggableDividerAttributes extends DividerAttributes {
        public final DragRange d;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/DividerAttributes$DraggableDividerAttributes$Builder;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
        @RequiresWindowSdkExtension
        @SourceDebugExtension
        public static final class Builder {
            public int a;
            public int b;
        }

        public DraggableDividerAttributes(int i, int i2, DragRange dragRange) {
            super(i, i2);
            this.d = dragRange;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DraggableDividerAttributes)) {
                return false;
            }
            DraggableDividerAttributes draggableDividerAttributes = (DraggableDividerAttributes) obj;
            return this.a == draggableDividerAttributes.a && this.b == draggableDividerAttributes.b && Intrinsics.a(this.d, draggableDividerAttributes.d);
        }

        public final int hashCode() {
            return this.d.hashCode() + (((this.a * 31) + this.b) * 31);
        }

        @Override // androidx.window.embedding.DividerAttributes
        public final String toString() {
            return "DividerAttributes{width=" + this.a + ", color=" + this.b + ", primaryContainerDragRange=" + this.d + '}';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/embedding/DividerAttributes$FixedDividerAttributes;", "Landroidx/window/embedding/DividerAttributes;", "Builder", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class FixedDividerAttributes extends DividerAttributes {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/DividerAttributes$FixedDividerAttributes$Builder;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
        @RequiresWindowSdkExtension
        public static final class Builder {
            public int a = -1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FixedDividerAttributes)) {
                return false;
            }
            FixedDividerAttributes fixedDividerAttributes = (FixedDividerAttributes) obj;
            return this.a == fixedDividerAttributes.a && this.b == fixedDividerAttributes.b;
        }

        public final int hashCode() {
            return (this.a * 31) + this.b;
        }
    }

    public DividerAttributes(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DividerAttributes{width=");
        sb.append(this.a);
        sb.append(", color=");
        return l.n(sb, this.b, '}');
    }
}

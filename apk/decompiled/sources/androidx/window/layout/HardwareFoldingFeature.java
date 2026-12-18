package androidx.window.layout;

import android.graphics.Rect;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.core.Bounds;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/layout/HardwareFoldingFeature;", "Landroidx/window/layout/FoldingFeature;", "Companion", "Type", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class HardwareFoldingFeature implements FoldingFeature {
    public final Bounds a;
    public final Type b;
    public final FoldingFeature.State c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/layout/HardwareFoldingFeature$Companion;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/layout/HardwareFoldingFeature$Type;", "", "Companion", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Type {
        public static final Type b = new Type("FOLD");
        public static final Type c = new Type("HINGE");
        public final String a;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/layout/HardwareFoldingFeature$Type$Companion;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        public Type(String str) {
            this.a = str;
        }

        /* JADX INFO: renamed from: toString, reason: from getter */
        public final String getA() {
            return this.a;
        }
    }

    public HardwareFoldingFeature(Bounds bounds, Type type, FoldingFeature.State state) {
        this.a = bounds;
        this.b = type;
        this.c = state;
        if (bounds.b() == 0 && bounds.a() == 0) {
            j.x("Bounds must be non zero");
            throw null;
        }
        if (bounds.a == 0 || bounds.b == 0) {
            return;
        }
        j.x("Bounding rectangle must start at the top or left window edge for folding features");
        throw null;
    }

    @Override // androidx.window.layout.FoldingFeature
    public final boolean a() {
        Type type = Type.c;
        Type type2 = this.b;
        return type2 == type || (type2 == Type.b && this.c == FoldingFeature.State.c);
    }

    @Override // androidx.window.layout.FoldingFeature
    public final FoldingFeature.Orientation d() {
        Bounds bounds = this.a;
        return bounds.b() > bounds.a() ? FoldingFeature.Orientation.c : FoldingFeature.Orientation.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (HardwareFoldingFeature.class.equals(obj != null ? obj.getClass() : null)) {
            obj.getClass();
            HardwareFoldingFeature hardwareFoldingFeature = (HardwareFoldingFeature) obj;
            return this.a.equals(hardwareFoldingFeature.a) && this.b == hardwareFoldingFeature.b && this.c == hardwareFoldingFeature.c;
        }
        return false;
    }

    @Override // androidx.window.layout.DisplayFeature
    public final Rect getBounds() {
        return this.a.c();
    }

    @Override // androidx.window.layout.FoldingFeature
    /* JADX INFO: renamed from: getState, reason: from getter */
    public final FoldingFeature.State getC() {
        return this.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "HardwareFoldingFeature { " + this.a + ", type=" + this.b + ", state=" + this.c + " }";
    }
}

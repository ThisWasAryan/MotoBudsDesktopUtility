package androidx.compose.ui.input.pointer.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.y5;
import defpackage.yb;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/util/VelocityTracker1D;", "", "Strategy", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class VelocityTracker1D {
    public final int a;
    public final DataPointAtTime[] b;
    public int c;
    public final float[] d;
    public final float[] e;
    public final float[] f;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/input/pointer/util/VelocityTracker1D$Strategy;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Strategy {
        public static final Strategy f;
        public static final /* synthetic */ Strategy[] g;

        static {
            Strategy strategy = new Strategy("Lsq2", 0);
            f = strategy;
            g = new Strategy[]{strategy, new Strategy("Impulse", 1)};
        }

        public static Strategy valueOf(String str) {
            return (Strategy) Enum.valueOf(Strategy.class, str);
        }

        public static Strategy[] values() {
            return (Strategy[]) g.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[Strategy.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public VelocityTracker1D() {
        int i;
        int iOrdinal = Strategy.f.ordinal();
        if (iOrdinal == 0) {
            i = 3;
        } else {
            if (iOrdinal != 1) {
                y5.d();
                throw null;
            }
            i = 2;
        }
        this.a = i;
        this.b = new DataPointAtTime[20];
        this.d = new float[20];
        this.e = new float[20];
        this.f = new float[3];
    }

    public final void a(float f, long j) {
        int i = (this.c + 1) % 20;
        this.c = i;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = VelocityTrackerKt.a;
        DataPointAtTime[] dataPointAtTimeArr = this.b;
        DataPointAtTime dataPointAtTime = dataPointAtTimeArr[i];
        if (dataPointAtTime != null) {
            dataPointAtTime.a = j;
            dataPointAtTime.b = f;
        } else {
            DataPointAtTime dataPointAtTime2 = new DataPointAtTime();
            dataPointAtTime2.a = j;
            dataPointAtTime2.b = f;
            dataPointAtTimeArr[i] = dataPointAtTime2;
        }
    }

    public final float b(float f) {
        float[] fArr;
        float[] fArr2;
        float f2;
        float f3;
        float f4;
        float f5 = 0.0f;
        if (f <= 0.0f) {
            yb.h(f, "maximumVelocity should be a positive value. You specified=");
            return 0.0f;
        }
        int i = this.c;
        DataPointAtTime[] dataPointAtTimeArr = this.b;
        DataPointAtTime dataPointAtTime = dataPointAtTimeArr[i];
        if (dataPointAtTime == null) {
            f4 = 0.0f;
            f2 = 0.0f;
        } else {
            int i2 = 0;
            DataPointAtTime dataPointAtTime2 = dataPointAtTime;
            while (true) {
                DataPointAtTime dataPointAtTime3 = dataPointAtTimeArr[i];
                fArr = this.d;
                fArr2 = this.e;
                if (dataPointAtTime3 == null) {
                    f2 = f5;
                    break;
                }
                long j = dataPointAtTime.a;
                long j2 = dataPointAtTime3.a;
                float f6 = j - j2;
                f2 = f5;
                int i3 = i;
                float fAbs = Math.abs(j2 - dataPointAtTime2.a);
                if (f6 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                fArr[i2] = dataPointAtTime3.b;
                fArr2[i2] = -f6;
                i = (i3 == 0 ? 20 : i3) - 1;
                i2++;
                if (i2 >= 20) {
                    break;
                }
                dataPointAtTime2 = dataPointAtTime3;
                f5 = f2;
            }
            if (i2 >= this.a) {
                try {
                    float[] fArr3 = this.f;
                    VelocityTrackerKt.c(fArr2, fArr, i2, fArr3);
                    f3 = fArr3[1];
                } catch (IllegalArgumentException unused) {
                    f3 = f2;
                }
                f4 = f3 * 1000.0f;
            } else {
                f4 = f2;
            }
        }
        if (f4 == f2) {
            return f2;
        }
        if (f4 <= f2) {
            float f7 = -f;
            if (f4 < f7) {
                return f7;
            }
        } else if (f4 > f) {
            f4 = f;
        }
        return f4;
    }
}

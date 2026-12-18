package com.caverock.androidsvg;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class PreserveAspectRatio {
    public static final PreserveAspectRatio c = new PreserveAspectRatio(Alignment.f, null);
    public static final PreserveAspectRatio d = new PreserveAspectRatio(Alignment.k, Scale.f);
    public final Alignment a;
    public final Scale b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Alignment {
        public static final Alignment f;
        public static final Alignment g;
        public static final Alignment h;
        public static final Alignment i;
        public static final Alignment j;
        public static final Alignment k;
        public static final Alignment l;
        public static final Alignment m;
        public static final Alignment n;
        public static final Alignment o;
        public static final /* synthetic */ Alignment[] p;

        static {
            Alignment alignment = new Alignment("none", 0);
            f = alignment;
            Alignment alignment2 = new Alignment("xMinYMin", 1);
            g = alignment2;
            Alignment alignment3 = new Alignment("xMidYMin", 2);
            h = alignment3;
            Alignment alignment4 = new Alignment("xMaxYMin", 3);
            i = alignment4;
            Alignment alignment5 = new Alignment("xMinYMid", 4);
            j = alignment5;
            Alignment alignment6 = new Alignment("xMidYMid", 5);
            k = alignment6;
            Alignment alignment7 = new Alignment("xMaxYMid", 6);
            l = alignment7;
            Alignment alignment8 = new Alignment("xMinYMax", 7);
            m = alignment8;
            Alignment alignment9 = new Alignment("xMidYMax", 8);
            n = alignment9;
            Alignment alignment10 = new Alignment("xMaxYMax", 9);
            o = alignment10;
            p = new Alignment[]{alignment, alignment2, alignment3, alignment4, alignment5, alignment6, alignment7, alignment8, alignment9, alignment10};
        }

        public static Alignment valueOf(String str) {
            return (Alignment) Enum.valueOf(Alignment.class, str);
        }

        public static Alignment[] values() {
            return (Alignment[]) p.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Scale {
        public static final Scale f;
        public static final Scale g;
        public static final /* synthetic */ Scale[] h;

        static {
            Scale scale = new Scale("meet", 0);
            f = scale;
            Scale scale2 = new Scale("slice", 1);
            g = scale2;
            h = new Scale[]{scale, scale2};
        }

        public static Scale valueOf(String str) {
            return (Scale) Enum.valueOf(Scale.class, str);
        }

        public static Scale[] values() {
            return (Scale[]) h.clone();
        }
    }

    public PreserveAspectRatio(Alignment alignment, Scale scale) {
        this.a = alignment;
        this.b = scale;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PreserveAspectRatio preserveAspectRatio = (PreserveAspectRatio) obj;
        return this.a == preserveAspectRatio.a && this.b == preserveAspectRatio.b;
    }

    public final String toString() {
        return this.a + " " + this.b;
    }
}

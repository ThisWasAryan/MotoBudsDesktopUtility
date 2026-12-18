package com.motorola.cn.cta.ctadialog;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class CtaLayoutUtils {

    /* JADX INFO: renamed from: com.motorola.cn.cta.ctadialog.CtaLayoutUtils$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LayoutType.values().length];
            a = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class LayoutType {
        public static final LayoutType f;
        public static final LayoutType g;
        public static final LayoutType h;
        public static final LayoutType i;
        public static final LayoutType j;
        public static final LayoutType k;
        public static final /* synthetic */ LayoutType[] l;

        static {
            LayoutType layoutType = new LayoutType("WIDE_LAYOUT", 0);
            f = layoutType;
            LayoutType layoutType2 = new LayoutType("WIDE_LAND_LAYOUT", 1);
            g = layoutType2;
            LayoutType layoutType3 = new LayoutType("LARGE_LAYOUT", 2);
            h = layoutType3;
            LayoutType layoutType4 = new LayoutType("LARGE_LAND_LAYOUT", 3);
            i = layoutType4;
            LayoutType layoutType5 = new LayoutType("SMALL_LAYOUT", 4);
            j = layoutType5;
            LayoutType layoutType6 = new LayoutType("NORMAL_LAYOUT", 5);
            k = layoutType6;
            l = new LayoutType[]{layoutType, layoutType2, layoutType3, layoutType4, layoutType5, layoutType6};
        }

        public static LayoutType valueOf(String str) {
            return (LayoutType) Enum.valueOf(LayoutType.class, str);
        }

        public static LayoutType[] values() {
            return (LayoutType[]) l.clone();
        }
    }
}

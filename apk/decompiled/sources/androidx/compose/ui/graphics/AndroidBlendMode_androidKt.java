package androidx.compose.ui.graphics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class AndroidBlendMode_androidKt {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[android.graphics.BlendMode.values().length];
            try {
                iArr[android.graphics.BlendMode.CLEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[android.graphics.BlendMode.SRC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[android.graphics.BlendMode.DST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[android.graphics.BlendMode.SRC_OVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[android.graphics.BlendMode.DST_OVER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[android.graphics.BlendMode.SRC_IN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[android.graphics.BlendMode.DST_IN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[android.graphics.BlendMode.SRC_OUT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[android.graphics.BlendMode.DST_OUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[android.graphics.BlendMode.SRC_ATOP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[android.graphics.BlendMode.DST_ATOP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[android.graphics.BlendMode.XOR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[android.graphics.BlendMode.PLUS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[android.graphics.BlendMode.MODULATE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[android.graphics.BlendMode.SCREEN.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[android.graphics.BlendMode.OVERLAY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[android.graphics.BlendMode.DARKEN.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[android.graphics.BlendMode.LIGHTEN.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[android.graphics.BlendMode.COLOR_DODGE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[android.graphics.BlendMode.COLOR_BURN.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[android.graphics.BlendMode.HARD_LIGHT.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[android.graphics.BlendMode.SOFT_LIGHT.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[android.graphics.BlendMode.DIFFERENCE.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[android.graphics.BlendMode.EXCLUSION.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[android.graphics.BlendMode.MULTIPLY.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[android.graphics.BlendMode.HUE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[android.graphics.BlendMode.SATURATION.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[android.graphics.BlendMode.COLOR.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[android.graphics.BlendMode.LUMINOSITY.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            a = iArr;
        }
    }

    public static final android.graphics.BlendMode a(int i) {
        if (i == 0) {
            return android.graphics.BlendMode.CLEAR;
        }
        if (i == 1) {
            return android.graphics.BlendMode.SRC;
        }
        if (i == 2) {
            return android.graphics.BlendMode.DST;
        }
        if (i == 3) {
            return android.graphics.BlendMode.SRC_OVER;
        }
        if (i == 4) {
            return android.graphics.BlendMode.DST_OVER;
        }
        if (i == 5) {
            return android.graphics.BlendMode.SRC_IN;
        }
        if (i == 6) {
            return android.graphics.BlendMode.DST_IN;
        }
        if (i == 7) {
            return android.graphics.BlendMode.SRC_OUT;
        }
        if (i == 8) {
            return android.graphics.BlendMode.DST_OUT;
        }
        if (i == 9) {
            return android.graphics.BlendMode.SRC_ATOP;
        }
        if (i == 10) {
            return android.graphics.BlendMode.DST_ATOP;
        }
        if (i == 11) {
            return android.graphics.BlendMode.XOR;
        }
        if (i == 12) {
            return android.graphics.BlendMode.PLUS;
        }
        if (i == 13) {
            return android.graphics.BlendMode.MODULATE;
        }
        if (i == 14) {
            return android.graphics.BlendMode.SCREEN;
        }
        if (i == 15) {
            return android.graphics.BlendMode.OVERLAY;
        }
        if (i == 16) {
            return android.graphics.BlendMode.DARKEN;
        }
        if (i == 17) {
            return android.graphics.BlendMode.LIGHTEN;
        }
        if (i == 18) {
            return android.graphics.BlendMode.COLOR_DODGE;
        }
        if (i == 19) {
            return android.graphics.BlendMode.COLOR_BURN;
        }
        if (i == 20) {
            return android.graphics.BlendMode.HARD_LIGHT;
        }
        if (i == 21) {
            return android.graphics.BlendMode.SOFT_LIGHT;
        }
        if (i == 22) {
            return android.graphics.BlendMode.DIFFERENCE;
        }
        if (i == 23) {
            return android.graphics.BlendMode.EXCLUSION;
        }
        if (i == 24) {
            return android.graphics.BlendMode.MULTIPLY;
        }
        if (i == 25) {
            return android.graphics.BlendMode.HUE;
        }
        if (i == 26) {
            return android.graphics.BlendMode.SATURATION;
        }
        if (i == 27) {
            return android.graphics.BlendMode.COLOR;
        }
        return i == 28 ? android.graphics.BlendMode.LUMINOSITY : android.graphics.BlendMode.SRC_OVER;
    }
}

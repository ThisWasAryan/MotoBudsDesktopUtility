package com.motorola.motobuds.data.model;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\u0082\u0001\u0007\n\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureType;", "", "SingleTap", "DoubleTap", "TripleTap", "LongPress", "BothLongTap", "HeadUpAndDown", "HeadSideToSide", "Companion", "Lcom/motorola/motobuds/data/model/GestureType$BothLongTap;", "Lcom/motorola/motobuds/data/model/GestureType$DoubleTap;", "Lcom/motorola/motobuds/data/model/GestureType$HeadSideToSide;", "Lcom/motorola/motobuds/data/model/GestureType$HeadUpAndDown;", "Lcom/motorola/motobuds/data/model/GestureType$LongPress;", "Lcom/motorola/motobuds/data/model/GestureType$SingleTap;", "Lcom/motorola/motobuds/data/model/GestureType$TripleTap;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public abstract class GestureType {
    public final int a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureType$BothLongTap;", "Lcom/motorola/motobuds/data/model/GestureType;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class BothLongTap extends GestureType {
        public static final BothLongTap b = new BothLongTap(6);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BothLongTap);
        }

        public final int hashCode() {
            return -1289277521;
        }

        public final String toString() {
            return "BothLongTap";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureType$Companion;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static GestureType a(int i) {
            switch (i) {
                case 0:
                    return SingleTap.b;
                case 1:
                    return DoubleTap.b;
                case 2:
                    return TripleTap.b;
                case 3:
                    return LongPress.b;
                case 4:
                    return HeadUpAndDown.b;
                case 5:
                    return HeadSideToSide.b;
                case 6:
                    return BothLongTap.b;
                default:
                    return null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureType$DoubleTap;", "Lcom/motorola/motobuds/data/model/GestureType;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class DoubleTap extends GestureType {
        public static final DoubleTap b = new DoubleTap(1);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DoubleTap);
        }

        public final int hashCode() {
            return 109710139;
        }

        public final String toString() {
            return "DoubleTap";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureType$HeadSideToSide;", "Lcom/motorola/motobuds/data/model/GestureType;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class HeadSideToSide extends GestureType {
        public static final HeadSideToSide b = new HeadSideToSide(5);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HeadSideToSide);
        }

        public final int hashCode() {
            return 234970400;
        }

        public final String toString() {
            return "HeadSideToSide";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureType$HeadUpAndDown;", "Lcom/motorola/motobuds/data/model/GestureType;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class HeadUpAndDown extends GestureType {
        public static final HeadUpAndDown b = new HeadUpAndDown(4);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HeadUpAndDown);
        }

        public final int hashCode() {
            return 1353945767;
        }

        public final String toString() {
            return "HeadUpAndDown";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureType$LongPress;", "Lcom/motorola/motobuds/data/model/GestureType;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class LongPress extends GestureType {
        public static final LongPress b = new LongPress(3);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LongPress);
        }

        public final int hashCode() {
            return 1030076496;
        }

        public final String toString() {
            return "LongPress";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureType$SingleTap;", "Lcom/motorola/motobuds/data/model/GestureType;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class SingleTap extends GestureType {
        public static final SingleTap b = new SingleTap(0);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SingleTap);
        }

        public final int hashCode() {
            return -578675868;
        }

        public final String toString() {
            return "SingleTap";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureType$TripleTap;", "Lcom/motorola/motobuds/data/model/GestureType;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class TripleTap extends GestureType {
        public static final TripleTap b = new TripleTap(2);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TripleTap);
        }

        public final int hashCode() {
            return 529372046;
        }

        public final String toString() {
            return "TripleTap";
        }
    }

    public GestureType(int i) {
        this.a = i;
    }
}

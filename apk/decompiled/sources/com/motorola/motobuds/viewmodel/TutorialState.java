package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/motorola/motobuds/viewmodel/TutorialState;", "", "Initial", "SingleTapStep", "DoubleTapStep", "LongPressStep", "TutorialComplete", "Lcom/motorola/motobuds/viewmodel/TutorialState$DoubleTapStep;", "Lcom/motorola/motobuds/viewmodel/TutorialState$Initial;", "Lcom/motorola/motobuds/viewmodel/TutorialState$LongPressStep;", "Lcom/motorola/motobuds/viewmodel/TutorialState$SingleTapStep;", "Lcom/motorola/motobuds/viewmodel/TutorialState$TutorialComplete;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public abstract class TutorialState {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/TutorialState$DoubleTapStep;", "Lcom/motorola/motobuds/viewmodel/TutorialState;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class DoubleTapStep extends TutorialState {
        public final boolean a;

        public DoubleTapStep(boolean z) {
            this.a = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DoubleTapStep) && this.a == ((DoubleTapStep) obj).a;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.a);
        }

        public final String toString() {
            return "DoubleTapStep(isPlaying=" + this.a + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/TutorialState$Initial;", "Lcom/motorola/motobuds/viewmodel/TutorialState;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Initial extends TutorialState {
        public static final Initial a = new Initial();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/TutorialState$LongPressStep;", "Lcom/motorola/motobuds/viewmodel/TutorialState;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class LongPressStep extends TutorialState {
        public final boolean a;
        public final boolean b;

        public LongPressStep(boolean z, boolean z2) {
            this.a = z;
            this.b = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LongPressStep)) {
                return false;
            }
            LongPressStep longPressStep = (LongPressStep) obj;
            return this.a == longPressStep.a && this.b == longPressStep.b;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
        }

        public final String toString() {
            return "LongPressStep(ancOn=" + this.a + ", ancOff=" + this.b + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/TutorialState$SingleTapStep;", "Lcom/motorola/motobuds/viewmodel/TutorialState;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class SingleTapStep extends TutorialState {
        public final boolean a;

        public SingleTapStep(boolean z) {
            this.a = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SingleTapStep) && this.a == ((SingleTapStep) obj).a;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.a);
        }

        public final String toString() {
            return "SingleTapStep(isPlaying=" + this.a + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/TutorialState$TutorialComplete;", "Lcom/motorola/motobuds/viewmodel/TutorialState;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class TutorialComplete extends TutorialState {
        public static final TutorialComplete a = new TutorialComplete();
    }
}

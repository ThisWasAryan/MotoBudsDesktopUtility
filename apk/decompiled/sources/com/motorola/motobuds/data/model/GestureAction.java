package com.motorola.motobuds.data.model;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.motorola.motobuds.R;
import defpackage.e3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0010\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0082\u0001\u000f\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f ¨\u0006!"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureAction;", "", "PlayPause", "Next", "Previous", "VoiceAssistant", "VolumeUp", "VolumeDown", "AncOnOff", "AncTrans", "TransOff", "AllNoise", "AudioShare", "LiveTranslation", "None", "Off", "MotoAi", "Companion", "Lcom/motorola/motobuds/data/model/GestureAction$AllNoise;", "Lcom/motorola/motobuds/data/model/GestureAction$AncOnOff;", "Lcom/motorola/motobuds/data/model/GestureAction$AncTrans;", "Lcom/motorola/motobuds/data/model/GestureAction$AudioShare;", "Lcom/motorola/motobuds/data/model/GestureAction$LiveTranslation;", "Lcom/motorola/motobuds/data/model/GestureAction$MotoAi;", "Lcom/motorola/motobuds/data/model/GestureAction$Next;", "Lcom/motorola/motobuds/data/model/GestureAction$None;", "Lcom/motorola/motobuds/data/model/GestureAction$Off;", "Lcom/motorola/motobuds/data/model/GestureAction$PlayPause;", "Lcom/motorola/motobuds/data/model/GestureAction$Previous;", "Lcom/motorola/motobuds/data/model/GestureAction$TransOff;", "Lcom/motorola/motobuds/data/model/GestureAction$VoiceAssistant;", "Lcom/motorola/motobuds/data/model/GestureAction$VolumeDown;", "Lcom/motorola/motobuds/data/model/GestureAction$VolumeUp;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public abstract class GestureAction {
    public final int a;
    public final Integer b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureAction$AllNoise;", "Lcom/motorola/motobuds/data/model/GestureAction;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class AllNoise extends GestureAction {
        public static final AllNoise c = new AllNoise(10, Integer.valueOf(R.string.noise_control_title));

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AllNoise);
        }

        public final int hashCode() {
            return -1040641164;
        }

        public final String toString() {
            return "AllNoise";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureAction$AncOnOff;", "Lcom/motorola/motobuds/data/model/GestureAction;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class AncOnOff extends GestureAction {
        public static final AncOnOff c = new AncOnOff(7, Integer.valueOf(R.string.noise_control_title));

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AncOnOff);
        }

        public final int hashCode() {
            return 477572181;
        }

        public final String toString() {
            return "AncOnOff";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureAction$AncTrans;", "Lcom/motorola/motobuds/data/model/GestureAction;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class AncTrans extends GestureAction {
        public static final AncTrans c = new AncTrans(9, Integer.valueOf(R.string.noise_control_title));

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AncTrans);
        }

        public final int hashCode() {
            return 482326509;
        }

        public final String toString() {
            return "AncTrans";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureAction$AudioShare;", "Lcom/motorola/motobuds/data/model/GestureAction;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class AudioShare extends GestureAction {
        public static final AudioShare c = new AudioShare(17, Integer.valueOf(R.string.audio_share_gesture));

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AudioShare);
        }

        public final int hashCode() {
            return -1301430172;
        }

        public final String toString() {
            return "AudioShare";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureAction$Companion;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static GestureAction a(int i, int i2) {
            switch (i) {
                case 1:
                    return PlayPause.c;
                case 2:
                    return Previous.c;
                case 3:
                    return Next.c;
                case 4:
                    return VoiceAssistant.c;
                case 5:
                case 6:
                    return None.c;
                case 7:
                    return AncOnOff.c;
                case 8:
                    return TransOff.c;
                case 9:
                    return AncTrans.c;
                case 10:
                    return AllNoise.c;
                case 11:
                    return VolumeUp.c;
                case 12:
                    return VolumeDown.c;
                case 13:
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                case 16:
                default:
                    return Off.c;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    return new MotoAi(i2);
                case 17:
                    return AudioShare.c;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                    return LiveTranslation.c;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureAction$LiveTranslation;", "Lcom/motorola/motobuds/data/model/GestureAction;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class LiveTranslation extends GestureAction {
        public static final LiveTranslation c = new LiveTranslation(18, Integer.valueOf(R.string.live_translation));

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LiveTranslation);
        }

        public final int hashCode() {
            return 1661097034;
        }

        public final String toString() {
            return "LiveTranslation";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureAction$MotoAi;", "Lcom/motorola/motobuds/data/model/GestureAction;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class MotoAi extends GestureAction {
        public final int c;

        public MotoAi(int i) {
            super(15, Integer.valueOf(i));
            this.c = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MotoAi) && this.c == ((MotoAi) obj).c;
        }

        public final int hashCode() {
            return Integer.hashCode(this.c);
        }

        public final String toString() {
            return e3.j("MotoAi(titleResId=", this.c, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureAction$Next;", "Lcom/motorola/motobuds/data/model/GestureAction;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class Next extends GestureAction {
        public static final Next c = new Next(3, Integer.valueOf(R.string.next_title));

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Next);
        }

        public final int hashCode() {
            return -863700498;
        }

        public final String toString() {
            return "Next";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureAction$None;", "Lcom/motorola/motobuds/data/model/GestureAction;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class None extends GestureAction {
        public static final None c = new None(5, Integer.valueOf(R.string.none_title));

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof None);
        }

        public final int hashCode() {
            return -863691213;
        }

        public final String toString() {
            return "None";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureAction$Off;", "Lcom/motorola/motobuds/data/model/GestureAction;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class Off extends GestureAction {
        public static final Off c = new Off(0, null);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Off);
        }

        public final int hashCode() {
            return 110686996;
        }

        public final String toString() {
            return "Off";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureAction$PlayPause;", "Lcom/motorola/motobuds/data/model/GestureAction;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class PlayPause extends GestureAction {
        public static final PlayPause c = new PlayPause(1, Integer.valueOf(R.string.play_pause_title));

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PlayPause);
        }

        public final int hashCode() {
            return 787431687;
        }

        public final String toString() {
            return "PlayPause";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureAction$Previous;", "Lcom/motorola/motobuds/data/model/GestureAction;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class Previous extends GestureAction {
        public static final Previous c = new Previous(2, Integer.valueOf(R.string.previous_title));

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Previous);
        }

        public final int hashCode() {
            return 198128754;
        }

        public final String toString() {
            return "Previous";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureAction$TransOff;", "Lcom/motorola/motobuds/data/model/GestureAction;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class TransOff extends GestureAction {
        public static final TransOff c = new TransOff(8, Integer.valueOf(R.string.noise_control_title));

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TransOff);
        }

        public final int hashCode() {
            return -1542202590;
        }

        public final String toString() {
            return "TransOff";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureAction$VoiceAssistant;", "Lcom/motorola/motobuds/data/model/GestureAction;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class VoiceAssistant extends GestureAction {
        public static final VoiceAssistant c = new VoiceAssistant(4, Integer.valueOf(R.string.voice_assistant));

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof VoiceAssistant);
        }

        public final int hashCode() {
            return 219749127;
        }

        public final String toString() {
            return "VoiceAssistant";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureAction$VolumeDown;", "Lcom/motorola/motobuds/data/model/GestureAction;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class VolumeDown extends GestureAction {
        public static final VolumeDown c = new VolumeDown(12, Integer.valueOf(R.string.volume_down_title));

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof VolumeDown);
        }

        public final int hashCode() {
            return -97425001;
        }

        public final String toString() {
            return "VolumeDown";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/data/model/GestureAction$VolumeUp;", "Lcom/motorola/motobuds/data/model/GestureAction;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class VolumeUp extends GestureAction {
        public static final VolumeUp c = new VolumeUp(11, Integer.valueOf(R.string.volume_up_title));

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof VolumeUp);
        }

        public final int hashCode() {
            return -397865776;
        }

        public final String toString() {
            return "VolumeUp";
        }
    }

    public GestureAction(int i, Integer num) {
        this.a = i;
        this.b = num;
    }
}

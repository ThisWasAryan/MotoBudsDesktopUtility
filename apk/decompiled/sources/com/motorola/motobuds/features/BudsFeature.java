package com.motorola.motobuds.features;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v29 com.motorola.motobuds.features.BudsFeature[], still in use, count: 1, list:
  (r0v29 com.motorola.motobuds.features.BudsFeature[]) from 0x01af: INVOKE (r0v29 com.motorola.motobuds.features.BudsFeature[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:432)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/features/BudsFeature;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BudsFeature {
    ACTIVE_NOISE_CANCELLATION(104),
    ADAPTIVE_HEARING(105),
    /* JADX INFO: Fake field, exist only in values array */
    SPATIAL_AUDIO(106),
    /* JADX INFO: Fake field, exist only in values array */
    HEAD_TRACKING(107),
    /* JADX INFO: Fake field, exist only in values array */
    DEFAULT_EQUALISER(108),
    HI_RES(109),
    LE_AUDIO(128),
    GAME_MODE(110),
    AUTO_VOLUME(111),
    /* JADX INFO: Fake field, exist only in values array */
    BASS_ENHANCEMENT(112),
    VOLUME_BOOST(113),
    CRYSTAL_TALK(114),
    FMD(115),
    IN_EAR(116),
    FIT_TEST(117),
    AI(101),
    CASE_RECORDING(102),
    DANGER_DETECTION(118),
    AUDIO_SHARING(119),
    DUAL_CONNECTION(120),
    LIVE_TRANSLATION(103),
    RING_BUDS(121),
    FW_LOGGING(122),
    FW_ANALYTICS(123),
    LEAKAGE_COMPENSATION(124),
    MAX_VOLUME_PROTECTION(125),
    /* JADX INFO: Fake field, exist only in values array */
    BOOST_VOICE_STRONGLY(126),
    CONVERSATION_AWARENESS(127),
    AMBIENT_SOUND(129);

    public static final /* synthetic */ EnumEntries F;
    public final int f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/features/BudsFeature$Companion;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
    }

    static {
        F = EnumEntriesKt.a(budsFeatureArr);
    }

    public BudsFeature(int i) {
        super(str, i);
        this.f = i;
    }

    public static BudsFeature valueOf(String str) {
        return (BudsFeature) Enum.valueOf(BudsFeature.class, str);
    }

    public static BudsFeature[] values() {
        return (BudsFeature[]) E.clone();
    }
}

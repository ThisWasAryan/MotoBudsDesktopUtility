package com.motorola.motobuds.common;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.motorola.motobuds.common.MotoBudsModel[], still in use, count: 1, list:
  (r0v1 com.motorola.motobuds.common.MotoBudsModel[]) from 0x007b: INVOKE (r0v1 com.motorola.motobuds.common.MotoBudsModel[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:124)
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/common/MotoBudsModel;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class MotoBudsModel {
    /* JADX INFO: Fake field, exist only in values array */
    EF10("FLUTE", "XT2441-1", "Flute"),
    /* JADX INFO: Fake field, exist only in values array */
    EF22("GUITAR", "XT2443-1", "Guitar"),
    /* JADX INFO: Fake field, exist only in values array */
    EF35("GUITAR25", "XT2443-1", "Guitar25"),
    /* JADX INFO: Fake field, exist only in values array */
    EF48("OBOE", "XT2545-1", "Oboe"),
    /* JADX INFO: Fake field, exist only in values array */
    EF61("BASS", "XT2641-1", "Bass"),
    /* JADX INFO: Fake field, exist only in values array */
    EF74("UKE", "XT2643-1", "Uke"),
    /* JADX INFO: Fake field, exist only in values array */
    EF87("UKE_FCNT", "RA8001-1", "Uke FCNT"),
    /* JADX INFO: Fake field, exist only in values array */
    EF100("UKE_LITE", "XT2643-2", "Uke Lite"),
    /* JADX INFO: Fake field, exist only in values array */
    EF114("VIOLIN", "XT2645-1", "Violin");

    public static final Companion i = new Companion();
    public static final /* synthetic */ EnumEntries k = EnumEntriesKt.a(new MotoBudsModel[]{new MotoBudsModel("FLUTE", "XT2441-1", "Flute"), new MotoBudsModel("GUITAR", "XT2443-1", "Guitar"), new MotoBudsModel("GUITAR25", "XT2443-1", "Guitar25"), new MotoBudsModel("OBOE", "XT2545-1", "Oboe"), new MotoBudsModel("BASS", "XT2641-1", "Bass"), new MotoBudsModel("UKE", "XT2643-1", "Uke"), new MotoBudsModel("UKE_FCNT", "RA8001-1", "Uke FCNT"), new MotoBudsModel("UKE_LITE", "XT2643-2", "Uke Lite"), new MotoBudsModel("VIOLIN", "XT2645-1", "Violin")});
    public final String f;
    public final String g;
    public final int h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/common/MotoBudsModel$Companion;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
    }

    static {
    }

    public MotoBudsModel(String str, String str2, String str3) {
        super(str, i);
        this.f = str2;
        this.g = str3;
        this.h = i;
    }

    public static MotoBudsModel valueOf(String str) {
        return (MotoBudsModel) Enum.valueOf(MotoBudsModel.class, str);
    }

    public static MotoBudsModel[] values() {
        return (MotoBudsModel[]) j.clone();
    }
}

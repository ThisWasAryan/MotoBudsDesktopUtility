package com.motorola.motobuds.common;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.motorola.motobuds.common.AmbientSoundPreset[], still in use, count: 1, list:
  (r0v1 com.motorola.motobuds.common.AmbientSoundPreset[]) from 0x0065: INVOKE (r0v2 kotlin.enums.EnumEntries) = (r0v1 com.motorola.motobuds.common.AmbientSoundPreset[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)] (LINE:102)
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/common/AmbientSoundPreset;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AmbientSoundPreset {
    /* JADX INFO: Fake field, exist only in values array */
    RAIN("rain", R.string.ambient_sound_preset_rain, R.drawable.ic_rain, R.raw.rain),
    /* JADX INFO: Fake field, exist only in values array */
    NIGHT("night", R.string.ambient_sound_preset_night, R.drawable.ic_night, R.raw.night),
    /* JADX INFO: Fake field, exist only in values array */
    OCEAN("ocean", R.string.ambient_sound_preset_ocean, R.drawable.ic_ocean, R.raw.ocean),
    /* JADX INFO: Fake field, exist only in values array */
    FIRE("fire", R.string.ambient_sound_preset_fire, R.drawable.ic_fire, R.raw.fire),
    /* JADX INFO: Fake field, exist only in values array */
    FOREST("forest", R.string.ambient_sound_preset_forest, R.drawable.ic_forest, R.raw.forest);

    public static final Companion j;
    public static final Set k;
    public static final /* synthetic */ EnumEntries m;
    public final String f;
    public final int g;
    public final int h;
    public final int i;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/common/AmbientSoundPreset$Companion;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        EnumEntries enumEntriesA = EnumEntriesKt.a(ambientSoundPresetArr);
        m = enumEntriesA;
        j = new Companion();
        ArrayList arrayList = new ArrayList(CollectionsKt.o(enumEntriesA, 10));
        Iterator it = ((AbstractList) enumEntriesA).iterator();
        while (it.hasNext()) {
            arrayList.add(((AmbientSoundPreset) it.next()).f);
        }
        k = CollectionsKt.o0(arrayList);
    }

    public AmbientSoundPreset(String str, int i, int i2, int i3) {
        super(str, i);
        this.f = str;
        this.g = i;
        this.h = i2;
        this.i = i3;
    }

    public static AmbientSoundPreset valueOf(String str) {
        return (AmbientSoundPreset) Enum.valueOf(AmbientSoundPreset.class, str);
    }

    public static AmbientSoundPreset[] values() {
        return (AmbientSoundPreset[]) l.clone();
    }
}

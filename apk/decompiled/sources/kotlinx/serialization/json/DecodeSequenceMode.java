package kotlinx.serialization.json;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.ExperimentalSerializationApi;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/json/DecodeSequenceMode;", "", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@ExperimentalSerializationApi
public final class DecodeSequenceMode {
    public static final DecodeSequenceMode f;
    public static final DecodeSequenceMode g;
    public static final DecodeSequenceMode h;
    public static final /* synthetic */ DecodeSequenceMode[] i;
    public static final /* synthetic */ EnumEntries j;

    static {
        DecodeSequenceMode decodeSequenceMode = new DecodeSequenceMode("WHITESPACE_SEPARATED", 0);
        f = decodeSequenceMode;
        DecodeSequenceMode decodeSequenceMode2 = new DecodeSequenceMode("ARRAY_WRAPPED", 1);
        g = decodeSequenceMode2;
        DecodeSequenceMode decodeSequenceMode3 = new DecodeSequenceMode("AUTO_DETECT", 2);
        h = decodeSequenceMode3;
        DecodeSequenceMode[] decodeSequenceModeArr = {decodeSequenceMode, decodeSequenceMode2, decodeSequenceMode3};
        i = decodeSequenceModeArr;
        j = EnumEntriesKt.a(decodeSequenceModeArr);
    }

    public static DecodeSequenceMode valueOf(String str) {
        return (DecodeSequenceMode) Enum.valueOf(DecodeSequenceMode.class, str);
    }

    public static DecodeSequenceMode[] values() {
        return (DecodeSequenceMode[]) i.clone();
    }
}

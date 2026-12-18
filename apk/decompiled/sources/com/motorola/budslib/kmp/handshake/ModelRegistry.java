package com.motorola.budslib.kmp.handshake;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsSecurity;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/handshake/ModelRegistry;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ModelRegistry {
    public static final LinkedHashMap a = new LinkedHashMap();

    static {
        a(new ModelMetadata("0x1A2901", BudsSecurity.a("GGJg6n40nNd8ZJFqldxDRHJ/EdF4XIgltKIc+2GPvAkhQY2Lc/DlMqoxLDsyudnu9Z6WbA7gosW0lu1cZlrB5Q==")));
        a(new ModelMetadata("0x1A2B01", BudsSecurity.a("PaoUPBUSHMLRNvPekcZCa2HIiDo2C0eVOXxMDjtT8FbAv5Lybv9EUGAXpme5U32853w/WWyydZx+jj+eCvaOMw==")));
        a(new ModelMetadata("0x1A2B02", BudsSecurity.a("2ipmGQjwuWq57W8UAZWYTH7rCbZpprDUPzTl8KcPK2tnYXN4U8miX/GwAlmMYjBFHkeb64Z+gr/FRfVjZumMcw==")));
        a(new ModelMetadata("0x1A2D01", BudsSecurity.a("K8NbVcTjQ4l5FjzGctw8Fs0+SWddpxmRC4q/Tw0MH1RVTl+nr7ls9LQbxZEU2xbs/bmwNl12gmg2Sekbu/nZmg==")));
    }

    public static void a(ModelMetadata modelMetadata) {
        String upperCase = StringsKt.I(StringsKt.I(modelMetadata.a, "0x"), "0X").toUpperCase(Locale.ROOT);
        upperCase.getClass();
        a.put(upperCase, modelMetadata);
    }
}

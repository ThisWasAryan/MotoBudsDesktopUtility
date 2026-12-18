package androidx.appfunctions.internal;

import androidx.annotation.RestrictTo;
import androidx.appfunctions.metadata.AppFunctionSchemaMetadata;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/appfunctions/internal/NullTranslatorSelector;", "Landroidx/appfunctions/internal/TranslatorSelector;", "appfunctions"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@RestrictTo
public final class NullTranslatorSelector implements TranslatorSelector {
    @Override // androidx.appfunctions.internal.TranslatorSelector
    public final void a(AppFunctionSchemaMetadata appFunctionSchemaMetadata) {
        appFunctionSchemaMetadata.getClass();
    }
}

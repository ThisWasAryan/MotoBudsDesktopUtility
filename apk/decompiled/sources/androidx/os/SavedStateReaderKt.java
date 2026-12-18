package androidx.os;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"androidx/savedstate/SavedStateReaderKt__SavedStateReaderKt", "androidx/savedstate/SavedStateReaderKt__SavedStateReader_androidKt"}, k = 4, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class SavedStateReaderKt {
    public static final void a(String str) {
        str.getClass();
        throw new IllegalArgumentException(l.k("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
    }
}

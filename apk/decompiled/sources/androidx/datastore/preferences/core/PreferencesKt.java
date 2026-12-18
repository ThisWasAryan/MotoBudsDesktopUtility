package androidx.datastore.preferences.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.core.DataStore;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"datastore-preferences-core_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class PreferencesKt {
    public static final Object a(DataStore dataStore, Function2 function2, Continuation continuation) {
        return dataStore.a(new PreferencesKt$edit$2(function2, null), continuation);
    }
}

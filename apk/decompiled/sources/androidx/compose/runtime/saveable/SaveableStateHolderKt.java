package androidx.compose.runtime.saveable;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"runtime-saveable_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SaveableStateHolderKt {
    public static final SaveableStateHolder a(Composer composer) {
        composer.e(15454635);
        SaveableStateHolderImpl saveableStateHolderImpl = (SaveableStateHolderImpl) RememberSaveableKt.b(new Object[0], SaveableStateHolderImpl.d, SaveableStateHolderKt$rememberSaveableStateHolder$1.g, composer, 4);
        saveableStateHolderImpl.c = (SaveableStateRegistry) composer.w(SaveableStateRegistryKt.a);
        composer.G();
        return saveableStateHolderImpl;
    }
}

package androidx.os.serialization;

import android.os.Bundle;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.os.serialization.serializers.SavedStateSerializer;
import androidx.os.serialization.serializers.SizeFSerializer;
import androidx.os.serialization.serializers.SizeSerializer;
import defpackage.xb;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.modules.ContextualProvider;
import kotlinx.serialization.modules.SerialModuleImpl;
import kotlinx.serialization.modules.SerializersModuleBuilder;
import kotlinx.serialization.modules.SerializersModuleKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"savedstate_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SavedStateConfigurationKt {
    public static final SerialModuleImpl a;

    static {
        SerializersModuleBuilder serializersModuleBuilder = new SerializersModuleBuilder();
        SerializersModuleBuilder.g(serializersModuleBuilder, Reflection.a(Bundle.class), new ContextualProvider.Argless(SavedStateSerializer.a));
        SerialModuleImpl serialModuleImplF = serializersModuleBuilder.f();
        SerializersModuleBuilder serializersModuleBuilder2 = new SerializersModuleBuilder();
        SerializersModuleBuilder.g(serializersModuleBuilder2, Reflection.a(Size.class), new ContextualProvider.Argless(SizeSerializer.a));
        SerializersModuleBuilder.g(serializersModuleBuilder2, Reflection.a(SizeF.class), new ContextualProvider.Argless(SizeFSerializer.a));
        serializersModuleBuilder2.e(Reflection.a(SparseArray.class), new xb(6));
        SerialModuleImpl serialModuleImplF2 = serializersModuleBuilder2.f();
        SerialModuleImpl serialModuleImpl = SerializersModuleKt.a;
        SerializersModuleBuilder serializersModuleBuilder3 = new SerializersModuleBuilder();
        serialModuleImplF.a(serializersModuleBuilder3);
        serialModuleImplF2.a(serializersModuleBuilder3);
        a = serializersModuleBuilder3.f();
    }
}

package io.ktor.serialization.kotlinx;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.util.reflect.TypeInfo;
import java.nio.charset.Charset;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.io.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.serialization.kotlinx.KotlinxSerializationConverter", f = "KotlinxSerializationConverter.kt", l = {58, 61}, m = "deserialize", v = 1)
final class KotlinxSerializationConverter$deserialize$1 extends ContinuationImpl {
    public Charset i;
    public TypeInfo j;
    public Source k;
    public Iterator l;
    public /* synthetic */ Object m;
    public final /* synthetic */ KotlinxSerializationConverter n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinxSerializationConverter$deserialize$1(KotlinxSerializationConverter kotlinxSerializationConverter, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.n = kotlinxSerializationConverter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Integer.MIN_VALUE;
        return this.n.a(null, null, null, this);
    }
}

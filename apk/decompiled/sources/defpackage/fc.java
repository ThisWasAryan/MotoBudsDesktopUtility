package defpackage;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fc implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ SealedClassSerializer g;

    public /* synthetic */ fc(SealedClassSerializer sealedClassSerializer, int i) {
        this.f = i;
        this.g = sealedClassSerializer;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Unit unit = Unit.a;
        SealedClassSerializer sealedClassSerializer = this.g;
        ClassSerialDescriptorBuilder classSerialDescriptorBuilder = (ClassSerialDescriptorBuilder) obj;
        switch (i) {
            case 0:
                classSerialDescriptorBuilder.getClass();
                classSerialDescriptorBuilder.a("type", StringSerializer.b, false);
                classSerialDescriptorBuilder.a("value", SerialDescriptorsKt.d("kotlinx.serialization.Sealed<" + sealedClassSerializer.a.j() + '>', SerialKind.CONTEXTUAL.a, new SerialDescriptor[0], new fc(sealedClassSerializer, 1)), false);
                break;
            default:
                classSerialDescriptorBuilder.getClass();
                for (Map.Entry entry : sealedClassSerializer.d.entrySet()) {
                    classSerialDescriptorBuilder.a((String) entry.getKey(), ((KSerializer) entry.getValue()).getB(), false);
                }
                break;
        }
        return unit;
    }
}

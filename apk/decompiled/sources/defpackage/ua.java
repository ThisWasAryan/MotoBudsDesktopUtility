package defpackage;

import com.motorola.otalib.db.StatusEntity;
import kotlin.jvm.functions.Function14;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ua implements Function14 {
    @Override // kotlin.jvm.functions.Function14
    public final Object r(Long l, Object obj, String str, Object obj2, Object obj3, String str2, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Number number) {
        return new StatusEntity(l.longValue(), (Long) obj, str, (String) obj2, (String) obj3, str2, (String) obj4, (String) obj5, (String) obj6, (String) obj7, (String) obj8, (String) obj9, (String) obj10, ((Long) number).longValue());
    }
}

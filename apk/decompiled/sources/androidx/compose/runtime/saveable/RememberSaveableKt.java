package androidx.compose.runtime.saveable;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotMutableState;
import defpackage.j;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"runtime-saveable_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RememberSaveableKt {
    public static final MutableState a(Object[] objArr, final Saver saver, Function0 function0, Composer composer) {
        composer.e(-202053668);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        saver.getClass();
        Function2<SaverScope, MutableState<Object>, MutableState<Object>> function2 = new Function2<SaverScope, MutableState<Object>, MutableState<Object>>() { // from class: androidx.compose.runtime.saveable.RememberSaveableKt$mutableStateSaver$1$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SaverScope saverScope = (SaverScope) obj;
                MutableState mutableState = (MutableState) obj2;
                if (!(mutableState instanceof SnapshotMutableState)) {
                    j.x("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
                    return null;
                }
                Object objB = saver.b(saverScope, mutableState.getF());
                if (objB == null) {
                    return null;
                }
                SnapshotMutationPolicy g = ((SnapshotMutableState) mutableState).getG();
                g.getClass();
                return SnapshotStateKt.e(objB, g);
            }
        };
        Function1<MutableState<Object>, MutableState<Object>> function1 = new Function1<MutableState<Object>, MutableState<Object>>() { // from class: androidx.compose.runtime.saveable.RememberSaveableKt$mutableStateSaver$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                MutableState mutableState = (MutableState) obj;
                Object objA = null;
                if (!(mutableState instanceof SnapshotMutableState)) {
                    j.x("Failed requirement.");
                    return null;
                }
                if (mutableState.getF() != null) {
                    Object f = mutableState.getF();
                    f.getClass();
                    objA = saver.a(f);
                }
                SnapshotMutationPolicy g = ((SnapshotMutableState) mutableState).getG();
                g.getClass();
                return SnapshotStateKt.e(objA, g);
            }
        };
        SaverKt$Saver$1 saverKt$Saver$1 = SaverKt.a;
        MutableState mutableState = (MutableState) b(objArrCopyOf, new SaverKt$Saver$1(function1, function2), function0, composer, 0);
        composer.G();
        return mutableState;
    }

    public static final Object b(Object[] objArr, Saver saver, Function0 function0, Composer composer, int i) {
        Object[] objArr2;
        Object objC;
        composer.e(441892779);
        if ((i & 2) != 0) {
            saver = SaverKt.a;
        }
        final Saver saver2 = saver;
        int p = composer.getP();
        CharsKt.b(36);
        final String string = Integer.toString(p, 36);
        string.getClass();
        saver2.getClass();
        final SaveableStateRegistry saveableStateRegistry = (SaveableStateRegistry) composer.w(SaveableStateRegistryKt.a);
        composer.e(-492369756);
        Object objF = composer.f();
        if (objF == Composer.Companion.a) {
            Object objA = (saveableStateRegistry == null || (objC = saveableStateRegistry.c(string)) == null) ? null : saver2.a(objC);
            if (objA == null) {
                objA = function0.invoke();
            }
            objArr2 = objArr;
            SaveableHolder saveableHolder = new SaveableHolder(saver2, saveableStateRegistry, string, objA, objArr2);
            composer.C(saveableHolder);
            objF = saveableHolder;
        } else {
            objArr2 = objArr;
        }
        composer.G();
        final SaveableHolder saveableHolder2 = (SaveableHolder) objF;
        Object objInvoke = Arrays.equals(objArr2, saveableHolder2.j) ? saveableHolder2.i : null;
        if (objInvoke == null) {
            objInvoke = function0.invoke();
        }
        final Object obj = objInvoke;
        final Object[] objArr3 = objArr2;
        composer.J(new Function0<Unit>() { // from class: androidx.compose.runtime.saveable.RememberSaveableKt$rememberSaveable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z;
                SaveableHolder saveableHolder3 = saveableHolder2;
                SaveableStateRegistry saveableStateRegistry2 = saveableHolder3.g;
                SaveableStateRegistry saveableStateRegistry3 = saveableStateRegistry;
                boolean z2 = true;
                if (saveableStateRegistry2 != saveableStateRegistry3) {
                    saveableHolder3.g = saveableStateRegistry3;
                    z = true;
                } else {
                    z = false;
                }
                String str = saveableHolder3.h;
                String str2 = string;
                if (Intrinsics.a(str, str2)) {
                    z2 = z;
                } else {
                    saveableHolder3.h = str2;
                }
                saveableHolder3.f = saver2;
                saveableHolder3.i = obj;
                saveableHolder3.j = objArr3;
                SaveableStateRegistry.Entry entry = saveableHolder3.k;
                if (entry != null && z2) {
                    entry.a();
                    saveableHolder3.k = null;
                    saveableHolder3.e();
                }
                return Unit.a;
            }
        });
        composer.G();
        return obj;
    }
}

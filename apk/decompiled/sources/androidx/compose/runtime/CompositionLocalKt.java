package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import defpackage.e3;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"runtime_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CompositionLocalKt {
    /* JADX WARN: Code duplicated, block: B:34:0x009d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(final ProvidedValue providedValue, final Function2 function2, Composer composer, final int i) {
        State state;
        PersistentCompositionLocalMap persistentCompositionLocalMapG1;
        boolean z;
        RecomposeScopeImpl recomposeScopeImplV;
        ComposerImpl composerImplO = composer.o(-1350970552);
        IntStack intStack = composerImplO.w;
        PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
        composerImplO.o0(201, ComposerKt.b);
        Object objF = composerImplO.f();
        if (Intrinsics.a(objF, Composer.Companion.a)) {
            state = null;
        } else {
            objF.getClass();
            state = (State) objF;
        }
        ProvidableCompositionLocal providableCompositionLocal = providedValue.a;
        State stateA = providableCompositionLocal.a(providedValue.b, state);
        boolean zEquals = stateA.equals(state);
        if (!zEquals) {
            composerImplO.C(stateA);
        }
        if (!composerImplO.O) {
            SlotReader slotReader = composerImplO.F;
            Object objB = slotReader.b(slotReader.b, slotReader.g);
            objB.getClass();
            PersistentCompositionLocalMap persistentCompositionLocalMap = (PersistentCompositionLocalMap) objB;
            persistentCompositionLocalMapG1 = (!(composerImplO.r() && zEquals) && (providedValue.c || !persistentCompositionLocalMapO.containsKey(providableCompositionLocal))) ? persistentCompositionLocalMapO.G1(providableCompositionLocal, stateA) : persistentCompositionLocalMap;
            if (composerImplO.x || persistentCompositionLocalMap != persistentCompositionLocalMapG1) {
                z = true;
            }
            if (z && !composerImplO.O) {
                composerImplO.h0(persistentCompositionLocalMapG1);
            }
            intStack.b(composerImplO.v ? 1 : 0);
            composerImplO.v = z;
            composerImplO.J = persistentCompositionLocalMapG1;
            composerImplO.m0(202, 0, ComposerKt.c, persistentCompositionLocalMapG1);
            e3.u((i >> 3) & 14, function2, composerImplO, false, false);
            composerImplO.v = intStack.a() != 0;
            composerImplO.J = null;
            recomposeScopeImplV = composerImplO.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.CompositionLocalKt$CompositionLocalProvider$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        int iA = RecomposeScopeImplKt.a(i | 1);
                        CompositionLocalKt.a(providedValue, function2, (Composer) obj, iA);
                        return Unit.a;
                    }
                };
            }
        }
        persistentCompositionLocalMapG1 = persistentCompositionLocalMapO.G1(providableCompositionLocal, stateA);
        composerImplO.I = true;
        z = false;
        if (z) {
            composerImplO.h0(persistentCompositionLocalMapG1);
        }
        intStack.b(composerImplO.v ? 1 : 0);
        composerImplO.v = z;
        composerImplO.J = persistentCompositionLocalMapG1;
        composerImplO.m0(202, 0, ComposerKt.c, persistentCompositionLocalMapG1);
        e3.u((i >> 3) & 14, function2, composerImplO, false, false);
        composerImplO.v = intStack.a() != 0;
        composerImplO.J = null;
        recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.CompositionLocalKt$CompositionLocalProvider$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    CompositionLocalKt.a(providedValue, function2, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void b(final ProvidedValue[] providedValueArr, final Function2 function2, Composer composer, final int i) {
        PersistentCompositionLocalMap persistentCompositionLocalMapBuild;
        boolean z;
        RecomposeScopeImpl recomposeScopeImplV;
        ComposerImpl composerImplO = composer.o(-1390796515);
        IntStack intStack = composerImplO.w;
        PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
        composerImplO.o0(201, ComposerKt.b);
        boolean z2 = composerImplO.O;
        OpaqueKey opaqueKey = ComposerKt.d;
        if (z2) {
            Map mapB = CompositionLocalMapKt.b(providedValueArr, persistentCompositionLocalMapO, PersistentCompositionLocalHashMap.k);
            PersistentCompositionLocalHashMap.Builder builder = persistentCompositionLocalMapO.builder();
            builder.putAll(mapB);
            persistentCompositionLocalMapBuild = builder.build();
            composerImplO.o0(204, opaqueKey);
            composerImplO.c0();
            composerImplO.y0(persistentCompositionLocalMapBuild);
            composerImplO.c0();
            composerImplO.y0(mapB);
            composerImplO.T(false);
            composerImplO.I = true;
        } else {
            SlotReader slotReader = composerImplO.F;
            Object objG = slotReader.g(slotReader.g, 0);
            objG.getClass();
            PersistentCompositionLocalMap persistentCompositionLocalMap = (PersistentCompositionLocalMap) objG;
            SlotReader slotReader2 = composerImplO.F;
            Object objG2 = slotReader2.g(slotReader2.g, 1);
            objG2.getClass();
            PersistentCompositionLocalMap persistentCompositionLocalMap2 = (PersistentCompositionLocalMap) objG2;
            Map mapB2 = CompositionLocalMapKt.b(providedValueArr, persistentCompositionLocalMapO, persistentCompositionLocalMap2);
            if (!composerImplO.r() || composerImplO.x || !persistentCompositionLocalMap2.equals(mapB2)) {
                PersistentCompositionLocalHashMap.Builder builder2 = persistentCompositionLocalMapO.builder();
                builder2.putAll(mapB2);
                persistentCompositionLocalMapBuild = builder2.build();
                composerImplO.o0(204, opaqueKey);
                composerImplO.c0();
                composerImplO.y0(persistentCompositionLocalMapBuild);
                composerImplO.c0();
                composerImplO.y0(mapB2);
                composerImplO.T(false);
                if (composerImplO.x || !Intrinsics.a(persistentCompositionLocalMapBuild, persistentCompositionLocalMap)) {
                    z = true;
                }
                if (z && !composerImplO.O) {
                    composerImplO.h0(persistentCompositionLocalMapBuild);
                }
                intStack.b(composerImplO.v ? 1 : 0);
                composerImplO.v = z;
                composerImplO.J = persistentCompositionLocalMapBuild;
                composerImplO.m0(202, 0, ComposerKt.c, persistentCompositionLocalMapBuild);
                e3.u((i >> 3) & 14, function2, composerImplO, false, false);
                composerImplO.v = intStack.a() != 0;
                composerImplO.J = null;
                recomposeScopeImplV = composerImplO.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.CompositionLocalKt$CompositionLocalProvider$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            ProvidedValue[] providedValueArr2 = providedValueArr;
                            ProvidedValue[] providedValueArr3 = (ProvidedValue[]) Arrays.copyOf(providedValueArr2, providedValueArr2.length);
                            int iA = RecomposeScopeImplKt.a(i | 1);
                            CompositionLocalKt.b(providedValueArr3, function2, (Composer) obj, iA);
                            return Unit.a;
                        }
                    };
                }
            }
            composerImplO.l = composerImplO.F.l() + composerImplO.l;
            persistentCompositionLocalMapBuild = persistentCompositionLocalMap;
        }
        z = false;
        if (z) {
            composerImplO.h0(persistentCompositionLocalMapBuild);
        }
        intStack.b(composerImplO.v ? 1 : 0);
        composerImplO.v = z;
        composerImplO.J = persistentCompositionLocalMapBuild;
        composerImplO.m0(202, 0, ComposerKt.c, persistentCompositionLocalMapBuild);
        e3.u((i >> 3) & 14, function2, composerImplO, false, false);
        composerImplO.v = intStack.a() != 0;
        composerImplO.J = null;
        recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.CompositionLocalKt$CompositionLocalProvider$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    ProvidedValue[] providedValueArr2 = providedValueArr;
                    ProvidedValue[] providedValueArr3 = (ProvidedValue[]) Arrays.copyOf(providedValueArr2, providedValueArr2.length);
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    CompositionLocalKt.b(providedValueArr3, function2, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }
}

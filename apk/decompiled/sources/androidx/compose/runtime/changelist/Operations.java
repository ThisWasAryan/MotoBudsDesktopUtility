package androidx.compose.runtime.changelist;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.RememberManager;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.h9;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$4;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$5;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$6;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$7;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/runtime/changelist/Operations;", "Landroidx/compose/runtime/changelist/OperationsDebugStringFormattable;", "Companion", "OpIterator", "WriteScope", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Operations implements OperationsDebugStringFormattable {
    public int b;
    public int d;
    public int f;
    public int g;
    public int h;
    public Operation[] a = new Operation[16];
    public int[] c = new int[16];
    public Object[] e = new Object[16];

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Landroidx/compose/runtime/changelist/Operations$Companion;", "", "", "InitialCapacity", "I", "MaxResizeAmount", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/changelist/Operations$OpIterator;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public final class OpIterator implements OperationArgContainer {
        public int a;
        public int b;
        public int c;

        public OpIterator() {
        }

        public final int a(int i) {
            return Operations.this.c[this.b + i];
        }

        public final Object b(int i) {
            return Operations.this.e[this.c + i];
        }

        public final boolean c() {
            int i = this.a;
            Operations operations = Operations.this;
            if (i >= operations.b) {
                return false;
            }
            Operation operation = operations.a[i];
            operation.getClass();
            this.b += operation.a;
            this.c += operation.b;
            int i2 = this.a + 1;
            this.a = i2;
            return i2 < operations.b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087@\u0018\u00002\u00020\u0001\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/runtime/changelist/Operations$WriteScope;", "", "stack", "Landroidx/compose/runtime/changelist/Operations;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @JvmInline
    public static final class WriteScope {
        public static final void a(Operations operations, int i, int i2) {
            int i3 = 1 << i;
            int i4 = operations.g;
            if ((i4 & i3) != 0) {
                h9.g("Already pushed argument ".concat(operations.h().b(i)));
            } else {
                operations.g = i3 | i4;
                operations.c[(operations.d - operations.h().a) + i] = i2;
            }
        }

        public static final void b(Operations operations, int i, Object obj) {
            int i2 = 1 << i;
            int i3 = operations.h;
            if ((i3 & i2) != 0) {
                h9.g("Already pushed argument ".concat(operations.h().c(i)));
            } else {
                operations.h = i2 | i3;
                operations.e[(operations.f - operations.h().b) + i] = obj;
            }
        }

        public final boolean equals(Object obj) {
            return (obj instanceof WriteScope) && Intrinsics.a(null, null);
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            return "WriteScope(stack=null)";
        }
    }

    public static final int b(Operations operations, int i) {
        operations.getClass();
        if (i == 0) {
            return 0;
        }
        return (-1) >>> (32 - i);
    }

    @Override // androidx.compose.runtime.changelist.OperationsDebugStringFormattable
    public final String a(String str) {
        StringBuilder sb = new StringBuilder();
        if (g()) {
            OpIterator opIterator = new OpIterator();
            int i = 1;
            while (true) {
                sb.append(str);
                int i2 = i + 1;
                sb.append(i);
                sb.append(". ");
                Operation operation = Operations.this.a[opIterator.a];
                operation.getClass();
                int i3 = operation.b;
                int i4 = operation.a;
                String string = "";
                if (i4 == 0 && i3 == 0) {
                    String strJ = Reflection.a(operation.getClass()).j();
                    if (strJ != null) {
                        string = strJ;
                    }
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    String strJ2 = Reflection.a(operation.getClass()).j();
                    sb2.append(strJ2 != null ? strJ2 : "");
                    sb2.append('(');
                    String strConcat = str.concat("    ");
                    boolean z = true;
                    for (int i5 = 0; i5 < i4; i5++) {
                        String strB = operation.b(i5);
                        if (z) {
                            z = false;
                        } else {
                            sb2.append(", ");
                        }
                        sb2.append('\n');
                        sb2.append(strConcat);
                        sb2.append(strB);
                        sb2.append(" = ");
                        sb2.append(opIterator.a(i5));
                    }
                    for (int i6 = 0; i6 < i3; i6++) {
                        String strC = operation.c(i6);
                        if (z) {
                            z = false;
                        } else {
                            sb2.append(", ");
                        }
                        sb2.append('\n');
                        sb2.append(strConcat);
                        sb2.append(strC);
                        sb2.append(" = ");
                        sb2.append(e(opIterator.b(i6), strConcat));
                    }
                    sb2.append('\n');
                    sb2.append(str);
                    sb2.append(")");
                    string = sb2.toString();
                }
                sb.append(string);
                sb.append('\n');
                if (!opIterator.c()) {
                    break;
                }
                i = i2;
            }
        }
        return sb.toString();
    }

    public final void c() {
        this.b = 0;
        this.d = 0;
        Arrays.fill(this.e, 0, this.f, (Object) null);
        this.f = 0;
    }

    public final void d(Applier applier, SlotWriter slotWriter, RememberManager rememberManager) {
        if (g()) {
            OpIterator opIterator = new OpIterator();
            do {
                Operation operation = Operations.this.a[opIterator.a];
                operation.getClass();
                operation.a(opIterator, applier, slotWriter, rememberManager);
            } while (opIterator.c());
        }
        c();
    }

    public final String e(Object obj, String str) {
        if (obj == null) {
            return "null";
        }
        boolean z = obj instanceof Object[];
        Iterable arraysKt___ArraysKt$asIterable$$inlined$Iterable$7 = EmptyList.f;
        if (z) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length != 0) {
                arraysKt___ArraysKt$asIterable$$inlined$Iterable$7 = new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1(objArr);
            }
            return k(arraysKt___ArraysKt$asIterable$$inlined$Iterable$7, str);
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            if (iArr.length != 0) {
                arraysKt___ArraysKt$asIterable$$inlined$Iterable$7 = new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$4(iArr);
            }
            return k(arraysKt___ArraysKt$asIterable$$inlined$Iterable$7, str);
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            if (jArr.length != 0) {
                arraysKt___ArraysKt$asIterable$$inlined$Iterable$7 = new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$5(jArr);
            }
            return k(arraysKt___ArraysKt$asIterable$$inlined$Iterable$7, str);
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            if (fArr.length != 0) {
                arraysKt___ArraysKt$asIterable$$inlined$Iterable$7 = new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$6(fArr);
            }
            return k(arraysKt___ArraysKt$asIterable$$inlined$Iterable$7, str);
        }
        if (!(obj instanceof double[])) {
            if (obj instanceof Iterable) {
                return k((Iterable) obj, str);
            }
            return obj instanceof OperationsDebugStringFormattable ? ((OperationsDebugStringFormattable) obj).a(str) : obj.toString();
        }
        double[] dArr = (double[]) obj;
        if (dArr.length != 0) {
            arraysKt___ArraysKt$asIterable$$inlined$Iterable$7 = new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$7(dArr);
        }
        return k(arraysKt___ArraysKt$asIterable$$inlined$Iterable$7, str);
    }

    public final boolean f() {
        return this.b == 0;
    }

    public final boolean g() {
        return this.b != 0;
    }

    public final Operation h() {
        Operation operation = this.a[this.b - 1];
        operation.getClass();
        return operation;
    }

    public final void i(Operation operation) {
        int i = operation.a;
        int i2 = operation.b;
        if (i == 0 && i2 == 0) {
            j(operation);
            return;
        }
        throw new IllegalArgumentException(("Cannot push " + operation + " without arguments because it expects " + i + " ints and " + i2 + " objects.").toString());
    }

    public final void j(Operation operation) {
        this.g = 0;
        this.h = 0;
        int i = this.b;
        Operation[] operationArr = this.a;
        if (i == operationArr.length) {
            this.a = (Operation[]) Arrays.copyOf(operationArr, i + (i > 1024 ? 1024 : i));
        }
        int i2 = this.d;
        int i3 = operation.a;
        int i4 = operation.b;
        int i5 = i2 + i3;
        int[] iArr = this.c;
        int length = iArr.length;
        if (i5 > length) {
            int i6 = length + (length > 1024 ? 1024 : length);
            if (i6 >= i5) {
                i5 = i6;
            }
            this.c = Arrays.copyOf(iArr, i5);
        }
        int i7 = this.f + i4;
        Object[] objArr = this.e;
        int length2 = objArr.length;
        if (i7 > length2) {
            int i8 = length2 + (length2 <= 1024 ? length2 : 1024);
            if (i8 >= i7) {
                i7 = i8;
            }
            this.e = Arrays.copyOf(objArr, i7);
        }
        Operation[] operationArr2 = this.a;
        int i9 = this.b;
        this.b = i9 + 1;
        operationArr2[i9] = operation;
        this.d += operation.a;
        this.f += i4;
    }

    public final String k(Iterable iterable, final String str) {
        return CollectionsKt.D(iterable, ", ", "[", "]", new Function1<Object, CharSequence>() { // from class: androidx.compose.runtime.changelist.Operations$toCollectionString$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                return this.g.e(obj, str);
            }
        }, 24);
    }
}

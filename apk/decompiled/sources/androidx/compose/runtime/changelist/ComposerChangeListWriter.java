package androidx.compose.runtime.changelist;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.IntStack;
import androidx.compose.runtime.MovableContentState;
import androidx.compose.runtime.MovableContentStateReference;
import androidx.compose.runtime.SlotReader;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.e3;
import defpackage.h9;
import defpackage.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/changelist/ComposerChangeListWriter;", "", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ComposerChangeListWriter {
    public final ComposerImpl a;
    public ChangeList b;
    public boolean c;
    public int f;
    public int g;
    public int l;
    public final IntStack d = new IntStack();
    public boolean e = true;
    public final Stack h = new Stack();
    public int i = -1;
    public int j = -1;
    public int k = -1;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/runtime/changelist/ComposerChangeListWriter$Companion;", "", "", "invalidGroupLocation", "I", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public ComposerChangeListWriter(ComposerImpl composerImpl, ChangeList changeList) {
        this.a = composerImpl;
        this.b = changeList;
    }

    public final void a(ArrayList arrayList, IntRef intRef) {
        ChangeList changeList = this.b;
        changeList.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        Operations operations = changeList.a;
        Operation.CopyNodesToNewAnchorLocation copyNodesToNewAnchorLocation = Operation.CopyNodesToNewAnchorLocation.c;
        int i = copyNodesToNewAnchorLocation.b;
        int i2 = copyNodesToNewAnchorLocation.a;
        operations.j(copyNodesToNewAnchorLocation);
        Operations.WriteScope.b(operations, 1, arrayList);
        Operations.WriteScope.b(operations, 0, intRef);
        if (operations.g == Operations.b(operations, i2) && operations.h == Operations.b(operations, i)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (((1 << i4) & operations.g) != 0) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(copyNodesToNewAnchorLocation.b(i4));
                i3++;
            }
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        int i5 = 0;
        for (int i6 = 0; i6 < i; i6++) {
            if (((1 << i6) & operations.h) != 0) {
                if (i3 > 0) {
                    sb2.append(", ");
                }
                sb2.append(copyNodesToNewAnchorLocation.c(i6));
                i5++;
            }
        }
        String string2 = sb2.toString();
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(copyNodesToNewAnchorLocation);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i3);
        sb3.append(" int arguments (");
        e3.B(sb3, string, ") and ", i5, " object arguments (");
        h9.g(l.p(sb3, string2, ")."));
    }

    public final void b(MovableContentState movableContentState, CompositionContext compositionContext, MovableContentStateReference movableContentStateReference, MovableContentStateReference movableContentStateReference2) {
        Operations operations = this.b.a;
        Operation.CopySlotTableToAnchorLocation copySlotTableToAnchorLocation = Operation.CopySlotTableToAnchorLocation.c;
        int i = copySlotTableToAnchorLocation.b;
        operations.j(copySlotTableToAnchorLocation);
        Operations.WriteScope.b(operations, 0, movableContentState);
        Operations.WriteScope.b(operations, 1, compositionContext);
        Operations.WriteScope.b(operations, 3, movableContentStateReference2);
        Operations.WriteScope.b(operations, 2, movableContentStateReference);
        int i2 = operations.g;
        int i3 = copySlotTableToAnchorLocation.a;
        if (i2 == Operations.b(operations, i3) && operations.h == Operations.b(operations, i)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            if (((1 << i5) & operations.g) != 0) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(copySlotTableToAnchorLocation.b(i5));
                i4++;
            }
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < i; i7++) {
            if (((1 << i7) & operations.h) != 0) {
                if (i4 > 0) {
                    sb2.append(", ");
                }
                sb2.append(copySlotTableToAnchorLocation.c(i7));
                i6++;
            }
        }
        String string2 = sb2.toString();
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(copySlotTableToAnchorLocation);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i4);
        sb3.append(" int arguments (");
        e3.B(sb3, string, ") and ", i6, " object arguments (");
        h9.g(l.p(sb3, string2, ")."));
    }

    public final void c(IntRef intRef, Anchor anchor) {
        f();
        Operations operations = this.b.a;
        Operation.DetermineMovableContentNodeIndex determineMovableContentNodeIndex = Operation.DetermineMovableContentNodeIndex.c;
        int i = determineMovableContentNodeIndex.b;
        operations.j(determineMovableContentNodeIndex);
        Operations.WriteScope.b(operations, 0, intRef);
        Operations.WriteScope.b(operations, 1, anchor);
        int i2 = operations.g;
        int i3 = determineMovableContentNodeIndex.a;
        if (i2 == Operations.b(operations, i3) && operations.h == Operations.b(operations, i)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            if (((1 << i5) & operations.g) != 0) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(determineMovableContentNodeIndex.b(i5));
                i4++;
            }
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < i; i7++) {
            if (((1 << i7) & operations.h) != 0) {
                if (i4 > 0) {
                    sb2.append(", ");
                }
                sb2.append(determineMovableContentNodeIndex.c(i7));
                i6++;
            }
        }
        String string2 = sb2.toString();
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(determineMovableContentNodeIndex);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i4);
        sb3.append(" int arguments (");
        e3.B(sb3, string, ") and ", i6, " object arguments (");
        h9.g(l.p(sb3, string2, ")."));
    }

    public final void d(ChangeList changeList, IntRef intRef) {
        ChangeList changeList2 = this.b;
        changeList2.getClass();
        if (changeList.a.g()) {
            Operations operations = changeList2.a;
            Operation.ApplyChangeList applyChangeList = Operation.ApplyChangeList.c;
            int i = applyChangeList.b;
            int i2 = applyChangeList.a;
            operations.j(applyChangeList);
            Operations.WriteScope.b(operations, 0, changeList);
            Operations.WriteScope.b(operations, 1, intRef);
            if (operations.g == Operations.b(operations, i2) && operations.h == Operations.b(operations, i)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                if (((1 << i4) & operations.g) != 0) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    sb.append(applyChangeList.b(i4));
                    i3++;
                }
            }
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                if (((1 << i6) & operations.h) != 0) {
                    if (i3 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(applyChangeList.c(i6));
                    i5++;
                }
            }
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(applyChangeList);
            sb3.append(". Not all arguments were provided. Missing ");
            sb3.append(i3);
            sb3.append(" int arguments (");
            e3.B(sb3, string, ") and ", i5, " object arguments (");
            h9.g(l.p(sb3, string2, ")."));
        }
    }

    public final void e() {
        Stack stack = this.h;
        if (stack.a.isEmpty()) {
            this.g++;
        } else {
            ArrayList arrayList = stack.a;
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void f() {
        int i = this.g;
        int i2 = 1;
        int i3 = 0;
        if (i > 0) {
            Operations operations = this.b.a;
            Operation.Ups ups = Operation.Ups.c;
            int i4 = ups.b;
            operations.j(ups);
            Operations.WriteScope.a(operations, 0, i);
            int i5 = operations.g;
            int i6 = ups.a;
            if (i5 != Operations.b(operations, i6) || operations.h != Operations.b(operations, i4)) {
                StringBuilder sb = new StringBuilder();
                int i7 = 0;
                int i8 = 0;
                while (i7 < i6) {
                    int i9 = i2;
                    if (((i2 << i7) & operations.g) != 0) {
                        if (i8 > 0) {
                            sb.append(", ");
                        }
                        sb.append(ups.b(i7));
                        i8++;
                    }
                    i7++;
                    i2 = i9;
                }
                int i10 = i2;
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder();
                int i11 = 0;
                while (i3 < i4) {
                    int i12 = i4;
                    if ((operations.h & (i10 << i3)) != 0) {
                        if (i8 > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(ups.c(i3));
                        i11++;
                    }
                    i3++;
                    i4 = i12;
                }
                String string2 = sb2.toString();
                StringBuilder sb3 = new StringBuilder("Error while pushing ");
                sb3.append(ups);
                sb3.append(". Not all arguments were provided. Missing ");
                sb3.append(i8);
                sb3.append(" int arguments (");
                e3.B(sb3, string, ") and ", i11, " object arguments (");
                h9.g(l.p(sb3, string2, ")."));
                return;
            }
            this.g = 0;
        }
        Stack stack = this.h;
        ArrayList arrayList = stack.a;
        ArrayList arrayList2 = stack.a;
        if (arrayList.isEmpty()) {
            return;
        }
        ChangeList changeList = this.b;
        int size = arrayList2.size();
        Object[] objArr = new Object[size];
        for (int i13 = 0; i13 < size; i13++) {
            objArr[i13] = arrayList2.get(i13);
        }
        changeList.getClass();
        if (size != 0) {
            Operations operations2 = changeList.a;
            Operation.Downs downs = Operation.Downs.c;
            int i14 = downs.b;
            int i15 = downs.a;
            operations2.j(downs);
            Operations.WriteScope.b(operations2, 0, objArr);
            if (operations2.g != Operations.b(operations2, i15) || operations2.h != Operations.b(operations2, i14)) {
                StringBuilder sb4 = new StringBuilder();
                int i16 = 0;
                for (int i17 = 0; i17 < i15; i17++) {
                    if ((operations2.g & (1 << i17)) != 0) {
                        if (i16 > 0) {
                            sb4.append(", ");
                        }
                        sb4.append(downs.b(i17));
                        i16++;
                    }
                }
                String string3 = sb4.toString();
                StringBuilder sb5 = new StringBuilder();
                int i18 = 0;
                int i19 = 0;
                while (i18 < i14) {
                    int i20 = i14;
                    if ((operations2.h & (1 << i18)) != 0) {
                        if (i16 > 0) {
                            sb5.append(", ");
                        }
                        sb5.append(downs.c(i18));
                        i19++;
                    }
                    i18++;
                    i14 = i20;
                }
                String string4 = sb5.toString();
                StringBuilder sb6 = new StringBuilder("Error while pushing ");
                sb6.append(downs);
                sb6.append(". Not all arguments were provided. Missing ");
                sb6.append(i16);
                sb6.append(" int arguments (");
                e3.B(sb6, string3, ") and ", i19, " object arguments (");
                h9.g(l.p(sb6, string4, ")."));
                return;
            }
        }
        arrayList2.clear();
    }

    public final void g() {
        int i = this.l;
        if (i > 0) {
            int i2 = this.i;
            int i3 = 1;
            if (i2 >= 0) {
                f();
                Operations operations = this.b.a;
                Operation.RemoveNode removeNode = Operation.RemoveNode.c;
                int i4 = removeNode.b;
                operations.j(removeNode);
                Operations.WriteScope.a(operations, 0, i2);
                Operations.WriteScope.a(operations, 1, i);
                int i5 = operations.g;
                int i6 = removeNode.a;
                if (i5 != Operations.b(operations, i6) || operations.h != Operations.b(operations, i4)) {
                    StringBuilder sb = new StringBuilder();
                    int i7 = 0;
                    int i8 = 0;
                    while (i7 < i6) {
                        int i9 = i3;
                        if ((operations.g & (i3 << i7)) != 0) {
                            if (i8 > 0) {
                                sb.append(", ");
                            }
                            sb.append(removeNode.b(i7));
                            i8++;
                        }
                        i7++;
                        i3 = i9;
                    }
                    int i10 = i3;
                    String string = sb.toString();
                    StringBuilder sb2 = new StringBuilder();
                    int i11 = 0;
                    for (int i12 = 0; i12 < i4; i12++) {
                        if (((i10 << i12) & operations.h) != 0) {
                            if (i8 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(removeNode.c(i12));
                            i11++;
                        }
                    }
                    String string2 = sb2.toString();
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(removeNode);
                    sb3.append(". Not all arguments were provided. Missing ");
                    sb3.append(i8);
                    sb3.append(" int arguments (");
                    e3.B(sb3, string, ") and ", i11, " object arguments (");
                    h9.g(l.p(sb3, string2, ")."));
                    return;
                }
                this.i = -1;
            } else {
                int i13 = this.k;
                int i14 = this.j;
                f();
                Operations operations2 = this.b.a;
                Operation.MoveNode moveNode = Operation.MoveNode.c;
                int i15 = moveNode.b;
                operations2.j(moveNode);
                Operations.WriteScope.a(operations2, 1, i13);
                Operations.WriteScope.a(operations2, 0, i14);
                Operations.WriteScope.a(operations2, 2, i);
                int i16 = operations2.g;
                int i17 = moveNode.a;
                if (i16 != Operations.b(operations2, i17) || operations2.h != Operations.b(operations2, i15)) {
                    StringBuilder sb4 = new StringBuilder();
                    int i18 = 0;
                    for (int i19 = 0; i19 < i17; i19++) {
                        if ((operations2.g & (1 << i19)) != 0) {
                            if (i18 > 0) {
                                sb4.append(", ");
                            }
                            sb4.append(moveNode.b(i19));
                            i18++;
                        }
                    }
                    String string3 = sb4.toString();
                    StringBuilder sb5 = new StringBuilder();
                    int i20 = 0;
                    int i21 = 0;
                    while (i20 < i15) {
                        int i22 = i15;
                        if ((operations2.h & (1 << i20)) != 0) {
                            if (i18 > 0) {
                                sb5.append(", ");
                            }
                            sb5.append(moveNode.c(i20));
                            i21++;
                        }
                        i20++;
                        i15 = i22;
                    }
                    String string4 = sb5.toString();
                    StringBuilder sb6 = new StringBuilder("Error while pushing ");
                    sb6.append(moveNode);
                    sb6.append(". Not all arguments were provided. Missing ");
                    sb6.append(i18);
                    sb6.append(" int arguments (");
                    e3.B(sb6, string3, ") and ", i21, " object arguments (");
                    h9.g(l.p(sb6, string4, ")."));
                    return;
                }
                this.j = -1;
                this.k = -1;
            }
            this.l = 0;
        }
    }

    public final void h(boolean z) {
        SlotReader slotReader = this.a.F;
        int i = z ? slotReader.i : slotReader.g;
        int i2 = i - this.f;
        if (i2 < 0) {
            ComposerKt.c("Tried to seek backward");
            throw null;
        }
        if (i2 > 0) {
            Operations operations = this.b.a;
            Operation.AdvanceSlotsBy advanceSlotsBy = Operation.AdvanceSlotsBy.c;
            int i3 = advanceSlotsBy.b;
            operations.j(advanceSlotsBy);
            Operations.WriteScope.a(operations, 0, i2);
            int i4 = operations.g;
            int i5 = advanceSlotsBy.a;
            if (i4 == Operations.b(operations, i5) && operations.h == Operations.b(operations, i3)) {
                this.f = i;
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i6 = 0;
            for (int i7 = 0; i7 < i5; i7++) {
                if (((1 << i7) & operations.g) != 0) {
                    if (i6 > 0) {
                        sb.append(", ");
                    }
                    sb.append(advanceSlotsBy.b(i7));
                    i6++;
                }
            }
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            int i8 = 0;
            for (int i9 = 0; i9 < i3; i9++) {
                if (((1 << i9) & operations.h) != 0) {
                    if (i6 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(advanceSlotsBy.c(i9));
                    i8++;
                }
            }
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(advanceSlotsBy);
            sb3.append(". Not all arguments were provided. Missing ");
            sb3.append(i6);
            sb3.append(" int arguments (");
            e3.B(sb3, string, ") and ", i8, " object arguments (");
            h9.g(l.p(sb3, string2, ")."));
        }
    }

    public final void i() {
        SlotReader slotReader = this.a.F;
        if (slotReader.c > 0) {
            int i = slotReader.i;
            IntStack intStack = this.d;
            int i2 = intStack.b;
            if ((i2 > 0 ? intStack.a[i2 - 1] : -2) != i) {
                if (!this.c && this.e) {
                    h(false);
                    this.b.a.i(Operation.EnsureRootGroupStarted.c);
                    this.c = true;
                }
                if (i > 0) {
                    Anchor anchorA = slotReader.a(i);
                    intStack.b(i);
                    h(false);
                    Operations operations = this.b.a;
                    Operation.EnsureGroupStarted ensureGroupStarted = Operation.EnsureGroupStarted.c;
                    int i3 = ensureGroupStarted.b;
                    operations.j(ensureGroupStarted);
                    Operations.WriteScope.b(operations, 0, anchorA);
                    int i4 = operations.g;
                    int i5 = ensureGroupStarted.a;
                    if (i4 == Operations.b(operations, i5) && operations.h == Operations.b(operations, i3)) {
                        this.c = true;
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    int i6 = 0;
                    for (int i7 = 0; i7 < i5; i7++) {
                        if (((1 << i7) & operations.g) != 0) {
                            if (i6 > 0) {
                                sb.append(", ");
                            }
                            sb.append(ensureGroupStarted.b(i7));
                            i6++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sb2 = new StringBuilder();
                    int i8 = 0;
                    for (int i9 = 0; i9 < i3; i9++) {
                        if (((1 << i9) & operations.h) != 0) {
                            if (i6 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(ensureGroupStarted.c(i9));
                            i8++;
                        }
                    }
                    String string2 = sb2.toString();
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(ensureGroupStarted);
                    sb3.append(". Not all arguments were provided. Missing ");
                    sb3.append(i6);
                    sb3.append(" int arguments (");
                    e3.B(sb3, string, ") and ", i8, " object arguments (");
                    h9.g(l.p(sb3, string2, ")."));
                }
            }
        }
    }

    public final void j(int i, int i2) {
        if (i2 > 0) {
            if (i < 0) {
                ComposerKt.c(("Invalid remove index " + i).toString());
                throw null;
            }
            if (this.i == i) {
                this.l += i2;
                return;
            }
            g();
            this.i = i;
            this.l = i2;
        }
    }
}

package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class ListFieldSchemaLite implements ListFieldSchema {
    @Override // androidx.datastore.preferences.protobuf.ListFieldSchema
    public final Internal.ProtobufList a(long j, Object obj) {
        Internal.ProtobufList protobufList = (Internal.ProtobufList) UnsafeUtil.c.m(j, obj);
        if (protobufList.Q1()) {
            return protobufList;
        }
        int size = protobufList.size();
        Internal.ProtobufList protobufListA = protobufList.a(size == 0 ? 10 : size * 2);
        UnsafeUtil.r(j, obj, protobufListA);
        return protobufListA;
    }

    @Override // androidx.datastore.preferences.protobuf.ListFieldSchema
    public final void b(long j, Object obj, Object obj2) {
        UnsafeUtil.MemoryAccessor memoryAccessor = UnsafeUtil.c;
        Internal.ProtobufList protobufListA = (Internal.ProtobufList) memoryAccessor.m(j, obj);
        Internal.ProtobufList protobufList = (Internal.ProtobufList) memoryAccessor.m(j, obj2);
        int size = protobufListA.size();
        int size2 = protobufList.size();
        if (size > 0 && size2 > 0) {
            if (!protobufListA.Q1()) {
                protobufListA = protobufListA.a(size2 + size);
            }
            protobufListA.addAll(protobufList);
        }
        if (size > 0) {
            protobufList = protobufListA;
        }
        UnsafeUtil.r(j, obj, protobufList);
    }

    @Override // androidx.datastore.preferences.protobuf.ListFieldSchema
    public final void c(long j, Object obj) {
        ((Internal.ProtobufList) UnsafeUtil.c.m(j, obj)).O();
    }
}

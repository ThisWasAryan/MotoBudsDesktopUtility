package com.motorola.otalib.common.metaData;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\bR\b\u0007\u0018\u0000 ¤\u00012\u00020\u0001:\u0004¥\u0001¤\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003BÇ\u0005\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\b\u0012\b\u0010 \u001a\u0004\u0018\u00010\b\u0012\b\u0010!\u001a\u0004\u0018\u00010\b\u0012\b\u0010\"\u001a\u0004\u0018\u00010\b\u0012\b\u0010#\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010$\u001a\u00020\u0004\u0012\u0006\u0010%\u001a\u00020\u0004\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\u0006\u0010(\u001a\u00020\u0004\u0012\u0006\u0010)\u001a\u00020\u0004\u0012\u0006\u0010*\u001a\u00020\u0004\u0012\u0006\u0010+\u001a\u00020\u0004\u0012\b\u0010,\u001a\u0004\u0018\u00010\b\u0012\b\u0010-\u001a\u0004\u0018\u00010\b\u0012\b\u0010.\u001a\u0004\u0018\u00010\b\u0012\b\u0010/\u001a\u0004\u0018\u00010\b\u0012\u0006\u00100\u001a\u00020\u0004\u0012\u0006\u00102\u001a\u000201\u0012\u0006\u00103\u001a\u000201\u0012\u0006\u00104\u001a\u00020\u0004\u0012\b\u00105\u001a\u0004\u0018\u00010\b\u0012\b\u00106\u001a\u0004\u0018\u00010\b\u0012\b\u00107\u001a\u0004\u0018\u00010\b\u0012\u0006\u00108\u001a\u00020\u0004\u0012\u0006\u00109\u001a\u00020\u0004\u0012\u0006\u0010:\u001a\u00020\u0011\u0012\u0006\u0010;\u001a\u00020\u0004\u0012\u0006\u0010<\u001a\u00020\u0011\u0012\b\u0010=\u001a\u0004\u0018\u00010\b\u0012\b\u0010>\u001a\u0004\u0018\u00010\b\u0012\b\u0010?\u001a\u0004\u0018\u00010\b\u0012\b\u0010@\u001a\u0004\u0018\u00010\b\u0012\b\u0010A\u001a\u0004\u0018\u00010\b\u0012\b\u0010B\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010C\u001a\u00020\u0011\u0012\b\u0010D\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010E\u001a\u00020\u0004\u0012\u0006\u0010F\u001a\u00020\u0004\u0012\b\u0010G\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010H\u001a\u00020\u0011\u0012\b\u0010I\u001a\u0004\u0018\u00010\b\u0012\b\u0010J\u001a\u0004\u0018\u00010\b\u0012\b\u0010K\u001a\u0004\u0018\u00010\b\u0012\b\u0010L\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010M\u001a\u00020\u0011\u0012\u0006\u0010N\u001a\u00020\u0011\u0012\u0006\u0010O\u001a\u00020\u0004\u0012\u0006\u0010P\u001a\u00020\u0004\u0012\u0006\u0010Q\u001a\u00020\u0011\u0012\u0006\u0010R\u001a\u00020\u0004\u0012\b\u0010S\u001a\u0004\u0018\u00010\b\u0012\b\u0010U\u001a\u0004\u0018\u00010T¢\u0006\u0004\b\u0002\u0010VR\u001e\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\t\u0010W\u0012\u0004\bX\u0010\u0003R\u001c\u0010\n\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\n\u0010W\u0012\u0004\bY\u0010\u0003R\u001c\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u000b\u0010W\u0012\u0004\bZ\u0010\u0003R\u001c\u0010\f\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\f\u0010W\u0012\u0004\b[\u0010\u0003R\u001e\u0010\r\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\r\u0010W\u0012\u0004\b\\\u0010\u0003R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u000e\u0010W\u0012\u0004\b]\u0010\u0003R\u001c\u0010\u000f\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u000f\u0010W\u0012\u0004\b^\u0010\u0003R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0010\u0010W\u0012\u0004\b_\u0010\u0003R\u001c\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0012\u0010`\u0012\u0004\ba\u0010\u0003R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0013\u0010W\u0012\u0004\bb\u0010\u0003R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0014\u0010W\u0012\u0004\bc\u0010\u0003R\u001c\u0010\u0015\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0015\u0010W\u0012\u0004\bd\u0010\u0003R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0016\u0010W\u0012\u0004\be\u0010\u0003R\u001c\u0010\u0017\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0017\u0010W\u0012\u0004\bf\u0010\u0003R\u001c\u0010\u0018\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0018\u0010W\u0012\u0004\bg\u0010\u0003R\u001c\u0010\u0019\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0019\u0010W\u0012\u0004\bh\u0010\u0003R\u001c\u0010\u001a\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u001a\u0010W\u0012\u0004\bi\u0010\u0003R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u001b\u0010W\u0012\u0004\bj\u0010\u0003R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u001c\u0010W\u0012\u0004\bk\u0010\u0003R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u001d\u0010W\u0012\u0004\bl\u0010\u0003R\u001e\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u001e\u0010W\u0012\u0004\bm\u0010\u0003R\u001e\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u001f\u0010W\u0012\u0004\bn\u0010\u0003R\u001e\u0010 \u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b \u0010W\u0012\u0004\bo\u0010\u0003R\u001e\u0010!\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b!\u0010W\u0012\u0004\bp\u0010\u0003R\u001c\u0010\"\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\"\u0010W\u0012\u0004\bq\u0010\u0003R\u001c\u0010#\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b#\u0010W\u0012\u0004\br\u0010\u0003R\u001c\u0010$\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b$\u0010s\u0012\u0004\bt\u0010\u0003R\u001c\u0010%\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b%\u0010s\u0012\u0004\bu\u0010\u0003R\u001e\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b'\u0010v\u0012\u0004\bw\u0010\u0003R\u001c\u0010(\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b(\u0010s\u0012\u0004\bx\u0010\u0003R\u001c\u0010)\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b)\u0010s\u0012\u0004\by\u0010\u0003R\u001c\u0010*\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b*\u0010s\u0012\u0004\bz\u0010\u0003R\u001c\u0010+\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b+\u0010s\u0012\u0004\b{\u0010\u0003R\u001c\u0010,\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b,\u0010W\u0012\u0004\b|\u0010\u0003R\u001c\u0010-\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b-\u0010W\u0012\u0004\b}\u0010\u0003R\u001c\u0010.\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b.\u0010W\u0012\u0004\b~\u0010\u0003R\u001c\u0010/\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b/\u0010W\u0012\u0004\b\u007f\u0010\u0003R\u001d\u00100\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\b0\u0010s\u0012\u0005\b\u0080\u0001\u0010\u0003R\u001e\u00102\u001a\u0002018\u0002@\u0002X\u0083\u000e¢\u0006\u000e\n\u0005\b2\u0010\u0081\u0001\u0012\u0005\b\u0082\u0001\u0010\u0003R\u001e\u00103\u001a\u0002018\u0002@\u0002X\u0083\u000e¢\u0006\u000e\n\u0005\b3\u0010\u0081\u0001\u0012\u0005\b\u0083\u0001\u0010\u0003R\u001d\u00104\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\b4\u0010s\u0012\u0005\b\u0084\u0001\u0010\u0003R\u001d\u00105\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\b5\u0010W\u0012\u0005\b\u0085\u0001\u0010\u0003R\u001f\u00106\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\b6\u0010W\u0012\u0005\b\u0086\u0001\u0010\u0003R\u001f\u00107\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\b7\u0010W\u0012\u0005\b\u0087\u0001\u0010\u0003R\u001d\u00108\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\b8\u0010s\u0012\u0005\b\u0088\u0001\u0010\u0003R\u001d\u00109\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\b9\u0010s\u0012\u0005\b\u0089\u0001\u0010\u0003R\u001d\u0010:\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\b:\u0010`\u0012\u0005\b\u008a\u0001\u0010\u0003R\u001d\u0010;\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\b;\u0010s\u0012\u0005\b\u008b\u0001\u0010\u0003R\u001d\u0010<\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\b<\u0010`\u0012\u0005\b\u008c\u0001\u0010\u0003R\u001f\u0010=\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\b=\u0010W\u0012\u0005\b\u008d\u0001\u0010\u0003R\u001f\u0010>\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\b>\u0010W\u0012\u0005\b\u008e\u0001\u0010\u0003R\u001f\u0010?\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\b?\u0010W\u0012\u0005\b\u008f\u0001\u0010\u0003R\u001f\u0010@\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\b@\u0010W\u0012\u0005\b\u0090\u0001\u0010\u0003R\u001d\u0010A\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bA\u0010W\u0012\u0005\b\u0091\u0001\u0010\u0003R\u001f\u0010B\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bB\u0010W\u0012\u0005\b\u0092\u0001\u0010\u0003R\u001d\u0010C\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bC\u0010`\u0012\u0005\b\u0093\u0001\u0010\u0003R\u001f\u0010D\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bD\u0010W\u0012\u0005\b\u0094\u0001\u0010\u0003R\u001d\u0010E\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bE\u0010s\u0012\u0005\b\u0095\u0001\u0010\u0003R\u001d\u0010F\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bF\u0010s\u0012\u0005\b\u0096\u0001\u0010\u0003R\u001f\u0010G\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bG\u0010W\u0012\u0005\b\u0097\u0001\u0010\u0003R\u001d\u0010H\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bH\u0010`\u0012\u0005\b\u0098\u0001\u0010\u0003R\u001f\u0010I\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bI\u0010W\u0012\u0005\b\u0099\u0001\u0010\u0003R\u001f\u0010J\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bJ\u0010W\u0012\u0005\b\u009a\u0001\u0010\u0003R\u001f\u0010K\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bK\u0010W\u0012\u0005\b\u009b\u0001\u0010\u0003R\u001f\u0010L\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bL\u0010W\u0012\u0005\b\u009c\u0001\u0010\u0003R\u001d\u0010M\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bM\u0010`\u0012\u0005\b\u009d\u0001\u0010\u0003R\u001d\u0010N\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bN\u0010`\u0012\u0005\b\u009e\u0001\u0010\u0003R\u001d\u0010O\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bO\u0010s\u0012\u0005\b\u009f\u0001\u0010\u0003R\u001d\u0010P\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bP\u0010s\u0012\u0005\b \u0001\u0010\u0003R\u001d\u0010Q\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bQ\u0010`\u0012\u0005\b¡\u0001\u0010\u0003R\u001d\u0010R\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bR\u0010s\u0012\u0005\b¢\u0001\u0010\u0003R\u001f\u0010S\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bS\u0010W\u0012\u0005\b£\u0001\u0010\u0003¨\u0006¦\u0001"}, d2 = {"Lcom/motorola/otalib/common/metaData/MetaData;", "", "<init>", "()V", "", "seen0", "seen1", "seen2", "", "_metaVersion", "_version", "_minVersion", "_forcedStr", "_releaseNotes", "_downloadOptionsNotes", "_sizeStr", "_md5Checksum", "", "_extraSpace", "_annoy", "_installReminder", "_wifiOnlyStr", "_fingerprint", "_installTimeStr", "_serviceControlEnabledStr", "_serviceTimeoutSecondsStr", "_continueOnServiceErrorStr", "_upgradeNotification", "_preInstallNotes", "_postInstallNotes", "_postInstallFailureMessage", "_reportingTag", "_trackingId", "_updateReqTriggeredBy", "_showPreDownloadDialogStr", "_showDownloadOptionsStr", "_preDownloadNotificationExpiryMins", "_preInstallNotificationExpiryMins", "Lkotlinx/serialization/json/JsonObject;", "_uiWorkflowControl", "_optionalUpdateDeferCount", "_criticalUpdateDeferCount", "_maxUpdateFailCount", "_minBatteryRequiredForInstall", "_bypassPreDownloadDialogStr", "_showDownloadProgressStr", "_showPreInstallScreenStr", "_showPostInstallScreenStr", "_incrementalVersion", "", "_forceDownloadTime", "_forceInstallTime", "_forceUpgradeTime", "_forceOnCellularStr", "_wifiUrl", "_cellularUrl", "_downloadStartTime", "_downloadEndTime", "_extraSpaceCache", "_optionalUpdateCancelReminderDays", "_reserveSpaceInMb", "_displayVersion", "_sourceSha1", "_targetSha1", "_packageType", "_oemConfigUpdateStr", "_updateType", "_chunkSize", "_actualTargetVersion", "_severity", "_criticalUpdateReminder", "_abInstallType", "_freeSpaceForDefaultAb", "_osReleaseLink", "_targetOSVersion", "_preDownloadInstructions", "_preInstallInstructions", "_sourceBuildTimestamp", "_criticalUpdateExtraWaitPeriod", "_criticalUpdateExtraWaitCount", "_featureEnableBitmap", "_userDataRequiredForUpdate", "_daysToCancelUpdate", "_downloadUrl", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILkotlinx/serialization/json/JsonObject;IIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IDDILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIJIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;IILjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIIJILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "Ljava/lang/String;", "get_metaVersion$annotations", "get_version$annotations", "get_minVersion$annotations", "get_forcedStr$annotations", "get_releaseNotes$annotations", "get_downloadOptionsNotes$annotations", "get_sizeStr$annotations", "get_md5Checksum$annotations", "J", "get_extraSpace$annotations", "get_annoy$annotations", "get_installReminder$annotations", "get_wifiOnlyStr$annotations", "get_fingerprint$annotations", "get_installTimeStr$annotations", "get_serviceControlEnabledStr$annotations", "get_serviceTimeoutSecondsStr$annotations", "get_continueOnServiceErrorStr$annotations", "get_upgradeNotification$annotations", "get_preInstallNotes$annotations", "get_postInstallNotes$annotations", "get_postInstallFailureMessage$annotations", "get_reportingTag$annotations", "get_trackingId$annotations", "get_updateReqTriggeredBy$annotations", "get_showPreDownloadDialogStr$annotations", "get_showDownloadOptionsStr$annotations", "I", "get_preDownloadNotificationExpiryMins$annotations", "get_preInstallNotificationExpiryMins$annotations", "Lkotlinx/serialization/json/JsonObject;", "get_uiWorkflowControl$annotations", "get_optionalUpdateDeferCount$annotations", "get_criticalUpdateDeferCount$annotations", "get_maxUpdateFailCount$annotations", "get_minBatteryRequiredForInstall$annotations", "get_bypassPreDownloadDialogStr$annotations", "get_showDownloadProgressStr$annotations", "get_showPreInstallScreenStr$annotations", "get_showPostInstallScreenStr$annotations", "get_incrementalVersion$annotations", "D", "get_forceDownloadTime$annotations", "get_forceInstallTime$annotations", "get_forceUpgradeTime$annotations", "get_forceOnCellularStr$annotations", "get_wifiUrl$annotations", "get_cellularUrl$annotations", "get_downloadStartTime$annotations", "get_downloadEndTime$annotations", "get_extraSpaceCache$annotations", "get_optionalUpdateCancelReminderDays$annotations", "get_reserveSpaceInMb$annotations", "get_displayVersion$annotations", "get_sourceSha1$annotations", "get_targetSha1$annotations", "get_packageType$annotations", "get_oemConfigUpdateStr$annotations", "get_updateType$annotations", "get_chunkSize$annotations", "get_actualTargetVersion$annotations", "get_severity$annotations", "get_criticalUpdateReminder$annotations", "get_abInstallType$annotations", "get_freeSpaceForDefaultAb$annotations", "get_osReleaseLink$annotations", "get_targetOSVersion$annotations", "get_preDownloadInstructions$annotations", "get_preInstallInstructions$annotations", "get_sourceBuildTimestamp$annotations", "get_criticalUpdateExtraWaitPeriod$annotations", "get_criticalUpdateExtraWaitCount$annotations", "get_featureEnableBitmap$annotations", "get_userDataRequiredForUpdate$annotations", "get_daysToCancelUpdate$annotations", "get_downloadUrl$annotations", "Companion", "$serializer", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
public final class MetaData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private String _abInstallType;

    @Nullable
    private String _actualTargetVersion;

    @Nullable
    private String _annoy;

    @NotNull
    private String _bypassPreDownloadDialogStr;

    @Nullable
    private String _cellularUrl;
    private long _chunkSize;

    @NotNull
    private String _continueOnServiceErrorStr;
    private int _criticalUpdateDeferCount;
    private int _criticalUpdateExtraWaitCount;
    private long _criticalUpdateExtraWaitPeriod;
    private int _criticalUpdateReminder;
    private int _daysToCancelUpdate;

    @Nullable
    private String _displayVersion;
    private int _downloadEndTime;

    @Nullable
    private String _downloadOptionsNotes;
    private int _downloadStartTime;

    @Nullable
    private String _downloadUrl;
    private long _extraSpace;
    private long _extraSpaceCache;
    private int _featureEnableBitmap;

    @Nullable
    private String _fingerprint;
    private double _forceDownloadTime;
    private double _forceInstallTime;

    @NotNull
    private String _forceOnCellularStr;
    private int _forceUpgradeTime;

    @NotNull
    private String _forcedStr;
    private long _freeSpaceForDefaultAb;
    private int _incrementalVersion;

    @Nullable
    private String _installReminder;

    @NotNull
    private String _installTimeStr;
    private int _maxUpdateFailCount;

    @Nullable
    private String _md5Checksum;

    @Nullable
    private String _metaVersion;
    private int _minBatteryRequiredForInstall;

    @NotNull
    private String _minVersion;

    @NotNull
    private String _oemConfigUpdateStr;
    private int _optionalUpdateCancelReminderDays;
    private int _optionalUpdateDeferCount;

    @Nullable
    private String _osReleaseLink;

    @Nullable
    private String _packageType;

    @Nullable
    private String _postInstallFailureMessage;

    @Nullable
    private String _postInstallNotes;

    @Nullable
    private String _preDownloadInstructions;
    private int _preDownloadNotificationExpiryMins;

    @Nullable
    private String _preInstallInstructions;

    @Nullable
    private String _preInstallNotes;
    private int _preInstallNotificationExpiryMins;

    @Nullable
    private String _releaseNotes;

    @Nullable
    private String _reportingTag;
    private long _reserveSpaceInMb;

    @NotNull
    private String _serviceControlEnabledStr;

    @NotNull
    private String _serviceTimeoutSecondsStr;
    private int _severity;

    @NotNull
    private String _showDownloadOptionsStr;

    @NotNull
    private String _showDownloadProgressStr;

    @NotNull
    private String _showPostInstallScreenStr;

    @NotNull
    private String _showPreDownloadDialogStr;

    @NotNull
    private String _showPreInstallScreenStr;

    @NotNull
    private String _sizeStr;
    private long _sourceBuildTimestamp;

    @Nullable
    private String _sourceSha1;

    @Nullable
    private String _targetOSVersion;

    @Nullable
    private String _targetSha1;

    @Nullable
    private String _trackingId;

    @Nullable
    private JsonObject _uiWorkflowControl;

    @Nullable
    private String _updateReqTriggeredBy;

    @Nullable
    private String _updateType;

    @Nullable
    private String _upgradeNotification;
    private long _userDataRequiredForUpdate;

    @NotNull
    private String _version;

    @NotNull
    private String _wifiOnlyStr;

    @Nullable
    private String _wifiUrl;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/common/metaData/MetaData$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/common/metaData/MetaData;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<MetaData> serializer() {
            return MetaData$$serializer.a;
        }
    }

    public MetaData(int i, int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, long j, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, int i4, int i5, JsonObject jsonObject, int i6, int i7, int i8, int i9, String str26, String str27, String str28, String str29, int i10, double d, double d2, int i11, String str30, String str31, String str32, int i12, int i13, long j2, int i14, long j3, String str33, String str34, String str35, String str36, String str37, String str38, long j4, String str39, int i15, int i16, String str40, long j5, String str41, String str42, String str43, String str44, long j6, long j7, int i17, int i18, long j8, int i19, String str45, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this._metaVersion = null;
        } else {
            this._metaVersion = str;
        }
        if ((i & 2) == 0) {
            this._version = "";
        } else {
            this._version = str2;
        }
        if ((i & 4) == 0) {
            this._minVersion = "";
        } else {
            this._minVersion = str3;
        }
        if ((i & 8) == 0) {
            this._forcedStr = "false";
        } else {
            this._forcedStr = str4;
        }
        if ((i & 16) == 0) {
            this._releaseNotes = null;
        } else {
            this._releaseNotes = str5;
        }
        if ((i & 32) == 0) {
            this._downloadOptionsNotes = null;
        } else {
            this._downloadOptionsNotes = str6;
        }
        if ((i & 64) == 0) {
            this._sizeStr = "0";
        } else {
            this._sizeStr = str7;
        }
        if ((i & 128) == 0) {
            this._md5Checksum = null;
        } else {
            this._md5Checksum = str8;
        }
        if ((i & 256) == 0) {
            this._extraSpace = 0L;
        } else {
            this._extraSpace = j;
        }
        if ((i & 512) == 0) {
            this._annoy = null;
        } else {
            this._annoy = str9;
        }
        if ((i & 1024) == 0) {
            this._installReminder = null;
        } else {
            this._installReminder = str10;
        }
        if ((i & 2048) == 0) {
            this._wifiOnlyStr = "false";
        } else {
            this._wifiOnlyStr = str11;
        }
        if ((i & 4096) == 0) {
            this._fingerprint = null;
        } else {
            this._fingerprint = str12;
        }
        if ((i & 8192) == 0) {
            this._installTimeStr = "0";
        } else {
            this._installTimeStr = str13;
        }
        if ((i & 16384) == 0) {
            this._serviceControlEnabledStr = "true";
        } else {
            this._serviceControlEnabledStr = str14;
        }
        this._serviceTimeoutSecondsStr = (32768 & i) == 0 ? "60" : str15;
        if ((65536 & i) == 0) {
            this._continueOnServiceErrorStr = "true";
        } else {
            this._continueOnServiceErrorStr = str16;
        }
        if ((131072 & i) == 0) {
            this._upgradeNotification = null;
        } else {
            this._upgradeNotification = str17;
        }
        if ((262144 & i) == 0) {
            this._preInstallNotes = null;
        } else {
            this._preInstallNotes = str18;
        }
        if ((524288 & i) == 0) {
            this._postInstallNotes = null;
        } else {
            this._postInstallNotes = str19;
        }
        if ((1048576 & i) == 0) {
            this._postInstallFailureMessage = null;
        } else {
            this._postInstallFailureMessage = str20;
        }
        if ((2097152 & i) == 0) {
            this._reportingTag = null;
        } else {
            this._reportingTag = str21;
        }
        if ((4194304 & i) == 0) {
            this._trackingId = null;
        } else {
            this._trackingId = str22;
        }
        if ((8388608 & i) == 0) {
            this._updateReqTriggeredBy = null;
        } else {
            this._updateReqTriggeredBy = str23;
        }
        if ((16777216 & i) == 0) {
            this._showPreDownloadDialogStr = "true";
        } else {
            this._showPreDownloadDialogStr = str24;
        }
        if ((33554432 & i) == 0) {
            this._showDownloadOptionsStr = "false";
        } else {
            this._showDownloadOptionsStr = str25;
        }
        this._preDownloadNotificationExpiryMins = (67108864 & i) == 0 ? 2880 : i4;
        this._preInstallNotificationExpiryMins = (134217728 & i) == 0 ? 2880 : i5;
        if ((268435456 & i) == 0) {
            this._uiWorkflowControl = null;
        } else {
            this._uiWorkflowControl = jsonObject;
        }
        if ((536870912 & i) == 0) {
            this._optionalUpdateDeferCount = -1;
        } else {
            this._optionalUpdateDeferCount = i6;
        }
        this._criticalUpdateDeferCount = (1073741824 & i) == 0 ? 3 : i7;
        this._maxUpdateFailCount = (i & Integer.MIN_VALUE) == 0 ? 5 : i8;
        this._minBatteryRequiredForInstall = (i2 & 1) == 0 ? 25 : i9;
        if ((i2 & 2) == 0) {
            this._bypassPreDownloadDialogStr = "false";
        } else {
            this._bypassPreDownloadDialogStr = str26;
        }
        if ((i2 & 4) == 0) {
            this._showDownloadProgressStr = "true";
        } else {
            this._showDownloadProgressStr = str27;
        }
        if ((i2 & 8) == 0) {
            this._showPreInstallScreenStr = "true";
        } else {
            this._showPreInstallScreenStr = str28;
        }
        if ((i2 & 16) == 0) {
            this._showPostInstallScreenStr = "true";
        } else {
            this._showPostInstallScreenStr = str29;
        }
        if ((i2 & 32) == 0) {
            this._incrementalVersion = -1;
        } else {
            this._incrementalVersion = i10;
        }
        this._forceDownloadTime = (i2 & 64) == 0 ? -1.0d : d;
        this._forceInstallTime = (i2 & 128) == 0 ? -1.0d : d2;
        if ((i2 & 256) == 0) {
            this._forceUpgradeTime = -1;
        } else {
            this._forceUpgradeTime = i11;
        }
        if ((i2 & 512) == 0) {
            this._forceOnCellularStr = "false";
        } else {
            this._forceOnCellularStr = str30;
        }
        if ((i2 & 1024) == 0) {
            this._wifiUrl = null;
        } else {
            this._wifiUrl = str31;
        }
        if ((i2 & 2048) == 0) {
            this._cellularUrl = null;
        } else {
            this._cellularUrl = str32;
        }
        if ((i2 & 4096) == 0) {
            this._downloadStartTime = -1;
        } else {
            this._downloadStartTime = i12;
        }
        if ((i2 & 8192) == 0) {
            this._downloadEndTime = -1;
        } else {
            this._downloadEndTime = i13;
        }
        this._extraSpaceCache = (i2 & 16384) == 0 ? 52428800L : j2;
        this._optionalUpdateCancelReminderDays = (32768 & i2) == 0 ? 45 : i14;
        this._reserveSpaceInMb = (65536 & i2) == 0 ? -1L : j3;
        if ((131072 & i2) == 0) {
            this._displayVersion = null;
        } else {
            this._displayVersion = str33;
        }
        if ((262144 & i2) == 0) {
            this._sourceSha1 = null;
        } else {
            this._sourceSha1 = str34;
        }
        if ((524288 & i2) == 0) {
            this._targetSha1 = null;
        } else {
            this._targetSha1 = str35;
        }
        this._packageType = (1048576 & i2) == 0 ? "delta" : str36;
        if ((2097152 & i2) == 0) {
            this._oemConfigUpdateStr = "false";
        } else {
            this._oemConfigUpdateStr = str37;
        }
        this._updateType = (4194304 & i2) == 0 ? "DEFAULT" : str38;
        this._chunkSize = (8388608 & i2) == 0 ? 52428800L : j4;
        if ((16777216 & i2) == 0) {
            this._actualTargetVersion = null;
        } else {
            this._actualTargetVersion = str39;
        }
        this._severity = (33554432 & i2) == 0 ? 0 : i15;
        this._criticalUpdateReminder = (67108864 & i2) == 0 ? 240 : i16;
        this._abInstallType = (134217728 & i2) == 0 ? "defaultAb" : str40;
        this._freeSpaceForDefaultAb = (268435456 & i2) == 0 ? -1L : j5;
        this._osReleaseLink = (536870912 & i2) == 0 ? "moto-cds-staging.appspot.com" : str41;
        this._targetOSVersion = (1073741824 & i2) == 0 ? "1.0" : str42;
        if ((Integer.MIN_VALUE & i2) == 0) {
            this._preDownloadInstructions = "";
        } else {
            this._preDownloadInstructions = str43;
        }
        if ((i3 & 1) == 0) {
            this._preInstallInstructions = "";
        } else {
            this._preInstallInstructions = str44;
        }
        if ((i3 & 2) == 0) {
            this._sourceBuildTimestamp = 0L;
        } else {
            this._sourceBuildTimestamp = j6;
        }
        this._criticalUpdateExtraWaitPeriod = (i3 & 4) == 0 ? 10L : j7;
        this._criticalUpdateExtraWaitCount = (i3 & 8) == 0 ? 6 : i17;
        if ((i3 & 16) == 0) {
            this._featureEnableBitmap = -1;
        } else {
            this._featureEnableBitmap = i18;
        }
        if ((i3 & 32) == 0) {
            this._userDataRequiredForUpdate = 0L;
        } else {
            this._userDataRequiredForUpdate = j8;
        }
        if ((i3 & 64) == 0) {
            this._daysToCancelUpdate = -1;
        } else {
            this._daysToCancelUpdate = i19;
        }
        if ((i3 & 128) == 0) {
            this._downloadUrl = null;
        } else {
            this._downloadUrl = str45;
        }
    }

    public static final /* synthetic */ void I(MetaData metaData, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.E(serialDescriptor) || metaData._metaVersion != null) {
            compositeEncoder.l(serialDescriptor, 0, StringSerializer.a, metaData._metaVersion);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._version, "")) {
            compositeEncoder.t(serialDescriptor, 1, metaData._version);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._minVersion, "")) {
            compositeEncoder.t(serialDescriptor, 2, metaData._minVersion);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._forcedStr, "false")) {
            compositeEncoder.t(serialDescriptor, 3, metaData._forcedStr);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._releaseNotes != null) {
            compositeEncoder.l(serialDescriptor, 4, StringSerializer.a, metaData._releaseNotes);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._downloadOptionsNotes != null) {
            compositeEncoder.l(serialDescriptor, 5, StringSerializer.a, metaData._downloadOptionsNotes);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._sizeStr, "0")) {
            compositeEncoder.t(serialDescriptor, 6, metaData._sizeStr);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._md5Checksum != null) {
            compositeEncoder.l(serialDescriptor, 7, StringSerializer.a, metaData._md5Checksum);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._extraSpace != 0) {
            compositeEncoder.D(serialDescriptor, 8, metaData._extraSpace);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._annoy != null) {
            compositeEncoder.l(serialDescriptor, 9, StringSerializer.a, metaData._annoy);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._installReminder != null) {
            compositeEncoder.l(serialDescriptor, 10, StringSerializer.a, metaData._installReminder);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._wifiOnlyStr, "false")) {
            compositeEncoder.t(serialDescriptor, 11, metaData._wifiOnlyStr);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._fingerprint != null) {
            compositeEncoder.l(serialDescriptor, 12, StringSerializer.a, metaData._fingerprint);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._installTimeStr, "0")) {
            compositeEncoder.t(serialDescriptor, 13, metaData._installTimeStr);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._serviceControlEnabledStr, "true")) {
            compositeEncoder.t(serialDescriptor, 14, metaData._serviceControlEnabledStr);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._serviceTimeoutSecondsStr, "60")) {
            compositeEncoder.t(serialDescriptor, 15, metaData._serviceTimeoutSecondsStr);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._continueOnServiceErrorStr, "true")) {
            compositeEncoder.t(serialDescriptor, 16, metaData._continueOnServiceErrorStr);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._upgradeNotification != null) {
            compositeEncoder.l(serialDescriptor, 17, StringSerializer.a, metaData._upgradeNotification);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._preInstallNotes != null) {
            compositeEncoder.l(serialDescriptor, 18, StringSerializer.a, metaData._preInstallNotes);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._postInstallNotes != null) {
            compositeEncoder.l(serialDescriptor, 19, StringSerializer.a, metaData._postInstallNotes);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._postInstallFailureMessage != null) {
            compositeEncoder.l(serialDescriptor, 20, StringSerializer.a, metaData._postInstallFailureMessage);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._reportingTag != null) {
            compositeEncoder.l(serialDescriptor, 21, StringSerializer.a, metaData._reportingTag);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._trackingId != null) {
            compositeEncoder.l(serialDescriptor, 22, StringSerializer.a, metaData._trackingId);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._updateReqTriggeredBy != null) {
            compositeEncoder.l(serialDescriptor, 23, StringSerializer.a, metaData._updateReqTriggeredBy);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._showPreDownloadDialogStr, "true")) {
            compositeEncoder.t(serialDescriptor, 24, metaData._showPreDownloadDialogStr);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._showDownloadOptionsStr, "false")) {
            compositeEncoder.t(serialDescriptor, 25, metaData._showDownloadOptionsStr);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._preDownloadNotificationExpiryMins != 2880) {
            compositeEncoder.n(26, metaData._preDownloadNotificationExpiryMins, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._preInstallNotificationExpiryMins != 2880) {
            compositeEncoder.n(27, metaData._preInstallNotificationExpiryMins, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._uiWorkflowControl != null) {
            compositeEncoder.l(serialDescriptor, 28, JsonObjectSerializer.a, metaData._uiWorkflowControl);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._optionalUpdateDeferCount != -1) {
            compositeEncoder.n(29, metaData._optionalUpdateDeferCount, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._criticalUpdateDeferCount != 3) {
            compositeEncoder.n(30, metaData._criticalUpdateDeferCount, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._maxUpdateFailCount != 5) {
            compositeEncoder.n(31, metaData._maxUpdateFailCount, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._minBatteryRequiredForInstall != 25) {
            compositeEncoder.n(32, metaData._minBatteryRequiredForInstall, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._bypassPreDownloadDialogStr, "false")) {
            compositeEncoder.t(serialDescriptor, 33, metaData._bypassPreDownloadDialogStr);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._showDownloadProgressStr, "true")) {
            compositeEncoder.t(serialDescriptor, 34, metaData._showDownloadProgressStr);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._showPreInstallScreenStr, "true")) {
            compositeEncoder.t(serialDescriptor, 35, metaData._showPreInstallScreenStr);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._showPostInstallScreenStr, "true")) {
            compositeEncoder.t(serialDescriptor, 36, metaData._showPostInstallScreenStr);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._incrementalVersion != -1) {
            compositeEncoder.n(37, metaData._incrementalVersion, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || Double.compare(metaData._forceDownloadTime, -1.0d) != 0) {
            compositeEncoder.B(serialDescriptor, 38, metaData._forceDownloadTime);
        }
        if (compositeEncoder.E(serialDescriptor) || Double.compare(metaData._forceInstallTime, -1.0d) != 0) {
            compositeEncoder.B(serialDescriptor, 39, metaData._forceInstallTime);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._forceUpgradeTime != -1) {
            compositeEncoder.n(40, metaData._forceUpgradeTime, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._forceOnCellularStr, "false")) {
            compositeEncoder.t(serialDescriptor, 41, metaData._forceOnCellularStr);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._wifiUrl != null) {
            compositeEncoder.l(serialDescriptor, 42, StringSerializer.a, metaData._wifiUrl);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._cellularUrl != null) {
            compositeEncoder.l(serialDescriptor, 43, StringSerializer.a, metaData._cellularUrl);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._downloadStartTime != -1) {
            compositeEncoder.n(44, metaData._downloadStartTime, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._downloadEndTime != -1) {
            compositeEncoder.n(45, metaData._downloadEndTime, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._extraSpaceCache != 52428800) {
            compositeEncoder.D(serialDescriptor, 46, metaData._extraSpaceCache);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._optionalUpdateCancelReminderDays != 45) {
            compositeEncoder.n(47, metaData._optionalUpdateCancelReminderDays, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._reserveSpaceInMb != -1) {
            compositeEncoder.D(serialDescriptor, 48, metaData._reserveSpaceInMb);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._displayVersion != null) {
            compositeEncoder.l(serialDescriptor, 49, StringSerializer.a, metaData._displayVersion);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._sourceSha1 != null) {
            compositeEncoder.l(serialDescriptor, 50, StringSerializer.a, metaData._sourceSha1);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._targetSha1 != null) {
            compositeEncoder.l(serialDescriptor, 51, StringSerializer.a, metaData._targetSha1);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._packageType, "delta")) {
            compositeEncoder.l(serialDescriptor, 52, StringSerializer.a, metaData._packageType);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._oemConfigUpdateStr, "false")) {
            compositeEncoder.t(serialDescriptor, 53, metaData._oemConfigUpdateStr);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._updateType, "DEFAULT")) {
            compositeEncoder.l(serialDescriptor, 54, StringSerializer.a, metaData._updateType);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._chunkSize != 52428800) {
            compositeEncoder.D(serialDescriptor, 55, metaData._chunkSize);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._actualTargetVersion != null) {
            compositeEncoder.l(serialDescriptor, 56, StringSerializer.a, metaData._actualTargetVersion);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._severity != 0) {
            compositeEncoder.n(57, metaData._severity, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._criticalUpdateReminder != 240) {
            compositeEncoder.n(58, metaData._criticalUpdateReminder, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._abInstallType, "defaultAb")) {
            compositeEncoder.l(serialDescriptor, 59, StringSerializer.a, metaData._abInstallType);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._freeSpaceForDefaultAb != -1) {
            compositeEncoder.D(serialDescriptor, 60, metaData._freeSpaceForDefaultAb);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._osReleaseLink, "moto-cds-staging.appspot.com")) {
            compositeEncoder.l(serialDescriptor, 61, StringSerializer.a, metaData._osReleaseLink);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._targetOSVersion, "1.0")) {
            compositeEncoder.l(serialDescriptor, 62, StringSerializer.a, metaData._targetOSVersion);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._preDownloadInstructions, "")) {
            compositeEncoder.l(serialDescriptor, 63, StringSerializer.a, metaData._preDownloadInstructions);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metaData._preInstallInstructions, "")) {
            compositeEncoder.l(serialDescriptor, 64, StringSerializer.a, metaData._preInstallInstructions);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._sourceBuildTimestamp != 0) {
            compositeEncoder.D(serialDescriptor, 65, metaData._sourceBuildTimestamp);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._criticalUpdateExtraWaitPeriod != 10) {
            compositeEncoder.D(serialDescriptor, 66, metaData._criticalUpdateExtraWaitPeriod);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._criticalUpdateExtraWaitCount != 6) {
            compositeEncoder.n(67, metaData._criticalUpdateExtraWaitCount, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._featureEnableBitmap != -1) {
            compositeEncoder.n(68, metaData._featureEnableBitmap, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._userDataRequiredForUpdate != 0) {
            compositeEncoder.D(serialDescriptor, 69, metaData._userDataRequiredForUpdate);
        }
        if (compositeEncoder.E(serialDescriptor) || metaData._daysToCancelUpdate != -1) {
            compositeEncoder.n(70, metaData._daysToCancelUpdate, serialDescriptor);
        }
        if (!compositeEncoder.E(serialDescriptor) && metaData._downloadUrl == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 71, StringSerializer.a, metaData._downloadUrl);
    }

    public final void A(String str) {
        this._md5Checksum = str;
    }

    public final void B(long j) {
        this._sizeStr = String.valueOf(j);
    }

    public final void C(String str) {
        this._sourceSha1 = str;
    }

    public final void D(String str) {
        this._targetSha1 = str;
    }

    public final void E(String str) {
        this._downloadUrl = str;
    }

    public final void F(String str) {
        this._version = str;
    }

    public final void G(boolean z) {
        this._wifiOnlyStr = String.valueOf(z);
    }

    public final void H(String str) {
        this._wifiUrl = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String get_cellularUrl() {
        return this._cellularUrl;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String get_displayVersion() {
        return this._displayVersion;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final double get_forceDownloadTime() {
        return this._forceDownloadTime;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final double get_forceInstallTime() {
        return this._forceInstallTime;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String get_md5Checksum() {
        return this._md5Checksum;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String get_minVersion() {
        return this._minVersion;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String get_reportingTag() {
        return this._reportingTag;
    }

    public final int h() {
        Integer numD0 = StringsKt.d0(this._serviceTimeoutSecondsStr);
        if (numD0 != null) {
            return numD0.intValue();
        }
        return 60;
    }

    public final long i() {
        Long lE0 = StringsKt.e0(this._sizeStr);
        if (lE0 != null) {
            return lE0.longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String get_sourceSha1() {
        return this._sourceSha1;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String get_targetSha1() {
        return this._targetSha1;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String get_trackingId() {
        return this._trackingId;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final JsonObject get_uiWorkflowControl() {
        return this._uiWorkflowControl;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String get_upgradeNotification() {
        return this._upgradeNotification;
    }

    public final String o() {
        String str = this._downloadUrl;
        return str == null ? this._version : str;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String get_version() {
        return this._version;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String get_wifiUrl() {
        return this._wifiUrl;
    }

    public final boolean r() {
        return Boolean.parseBoolean(this._continueOnServiceErrorStr);
    }

    public final boolean s() {
        return Boolean.parseBoolean(this._forceOnCellularStr);
    }

    public final boolean t() {
        return Boolean.parseBoolean(this._forcedStr);
    }

    public final boolean u() {
        return Boolean.parseBoolean(this._serviceControlEnabledStr);
    }

    public final boolean v() {
        return Boolean.parseBoolean(this._wifiOnlyStr);
    }

    public final void w(String str) {
        this._cellularUrl = str;
    }

    public final void x(long j) {
        this._chunkSize = j;
    }

    public final void y(String str) {
        this._displayVersion = str;
    }

    public final void z(boolean z) {
        this._forceOnCellularStr = String.valueOf(z);
    }

    public MetaData() {
        this._version = "";
        this._minVersion = "";
        this._forcedStr = "false";
        this._sizeStr = "0";
        this._wifiOnlyStr = "false";
        this._installTimeStr = "0";
        this._serviceControlEnabledStr = "true";
        this._serviceTimeoutSecondsStr = "60";
        this._continueOnServiceErrorStr = "true";
        this._showPreDownloadDialogStr = "true";
        this._showDownloadOptionsStr = "false";
        this._preDownloadNotificationExpiryMins = 2880;
        this._preInstallNotificationExpiryMins = 2880;
        this._optionalUpdateDeferCount = -1;
        this._criticalUpdateDeferCount = 3;
        this._maxUpdateFailCount = 5;
        this._minBatteryRequiredForInstall = 25;
        this._bypassPreDownloadDialogStr = "false";
        this._showDownloadProgressStr = "true";
        this._showPreInstallScreenStr = "true";
        this._showPostInstallScreenStr = "true";
        this._incrementalVersion = -1;
        this._forceDownloadTime = -1.0d;
        this._forceInstallTime = -1.0d;
        this._forceUpgradeTime = -1;
        this._forceOnCellularStr = "false";
        this._downloadStartTime = -1;
        this._downloadEndTime = -1;
        this._extraSpaceCache = 52428800L;
        this._optionalUpdateCancelReminderDays = 45;
        this._reserveSpaceInMb = -1L;
        this._packageType = "delta";
        this._oemConfigUpdateStr = "false";
        this._updateType = "DEFAULT";
        this._chunkSize = 52428800L;
        this._criticalUpdateReminder = 240;
        this._abInstallType = "defaultAb";
        this._freeSpaceForDefaultAb = -1L;
        this._osReleaseLink = "moto-cds-staging.appspot.com";
        this._targetOSVersion = "1.0";
        this._preDownloadInstructions = "";
        this._preInstallInstructions = "";
        this._criticalUpdateExtraWaitPeriod = 10L;
        this._criticalUpdateExtraWaitCount = 6;
        this._featureEnableBitmap = -1;
        this._daysToCancelUpdate = -1;
    }
}

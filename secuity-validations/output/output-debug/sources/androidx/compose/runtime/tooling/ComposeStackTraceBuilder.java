package androidx.compose.runtime.tooling;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.GroupSourceInformation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ComposeStackTraceBuilder.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bJ\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0002J\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u0001H\u0002J\f\u0010\u0012\u001a\u00020\u0013*\u00020\fH\u0002J\u001a\u0010\u0014\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001J\u0018\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0001H\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u001aH&R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Landroidx/compose/runtime/tooling/ComposeStackTraceBuilder;", "", "<init>", "()V", "_trace", "", "Landroidx/compose/runtime/tooling/ComposeStackTraceFrame;", "trace", "", "appendTraceFrame", "", "groupSourceInformation", "Landroidx/compose/runtime/GroupSourceInformation;", "child", "extractTraceFrame", "targetChild", "sourceInformationOf", "group", "isCall", "", "processEdge", "sourceInformation", "childData", "findInGroupSourceInformation", "target", "anchor", "Landroidx/compose/runtime/Anchor;", "groupKeyOf", "", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public abstract class ComposeStackTraceBuilder {
    public static final int $stable = 8;
    private final List<ComposeStackTraceFrame> _trace = new ArrayList();

    public abstract int groupKeyOf(Anchor anchor);

    public abstract GroupSourceInformation sourceInformationOf(Anchor anchor);

    public final List<ComposeStackTraceFrame> trace() {
        return this._trace;
    }

    private final void appendTraceFrame(GroupSourceInformation groupSourceInformation, Object child) {
        ComposeStackTraceFrame frame = extractTraceFrame(groupSourceInformation, child);
        if (frame != null) {
            this._trace.add(frame);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final androidx.compose.runtime.tooling.ComposeStackTraceFrame extractTraceFrame(androidx.compose.runtime.GroupSourceInformation r21, java.lang.Object r22) {
        /*
            r20 = this;
            r0 = r20
            r1 = r22
            java.lang.String r2 = r21.getSourceInformation()
            r3 = 0
            if (r2 == 0) goto L11
            r4 = 0
            androidx.compose.runtime.tooling.SourceInformation r2 = androidx.compose.runtime.tooling.SourceInformationKt.parseSourceInformation(r2)
            goto L12
        L11:
            r2 = r3
        L12:
            if (r2 == 0) goto Lce
            if (r1 != 0) goto L1c
            androidx.compose.runtime.tooling.ComposeStackTraceFrame r4 = new androidx.compose.runtime.tooling.ComposeStackTraceFrame
            r4.<init>(r2, r3)
            return r4
        L1c:
            r4 = 0
            java.util.ArrayList r5 = r21.getGroups()
            if (r5 == 0) goto Lc4
            r6 = 0
            r7 = r5
            java.util.Collection r7 = (java.util.Collection) r7
            int r7 = r7.size()
        L2b:
            if (r6 >= r7) goto Lc4
            java.lang.Object r8 = r5.get(r6)
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r1)
            if (r9 != 0) goto Lc4
            androidx.compose.runtime.GroupSourceInformation r9 = r0.sourceInformationOf(r8)
            if (r9 == 0) goto L5a
            int r12 = r9.getKey()
            r13 = -127(0xffffffffffffff81, float:NaN)
            if (r12 == r13) goto L58
            int r12 = r9.getKey()
            if (r12 != 0) goto L5a
            boolean r12 = r8 instanceof androidx.compose.runtime.Anchor
            if (r12 == 0) goto L5a
            r12 = r8
            androidx.compose.runtime.Anchor r12 = (androidx.compose.runtime.Anchor) r12
            int r12 = r0.groupKeyOf(r12)
            if (r12 != r13) goto L5a
        L58:
            r12 = 1
            goto L5b
        L5a:
            r12 = 0
        L5b:
            if (r12 == 0) goto Laa
            if (r9 == 0) goto L65
            java.lang.String r13 = r9.getSourceInformation()
            goto L66
        L65:
            r13 = r3
        L66:
            if (r13 != 0) goto Laa
            if (r9 == 0) goto La7
            java.util.ArrayList r13 = r9.getGroups()
            if (r13 == 0) goto La7
            java.util.List r13 = (java.util.List) r13
            r14 = 0
            r15 = 0
            r16 = r13
            java.util.Collection r16 = (java.util.Collection) r16
            r17 = r3
            int r3 = r16.size()
        L7e:
            if (r15 >= r3) goto La5
            java.lang.Object r16 = r13.get(r15)
            r18 = r16
            r19 = 0
            r10 = r18
            androidx.compose.runtime.GroupSourceInformation r11 = r0.sourceInformationOf(r10)
            if (r11 == 0) goto L99
            boolean r11 = r0.isCall(r11)
            r1 = 1
            if (r11 != r1) goto L99
            r1 = 1
            goto L9a
        L99:
            r1 = 0
        L9a:
            if (r1 == 0) goto L9e
            int r4 = r4 + 1
        L9e:
            int r15 = r15 + 1
            r1 = r22
            goto L7e
        La5:
            goto Lbc
        La7:
            r17 = r3
            goto Lbc
        Laa:
            r17 = r3
            if (r9 == 0) goto Lb7
            boolean r1 = r0.isCall(r9)
            r3 = 1
            if (r1 != r3) goto Lb7
            r10 = r3
            goto Lb8
        Lb7:
            r10 = 0
        Lb8:
            if (r10 == 0) goto Lbc
            int r4 = r4 + 1
        Lbc:
            int r6 = r6 + 1
            r1 = r22
            r3 = r17
            goto L2b
        Lc4:
            androidx.compose.runtime.tooling.ComposeStackTraceFrame r1 = new androidx.compose.runtime.tooling.ComposeStackTraceFrame
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r1.<init>(r2, r3)
            return r1
        Lce:
            r17 = r3
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.tooling.ComposeStackTraceBuilder.extractTraceFrame(androidx.compose.runtime.GroupSourceInformation, java.lang.Object):androidx.compose.runtime.tooling.ComposeStackTraceFrame");
    }

    private final GroupSourceInformation sourceInformationOf(Object group) {
        if (group instanceof Anchor) {
            return sourceInformationOf((Anchor) group);
        }
        if (group instanceof GroupSourceInformation) {
            return (GroupSourceInformation) group;
        }
        throw new IllegalStateException(("Unexpected child source info " + group).toString());
    }

    private final boolean isCall(GroupSourceInformation $this$isCall) {
        String sourceInformation = $this$isCall.getSourceInformation();
        return sourceInformation != null && StringsKt.startsWith$default(sourceInformation, "C", false, 2, (Object) null);
    }

    public final void processEdge(GroupSourceInformation sourceInformation, Object childData) {
        if (sourceInformation != null) {
            if (childData == null) {
                appendTraceFrame(sourceInformation, null);
                return;
            }
            boolean found = findInGroupSourceInformation(sourceInformation, childData);
            if (!found && !sourceInformation.getClosed()) {
                appendTraceFrame(sourceInformation, null);
            }
        }
    }

    private final boolean findInGroupSourceInformation(GroupSourceInformation sourceInformation, Object target) {
        List children = sourceInformation.getGroups();
        boolean found = false;
        if (children == null) {
            if (!sourceInformation.getClosed()) {
                appendTraceFrame(sourceInformation, null);
                return true;
            }
            int slotStart = sourceInformation.getDataStartOffset();
            int slotEnd = sourceInformation.getDataEndOffset();
            if (!(target instanceof Integer)) {
                return false;
            }
            int iIntValue = ((Number) target).intValue();
            if ((slotStart <= iIntValue && iIntValue < slotEnd) || (slotStart == slotEnd && (target instanceof Integer) && slotStart == ((Number) target).intValue())) {
                found = true;
            }
            if (found) {
                appendTraceFrame(sourceInformation, null);
            }
            return found;
        }
        List $this$fastForEach$iv = children;
        int size = $this$fastForEach$iv.size();
        for (int index$iv = 0; index$iv < size; index$iv++) {
            Object item$iv = $this$fastForEach$iv.get(index$iv);
            if (item$iv instanceof Anchor) {
                if (Intrinsics.areEqual(item$iv, target)) {
                    appendTraceFrame(sourceInformation, item$iv);
                    return true;
                }
            } else if (item$iv instanceof GroupSourceInformation) {
                if (findInGroupSourceInformation((GroupSourceInformation) item$iv, target)) {
                    appendTraceFrame(sourceInformation, item$iv);
                    return true;
                }
            } else {
                throw new IllegalStateException(("Unexpected child source info " + item$iv).toString());
            }
        }
        return false;
    }
}

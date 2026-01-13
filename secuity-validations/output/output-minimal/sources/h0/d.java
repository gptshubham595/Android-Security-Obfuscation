package h0;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034 A[PHI: r9
      0x0034: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v14 java.lang.String) binds: [B:5:0x0021, B:10:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(java.lang.StringBuilder r12, java.util.List r13) {
        /*
            java.util.List r0 = j3.q.c()
            java.util.List r13 = j3.q.z(r13)
            int r1 = r13.size()
            r2 = 0
            r3 = 0
            r5 = r2
            r6 = r5
            r4 = r3
        L11:
            if (r4 >= r1) goto Lc4
            java.lang.Object r7 = r13.get(r4)
            h0.c r7 = (h0.c) r7
            h0.w r8 = r7.d()
            java.lang.String r9 = r8.a()
            if (r9 != 0) goto L34
            boolean r9 = r8.e()
            if (r9 == 0) goto L2c
            java.lang.String r9 = "<lambda>"
            goto L2d
        L2c:
            r9 = r2
        L2d:
            if (r9 != 0) goto L34
            if (r5 != 0) goto L35
            java.lang.String r5 = "<unknown function>"
            goto L35
        L34:
            r5 = r9
        L35:
            java.lang.String r9 = r8.d()
            if (r9 != 0) goto L40
            if (r6 != 0) goto L41
            java.lang.String r6 = "<unknown file>"
            goto L41
        L40:
            r6 = r9
        L41:
            java.util.List r9 = r8.b()
            java.lang.Integer r10 = r7.c()
            if (r10 == 0) goto L70
            java.lang.Integer r10 = r7.c()
            int r10 = r10.intValue()
            int r11 = r9.size()
            if (r10 >= r11) goto L70
            java.lang.Integer r7 = r7.c()
            int r7 = r7.intValue()
            java.lang.Object r7 = r9.get(r7)
            h0.p r7 = (h0.p) r7
            int r7 = r7.a()
            java.lang.String r7 = java.lang.String.valueOf(r7)
            goto L72
        L70:
            java.lang.String r7 = "<unknown line>"
        L72:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r5)
            r10 = 40
            r9.append(r10)
            r9.append(r6)
            r10 = 58
            r9.append(r10)
            r9.append(r7)
            r7 = 41
            r9.append(r7)
            java.lang.String r7 = r9.toString()
            java.lang.String r9 = "toString(...)"
            v3.n.d(r7, r9)
            boolean r9 = r8.e()
            if (r9 != 0) goto La4
            java.lang.Object r9 = j3.q.v(r0)
            java.lang.String r9 = (java.lang.String) r9
        La4:
            java.lang.String r9 = r8.a()
            java.lang.String r10 = "rememberCompositionContext"
            boolean r9 = v3.n.a(r9, r10)
            if (r9 == 0) goto Lbd
            java.lang.String r8 = r8.c()
            java.lang.String r9 = "9igjgp"
            boolean r8 = v3.n.a(r8, r9)
            if (r8 == 0) goto Lbd
            goto Lc0
        Lbd:
            r0.add(r7)
        Lc0:
            int r4 = r4 + 1
            goto L11
        Lc4:
            java.util.List r13 = j3.q.a(r0)
            java.util.List r13 = j3.q.z(r13)
            int r0 = r13.size()
        Ld0:
            if (r3 >= r0) goto Lfc
            java.lang.Object r1 = r13.get(r3)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "\tat "
            r2.append(r4)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r12.append(r1)
            java.lang.String r1 = "append(...)"
            v3.n.d(r12, r1)
            r2 = 10
            r12.append(r2)
            v3.n.d(r12, r1)
            int r3 = r3 + 1
            goto Ld0
        Lfc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.d.a(java.lang.StringBuilder, java.util.List):void");
    }

    public static final Throwable b(Throwable th, u3.a aVar) {
        c(th, aVar);
        return th;
    }

    public static final boolean c(Throwable th, u3.a aVar) {
        m mVar;
        List listB = i3.c.b(th);
        boolean z4 = false;
        if (listB == null || !listB.isEmpty()) {
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                if (((Throwable) it.next()) instanceof m) {
                    return false;
                }
            }
        }
        try {
            List list = (List) aVar.a();
            boolean zIsEmpty = list.isEmpty();
            z4 = !zIsEmpty;
            mVar = !zIsEmpty ? new m(list) : null;
        } catch (Throwable th2) {
            mVar = th2;
        }
        if (mVar != null) {
            i3.c.a(th, mVar);
        }
        return z4;
    }
}

package i1;

import i.f0;
import i.m0;
import java.util.Iterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i implements Iterable, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public final f0 f1665d;

    /* renamed from: e, reason: collision with root package name */
    public i.s f1666e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1667f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f1668g;

    public i() {
        long[] jArr = m0.f1552a;
        this.f1665d = new f0();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final i1.i a() {
        /*
            r18 = this;
            r0 = r18
            i1.i r1 = new i1.i
            r1.<init>()
            boolean r2 = r0.f1667f
            r1.f1667f = r2
            boolean r2 = r0.f1668g
            r1.f1668g = r2
            i.f0 r2 = r1.f1665d
            r2.getClass()
            java.lang.String r3 = "from"
            i.f0 r4 = r0.f1665d
            p3.g.e(r4, r3)
            java.lang.Object[] r3 = r4.f1500b
            java.lang.Object[] r5 = r4.f1501c
            long[] r4 = r4.f1499a
            int r6 = r4.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L62
            r7 = 0
            r8 = r7
        L28:
            r9 = r4[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L5d
            int r11 = r8 - r6
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r7
        L42:
            if (r13 >= r11) goto L5b
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L57
            int r14 = r8 << 3
            int r14 = r14 + r13
            r15 = r3[r14]
            r14 = r5[r14]
            r2.l(r15, r14)
        L57:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L42
        L5b:
            if (r11 != r12) goto L62
        L5d:
            if (r8 == r6) goto L62
            int r8 = r8 + 1
            goto L28
        L62:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.i.a():i1.i");
    }

    public final Object b(u uVar) {
        Object objG = this.f1665d.g(uVar);
        if (objG != null) {
            return objG;
        }
        throw new IllegalStateException("Key not present: " + uVar + " - consider getOrElse or getOrNull");
    }

    public final void c(i iVar) {
        f0 f0Var = iVar.f1665d;
        Object[] objArr = f0Var.f1500b;
        Object[] objArr2 = f0Var.f1501c;
        long[] jArr = f0Var.f1499a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            long j4 = jArr[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j4) < 128) {
                        int i7 = (i4 << 3) + i6;
                        Object obj = objArr[i7];
                        Object obj2 = objArr2[i7];
                        u uVar = (u) obj;
                        f0 f0Var2 = this.f1665d;
                        Object objG = f0Var2.g(uVar);
                        p3.g.c(uVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                        Object objG2 = uVar.f1733b.g(objG, obj2);
                        if (objG2 != null) {
                            f0Var2.l(uVar, objG2);
                        }
                    }
                    j4 >>= 8;
                }
                if (i5 != 8) {
                    return;
                }
            }
            if (i4 == length) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final void d(u uVar, Object obj) {
        boolean z4 = obj instanceof a;
        f0 f0Var = this.f1665d;
        if (!z4 || !f0Var.c(uVar)) {
            f0Var.l(uVar, obj);
            return;
        }
        Object objG = f0Var.g(uVar);
        p3.g.c(objG, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        a aVar = (a) objG;
        a aVar2 = (a) obj;
        String str = aVar2.f1630a;
        if (str == null) {
            str = aVar.f1630a;
        }
        d3.c cVar = aVar2.f1631b;
        if (cVar == null) {
            cVar = aVar.f1631b;
        }
        f0Var.l(uVar, new a(str, cVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return p3.g.a(this.f1665d, iVar.f1665d) && this.f1667f == iVar.f1667f && this.f1668g == iVar.f1668g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f1668g) + ((Boolean.hashCode(this.f1667f) + (this.f1665d.hashCode() * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        i.s sVar = this.f1666e;
        if (sVar == null) {
            f0 f0Var = this.f1665d;
            f0Var.getClass();
            i.s sVar2 = new i.s(f0Var);
            this.f1666e = sVar2;
            sVar = sVar2;
        }
        return ((i.i) sVar.entrySet()).iterator();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0078 A[PHI: r2
      0x0078: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v7 java.lang.String) binds: [B:13:0x003f, B:20:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            r19 = this;
            r0 = r19
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            boolean r2 = r0.f1667f
            java.lang.String r3 = ", "
            if (r2 == 0) goto L14
            java.lang.String r2 = "mergeDescendants=true"
            r1.append(r2)
            r2 = r3
            goto L16
        L14:
            java.lang.String r2 = ""
        L16:
            boolean r4 = r0.f1668g
            if (r4 == 0) goto L23
            r1.append(r2)
            java.lang.String r2 = "isClearingSemantics=true"
            r1.append(r2)
            r2 = r3
        L23:
            i.f0 r4 = r0.f1665d
            java.lang.Object[] r5 = r4.f1500b
            java.lang.Object[] r6 = r4.f1501c
            long[] r4 = r4.f1499a
            int r7 = r4.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L7d
            r9 = 0
        L31:
            r10 = r4[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L78
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r14 = 0
        L4b:
            if (r14 >= r12) goto L76
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r10
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L72
            int r15 = r9 << 3
            int r15 = r15 + r14
            r16 = r5[r15]
            r15 = r6[r15]
            r8 = r16
            i1.u r8 = (i1.u) r8
            r1.append(r2)
            java.lang.String r2 = r8.f1732a
            r1.append(r2)
            java.lang.String r2 = " : "
            r1.append(r2)
            r1.append(r15)
            r2 = r3
        L72:
            long r10 = r10 >> r13
            int r14 = r14 + 1
            goto L4b
        L76:
            if (r12 != r13) goto L7d
        L78:
            if (r9 == r7) goto L7d
            int r9 = r9 + 1
            goto L31
        L7d:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = c1.k0.s(r0)
            r2.append(r3)
            java.lang.String r3 = "{ "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = " }"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.i.toString():java.lang.String");
    }
}

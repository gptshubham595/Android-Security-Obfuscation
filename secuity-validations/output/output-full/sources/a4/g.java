package a4;

import java.util.ArrayList;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class g implements o {

    /* renamed from: d, reason: collision with root package name */
    public final h3.i f74d;

    /* renamed from: e, reason: collision with root package name */
    public final int f75e;

    /* renamed from: f, reason: collision with root package name */
    public final y3.a f76f;

    /* renamed from: g, reason: collision with root package name */
    public final z3.e f77g;

    public g(z3.e eVar, h3.i iVar, int i4, y3.a aVar) {
        this.f74d = iVar;
        this.f75e = i4;
        this.f76f = aVar;
        this.f77g = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    @Override // a4.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final z3.e a(h3.i r5, int r6, y3.a r7) {
        /*
            r4 = this;
            h3.i r0 = r4.f74d
            h3.i r5 = r5.t(r0)
            y3.a r1 = y3.a.f3774d
            y3.a r2 = r4.f76f
            int r3 = r4.f75e
            if (r7 == r1) goto Lf
            goto L26
        Lf:
            r7 = -3
            if (r3 != r7) goto L13
            goto L25
        L13:
            if (r6 != r7) goto L17
        L15:
            r6 = r3
            goto L25
        L17:
            r7 = -2
            if (r3 != r7) goto L1b
            goto L25
        L1b:
            if (r6 != r7) goto L1e
            goto L15
        L1e:
            int r6 = r6 + r3
            if (r6 < 0) goto L22
            goto L25
        L22:
            r6 = 2147483647(0x7fffffff, float:NaN)
        L25:
            r7 = r2
        L26:
            boolean r0 = p3.g.a(r5, r0)
            if (r0 == 0) goto L31
            if (r6 != r3) goto L31
            if (r7 != r2) goto L31
            return r4
        L31:
            a4.g r5 = r4.b(r5, r6, r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: a4.g.a(h3.i, int, y3.a):z3.e");
    }

    public abstract g b(h3.i iVar, int i4, y3.a aVar);

    /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
    @Override // z3.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(z3.f r8, h3.d r9) {
        /*
            r7 = this;
            int r0 = r7.f75e
            r1 = -3
            i3.a r2 = i3.a.f1753d
            r3 = 0
            d3.n r4 = d3.n.f1059a
            if (r0 != r1) goto L71
            h3.i r0 = r9.j()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            w3.n r5 = new w3.n
            r6 = 1
            r5.<init>(r6)
            h3.i r6 = r7.f74d
            java.lang.Object r1 = r6.s(r1, r5)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L29
            h3.i r1 = r0.t(r6)
            goto L2e
        L29:
            r1 = 0
            h3.i r1 = w3.u.d(r0, r6, r1)
        L2e:
            boolean r5 = p3.g.a(r1, r0)
            if (r5 == 0) goto L3d
            j3.c r9 = (j3.c) r9
            java.lang.Object r8 = r7.e(r8, r9)
            if (r8 != r2) goto L8d
            return r8
        L3d:
            h3.e r5 = h3.e.f1456d
            h3.g r6 = r1.c(r5)
            h3.g r0 = r0.c(r5)
            boolean r0 = p3.g.a(r6, r0)
            if (r0 == 0) goto L71
            h3.i r0 = r9.j()
            boolean r5 = r8 instanceof a4.w
            if (r5 != 0) goto L60
            boolean r5 = r8 instanceof a4.q
            if (r5 == 0) goto L5a
            goto L60
        L5a:
            a4.a0 r5 = new a4.a0
            r5.<init>(r8, r0)
            r8 = r5
        L60:
            a4.f r0 = new a4.f
            r5 = 1
            r0.<init>(r7, r3, r5)
            java.lang.Object r3 = b4.a.k(r1)
            java.lang.Object r8 = a4.c.a(r1, r8, r3, r0, r9)
            if (r8 != r2) goto L8d
            return r8
        L71:
            a4.e r0 = new a4.e
            r1 = 0
            r0.<init>(r8, r7, r3, r1)
            j3.c r9 = (j3.c) r9
            b4.r r8 = new b4.r
            h3.i r1 = r9.j()
            r8.<init>(r1, r9)
            java.lang.Object r8 = r3.a.L(r8, r8, r0)
            if (r8 != r2) goto L89
            goto L8a
        L89:
            r8 = r4
        L8a:
            if (r8 != r2) goto L8d
            return r8
        L8d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: a4.g.c(z3.f, h3.d):java.lang.Object");
    }

    public z3.e d() {
        return null;
    }

    public abstract Object e(z3.f fVar, j3.c cVar);

    public final String f() {
        ArrayList arrayList = new ArrayList(4);
        h3.j jVar = h3.j.f1457d;
        h3.i iVar = this.f74d;
        if (iVar != jVar) {
            arrayList.add("context=" + iVar);
        }
        int i4 = this.f75e;
        if (i4 != -3) {
            arrayList.add("capacity=" + i4);
        }
        y3.a aVar = y3.a.f3774d;
        y3.a aVar2 = this.f76f;
        if (aVar2 != aVar) {
            arrayList.add("onBufferOverflow=" + aVar2);
        }
        return getClass().getSimpleName() + '[' + e3.m.c0(arrayList, ", ", null, null, null, 62) + ']';
    }

    public final String toString() {
        return this.f77g + " -> " + f();
    }
}

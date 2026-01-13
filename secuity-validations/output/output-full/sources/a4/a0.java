package a4;

import v.u1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a0 implements z3.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f55d = 1;

    /* renamed from: e, reason: collision with root package name */
    public final Object f56e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f57f;

    /* renamed from: g, reason: collision with root package name */
    public final j3.i f58g;

    public a0(p3.l lVar, z3.f fVar, u1 u1Var) {
        this.f56e = lVar;
        this.f57f = fVar;
        this.f58g = u1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    @Override // z3.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.Object r8, h3.d r9) throws java.lang.Throwable {
        /*
            r7 = this;
            int r0 = r7.f55d
            switch(r0) {
                case 0: goto L8f;
                default: goto L5;
            }
        L5:
            boolean r0 = r9 instanceof z3.h
            if (r0 == 0) goto L18
            r0 = r9
            z3.h r0 = (z3.h) r0
            int r1 = r0.f4019k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L18
            int r1 = r1 - r2
            r0.f4019k = r1
            goto L1d
        L18:
            z3.h r0 = new z3.h
            r0.<init>(r7, r9)
        L1d:
            java.lang.Object r9 = r0.f4017i
            int r1 = r0.f4019k
            r2 = 3
            r3 = 2
            d3.n r4 = d3.n.f1059a
            r5 = 1
            i3.a r6 = i3.a.f1753d
            if (r1 == 0) goto L44
            if (r1 == r5) goto L30
            if (r1 == r3) goto L3c
            if (r1 != r2) goto L34
        L30:
            r3.a.M(r9)
            goto L8e
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            java.lang.Object r8 = r0.f4016h
            a4.a0 r1 = r0.f4015g
            r3.a.M(r9)
            goto L6e
        L44:
            r3.a.M(r9)
            java.lang.Object r9 = r7.f56e
            p3.l r9 = (p3.l) r9
            boolean r9 = r9.f2528d
            if (r9 == 0) goto L5c
            java.lang.Object r9 = r7.f57f
            z3.f r9 = (z3.f) r9
            r0.f4019k = r5
            java.lang.Object r8 = r9.b(r8, r0)
            if (r8 != r6) goto L8e
            goto L8d
        L5c:
            j3.i r9 = r7.f58g
            v.u1 r9 = (v.u1) r9
            r0.f4015g = r7
            r0.f4016h = r8
            r0.f4019k = r3
            java.lang.Object r9 = r9.g(r8, r0)
            if (r9 != r6) goto L6d
            goto L8d
        L6d:
            r1 = r7
        L6e:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L8e
            java.lang.Object r9 = r1.f56e
            p3.l r9 = (p3.l) r9
            r9.f2528d = r5
            java.lang.Object r9 = r1.f57f
            z3.f r9 = (z3.f) r9
            r1 = 0
            r0.f4015g = r1
            r0.f4016h = r1
            r0.f4019k = r2
            java.lang.Object r8 = r9.b(r8, r0)
            if (r8 != r6) goto L8e
        L8d:
            r4 = r6
        L8e:
            return r4
        L8f:
            java.lang.Object r0 = r7.f56e
            h3.i r0 = (h3.i) r0
            j3.i r1 = r7.f58g
            a4.z r1 = (a4.z) r1
            java.lang.Object r2 = r7.f57f
            java.lang.Object r8 = a4.c.a(r0, r8, r2, r1, r9)
            i3.a r9 = i3.a.f1753d
            if (r8 != r9) goto La2
            goto La4
        La2:
            d3.n r8 = d3.n.f1059a
        La4:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: a4.a0.b(java.lang.Object, h3.d):java.lang.Object");
    }

    public a0(z3.f fVar, h3.i iVar) {
        this.f56e = iVar;
        this.f57f = b4.a.k(iVar);
        this.f58g = new z(fVar, null);
    }
}

package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class s2 extends d0 {
    public s2(u3.a aVar) {
        super(aVar, null);
    }

    private final y4 f(t2 t2Var) {
        if (!t2Var.i()) {
            return t2Var.c() != null ? new o0(t2Var.c()) : t2Var.f() != null ? new y0(t2Var.f()) : new v4(t2Var.d());
        }
        v1 v1VarF = t2Var.f();
        if (v1VarF == null) {
            Object objG = t2Var.g();
            j4 j4VarE = t2Var.e();
            if (j4VarE == null) {
                j4VarE = k4.i();
            }
            v1VarF = k4.d(objG, j4VarE);
        }
        return new y0(v1VarF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034 A[PHI: r5
      0x0034: PHI (r5v2 v.y0) = (r5v5 v.y0), (r5v6 v.y0) binds: [B:17:0x0044, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // v.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public v.y4 b(v.t2 r4, v.y4 r5) {
        /*
            r3 = this;
            boolean r0 = r5 instanceof v.y0
            r1 = 0
            if (r0 == 0) goto L1a
            boolean r0 = r4.i()
            if (r0 == 0) goto L47
            r1 = r5
            v.y0 r1 = (v.y0) r1
            v.v1 r5 = r1.b()
            java.lang.Object r0 = r4.d()
            r5.setValue(r0)
            goto L47
        L1a:
            boolean r0 = r5 instanceof v.v4
            if (r0 == 0) goto L36
            boolean r0 = r4.j()
            if (r0 == 0) goto L47
            java.lang.Object r0 = r4.d()
            v.v4 r5 = (v.v4) r5
            java.lang.Object r2 = r5.b()
            boolean r0 = v3.n.a(r0, r2)
            if (r0 == 0) goto L47
        L34:
            r1 = r5
            goto L47
        L36:
            boolean r0 = r5 instanceof v.o0
            if (r0 == 0) goto L47
            u3.l r0 = r4.c()
            v.o0 r5 = (v.o0) r5
            u3.l r2 = r5.b()
            if (r0 != r2) goto L47
            goto L34
        L47:
            if (r1 != 0) goto L4e
            v.y4 r4 = r3.f(r4)
            return r4
        L4e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: v.s2.b(v.t2, v.y4):v.y4");
    }

    public abstract t2 c(Object obj);

    public final t2 d(Object obj) {
        return c(obj);
    }

    public final t2 e(Object obj) {
        return c(obj).h();
    }
}

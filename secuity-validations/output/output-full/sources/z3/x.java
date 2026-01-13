package z3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class x extends j3.i implements o3.f {

    /* renamed from: h, reason: collision with root package name */
    public int f4066h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ f f4067i;

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ int f4068j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ y f4069k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar, h3.d dVar) {
        super(3, dVar);
        this.f4069k = yVar;
    }

    @Override // o3.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        x xVar = new x(this.f4069k, (h3.d) obj3);
        xVar.f4067i = (f) obj;
        xVar.f4068j = iIntValue;
        return xVar.l(d3.n.f1059a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (r0.b(z3.u.f4059d, r7) == r6) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007d, code lost:
    
        if (r0.b(z3.u.f4061f, r7) != r6) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062 A[PHI: r0
      0x0062: PHI (r0v3 z3.f) = (r0v2 z3.f), (r0v6 z3.f) binds: [B:25:0x005f, B:13:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0072 A[PHI: r0
      0x0072: PHI (r0v4 z3.f) = (r0v3 z3.f), (r0v7 z3.f) binds: [B:28:0x006f, B:12:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // j3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            int r0 = r7.f4066h
            r1 = 5
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            i3.a r6 = i3.a.f1753d
            if (r0 == 0) goto L34
            if (r0 == r5) goto L30
            if (r0 == r4) goto L2a
            if (r0 == r3) goto L24
            if (r0 == r2) goto L1e
            if (r0 != r1) goto L16
            goto L30
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1e:
            z3.f r0 = r7.f4067i
            r3.a.M(r8)
            goto L72
        L24:
            z3.f r0 = r7.f4067i
            r3.a.M(r8)
            goto L62
        L2a:
            z3.f r0 = r7.f4067i
            r3.a.M(r8)
            goto L55
        L30:
            r3.a.M(r8)
            goto L80
        L34:
            r3.a.M(r8)
            z3.f r0 = r7.f4067i
            int r8 = r7.f4068j
            if (r8 <= 0) goto L48
            r7.f4066h = r5
            z3.u r8 = z3.u.f4059d
            java.lang.Object r8 = r0.b(r8, r7)
            if (r8 != r6) goto L80
            goto L7f
        L48:
            r7.f4067i = r0
            r7.f4066h = r4
            r4 = 0
            java.lang.Object r8 = w3.u.b(r4, r7)
            if (r8 != r6) goto L55
            goto L7f
        L55:
            r7.f4067i = r0
            r7.f4066h = r3
            z3.u r8 = z3.u.f4060e
            java.lang.Object r8 = r0.b(r8, r7)
            if (r8 != r6) goto L62
            goto L7f
        L62:
            r7.f4067i = r0
            r7.f4066h = r2
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.Object r8 = w3.u.b(r2, r7)
            if (r8 != r6) goto L72
            goto L7f
        L72:
            r8 = 0
            r7.f4067i = r8
            r7.f4066h = r1
            z3.u r8 = z3.u.f4061f
            java.lang.Object r8 = r0.b(r8, r7)
            if (r8 != r6) goto L80
        L7f:
            return r6
        L80:
            d3.n r8 = d3.n.f1059a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: z3.x.l(java.lang.Object):java.lang.Object");
    }
}

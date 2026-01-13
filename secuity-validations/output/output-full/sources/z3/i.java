package z3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i extends j3.i implements o3.f {

    /* renamed from: h, reason: collision with root package name */
    public int f4020h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ f f4021i;

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f4022j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ n f4023k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(n nVar, h3.d dVar) {
        super(3, dVar);
        this.f4023k = nVar;
    }

    @Override // o3.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        i iVar = new i(this.f4023k, (h3.d) obj3);
        iVar.f4021i = (f) obj;
        iVar.f4022j = obj2;
        return iVar.l(d3.n.f1059a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (r0.b(r5, r4) == r3) goto L15;
     */
    @Override // j3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(java.lang.Object r5) throws java.lang.Throwable {
        /*
            r4 = this;
            int r0 = r4.f4020h
            r1 = 2
            r2 = 1
            i3.a r3 = i3.a.f1753d
            if (r0 == 0) goto L1e
            if (r0 == r2) goto L18
            if (r0 != r1) goto L10
            r3.a.M(r5)
            goto L3e
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L18:
            z3.f r0 = r4.f4021i
            r3.a.M(r5)
            goto L32
        L1e:
            r3.a.M(r5)
            z3.f r0 = r4.f4021i
            java.lang.Object r5 = r4.f4022j
            r4.f4021i = r0
            r4.f4020h = r2
            z3.n r2 = r4.f4023k
            java.lang.Object r5 = r2.g(r5, r4)
            if (r5 != r3) goto L32
            goto L3d
        L32:
            r2 = 0
            r4.f4021i = r2
            r4.f4020h = r1
            java.lang.Object r5 = r0.b(r5, r4)
            if (r5 != r3) goto L3e
        L3d:
            return r3
        L3e:
            d3.n r5 = d3.n.f1059a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: z3.i.l(java.lang.Object):java.lang.Object");
    }
}

package i;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class h0 extends j3.h implements o3.e {

    /* renamed from: f, reason: collision with root package name */
    public b0.c f1524f;

    /* renamed from: g, reason: collision with root package name */
    public i0 f1525g;

    /* renamed from: h, reason: collision with root package name */
    public long[] f1526h;

    /* renamed from: i, reason: collision with root package name */
    public int f1527i;

    /* renamed from: j, reason: collision with root package name */
    public int f1528j;

    /* renamed from: k, reason: collision with root package name */
    public int f1529k;

    /* renamed from: l, reason: collision with root package name */
    public int f1530l;

    /* renamed from: m, reason: collision with root package name */
    public long f1531m;

    /* renamed from: n, reason: collision with root package name */
    public int f1532n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f1533o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ i0 f1534p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ b0.c f1535q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(i0 i0Var, b0.c cVar, h3.d dVar) {
        super(dVar);
        this.f1534p = i0Var;
        this.f1535q = cVar;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        return ((h0) i((h3.d) obj2, (u3.e) obj)).l(d3.n.f1059a);
    }

    @Override // j3.a
    public final h3.d i(h3.d dVar, Object obj) {
        h0 h0Var = new h0(this.f1534p, this.f1535q, dVar);
        h0Var.f1533o = obj;
        return h0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0050 -> B:22:0x00a0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0052 -> B:14:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006e -> B:19:0x0095). Please report as a decompilation issue!!! */
    @Override // j3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(java.lang.Object r21) throws java.lang.Throwable {
        /*
            r20 = this;
            r0 = r20
            int r1 = r0.f1532n
            r2 = 0
            r3 = 8
            r4 = 1
            if (r1 == 0) goto L2d
            if (r1 != r4) goto L25
            int r1 = r0.f1530l
            int r5 = r0.f1529k
            long r6 = r0.f1531m
            int r8 = r0.f1528j
            int r9 = r0.f1527i
            long[] r10 = r0.f1526h
            i.i0 r11 = r0.f1525g
            b0.c r12 = r0.f1524f
            java.lang.Object r13 = r0.f1533o
            u3.e r13 = (u3.e) r13
            r3.a.M(r21)
            goto L95
        L25:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2d:
            r3.a.M(r21)
            java.lang.Object r1 = r0.f1533o
            u3.e r1 = (u3.e) r1
            i.i0 r5 = r0.f1534p
            i.g0 r6 = r5.f1539e
            long[] r6 = r6.f1508a
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto La5
            b0.c r8 = r0.f1535q
            r9 = r2
        L42:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto La0
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r1
            r1 = r2
            r18 = r10
            r11 = r5
            r10 = r6
            r5 = r12
            r12 = r8
            r8 = r9
            r9 = r7
            r6 = r18
        L65:
            if (r1 >= r5) goto L98
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r6
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L95
            int r2 = r8 << 3
            int r2 = r2 + r1
            r12.f303e = r2
            i.g0 r3 = r11.f1539e
            java.lang.Object[] r3 = r3.f1509b
            r2 = r3[r2]
            r0.f1533o = r13
            r0.f1524f = r12
            r0.f1525g = r11
            r0.f1526h = r10
            r0.f1527i = r9
            r0.f1528j = r8
            r0.f1531m = r6
            r0.f1529k = r5
            r0.f1530l = r1
            r0.f1532n = r4
            r13.b(r2, r0)
            i3.a r1 = i3.a.f1753d
            return r1
        L95:
            long r6 = r6 >> r3
            int r1 = r1 + r4
            goto L65
        L98:
            if (r5 != r3) goto La5
            r7 = r9
            r6 = r10
            r5 = r11
            r1 = r13
            r9 = r8
            r8 = r12
        La0:
            if (r9 == r7) goto La5
            int r9 = r9 + 1
            goto L42
        La5:
            d3.n r1 = d3.n.f1059a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: i.h0.l(java.lang.Object):java.lang.Object");
    }
}

package o1;

import b1.d1;
import w3.b1;
import w3.u;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f implements e {

    /* renamed from: a, reason: collision with root package name */
    public final a2.b f2422a;

    /* renamed from: b, reason: collision with root package name */
    public final a f2423b;

    /* renamed from: c, reason: collision with root package name */
    public final d1 f2424c;

    /* renamed from: d, reason: collision with root package name */
    public final i f2425d;

    /* renamed from: e, reason: collision with root package name */
    public final a1.d f2426e;

    public f(a2.b bVar, a aVar) {
        d1 d1Var = g.f2427a;
        d1 d1Var2 = g.f2427a;
        i iVar = new i();
        h hVar = i.f2428a;
        x3.c cVar = s1.h.f2863a;
        hVar.getClass();
        u.a(r3.a.G(hVar, cVar).t(h3.j.f1457d).t(new b1(null)));
        a1.d dVar = new a1.d(11);
        this.f2422a = bVar;
        this.f2423b = aVar;
        this.f2424c = d1Var;
        this.f2425d = iVar;
        this.f2426e = dVar;
        new f0.o(2, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009e A[Catch: Exception -> 0x00a6, TRY_ENTER, TryCatch #2 {Exception -> 0x00a6, blocks: (B:25:0x0040, B:27:0x0053, B:30:0x0058, B:32:0x005c, B:38:0x0075, B:55:0x009e, B:56:0x00a5, B:34:0x0065, B:35:0x0067, B:36:0x006a, B:37:0x0070), top: B:66:0x0040 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final o1.s a(o1.r r7) {
        /*
            r6 = this;
            b1.d1 r0 = r6.f2424c
            java.lang.Object r1 = r0.f334e
            a2.b r1 = (a2.b) r1
            monitor-enter(r1)
            java.lang.Object r2 = r0.f335f     // Catch: java.lang.Throwable -> L3a
            i.r r2 = (i.r) r2     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r2 = r2.a(r7)     // Catch: java.lang.Throwable -> L3a
            o1.s r2 = (o1.s) r2     // Catch: java.lang.Throwable -> L3a
            if (r2 == 0) goto L3f
            boolean r3 = r2.f2445e     // Catch: java.lang.Throwable -> L3a
            if (r3 == 0) goto L19
            monitor-exit(r1)
            return r2
        L19:
            java.lang.Object r2 = r0.f335f     // Catch: java.lang.Throwable -> L3a
            i.r r2 = (i.r) r2     // Catch: java.lang.Throwable -> L3a
            a2.b r3 = r2.f1573c     // Catch: java.lang.Throwable -> L3a
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L3a
            androidx.lifecycle.t0 r4 = r2.f1572b     // Catch: java.lang.Throwable -> L34
            r4.getClass()     // Catch: java.lang.Throwable -> L34
            java.util.LinkedHashMap r4 = r4.f229a     // Catch: java.lang.Throwable -> L34
            java.lang.Object r4 = r4.remove(r7)     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L36
            int r5 = r2.f1574d     // Catch: java.lang.Throwable -> L34
            int r5 = r5 + (-1)
            r2.f1574d = r5     // Catch: java.lang.Throwable -> L34
            goto L36
        L34:
            r7 = move-exception
            goto L3d
        L36:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3a
            o1.s r4 = (o1.s) r4     // Catch: java.lang.Throwable -> L3a
            goto L3f
        L3a:
            r7 = move-exception
            goto Laf
        L3d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3a
            throw r7     // Catch: java.lang.Throwable -> L3a
        L3f:
            monitor-exit(r1)
            o1.i r1 = r6.f2425d     // Catch: java.lang.Exception -> La6
            r1.getClass()     // Catch: java.lang.Exception -> La6
            o1.q r1 = r7.f2439a     // Catch: java.lang.Exception -> La6
            a1.d r2 = r6.f2426e     // Catch: java.lang.Exception -> La6
            java.lang.Object r2 = r2.f37e     // Catch: java.lang.Exception -> La6
            a2.b r2 = (a2.b) r2     // Catch: java.lang.Exception -> La6
            int r3 = r7.f2441c     // Catch: java.lang.Exception -> La6
            o1.l r4 = r7.f2440b     // Catch: java.lang.Exception -> La6
            if (r1 == 0) goto L65
            boolean r5 = r1 instanceof o1.c     // Catch: java.lang.Exception -> La6
            if (r5 == 0) goto L58
            goto L65
        L58:
            boolean r5 = r1 instanceof o1.n     // Catch: java.lang.Exception -> La6
            if (r5 == 0) goto L63
            o1.n r1 = (o1.n) r1     // Catch: java.lang.Exception -> La6
            android.graphics.Typeface r1 = r2.h(r1, r4, r3)     // Catch: java.lang.Exception -> La6
            goto L75
        L63:
            r1 = 0
            goto L7b
        L65:
            int r1 = r2.f41d     // Catch: java.lang.Exception -> La6
            switch(r1) {
                case 22: goto L70;
                default: goto L6a;
            }     // Catch: java.lang.Exception -> La6
        L6a:
            r1 = 0
            android.graphics.Typeface r1 = a2.b.g(r1, r4, r3)     // Catch: java.lang.Exception -> La6
            goto L75
        L70:
            r1 = 0
            android.graphics.Typeface r1 = a2.b.f(r1, r4, r3)     // Catch: java.lang.Exception -> La6
        L75:
            o1.s r2 = new o1.s     // Catch: java.lang.Exception -> La6
            r2.<init>(r1)     // Catch: java.lang.Exception -> La6
            r1 = r2
        L7b:
            if (r1 == 0) goto L9e
            java.lang.Object r2 = r0.f334e
            a2.b r2 = (a2.b) r2
            monitor-enter(r2)
            java.lang.Object r3 = r0.f335f     // Catch: java.lang.Throwable -> L98
            i.r r3 = (i.r) r3     // Catch: java.lang.Throwable -> L98
            java.lang.Object r3 = r3.a(r7)     // Catch: java.lang.Throwable -> L98
            if (r3 != 0) goto L9a
            boolean r3 = r1.f2445e     // Catch: java.lang.Throwable -> L98
            if (r3 == 0) goto L9a
            java.lang.Object r0 = r0.f335f     // Catch: java.lang.Throwable -> L98
            i.r r0 = (i.r) r0     // Catch: java.lang.Throwable -> L98
            r0.b(r7, r1)     // Catch: java.lang.Throwable -> L98
            goto L9a
        L98:
            r7 = move-exception
            goto L9c
        L9a:
            monitor-exit(r2)
            return r1
        L9c:
            monitor-exit(r2)
            throw r7
        L9e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> La6
            java.lang.String r0 = "Could not load font"
            r7.<init>(r0)     // Catch: java.lang.Exception -> La6
            throw r7     // Catch: java.lang.Exception -> La6
        La6:
            r7 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Could not load font"
            r0.<init>(r1, r7)
            throw r0
        Laf:
            monitor-exit(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.f.a(o1.r):o1.s");
    }

    public final s b(q qVar, l lVar, int i4, int i5) {
        a aVar = this.f2423b;
        aVar.getClass();
        int i6 = aVar.f2419d;
        l lVar2 = (i6 == 0 || i6 == Integer.MAX_VALUE) ? lVar : new l(o.d.j(lVar.f2434d + i6, 1, 1000));
        this.f2422a.getClass();
        return a(new r(qVar, lVar2, i4, i5, null));
    }
}
